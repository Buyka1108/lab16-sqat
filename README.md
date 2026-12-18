# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

**Оюутан:** Ж.Буянхишиг

**Оюутны код:** B232270114


F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Кино театрын тасалбарын үнийн логик (TicketPricing) — спецификацитай,
гэхдээ хэрэгжүүлэлтэд ХЭД ХЭДЭН алдаа нуугдсан.

## Урсгал

1. **Тест дизайн** — `test-design.md`-д EP/BVA хүснэгт бөглөх
2. **Репо + CI** — branch protection, гурван хаалгатай `mvn -B verify`
3. **PR #1** — спецификациас тестүүд бичих → улаан → алдаа баримтжуулж засах → ногоон
4. **PR #2** — PIT mutation score хэмжиж сайжруулах
5. **Review** — `review-checklist.md`-ээр

## Командууд

```bash
mvn verify                                     # 3 хаалга: checkstyle + тест + хамралт(80%)
mvn test-compile org.pitest:pitest-maven:mutationCoverage   # тайлан: target/pit-reports/index.html (test-compile-гүй бол «No mutations found»)
```

Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Илрүүлсэн алдаа ба засвар

EP болон BVA тестээр нийт 3 ялгаатай алдаа илрүүлсэн.

| ID | Кодын мөр | Спецификаци | Илрүүлсэн тест | RED үр дүн | Алдааны төрөл |
|---|---|---|---|---|---|
| BUG-01 | TicketPricing.java:36 | 6 настай хүүхэд 5000 төгрөг төлнө | basePriceAtBoundaries(6, 5000) | expected: 5000 but was: 0 | Boundary / Off-by-one |
| BUG-02 | TicketPricing.java:42 | 65 настай ахмад 4000 төгрөг төлнө | basePriceAtBoundaries(65, 4000) | expected: 4000 but was: 10000 | Boundary / Off-by-one |
| BUG-03 | TicketPricing.java:55 | Амралтын өдөр 20% нэмэгдэлтэй | finalPriceMatchesSpecification(30, true, 1, 12000) | expected: 12000 but was: 10500 | Arithmetic / Business logic |

### Засварын commit

| ID | Өмнөх код | Засварласан код | Commit |
|---|---|---|---|
| BUG-01 | age <= 6 | age <= 5 | e13ed50 |
| BUG-02 | age > 65 | age >= 65 | 014c3d7 |
| BUG-03 | price + price / 20 | price + price / 5 | eb0943d |

### RED болон GREEN үр дүн

| Үзүүлэлт | RED | GREEN |
|---|---:|---:|
| Нийт тест | 41 | 41 |
| Passed | 34 | 41 |
| Failed | 7 | 0 |
| Errors | 0 | 0 |
| Skipped | 0 | 0 |
| Checkstyle violations | 0 | 0 |
| Build | FAILURE | SUCCESS |

Нотолгоо:

- [Тест дизайн](test-design.md)
- [RED тестийн үр дүн](results/mvn-test-red.txt)
- [GREEN тестийн үр дүн](results/mvn-verify-fixed.txt)
- [Main branch protection](results/direct-push-rejected.txt)


## Mutation Testing — PIT

| Үзүүлэлт | Starter | PR #2 BEFORE | PR #2 AFTER |
|---|---:|---:|---:|
| JUnit тест | 8 | 41 | 41 |
| Generated mutants | 31 | 31 | 31 |
| Killed mutants | 23 | 31 | 31 |
| Survived mutants | 8 | 0 | 0 |
| Mutation score | 74% | 100% | 100% |
| Line coverage | 100% | 100% | 100% |
| Test strength | 74% | 100% | 100% |

### Surviving mutant шинжилгээ

Starter төслийн mutation score 74% байсан.
PR #1-д EP болон BVA аргад тулгуурласан 33 шинэ тест
нэмж, гурван алдааг зассан.

PR #2-ийн BEFORE хэмжилтээр 31 mutant бүгд устсан.
Surviving mutant 0 байсан тул нэмэлт mutant-killing
тест бичих шаардлага гараагүй.

AFTER хэмжилтийг код болон тестийг өөрчлөхгүйгээр
дахин ажиллуулж үр дүнг баталгаажуулсан.

Нотолгоо:

- [PIT Starter](results/pit-start.txt)
- [PIT Before](results/pit-before.txt)
- [PIT After](results/pit-after.txt)


