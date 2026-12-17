# Лаб 15: Git workflow, PR review ба CI

Д.Ууганбаяр, b232270004 (ганцаараа)
F.CSA313 Программ хангамжийн чанарын баталгаа ба туршилт

```
openjdk version "17.0.16" 2025-07-15
OpenJDK Runtime Environment Homebrew (build 17.0.16+0)
OpenJDK 64-Bit Server VM Homebrew (build 17.0.16+0, mixed mode, sharing)
Apache Maven 3.9.14 (996c630dbc656c76214ce58821dcc58be960875b)
Maven home: /Users/uugnaa/.sdkman/candidates/maven/current
Java version: 17.0.16, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.16/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8
OS name: "mac os x", version: "26.5.2", arch: "aarch64", family: "mac"
```

Ажиллуулах: `mvn verify`. Дараалал: Checkstyle, тестүүд, JaCoCo (шугамын хамралт 80%-иас дээш).

## PR-ууд

| PR | Юу | Лабын зааварт |
|---|---|---|
| [#1](https://github.com/Uuganaaa12/lab15-sqat/pull/1) | multiply, divide | PR #1 |
| [#2](https://github.com/Uuganaaa12/lab15-sqat/pull/2) | PR #1-ийн review-ийн засвар | байхгүй, нэмэлт |
| [#3](https://github.com/Uuganaaa12/lab15-sqat/pull/3) | percentOf, улаан CI | PR #2 |
| #4 | Энэ тайлан | PR #3 |

PR #1-ийг review хийхээс өмнө андуурч merge хийсэн. Тиймээс review-г merge-ийн дараа PR #1 дээр нь бичиж, засварыг тусдаа PR #2-оор оруулсан. PR #3 дээр review-г merge-ээс өмнө хийсэн.

## Хэсэг 1: main-ийн хамгаалалт

Ruleset `protect-main`, Active, зөвхөн `main`:

- Require a pull request before merging, Required approvals: 0 (ганцаараа)
- Require status checks to pass: `build`
- Require branches to be up to date before merging
- Block force pushes
- Bypass list хоосон

main руу шууд push хийхэд татгалзсан ([results/direct-push-rejected.txt](results/direct-push-rejected.txt)):

```
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3: PR #1 ба review

[PR #1](https://github.com/Uuganaaa12/lab15-sqat/pull/1): multiply 4, divide 5 тесттэй, CI ногоон ([results/mvn-verify-pr1.txt](results/mvn-verify-pr1.txt)).

| Хэн | Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|---|
| Би | 70 / 2, 65 / 3-ыг тестлээгүй | 2. Тестүүд | Няцаасан: 10 / 2, 7 / 2-той ижил төрлийн тохиолдол, хариу нь зөв |
| Би, AI | multiply-г хамгийн их/бага тоогоор шалгаагүй. 2147483647 * 2 нь -2 буцаадаг | 1. Зөв байдал | Зассан: `Math.multiplyExact`, 2 тест |
| AI | 0-д хуваах тест алдааны мессежийг шалгадаггүй | 2. Тестүүд | Зассан: мессежийн шалгалт нэмсэн |
| AI | divide(MIN_VALUE, -1) буруу хариу буцаадаг | 1. Зөв байдал | Зассан: ArithmeticException шиднэ |
| AI, хэсэгчлэн би | MAX/MIN, divide(0, 5) тест алга | 2. Тестүүд | Зассан: тест нэмсэн |
| AI | divide-ийн Javadoc-д @throws алга | 3. Уншигдах байдал | Зассан: нэмсэн |
| Би (PR #3) | b = 0 үед divide алдаа шиддэг, percentOf 0 буцаадаг | 1. Зөв байдал | Хэсэгчлэн: даалгаварт 0 буцаахаар заасан тул код хэвээр, ялгааг Javadoc-д бичсэн |

AI-ийн гаралт: [review-ai.md](review-ai.md). Засварын дараах шалгалт: [results/mvn-verify-review-fix.txt](results/mvn-verify-review-fix.txt), 18 тест ногоон.

## Хэсэг 4: улаан CI

[PR #3](https://github.com/Uuganaaa12/lab15-sqat/pull/3), эхний гурван commit:

**1. `feat: percent (deliberately bad)`: улаан, Checkstyle** ([results/pr2-1-checkstyle.txt](results/pr2-1-checkstyle.txt))

```
Calculator.java:46:19: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
Calculator.java:47:9: 'if' construct must use '{}'s. [NeedBraces]
Calculator.java:48:17: '*' is not followed by whitespace. [WhitespaceAround]
Calculator.java:48:17: '*' is not preceded with whitespace. [WhitespaceAround]
Calculator.java:48:23: '/' is not followed by whitespace. [WhitespaceAround]
Calculator.java:48:23: '/' is not preceded with whitespace. [WhitespaceAround]
You have 6 Checkstyle violations.
```

Энэ логт JaCoCo байхгүй. Maven үе шатуудаа дарааллаар нь ажиллуулдаг, Checkstyle нь хамгийн эхний `validate` шатанд, тестүүд `test`, JaCoCo-ийн шалгалт `verify` шатанд байгаа. `validate` дээр унасан тул код хөрвүүлэгдээгүй, тест ч, JaCoCo ч эхлээгүй.

**2. `style: fix percentOf style`: улаан, JaCoCo** ([results/pr2-2-coverage.txt](results/pr2-2-coverage.txt))

```
Rule violated for bundle lab15-review-ci: lines covered ratio is 0.75, but expected minimum is 0.80
```

Зааварт 0.70 гэсэн. PR #2-ын засвараар divide-д тестлэгдсэн 2 мөр нэмэгдсэн тул 7/10 биш 9/12 = 0.75 болсон.

**3. `test: add percentOf tests`: ногоон** ([results/pr2-3-green.txt](results/pr2-3-green.txt))

```
You have 0 Checkstyle violations.
Tests run: 21, Failures: 0, Errors: 0, Skipped: 0
All coverage checks have been met.
BUILD SUCCESS
```

CI улаан байх хоёр удаад merge хаалттай (BLOCKED) байсан, ногоон болмогц нээгдсэн.

## Нэмэлт: AI ба хүний review

PR #1 дээр:

| | Би | AI |
|---|---|---|
| Олдвор | 2 | 5 |
| Хүлээн зөвшөөрсөн | 1 | 5 |
| Няцаасан | 1 | 0 |
| Нөгөөтэйгөө давхцсан | 1 | 2 (overflow, MAX/MIN тест) |

AI-ийн 5 олдворын нэг нь ч худал дохио биш, 0%. Лекцийн 25%-иас бага гарсан ч 66 мөр нэмсэн нэг PR, 5 олдвор нь дүгнэлт хийхэд бага. Харин миний 2 олдворын нэг нь няцаагдсан. Би AI-ийн гаралтыг сэтгэгдлээ бичсэний дараа харсан, гэхдээ сэтгэгдлээ Claude Code-ийн асуусан асуултуудаар чиглүүлж олсон тул харьцуулалт бүрэн бие даасан биш. AI checklist-ийн чиглэл бүрийг алгасалгүй шалгасан нь давуу тал байсан.

Код, тест, засварыг Claude Code-той хамт хийсэн.

## Дүгнэлт

Review-ээр multiply хэт том тоонд буруу хариу буцаадгийг олсон. CI үүнийг барьж чадаагүй, учир нь бүх тест ногоон, хамралт хангалттай байсан ч тийм тоогоор шалгасан тест байгаагүй. divide, percentOf хоёр b = 0 үед өөр аашилдгийг ч CI мэдэхгүй, хоёр кодыг зэрэгцүүлж уншиж байж л харагдсан. CI харин зайгүй оператор, хаалтгүй if, хамралт 0.75 болсныг хагас минутад алгасалгүй барьсан, хүн үүнийг тэр бүр анзаарахгүй. "Жижиг PR, түргэн эргэлт" батлагдсан: PR бүрийн код 100 мөрөөс бага байсан тул уншихад амар, CI 1 минут хүрэхгүй хугацаанд хариу өгсөн. PR #1-ийг review-гүй merge хийсэн алдаанаас approval 0 үед CI ногоон байх нь review хийгдсэн гэсэн үг биш гэдгийг ойлгосон. Курсын төслүүддээ PR, CI-г хэрэглэнэ, багаар хийх бол approval-ыг 1 болгоно.
