# CI/CD & Docker Notes

## CI/CD Terms

| Term | Meaning |
|------|---------|
| **CI (Continuous Integration)** | Every time someone pushes code, a machine builds it and runs tests. It answers: *"Does this code still work?"* |
| **CD (Continuous Delivery/Deployment)** | The tested `.war` is put onto the server automatically. It answers: *"Get it onto the server safely."* |
| **Pipeline** | The list of steps the machine follows, such as build, test, deploy |
| **Workflow** | GitHub's name for a pipeline: a small text file stored inside your project's repository |
| **Runner** | The machine that carries out the workflow's steps |

## What a Workflow Looks Like

```yaml
name: Build                        # a name for this pipeline
on: push                           # WHEN: every time someone pushes code
jobs:
  build:
    runs-on: ubuntu-latest         # WHERE: GitHub provides a fresh machine
    steps:
      - uses: actions/checkout@v5  # 1. download the code
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '8'        # 2. install exactly Java 8
      - run: mvn package           # 3. build the .war
```

## Docker

| Word | Meaning | Shipping comparison |
|------|---------|---------------------|
| **Image** | The template, for example "Maven with Java 8 pre-installed". It's downloaded once and reused | The container's packing list and design |
| **Container** | A running copy of an image. You can start one, use it, and throw it away | The actual box on the ship |


# CI/CD & Docker Notes

## CI/CD Terms

| Term | Meaning |
|------|---------|
| **CI (Continuous Integration)** | Every time someone pushes code, a machine builds it and runs tests. It answers: *"Does this code still work?"* |
| **CD (Continuous Delivery/Deployment)** | The tested `.war` is put onto the server automatically. It answers: *"Get it onto the server safely."* |
| **Pipeline** | The list of steps the machine follows, such as build, test, deploy |
| **Workflow** | GitHub's name for a pipeline: a small text file stored inside your project's repository |
| **Runner** | The machine that carries out the workflow's steps |

## What a Workflow Looks Like

```yaml
name: Build                        # a name for this pipeline
on: push                           # WHEN: every time someone pushes code
jobs:
  build:
    runs-on: ubuntu-latest         # WHERE: GitHub provides a fresh machine
    steps:
      - uses: actions/checkout@v5  # 1. download the code
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '8'        # 2. install exactly Java 8
      - run: mvn package           # 3. build the .war
```

## Docker

| Word | Meaning | Shipping comparison |
|------|---------|---------------------|
| **Image** | The template, for example "Maven with Java 8 pre-installed". It's downloaded once and reused | The container's packing list and design |
| **Container** | A running copy of an image. You can start one, use it, and throw it away | The actual box on the ship |

## Run the Build Box

Type this in the terminal as one line:

```bash
docker run --rm -v "c:\sagt-ci-cd\container-check:/app" -w /app maven:3.9-eclipse-temurin-8 mvn package
```

What each piece means:

| Piece | Meaning |
|-------|---------|
| `docker run` | Create a new container from an image and start it |
| `--rm` | Delete the container automatically when it finishes ("the box deletes itself") |
| `-v "c:\sagt-ci-cd\container-check:/app"` | **Shared folder.** Your project folder (left side) appears inside the box as `/app` (right side). The box runs Linux, which is why its path uses `/` |
| `-w /app` | **Working folder.** Inside the box, start in `/app`. It's like doing `cd /app` |
| `maven:3.9-eclipse-temurin-8` | **The image to use.** `maven` is its name, and the part after `:` is its **tag**, a label for the variant: Maven 3.9 with Java 8 (Temurin is a free Java build) |
| `mvn package` | The command to run inside the box: Maven builds the project |


# CI/CD & Docker Notes

## CI/CD Terms

