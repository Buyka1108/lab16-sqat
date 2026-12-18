# Лаб 16 — Тест дизайны хүснэгт

Оюутан: Ж.Буянхишиг
Код: B232270114

## 1. Equivalence Partitioning (EP)

### basePrice(age)

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0–5 | 0 |
| E3 | Хүүхэд | 6–17 | 5000 |
| E4 | Том хүн | 18–64 | 10000 |
| E5 | Ахмад | 65–120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

### finalPrice(age, weekend, groupSize)

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | Ажлын өдөр | weekend = false | Нэмэгдэлгүй |
| F2 | Амралтын өдөр | weekend = true | 20% нэмэгдэл |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Энгийн бүлэг | 1–9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | 15% хөнгөлөлт |

## 2. Boundary Value Analysis (BVA)

| Зааг | Тестлэх утгууд | Яагаад |
|---|---|---|
| -1 / 0 | -2, -1, 0, 1 | Хүчингүй болон багачууд |
| 5 / 6 | 4, 5, 6, 7 | Багачууд болон хүүхэд |
| 17 / 18 | 16, 17, 18, 19 | Хүүхэд болон том хүн |
| 64 / 65 | 63, 64, 65, 66 | Том хүн болон ахмад |
| 120 / 121 | 119, 120, 121, 122 | Ахмад болон хүчингүй нас |
| 0 / 1 | -1, 0, 1, 2 | Хүчингүй болон хүчинтэй бүлэг |
| 9 / 10 | 8, 9, 10, 11 | Хөнгөлөлтийн зааг |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T01 | basePrice(-1) | IllegalArgumentException | E1 |
| T02 | basePrice(0) | 0 | E2 |
| T03 | basePrice(5) | 0 | E2 зааг |
| T04 | basePrice(6) | 5000 | E3 зааг |
| T05 | basePrice(17) | 5000 | E3 зааг |
| T06 | basePrice(18) | 10000 | E4 зааг |
| T07 | basePrice(64) | 10000 | E4 зааг |
| T08 | basePrice(65) | 4000 | E5 зааг |
| T09 | basePrice(120) | 4000 | E5 зааг |
| T10 | basePrice(121) | IllegalArgumentException | E6 |
| T11 | finalPrice(30,false,0) | IllegalArgumentException | F3 |
| T12 | finalPrice(30,false,1) | 10000 | F1, F4 |
| T13 | finalPrice(30,false,9) | 10000 | F4 зааг |
| T14 | finalPrice(30,false,10) | 8500 | F5 зааг |
| T15 | finalPrice(30,true,1) | 12000 | F2, F4 |
| T16 | finalPrice(30,true,9) | 12000 | F2, F4 |
| T17 | finalPrice(30,true,10) | 10200 | F2, F5 |
| T18 | finalPrice(12,true,10) | 5100 | E3, F2, F5 |
| T19 | finalPrice(70,true,10) | 4080 | E5, F2, F5 |
| T20 | finalPrice(3,true,10) | 0 | E2, F2, F5 |
| T21 | finalPrice(-1,false,1) | IllegalArgumentException | E1 |
| T22 | finalPrice(121,false,1) | IllegalArgumentException | E6 |
| T23 | finalPrice(30,false,-1) | IllegalArgumentException | F3 |
| T24 | finalPrice(30,false,11) | 8500 | F5 |

| T25 | basePrice(-2) | IllegalArgumentException | E1 |
| T26 | basePrice(1) | 0 | E2 |
| T27 | basePrice(4) | 0 | E2 |
| T28 | basePrice(7) | 5000 | E3 |
| T29 | basePrice(16) | 5000 | E3 |
| T30 | basePrice(19) | 10000 | E4 |
| T31 | basePrice(63) | 10000 | E4 |
| T32 | basePrice(66) | 4000 | E5 |
| T33 | basePrice(119) | 4000 | E5 |
| T34 | basePrice(122) | IllegalArgumentException | E6 |
| T35 | finalPrice(30,false,2) | 10000 | F4 |
| T36 | finalPrice(30,false,8) | 10000 | F4 |

## 4. Хүлээгдэх үр дүнгийн үндэслэл

Хүлээгдэх үр дүнг TicketPricing.java файлын Javadoc
спецификациас тодорхойлсон.

- Том хүн: 10000 төгрөг.
- Амралтын өдөр: 10000 * 120 / 100 = 12000.
- Бүлгийн хөнгөлөлт: 10000 * 85 / 100 = 8500.
- Амралтын өдөр ба бүлэг: 12000 * 85 / 100 = 10200.
- Хүүхэд: 5000 * 120 / 100 * 85 / 100 = 5100.
- Ахмад: 4000 * 120 / 100 * 85 / 100 = 4080.

Тестийн хүлээгдэх үр дүнг одоогийн хэрэгжүүлэлтээс
бус спецификациас тооцсон.

Starter тестэд байгаа тохиолдлуудыг дахин нэмэхгүй.
Сул assertTrue шалгалтыг тодорхой assertEquals
шалгалтаар сайжруулна.
