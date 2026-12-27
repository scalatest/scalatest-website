/**
 * Copyright 2010-2013 Artima, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package controllers

import play.api._
import play.api.mvc._
import examples.StyleTraitExamples
import javax.inject.Inject

class Application @Inject() (cc: ControllerComponents) extends AbstractController(cc) {

  import Application._

  def index = Action {
    Ok(views.html.index())
  }

  def install = Action {
    Ok(views.html.install())
  }

  def download = Action {
    Redirect(routes.Application.install().url)
  }

  def olderReleases = Action {
    Ok(views.html.olderReleases())
  }

  def quickStart = Action {
    Ok(views.html.quickStart())
  }

  def scaladoc = Action {
    Ok(views.html.scaladoc())
  }

  def videos = Action {
    Ok(views.html.videos())
  }

  def community = Action {
    Redirect(routes.Application.about().url)
  }

  def supersafe = Action {
    Ok(views.html.supersafe())
  }

  def about = Action {
    Ok(views.html.about())
  }

  def donate = Action {
    //Ok(views.html.donate())
    Redirect("https://github.com/sponsors/scalatest", TEMPORARY_REDIRECT)
  }

  def sponsor = Action {
    //Ok(views.html.sponsor())
    Redirect("https://github.com/sponsors/scalatest", TEMPORARY_REDIRECT)
  }

/*
  def releaseNotes = Action {
    Ok(views.html.releaseNotes())
  }
*/

  def gettingStartedWithFunSuite = Action {
    Ok(views.html.gettingStartedWithFunSuite())
  }

  def gettingStartedWithFunSpec = Action {
    Ok(views.html.gettingStartedWithFunSpec())
  }

  def gettingStartedWithFeatureSpec = Action {
    Ok(views.html.gettingStartedWithFeatureSpec())
  }

  def writingJunitAndTestngTestsInScala = Action {
    Ok(views.html.writingJunitAndTestngTestsInScala())
  }

  def gettingStartedWithJunit3InScala = Action {
    Ok(views.html.gettingStartedWithJunit3InScala())
  }

  def gettingStartedWithJunit4InScala = Action {
    Ok(views.html.gettingStartedWithJunit4InScala())
  }

  def gettingStartedWithTestngInScala = Action {
    Ok(views.html.gettingStartedWithTestngInScala())
  }

  // Redirect Scaladoc URLs
  def scaladocs(release: String) = Action {
    Redirect(scaladocsLocation + "/" + release + "/index.html")
  }

  private val oldScaladocStyle30Releases = List("3.0.0", "3.0.1", "3.0.2", "3.0.3", "3.0.4")
  def scaladocsFile(release: String, file: String) = Action {
    if (release.startsWith("1.") || release.startsWith("2.") || oldScaladocStyle30Releases.contains(release))
      Redirect(scaladocsLocation + "/" + release + "/index.html#" + file)
    else
      Redirect(scaladocsLocation + "/" + release + "/" + file.replaceAll("\\.", "/") + ".html")
  }

  // Redirect legacy releases URLs (the are too big for free heroku,
  // so I'll put them on Artima for now)
  def releases(zipFile: String) = Action {
    Redirect(releasesLocation + "/" + zipFile)
  }

  def atAGlance(styleName: String) = Action {
    StyleTraitExamples.examples.get(styleName) match {
      case Some(examples) => Ok(views.html.atAGlance(examples))
      case None => NotFound("Style trait " + styleName + " not found.")
    }
  }

  def bareAtAGlance() = Action {
    Redirect(routes.Application.atAGlance("FlatSpec").url)
  }
}

object Application {

  val latestVersion = "3.2.20"
  val latestSuperSafeVersion = "1.1.12"
  val supersafeScalaVersion = "2.13.18"
  val milestoneVersion = "3.2.0"
  val milestoneJar = "https://repo1.maven.org/maven2/org/scalatest/scalatest_2.11/3.2.0-RC3/scalatest_2.11-3.2.0-RC3.jar"
  val milestoneScaladoc = "http://www.artima.com/docs-scalatest-3.2.0-RC3"
  val milestoneScalacticScaladoc = "http://www.artima.com/docs-scalactic-3.2.0-RC3"
  val scaladocsLocation = "https://www.scalatest.org/scaladoc"
  val releasesLocation = "http://www.artima.com/downloadScalaTest"
  val baseScalaVersion = "3.3.7"
  val majorMinorScalaVersion = "3"
  val latestScaladocFor192 = "/scaladoc/1.9.2"
  val latestSeleniumVersion = "4-41"
  val latestEasyMockVersion = "5-6"
  val latestJMockVersion = "2-13"
  val latestJUnitVersion = "4-13"
  val latestJUnit4PlusVersion = "3.2.20.0"
  val latestJUnit5Version = "5-14"
  val latestJUnit5PlusVersion = "3.2.20.0"
  val latestMockitoVersion = "5-23"
  val latestScalaCheckVersion = "1-20"
  val latestScalaCheckPlusVersion = "3.2.20.0"
  val latestTestNGVersion = "7-12"
  val latestJarName = s"scalatest-app_${majorMinorScalaVersion}-$latestVersion.jar"
  val latestJar = s"https://repo1.maven.org/maven2/org/scalatest/scalatest-app_$majorMinorScalaVersion/$latestVersion/$latestJarName"
  private val xmlVersion = "2.3.0"
  private val xmlJarName = s"scala-xml_${majorMinorScalaVersion}-$xmlVersion.jar"
  val quickStartXmlJar = s"https://repo1.maven.org/maven2/org/scala-lang/modules/scala-xml_$majorMinorScalaVersion/$xmlVersion/$xmlJarName"
  val quickStartClasspath = s".:$latestJarName:$xmlJarName"
  val latestPlusScalaCheckDoc = "plus-scalacheck-1.20/3.2.20.0"
  val latestPlusEasyMockDoc = "plus-easymock-5.6/3.2.20.0"
  val latestPlusJMockDoc = "plus-jmock-2.13/3.2.20.0"
  val latestPlusMockitoDoc = "plus-mockito-5.23/3.2.20.0"
  val latestPlusSeleniumDoc = "plus-selenium-4.41/3.2.20.0"

  def scaladocsPageUrl(file: String, version: String = latestVersion): String = {
    val oldScaladocStyle30Releases = List("3.0.0", "3.0.1", "3.0.2", "3.0.3", "3.0.4")
    val filePath = if (version.startsWith("1.") || version.startsWith("2.") || oldScaladocStyle30Releases.contains(version)) {
      s"$version/index.html#$file"
    } else
      s"$version/${file.replaceAll("\\.", "/")}.html"

    routes.Assets.at("/public/scaladoc", filePath).toString
  }

  def plusScalaCheckScaladocsPageUrl(file: String): String = {
    val filePath = s"$latestPlusScalaCheckDoc/${file.replaceAll("\\.", "/")}.html"
    routes.Assets.at("/public/scaladoc", filePath).toString
  }

  def scalacticScaladocsPageUrl(file: String, version: String = latestVersion): String = {
    val oldScaladocStyle30Releases = List("3.0.0", "3.0.1", "3.0.2", "3.0.3", "3.0.4")
    val filePath = if (version.startsWith("1.") || version.startsWith("2.") || oldScaladocStyle30Releases.contains(version)) {
      s"$version/index.html#$file"
    } else
      s"$version/${file.replaceAll("\\.", "/")}.html"
    s"https://www.scalactic.org/scaladoc/$filePath"
  }
}