| Term | Meaning |
|------|---------|
| **CI (Continuous Integration)** | Every time someone pushes code, a machine builds it and runs tests. It answers: *"Does this code still work?"* |
| **CD (Continuous Delivery/Deployment)** | The tested `.war` is put onto the server automatically. It answers: *"Get it onto the server safely."* |
| **Pipeline** | The list of steps the machine follows, such as build, test, deploy |
| **Workflow** | GitHub's name for a pipeline: a small text file stored inside your project's repository |
| **Runner** | The machine that carries out the workflow's steps |

## What a Workflow Looks Like

```yaml
name: Build                        # a name for this pipeline
on: push                           # WHEN: every time someone pushes code
jobs:
  build:
    runs-on: ubuntu-latest         # WHERE: GitHub provides a fresh machine
    steps:
      - uses: actions/checkout@v5  # 1. download the code
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '8'        # 2. install exactly Java 8
      - run: mvn package           # 3. build the .war
```

## Docker

| Word | Meaning | Shipping comparison |
|------|---------|---------------------|
| **Image** | The template, for example "Maven with Java 8 pre-installed". It's downloaded once and reused | The container's packing list and design |
| **Container** | A running copy of an image. You can start one, use it, and throw it away | The actual box on the ship |

## Run the Build Box

Type this in the terminal as one line:

```bash
docker run --rm -v "c:\sagt-ci-cd\container-check:/app" -w /app maven:3.9-eclipse-temurin-8 mvn package
```

"make a box from the Java 8 + Maven image, share my project into it as /app, start in /app, and run mvn package; remove the box when it's done."

What each piece means:

| Piece | Meaning |
|-------|---------|
| `docker run` | Create a new container from an image and start it |
| `--rm` | Delete the container automatically when it finishes ("the box deletes itself") |
| `-v "c:\sagt-ci-cd\container-check:/app"` | **Shared folder.** Your project folder (left side) appears inside the box as `/app` (right side). The box runs Linux, which is why its path uses `/` |
| `-w /app` | **Working folder.** Inside the box, start in `/app`. It's like doing `cd /app` |
| `maven:3.9-eclipse-temurin-8` | **The image to use.** `maven` is its name, and the part after `:` is its **tag**, a label for the variant: Maven 3.9 with Java 8 (Temurin is a free Java build) |
| `mvn package` | The command to run inside the box: Maven builds the project |

## `-v` and `-w` Explained

```bash
-v "c:\sagt-ci-cd\container-check:/app" -w /app
```

The format is **your PC's folder `:` name inside the box**.

### Why we need `-v`

A container can't see anything on your PC by default. If the build box can't see your project, it has nothing to build, so we have to give it access.

### `-v` = a shared folder

```text
-v "c:\sagt-ci-cd\container-check:/app"
    └───────── your PC ─────────┘ └──┘
                                   box
```

- **They aren't copies. They're the same files.** When Maven writes the `.war` into `/app/target` inside the box, it appears in `c:\sagt-ci-cd\container-check\target` on your PC.
- **`/app` is just a name we chose.** It could just as well be `/project` or `/code`.
- **The path contains two colons.** The first is part of `c:`, and the second separates the two sides. Docker works out which is which.

### `-w` = which folder to start in

When the box starts, it has to be "standing" in some folder. `-w /app` says start inside `/app`, just as if you'd typed `cd /app` first.

**Why it matters:** `mvn package` looks for `pom.xml` in the current folder. If the box started anywhere else, Maven would complain that it can't find `pom.xml`.

# CI/CD & Docker Notes

## CI/CD Terms

| Term | Meaning |
|------|---------|
| **CI (Continuous Integration)** | Every time someone pushes code, a machine builds it and runs tests. It answers: *"Does this code still work?"* |
| **CD (Continuous Delivery/Deployment)** | The tested `.war` is put onto the server automatically. It answers: *"Get it onto the server safely."* |
| **Pipeline** | The list of steps the machine follows, such as build, test, deploy |
| **Workflow** | GitHub's name for a pipeline: a small text file stored inside your project's repository |
| **Runner** | The machine that carries out the workflow's steps |

