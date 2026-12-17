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

def history = new File(basedir, 'target/history/org.jwcarman.it/it-pitest-history.txt')
assert history.isFile() : "Arcmutate wrote no history to ${history}"
assert history.text.contains('org.jwcarman.it.pitest.Numbers') : 'the history does not name the mutated class'
def log = new File(basedir, 'build.log').text
assert log.contains('Found plugin : Arcmutate history') : 'Arcmutate\'s history plugin is not on the pitest classpath'
assert log.contains('Found plugin : Arcmutate Git Licence Check') : 'Arcmutate\'s git plugin is not on the pitest classpath'
assert log.contains('0 new or modified classes compared to supplied history file') : 'the second run did not reuse the first run\'s history'

true