## Ашигласан орчин

| Программ, хэрэгсэл | Хувилбар |
|---|---|
| Java OpenJDK | 17.0.20.1 |
| Apache Maven | 3.9.12 |
| JUnit | 5.10.2 |
| Checkstyle Maven Plugin | 3.3.1 |
| JaCoCo | 0.8.12 |
| PIT | 1.16.1 |
| Maven Surefire | 3.2.5 |
| Үйлдлийн систем | Ubuntu 26.04 / WSL2 |
| Encoding | UTF-8 |
| CI | GitHub Actions |

[Орчны хувилбаруудын нотолгоо](results/versions.txt)

## JaCoCo хамралтын үр дүн

| Үзүүлэлт | Starter | Final |
|---|---:|---:|
| Instruction coverage | 61/61 (100%) | 61/61 (100%) |
| Branch coverage | 15/16 (93.75%) | 16/16 (100%) |
| Line coverage | 18/18 (100%) | 18/18 (100%) |
| Method coverage | 3/3 (100%) | 3/3 (100%) |

- [JaCoCo Starter](results/jacoco-start.csv)
- [JaCoCo Final](results/jacoco-fixed.csv)

## Pull request болон CI

| PR | Зорилго | Үр дүн |
|---|---|---|
| [PR #1](https://github.com/Buyka1108/lab16-sqat/pull/1) | EP/BVA тест, гурван алдааны засвар | RED → GREEN, Merged |
| [PR #2](https://github.com/Buyka1108/lab16-sqat/pull/2) | PIT mutation testing | 100%, Merged |

Main branch хамгаалалттай бөгөөд шууд push хийхэд
GH013 алдаа гарч, өөрчлөлтийг зөвхөн PR-аар нэгтгэсэн.

Review-д review-checklist.md ашигласан.

## Нотолгооны файлууд

| Файл | Агуулга |
|---|---|
| results/versions.txt | Ашигласан орчин |
| results/mvn-verify-start.txt | Starter тестийн үр дүн |
| results/jacoco-start.csv | Starter хамралт |
| results/pit-start.txt | Starter mutation score |
| results/direct-push-rejected.txt | Branch protection |
| results/mvn-test-red.txt | 7 бүтэлгүйтсэн тест |
| results/mvn-verify-fixed.txt | 41 амжилттай тест |
| results/jacoco-fixed.csv | Эцсийн хамралт |
| results/pit-before.txt | Mutation BEFORE |
| results/pit-after.txt | Mutation AFTER |

## Дүгнэлт

Энэ лабораторийн ажлаар өмнөх лабораториудаар үзсэн тестийн аргуудыг нэгтгэн ашиглаж, программын алдааг илрүүлж засах дадлага хийсэн. EP болон BVA аргыг ашигласнаар оролтын утгуудыг ангилж, хязгаарын утгуудыг зөв сонгон тестлэхийн ач холбогдлыг ойлгосон. Анхны 8 тест дээр 33 шинэ тест нэмж ажиллуулахад 7 тест амжилтгүй болж, нийт 3 өөр алдаа илэрсэн. Хүүхэд болон ахмад настны тасалбарын үнийг тооцоолох насны заагийн хоёр алдааг зассан. Мөн амралтын өдрийн нэмэгдлийг 5 хувиар тооцож байсныг 20 хувь болгон зассан. Засварын дараа нийт 41 тест амжилттай ажиллаж, JaCoCo хамралт 100 хувь болсон. Анх line coverage 100 хувь байсан ч программд алдаа байсныг хараад зөвхөн хамралтын үзүүлэлтээр тестийн чанарыг бүрэн дүгнэж болохгүйг ойлгосон. PIT ашиглан тестийн чанарыг шалгахад mutation score 74 хувиас 100 хувь болж, нийт 31 mutant бүгд устсан. Мөн branch protection, CI болон code review ашиглах нь кодын өөрчлөлтийг хянах, алдаатай кодыг main branch-д нэгтгэхээс сэргийлэх ач холбогдолтойг ойлгосон. Цаашид программ хангамж тестлэхдээ зөвхөн тестийн тоо болон хамралтад бус, тестийн чанар, хязгаарын утга, бодит шаардлагыг зөв шалгаж байгаа эсэхэд анхаарна.