## What a Workflow Looks Like

```yaml
name: Build                        # a name for this pipeline
on: push                           # WHEN: every time someone pushes code
jobs:
  build:
    runs-on: ubuntu-latest         # WHERE: GitHub provides a fresh machine
    steps:
      - uses: actions/checkout@v5  # 1. download the code
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '8'        # 2. install exactly Java 8
      - run: mvn package           # 3. build the .war
```

## Docker

| Word | Meaning | Shipping comparison |
|------|---------|---------------------|
| **Image** | The template, for example "Maven with Java 8 pre-installed". It's downloaded once and reused | The container's packing list and design |
| **Container** | A running copy of an image. You can start one, use it, and throw it away | The actual box on the ship |

## Run the Build Box

Type this in the terminal as one line:

```bash
docker run --rm -v "c:\sagt-ci-cd\container-check:/app" -w /app maven:3.9-eclipse-temurin-8 mvn package
```

What each piece means:

| Piece | Meaning |
|-------|---------|
| `docker run` | Create a new container from an image and start it |
| `--rm` | Delete the container automatically when it finishes ("the box deletes itself") |
| `-v "c:\sagt-ci-cd\container-check:/app"` | **Shared folder.** Your project folder (left side) appears inside the box as `/app` (right side). The box runs Linux, which is why its path uses `/` |
| `-w /app` | **Working folder.** Inside the box, start in `/app`. It's like doing `cd /app` |
| `maven:3.9-eclipse-temurin-8` | **The image to use.** `maven` is its name, and the part after `:` is its **tag**, a label for the variant: Maven 3.9 with Java 8 (Temurin is a free Java build) |
| `mvn package` | The command to run inside the box: Maven builds the project |

## `-v` and `-w` Explained

```bash
-v "c:\sagt-ci-cd\container-check:/app" -w /app
```

The format is **your PC's folder `:` name inside the box**.

### Why we need `-v`

A container can't see anything on your PC by default. If the build box can't see your project, it has nothing to build, so we have to give it access.

### `-v` = a shared folder

```text
-v "c:\sagt-ci-cd\container-check:/app"
    └───────── your PC ─────────┘ └──┘
                                   box
```

- **They aren't copies. They're the same files.** When Maven writes the `.war` into `/app/target` inside the box, it appears in `c:\sagt-ci-cd\container-check\target` on your PC.
- **`/app` is just a name we chose.** It could just as well be `/project` or `/code`.
- **The path contains two colons.** The first is part of `c:`, and the second separates the two sides. Docker works out which is which.

### `-w` = which folder to start in

When the box starts, it has to be "standing" in some folder. `-w /app` says start inside `/app`, just as if you'd typed `cd /app` first.

**Why it matters:** `mvn package` looks for `pom.xml` in the current folder. If the box started anywhere else, Maven would complain that it can't find `pom.xml`.

## Run Tomcat with Your `.war`

Type this in the terminal as one line:

```bash
docker run -d --name practice-tomcat -p 8080:8080 -v "c:\sagt-ci-cd\container-check\target\container-check.war:/usr/local/tomcat/webapps/container-check.war" tomcat:9.0-jdk8-temurin
```

There are three new pieces, plus one you already know:

| Piece | Meaning |
|-------|---------|
| `-d` | **Run in the background.** The build box did its job and stopped. A server has to keep running, so it runs in the background and you get your terminal back |
| `--name practice-tomcat` | **A name for the container**, so you can refer to it later. Without one, Docker invents a random name |
| `-p 8080:8080` | **Port connection.** Tomcat inside the box listens on port 8080. This connects your PC's port 8080 (left) to the box's port 8080 (right), so your browser can reach it. Same **left = PC, right = box** pattern as `-v` |
| `-v "...container-check.war:/usr/local/tomcat/webapps/container-check.war"` | **Sharing, as before, but a single file.** Your `.war` appears inside the box's Tomcat `webapps` folder. This is the "paste the `.war` into `webapps`" step your team does by hand. In this image, Tomcat is installed at `/usr/local/tomcat` |
| `tomcat:9.0-jdk8-temurin` | **The image:** Tomcat 9 with Java 8 |


