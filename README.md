# Лаб 16: Тест дизайн, алдаа олох, mutation testing

**Овог нэр:** А.Адъяахүү
**Оюутны код:** B232270125
**GitHub:** B232270125

## Орчин (results/versions.txt)

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
[1mApache Maven 3.9.12[m
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.58.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## Тест дизайн (кодоос өмнө)

Бөглөсөн хүснэгтүүд (EP, BVA, төлөвлөгөө): [test-design.md](test-design.md).
Дизайны commit `20fd4ef` нь тест нэмсэн commit `c1885e2`-аас өмнө орсон (`git log`).

## PR-ууд

- PR #1 (spec-tests, улаан → ногоон): https://github.com/B232270125/lab16-sqat/pull/1
- PR #2 (mutation): https://github.com/B232270125/lab16-sqat/pull/2

## Алдааны хүснэгт

Спецификациас зааг утгын болон амралтын тестүүд нэмэхэд 8 тест унав (`results/mvn-test-red.txt`). Унасан тестийн тоо 8, харин алдаа 3.

| № | Мөр / код (засахаас өмнөх) | Спецификаци юу гэдэг | Баригч тест ба `expected/but was` | Төрөл |
|---|---|---|---|---|
| 1 | `TicketPricing.java` мөр 36: `age <= 6` | 5 нас хүртэл үнэгүй, 6 нас хүүхдийн анги (5000) | `basePriceAtBoundaries`: `expected: <5000> but was: <0>` | Зааг (off-by-one) |
| 2 | `TicketPricing.java` мөр 42: `age > 65` | 65 нас ахмадын анги (4000) | `basePriceAtBoundaries`: `expected: <4000> but was: <10000>` | Зааг (`>` vs `>=`) |
| 3 | `TicketPricing.java` мөр 55: `price / 20` | Амралтын өдөр 20% нэмэгдэнэ | `finalPriceCombinations`: `expected: <12000> but was: <10500>` (мөн 10200/8925, 6000/5250, 5100/4462, 4800/4200, 4080/3570) | Тогтмол (5% vs 20%) |

Алдаа 3 ганцаараа `finalPriceCombinations`-ын 6 кейсийг унагаасан. Алдаа тус бүрийг тусдаа commit-оор зассан (`7ae855b`, `3141214`, `a36574a`), зөвхөн `src/main` өөрчлөгдсөн. Засварын дараа `results/mvn-verify-fixed.txt`: Tests run: 30, Failures: 0, BUILD SUCCESS.

## Mutation testing (PIT)

| Үе | Файл | Generated | Killed | Score |
|---|---|---|---|---|
| Starter (8 тест) | `results/pit-start.txt` | 31 | 23 | 74% |
| PR #2-ын өмнө | `results/pit-before.txt` | 31 | 31 | 100% |
| PR #2-ын дараа | `results/pit-after.txt` | 31 | 31 | 100% |

PR #1-ийн зааг утгын тестүүд амьд мутантуудыг аль хэдийн алсан тул PR #2-ын өмнө амьд мутант үлдээгүй байв. Иймд `pit-after` нь `pit-before`-той ижил.

## Дүгнэлт

Спецификациас бичсэн зааг утгын тестүүд 3 алдааг барьсан: 6 насны хүүхдийн зааг (`age <= 6`), 65 насны ахмадын зааг (`age > 65`) болон амралтын нэмэгдлийн тогтмол (5% биш 20%). Эдгээр 3 алдаанаас нийт 8 тест унасан, учир нь амралтын алдаа ганцаараа `finalPriceCombinations`-ын 6 кейсийг унагаасан. Иймд унасан тестийн тоо алдааны тоотой тэнцдэггүй. Starter-ын 8 тест ногоон байсан ч алдааг олоогүй. Мөрийн хамралт 100% байсан ч алдаа үлдсэн, учир нь хамралт нь мөр ажилласныг л хэлдэг, үр дүн зөв эсэхийг шалгадаггүй. Mutation score 74% (31-ийн 23) байсан нь эдгээр тестүүд сул гэдгийг харуулсан. Зааг тестүүд нэмсний дараа score 100% (31-ийн 31) болсон. Хүлээгдэх утгыг кодоос биш спецификациас тооцсон нь чухал байсан, учир нь кодын зан төлөвийг үнэн гэж авбал алдаа тестэд ч давтагдана. Тест эхэлж улаан, засвар дараа нь ногоон гэсэн commit-ийн дараалал git түүхэд харагдаж байна. Бодит ажилд тестийг спецификациас кодоос өмнө бичиж, CI-д хамралтын хаалгатай хамт mutation шалгалтыг нэмнэ.

