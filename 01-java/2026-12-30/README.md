# 2026-12-30 (수) · Java 1

![Java 실습 교재 표지](../../assets/images/java-workbook.png)

개발 환경과 Java 첫걸음 · **18문제**

[실습 자료 받기](../../실습도움말.md#1-intellij에서-저장소-복제-열기) · [Java 1 전체 문제](src/question/문제.md)

[해설과 모범 코드](src/solution/해설.md)가 공개됐어요. [해설과 모범 코드 받기](#6-해설과-모범-코드-받기)를 따라 최신 자료를 받아 보세요.

IntelliJ IDEA에서 **오늘 날짜 폴더를 한 번만 열면** `src/question`에서 18개 문제를 모두 볼 수 있어요. 해설이 공개되면 같은 창에서 `src/solution`도 열 수 있어요.

## 1. 오늘 날짜 폴더 열기

처음이라면 IntelliJ에서 [저장소 복제](../../실습도움말.md#1-intellij에서-저장소-복제-열기)를 눌러 아래 화면처럼 URL을 붙여넣고 **복제** 버튼을 눌러요.

![IntelliJ 저장소 복제 화면에서 실습 저장소 URL을 입력한 모습](../../assets/images/idea-clone.png)

복제한 프로젝트가 열리면 왼쪽 **Project** 창에서 `01-java` → `2026-12-30`을 펼쳐요. `src`가 보이면 [JDK 21과 src 확인하기](#2-jdk-21과-src-확인하기)로 넘어가세요.

### 이미 받은 날짜 폴더를 직접 열 때

IntelliJ 시작 화면에서 **열기(Open)** 버튼을 눌러요. 프로젝트가 열려 있다면 **File → Open**을 선택해요.

복제한 `kdt-cld-10th-practice`에서 `01-java`로 들어가 **`2026-12-30` 폴더**를 선택하고 열기를 눌러요.

![01-java에서 2026-12-30 폴더를 선택한 화면](../../assets/images/folders-practice.png)

Trust Project(프로젝트 신뢰) 창이 나오면 오늘 받은 `2026-12-30` 폴더가 맞는지 확인하고 신뢰를 선택해요.

![2026-12-30 프로젝트 신뢰 화면](../../assets/images/java-trust.png)

## 2. JDK 21과 src 확인하기

File → Project Structure → Project에서 **SDK를 JDK 21**로 선택해요. 이미 설정되어 있다면 그대로 진행해요.

왼쪽 Project 창에서 `src` 폴더를 펼쳐 보세요. `src`가 파란색 폴더로 표시되지 않으면 마우스 오른쪽 버튼을 눌러 **Mark Directory as → Sources Root**를 선택해요.

[실행 버튼이 보이지 않을 때](../../실습도움말.md#java-실행-버튼이-보이지-않을-때)

## 3. 초록색 실행 버튼 누르기

`src` → `question` → `p01`을 펼치고 [Main.java](src/question/p01/Main.java)를 열어요. `main` 왼쪽의 초록색 실행 버튼을 클릭하고 Run(실행)을 선택해요.

파일 첫 줄의 `package question.p01;`은 01번 문제의 소속을 나타내요. 문제와 해설의 `Main.java`를 구분하는 줄이라 그대로 두세요.

아래 Run(실행) 창에 `안녕하세요.`가 표시되는지 확인해요.

![안녕하세요와 종료 코드 0이 표시된 콘솔](../../assets/images/java-console.png)

## 4. 문구를 바꿔 다시 실행하기

따옴표 안의 `안녕하세요.`를 `주문이 들어갔어요.`로 바꾸고 다시 실행 버튼을 눌러요.

![주문이 들어갔어요가 표시된 콘솔](../../assets/images/java-result.png)

출력 결과가 같으면 첫 문제가 완료된 거예요.

## 5. 다음 문제 풀기

[02번 문제](src/question/문제.md#02-영수증에-메뉴와-가격-표시하기--하)를 읽고 같은 창에서 `src/question/p02/Main.java`를 열어요. 다음 문제도 `src/question`에서 해당 번호의 폴더를 펼치고 `Main.java`의 `main` 옆 실행 버튼을 눌러요.

04·06·07·09·17번은 Run 창에 예시 입력을 넣고 Enter를 눌러야 해요. 실행이 멈춘 것처럼 보여도 입력을 기다리고 있는지 먼저 확인하세요.

18번은 `src/question/p18/Main.java`를 수정한 뒤 같은 폴더의 `Checks.java`에서 `main`을 실행해 검사할 수 있어요. 수정 전 검사 실패는 정상입니다.

## 6. 해설과 모범 코드 받기

해설이 올라오면 IntelliJ에서 **Git → 풀(Pull)** 항목을 선택해요. 아래 화면처럼 `origin`과 `main`을 확인하고 **풀(Pull)** 버튼을 눌러요.

![IntelliJ에서 origin과 main을 선택한 풀 화면](../../assets/images/idea-pull.png)

같은 창에서 `src/solution`을 펼쳐 풀어본 문제와 같은 번호의 `Main.java`를 열어 보세요.

## 도움이 필요할 때

- [실행 버튼이 보이지 않을 때](../../실습도움말.md#java-실행-버튼이-보이지-않을-때)
- [Java 실습 중 참고](../../실습도움말.md#java-실습-중-참고)

[Java 1 전체 문제](src/question/문제.md) · [날짜별 실습 목록](../../README.md)