# CI/CD & Docker Notes

## CI/CD Terms

| Term | Meaning |
|------|---------|
| **CI (Continuous Integration)** | Every time someone pushes code, a machine builds it and runs tests. It answers: *"Does this code still work?"* |
| **CD (Continuous Delivery/Deployment)** | The tested `.war` is put onto the server automatically. It answers: *"Get it onto the server safely."* |
| **Pipeline** | The list of steps the machine follows, such as build, test, deploy |
| **Workflow** | GitHub's name for a pipeline: a small text file stored inside your project's repository |
| **Runner** | The machine that carries out the workflow's steps |

## What a Workflow Looks Like

```yaml
name: Build                        # a name for this pipeline
on: push                           # WHEN: every time someone pushes code
jobs:
  build:
    runs-on: ubuntu-latest         # WHERE: GitHub provides a fresh machine
    steps:
      - uses: actions/checkout@v5  # 1. download the code
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '8'        # 2. install exactly Java 8
      - run: mvn package           # 3. build the .war
```

## Docker

| Word | Meaning | Shipping comparison |
|------|---------|---------------------|
| **Image** | The template, for example "Maven with Java 8 pre-installed". It's downloaded once and reused | The container's packing list and design |
| **Container** | A running copy of an image. You can start one, use it, and throw it away | The actual box on the ship |

## Run the Build Box

Type this in the terminal as one line:

```bash
docker run --rm -v "c:\sagt-ci-cd\container-check:/app" -w /app maven:3.9-eclipse-temurin-8 mvn package
```

What each piece means:

| Piece | Meaning |
|-------|---------|
| `docker run` | Create a new container from an image and start it |
| `--rm` | Delete the container automatically when it finishes ("the box deletes itself") |
| `-v "c:\sagt-ci-cd\container-check:/app"` | **Shared folder.** Your project folder (left side) appears inside the box as `/app` (right side). The box runs Linux, which is why its path uses `/` |
| `-w /app` | **Working folder.** Inside the box, start in `/app`. It's like doing `cd /app` |
| `maven:3.9-eclipse-temurin-8` | **The image to use.** `maven` is its name, and the part after `:` is its **tag**, a label for the variant: Maven 3.9 with Java 8 (Temurin is a free Java build) |
| `mvn package` | The command to run inside the box: Maven builds the project |

## `-v` and `-w` Explained

```bash
-v "c:\sagt-ci-cd\container-check:/app" -w /app
```

The format is **your PC's folder `:` name inside the box**.

### Why we need `-v`

A container can't see anything on your PC by default. If the build box can't see your project, it has nothing to build, so we have to give it access.

### `-v` = a shared folder

```text
-v "c:\sagt-ci-cd\container-check:/app"
    └───────── your PC ─────────┘ └──┘
                                   box
```

- **They aren't copies. They're the same files.** When Maven writes the `.war` into `/app/target` inside the box, it appears in `c:\sagt-ci-cd\container-check\target` on your PC.
- **`/app` is just a name we chose.** It could just as well be `/project` or `/code`.
- **The path contains two colons.** The first is part of `c:`, and the second separates the two sides. Docker works out which is which.

### `-w` = which folder to start in

When the box starts, it has to be "standing" in some folder. `-w /app` says start inside `/app`, just as if you'd typed `cd /app` first.

**Why it matters:** `mvn package` looks for `pom.xml` in the current folder. If the box started anywhere else, Maven would complain that it can't find `pom.xml`.

## Run Tomcat with Your `.war`

Type this in the terminal as one line:

