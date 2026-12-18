# Лаб 16 · Кино театрын тасалбарын үнэ

**Б. Энхбаяр · B232270018**  
F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

```text
openjdk version "17.0.20.1" 2026-08-18
OpenJDK Runtime Environment Temurin-17.0.20.1+1 (build 17.0.20.1+1)
OpenJDK 64-Bit Server VM Temurin-17.0.20.1+1 (build 17.0.20.1+1, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
Maven home: C:\Program Files\apache-maven-3.9.15
Java version: 17.0.20.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.20.101-hotspot
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Тест дизайн ба эхний хэмжилт

[32 тохиолдлын EP, BVA төлөвлөгөө](test-design.md) · [Дизайны commit](https://github.com/nnkhule/Lab16_last/commit/c4933cc) · [PR #1](https://github.com/nnkhule/Lab16_last/pull/1)

[Эхний 8 тест](results/mvn-verify-start.txt) бүгд тэнцсэн. [JaCoCo](results/jacoco-start.csv) 18/18 мөр, 15/16 салаа хамарсан ч [PIT](results/pit-start.txt) 31 мутациас 23-ыг илрүүлсэн (74%). Төлөвлөгөөний 3 тохиолдлыг өмнөх тестүүд шалгаж байсан тул 29 шинэ тохиолдол нэмэв.

## Илэрсэн алдаа

[Эх кодын мөрүүд](https://github.com/nnkhule/Lab16_last/blob/a2fdd6e/src/main/java/mn/edu/must/sqat/TicketPricing.java) · [37 тестийн 7 зөрүү, мөр 335–343](results/mvn-test-red.txt#L335-L343)

|№|Мөр ба нөхцөл|Javadoc-ын шаардлага|Тест ба бодит зөрүү|Төрөл|
|---|---|---|---|---|
|1|36 · `age <= 6`|5 хүртэл үнэгүй, 6 наснаас 5000 ₮|basePriceAtBoundaries T6 · `expected: <5000> but was: <0>`|Дээд зааг|
|2|42 · `age > 65`|65 наснаас 4000 ₮|basePriceAtBoundaries T14 · `expected: <4000> but was: <10000>`|Доод зааг|
|3|55 · `price / 20`|Амралтын өдөр 20% нэмээд бүлгийн хөнгөлөлтийг тооцно|finalPriceByDayAndGroup T22, T28 · `expected: <12000> but was: <10500>`|Буруу хувь|

Гурав дахь алдаа 10 хүний бүлгийн үнэд мөн нөлөөлөв. T29 дээр 10200-ын оронд 8925, T31 дээр 5100-ын оронд 4462, T32 дээр 4080-ын оронд 3570 гарсан.
