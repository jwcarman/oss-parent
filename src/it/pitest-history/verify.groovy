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

def history = new File(basedir, 'target/history/org.jwcarman.it/it-pitest-history.bin')
assert history.isFile() : "PIT wrote no history to ${history}"
assert history.length() > 0 : 'the history file is empty'
def log = new File(basedir, 'build.log').text
assert log.contains('Incremental analysis reduced number of mutations by 0') : 'the first run should have found no history'
assert (log =~ /Incremental analysis reduced number of mutations by [1-9]/).find() : 'the second run did not reuse the first run\'s history'

true
