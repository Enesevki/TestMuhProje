# Rest Assured Regresyon Test Projesi

Bu proje, JSONPlaceholder API icin Java, Maven, JUnit 5 ve Rest Assured kullanarak yazilmis otomatik regresyon testlerini icerir.

Amac sadece testleri calistirmak degil; Maven projesi, API istegi, request body, response body, status code ve response time kontrollerinin nasil calistigini ogrenmektir.

## Kullanilan Teknolojiler

- Java
- Maven
- JUnit 5
- Rest Assured
- Hamcrest matcher'lari
- JSONPlaceholder API: https://jsonplaceholder.typicode.com

## Neden Maven?

Java kodunu tek basina yazmak mumkundur, fakat Rest Assured ve JUnit gibi kutuphaneleri elle indirmek ve projeye baglamak zahmetlidir.

Maven su isleri otomatik yapar:

- Gerekli kutuphaneleri indirir.
- Standart proje klasor yapisini kullanir.
- Testleri tek komutla calistirir.
- Test raporlarini `target/surefire-reports` altinda olusturur.

## Proje Yapisi

```text
rest-assured-regression-tests
  pom.xml
  README.md
  src
    test
      java
        com
          example
            api
              BaseApiTest.java
              PostsApiRegressionTest.java
              UsersApiRegressionTest.java
              model
                PostRequest.java
```

## Test Senaryolari

Projede toplam 4 test vardir:

1. `GET /posts/1`
   - Status code `200` kontrol edilir.
   - Response body icinde `id = 1` kontrol edilir.
   - Response body icinde `userId = 1` kontrol edilir.
   - `title` alaninin bos olmadigi kontrol edilir.
   - Response time `3000 ms` altinda olmali.

2. `GET /users/1`
   - Status code `200` kontrol edilir.
   - Response body icinde `id = 1` kontrol edilir.
   - Response body icinde `username = Bret` kontrol edilir.
   - Response body icinde `address.city = Gwenborough` kontrol edilir.
   - Response time `3000 ms` altinda olmali.

3. `POST /posts`
   - JSON request body gonderilir.
   - Status code `201` kontrol edilir.
   - Response body icinde gonderilen `title`, `body` ve `userId` degerleri kontrol edilir.
   - Response body icinde olusan `id` kontrol edilir.
   - Response time `3000 ms` altinda olmali.

4. `POST /posts` farkli veriyle
   - Ayni endpoint farkli test datasi ile tekrar kontrol edilir.
   - Boylece ayni davranisin farkli girdilerle bozulmadigi gorulur.
   - Response time `3000 ms` altinda olmali.

## Testleri Calistirma

Terminalde proje klasorune gel:

```powershell
cd <proje-klasoru>
```

Sonra testleri calistir:

```powershell
mvn test
```

Eger bu Codex oturumunda oldugu gibi PATH yenilenmediyse Maven'i tam yoluyla calistirabilirsin:

```powershell
C:\tools\apache-maven-3.9.16\bin\mvn.cmd test
```

Basarili calisma sonunda Maven `BUILD SUCCESS` yazar.

## Kodun Mantigi

### `pom.xml`

Projenin Maven ayar dosyasidir. Burada JUnit ve Rest Assured bagimliliklari tanimlanir.

### `BaseApiTest`

Butun testlerde ortak olan API ayarlarini tutar:

- Base URL: `https://jsonplaceholder.typicode.com`
- JSON content type
- JSON accept header
- Ortak response time limiti

Bu sayede her testte ayni ayarlari tekrar yazmayiz. Online servislerde ag gecikmesi degisebildigi icin response time limiti `3000 ms` secilmistir.

### `PostRequest`

POST isteginde gonderilecek JSON body'sini temsil eder.

Java nesnesi:

```java
new PostRequest("Baslik", "Icerik", 1)
```

Rest Assured tarafindan JSON'a cevrilir:

```json
{
  "title": "Baslik",
  "body": "Icerik",
  "userId": 1
}
```

### Testlerdeki `given`, `when`, `then`

Rest Assured testleri genelde bu uc bolumle okunur:

- `given`: Istege hazirlik. Header, content type, body gibi bilgiler burada verilir.
- `when`: Asil HTTP istegi burada atilir. Ornegin `get("/posts/1")`.
- `then`: Cevap kontrolleri burada yapilir. Status code, body ve sure kontrolleri gibi.

## VS Code Uzerinde Calisma

Onerilen eklentiler:

- Extension Pack for Java
- Maven for Java
- Test Runner for Java

Test calistirma yollari:

- Terminalden `mvn test`
- Test metodunun ustunde cikan `Run Test` butonu
- VS Code Testing panelinden ilgili testi secmek

## Debug Nasil Yapilir?

Debug, test calisirken kodu satir satir durdurup incelemektir.

1. Test dosyasini ac.
2. Ornegin `PostsApiRegressionTest.java` icinde POST testindeki su satira breakpoint koy:

```java
PostRequest request = new PostRequest(...)
```

3. Test metodunun ustundeki `Debug Test` butonuna bas.
4. Kod breakpoint'te durunca VS Code sol tarafta degiskenleri gosterir.
5. `request` degiskenini acarak `title`, `body`, `userId` degerlerini gorebilirsin.
6. `Step Over` ile satir satir ilerleyebilirsin.

Ilk etapta en faydali debug noktasi POST testleridir, cunku request body'nin nasil olustugunu burada net gorursun.

## Notlar

JSONPlaceholder sahte bir online API'dir. POST istegine `201 Created` doner ve gonderilen body'yi response icinde geri verir; fakat gercekten kalici veri kaydetmez.