```bash
docker run -d --name practice-tomcat -p 8080:8080 -v "c:\sagt-ci-cd\container-check\target\container-check.war:/usr/local/tomcat/webapps/container-check.war" tomcat:9.0-jdk8-temurin
```

There are three new pieces, plus one you already know:

| Piece | Meaning |
|-------|---------|
| `-d` | **Run in the background.** The build box did its job and stopped. A server has to keep running, so it runs in the background and you get your terminal back |
| `--name practice-tomcat` | **A name for the container**, so you can refer to it later. Without one, Docker invents a random name |
| `-p 8080:8080` | **Port connection.** Tomcat inside the box listens on port 8080. This connects your PC's port 8080 (left) to the box's port 8080 (right), so your browser can reach it. Same **left = PC, right = box** pattern as `-v` |
| `-v "...container-check.war:/usr/local/tomcat/webapps/container-check.war"` | **Sharing, as before, but a single file.** Your `.war` appears inside the box's Tomcat `webapps` folder. This is the "paste the `.war` into `webapps`" step your team does by hand. In this image, Tomcat is installed at `/usr/local/tomcat` |
| `tomcat:9.0-jdk8-temurin` | **The image:** Tomcat 9 with Java 8 |

## Runners

A **runner** is the machine that carries out the workflow's steps. When your GitHub pipeline runs `mvn -B package`, some computer somewhere actually executes that command. That computer is the runner.

### Two Kinds of Runner

| | GitHub-hosted runner | Self-hosted runner |
|---|---|---|
| **Whose machine?** | GitHub's, in their data centre | Yours: your PC, or a server you own |
| **In the workflow file** | `runs-on: ubuntu-latest` | `runs-on: self-hosted` |
| **Have you used it?** | ✅ Yes, it runs your CI build | Not yet |
| **Fresh every time?** | Yes, deleted after each run | No, it's the same machine each time |
| **Can it reach your PC's Tomcat?** | ❌ No, it's outside on the internet | ✅ Yes, it *is* your PC |
| **Who maintains it?** | GitHub | You (keep it on, updated and secure) |

### How a Self-Hosted Runner Works

It's a small program you download from GitHub and run on your machine. Once it's running, it keeps asking GitHub for work:

```text
   GitHub (internet)                             Your PC
 ┌──────────────────┐               ┌──────────────────────────┐
 │  "deploy" job    │◄── 1. "Any ───┤  Runner program          │
 │  waiting         │    jobs for   │                          │
 │                  │    me?"       │  3. runs the steps here: │
 │                  ├── 2. "Yes, ──►│     copy .war → Tomcat   │
 │                  │    this one"  │                          │
 │  shows ✓ or ✗    │◄── 4. results ┤                          │
 └──────────────────┘    and logs   └──────────────────────────┘
```

**The important part:** your PC always starts the conversation (step 1). GitHub never has to reach into your network, which is why this works even behind a router or a company firewall.

**In terminal terms:** GitHub is the dispatch office posting work orders, and runners are drivers who check in for work. A GitHub-hosted driver works outside your gate. A self-hosted driver is your own employee inside the gate, who can reach your yard (Tomcat) directly.

### How Our Pipeline Will Use Both

Each job chooses its runner with `runs-on:`:

```yaml
jobs:
  build:
    runs-on: ubuntu-latest     # GitHub's machine: build and test (what you have now)

  deploy:
    needs: build               # only start if build passed ✅
    runs-on: self-hosted       # YOUR PC: copy the .war into Tomcat
```

Building happens on GitHub's clean machine, and only the deploy runs on yours.

**Bitbucket works the same way.** It calls them **Bitbucket Runners**, and you choose one with `runs-on: self.hosted`.

### Two Things to Know

1. **The runner only works while it's running.** If your PC is off, or the runner program is closed, the deploy job waits with a message like *"Waiting for a runner to pick up this job."*
2. **It runs whatever the pipeline says, on your machine.** That's why it should only be connected to **private repositories you control**. (That's the security rule mentioned before.)