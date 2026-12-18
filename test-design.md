# Тасалбарын үнийн тест дизайн

TicketPricing-ийн Javadoc-аас нэг хүний үнийг төгрөгөөр тооцов. Жишээлбэл, амралтын өдөр 10 хүний бүлгийн ахмад гишүүн 4000 × 1.20 × 0.85 = 4080 ₮ төлнө.

## 1. Эквивалент ангиуд (EP)

|ID|Анги|Муж|Үр дүн|
|---|---|---|---|
|E1|Сөрөг нас|age < 0|IllegalArgumentException|
|E2|Багачууд|0–5|0|
|E3|Хүүхэд|6–17|5000|
|E4|Том хүн|18–64|10000|
|E5|Ахмад|65–120|4000|
|E6|Дээд хязгаараас их|age > 120|IllegalArgumentException|
|F1|Ажлын өдөр|weekend = false|Суурь үнэ хэвээр|
|F2|Амралтын өдөр|weekend = true|20% нэмнэ|
|F3|Хүчингүй бүлэг|groupSize < 1|IllegalArgumentException|
|F4|Жижиг бүлэг|1–9|Хөнгөлөлтгүй|
|F5|Том бүлэг|10 ба түүнээс их|Нэмэгдэл тооцсоны дараа 15% хасна|

## 2. Зааг утгууд (BVA)

|Зааг|Утгууд|Шилжилт|
|---|---|---|
|−1/0|−1, 0, 1|Хамгийн бага зөв нас|
|5/6|4, 5, 6, 7|Үнэгүйгээс хүүхдийн үнэ рүү|
|17/18|16, 17, 18, 19|Хүүхдээс том хүний үнэ рүү|
|64/65|63, 64, 65, 66|Ахмадын үнэ эхэлнэ|
|120/121|119, 120, 121|Хамгийн их зөв нас|
|Бүлэг 0/1|−1, 0, 1, 2|Нэг хүнээс эхэлж зөвшөөрнө|
|Бүлэг 9/10|8, 9, 10, 11|Хөнгөлөлт эхэлнэ|

## 3. JUnit төлөвлөгөө

T1, T20, T26-г эхний negativeAgeThrows, zeroGroupThrows, groupDiscountWeekday тестүүдээр шалгана.

|ID|Дуудлага|Хүлээгдэх үр дүн|EP/BVA|
|---|---|---|---|
|T1|basePrice(-1)|IllegalArgumentException|E1|
|T2|basePrice(0)|0|E2|
|T3|basePrice(1)|0|E2|
|T4|basePrice(4)|0|E2|
|T5|basePrice(5)|0|E2|
|T6|basePrice(6)|5000|E3|
|T7|basePrice(7)|5000|E3|
|T8|basePrice(16)|5000|E3|
|T9|basePrice(17)|5000|E3|
|T10|basePrice(18)|10000|E4|
|T11|basePrice(19)|10000|E4|
|T12|basePrice(63)|10000|E4|
|T13|basePrice(64)|10000|E4|
|T14|basePrice(65)|4000|E5|
|T15|basePrice(66)|4000|E5|
|T16|basePrice(119)|4000|E5|
|T17|basePrice(120)|4000|E5|
|T18|basePrice(121)|IllegalArgumentException|E6|
|T19|finalPrice(30, false, -1)|IllegalArgumentException|F3|
|T20|finalPrice(30, false, 0)|IllegalArgumentException|F3|
|T21|finalPrice(30, false, 1)|10000|F1/F4|
|T22|finalPrice(30, true, 1)|12000|F2/F4|
|T23|finalPrice(30, false, 2)|10000|F1/F4|
|T24|finalPrice(30, false, 8)|10000|F1/F4|
|T25|finalPrice(30, false, 9)|10000|F1/F4|
|T26|finalPrice(30, false, 10)|8500|F1/F5|
|T27|finalPrice(30, false, 11)|8500|F1/F5|
|T28|finalPrice(30, true, 9)|12000|F2/F4|
|T29|finalPrice(30, true, 10)|10200|F2/F5|
|T30|finalPrice(5, true, 10)|0|E2/F2/F5|
|T31|finalPrice(12, true, 10)|5100|E3/F2/F5|
|T32|finalPrice(70, true, 10)|4080|E5/F2/F5|
