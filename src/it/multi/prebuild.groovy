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

// Agent and tooling folders at the repository root hold files without license headers; the
// header check must skip them. Written here, so oss-parent's own check never sees them.
[
  '.claude/hooks/check.py'             : 'print("an agent hook, no license header")\n',
  '.worktrees/feature/Draft.java'      : 'class Draft {}\n',
  'specs/001-example/Sketch.java'      : 'class Sketch {}\n',
].each { path, text ->
  def f = new File(basedir, path)
  f.parentFile.mkdirs()
  f.text = text
}

true
