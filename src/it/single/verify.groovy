/*
 * Copyright © 2026 James Carman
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

def target = new File(basedir, 'target')
def expect = { String name ->
  def f = new File(target, name)
  assert f.isFile() : "missing ${f}"
}
expect('site/jacoco/jacoco.xml')
expect('it-single-1.0.0-SNAPSHOT.jar')
expect('it-single-1.0.0-SNAPSHOT-sources.jar')
expect('it-single-1.0.0-SNAPSHOT-javadoc.jar')
expect('it-single-1.0.0-SNAPSHOT-cyclonedx.json')
def log = new File(basedir, 'build.log').text
assert log.contains('--- spotless:') : 'spotless did not run'
assert log.contains('--- license:') : 'the license check did not run'
assert log.contains('(enforce-dependency-hygiene)') : 'the enforcer did not run'
assert log.contains('(analyze-dependencies)') : 'dependency analysis did not run'

true
