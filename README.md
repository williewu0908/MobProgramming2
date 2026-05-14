# 電影租借系統 (Mob Programming) 4 人分工建議

如果因為遠距或時間難以湊齊，必須把檔案拆開來寫，以下是針對這份作業的 4 人獨立分工建議：

### 🧑‍💻 成員 A：計費策略設計師 (Strategy Pattern 負責人)
* **負責檔案**：`PricingStrategy.java`, `AbstractPricingStrategy.java`, `OldMoviePricing.java`, `NewMoviePricing.java`, `ChildMoviePricing.java`
* **任務說明**：
  - 負責設計抽象的計價與積點邏輯。
  - 需仔細核對 D.1 與 D.2 的計費數學公式，確保實作的常數完全正確。

### 🧑‍💻 成員 B：核心實體建模師 (Domain Model 負責人)
* **負責檔案**：`Movie.java`, `Rental.java`
* **任務說明**：
  - 負責定義基本資料結構與封裝。
  - 負責在 `Movie` 中實作「組合 (Composition)」以持有 PricingStrategy，並提供 `setPricingStrategy` 來支援動態切換（對應 Use Case E）。
  - 落實 "Tell, Don't Ask" 原則，將 `Rental` 算錢的工作完美委派給 `Movie`。

### 🧑‍💻 成員 C：報表引擎與客戶端 (Customer & Statement 負責人)
* **負責檔案**：`Customer.java`
* **任務說明**：
  - 負責維護客戶擁有的借閱清單 (`List<Rental>`)。
  - **核心重頭戲**：實作 `statement()` 方法，使用 `StringBuilder` 進行字串排版，確保輸出的每一行、每一個 `\n` 與 `\t` 都能漂亮呈現，並加總最終的花費與積點。

### 🧑‍💻 成員 D：系統總監與整合測試 (Main System & QA 負責人)
* **負責檔案**：`MovieRentalSystem.java`, `documents_detail.md` 核對
* **任務說明**：
  - 負責撰寫 `main()` 程式進入點。
  - 負責建置題目 Use Case A, B, C 所要求的假資料（4 部電影、4 位顧客、7 筆租借紀錄）。
  - 負責執行程式，並作為 QA（品質保證）角色，對照作業 PDF/MD 檔，確保每個 Use Case 的計費與點數輸出 100% 正確。
