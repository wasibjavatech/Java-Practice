"""Run the self-checks in each numbered topic using a JDK 11+ launcher."""

from pathlib import Path
import shutil
import subprocess
import sys


ROOT = Path(__file__).resolve().parents[1]
TIMEOUT_SECONDS = 30


def main():
    examples = sorted(
        path for path in ROOT.glob("[0-9]*-*/Day*.java")
        if path.is_file() and path.parent.name.split("-", 1)[0].isdigit()
    )
    if not examples:
        sys.exit("No Day*.java examples found in numbered folders such as 01-arrays.")

    java = shutil.which("java")
    if not java:
        sys.exit("Java not found. Install JDK 11 or newer and add its bin folder to PATH.")

    passed = 0
    for path in examples:
        name = path.relative_to(ROOT)
        print("Running", name, flush=True)
        try:
            subprocess.run(
                [java, "-ea", str(path)], cwd=ROOT, stdin=subprocess.DEVNULL,
                timeout=TIMEOUT_SECONDS, check=True,
            )
        except subprocess.TimeoutExpired:
            print("FAIL", name, "(timeout after {}s)".format(TIMEOUT_SECONDS))
        except subprocess.CalledProcessError as error:
            print("FAIL", name, "(exit code {})".format(error.returncode))
        except OSError as error:
            sys.exit("Cannot launch Java: {}".format(error))
        else:
            passed += 1
            print("PASS", name)

    print("{}/{} examples passed".format(passed, len(examples)))
    return 0 if passed == len(examples) else 1


if __name__ == "__main__":
    sys.exit(main())
