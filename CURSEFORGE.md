# Mod UI Fixes for SB4

**Summary (EN):** Makes hardcoded English UI text in RFTools, XNet, Custom Machinery and Refined Types translatable, and fixes a few tooltip and JEI display issues.

**요약 (KO):** RFTools, XNet, Custom Machinery, Refined Types에서 영어로 고정된 UI 문구를 번역할 수 있게 하고, 툴팁과 JEI 표시 문제 몇 가지를 고칩니다.

---

## English

Mod UI Fixes for SB4 is a small client-side mod made for the **FTB StoneBlock 4** modpack, and it works in any NeoForge 1.21.1 pack that uses the same mods.

Several mods draw parts of their screens from fixed English text instead of translation keys. A resource pack cannot change that text, so those parts stay in English even when the rest of the game is translated. This mod switches those spots to translation keys and fixes some related display problems. It adds no blocks, items or recipes.

### Features

**McJtyLib mods (RFTools, XNet and others)**
* GUI labels, buttons, toggle buttons, window tooltips and item tooltip lines can be translated. Each piece of text is looked up as a `moduifixes.mcjty.<original text>` key.
* The "<Press F1 for help>" line in item tooltips can be translated.
* Item icons in filter tooltips no longer overlap the tooltip text, and the empty space left at the bottom of those tooltips is removed.

**Custom Machinery**
* Requirement ranges in JEI, such as a recipe's temperature ("Greater than 450.0", "Between 1 and 5", "Any"), can be translated through `moduifixes.custommachinery.range.*` keys.
* Blocks in a machine's structure list show the mod that adds them, for example `Casing (Mekanism)`, so blocks with the same name can be told apart.

**Refined Types**
* Resource type names such as Soul and Source now use Refined Types' own translation keys, in JEI and in storage screens. Types without a key, such as FE, keep their original name.

**Mekanism + JEI**
* Fluid and chemical gauges in Mekanism's JEI recipes respond to clicks again. Left-click shows recipes and right-click shows uses, like any other JEI ingredient. Before, only the R and U keys worked on gauges.

### Languages
* A full **Korean** translation is included.
* For any other language, add the keys to a resource pack. When a key is missing, the original English text is shown, so nothing breaks.

### Safe to use
* **Client only.** Servers do not need it, and players without it can still join.
* **Optional targets.** Every fix is applied only when its mod is installed. If a mod is missing, or a new version no longer matches, that fix is skipped and the game loads normally.

### Requirements
* Minecraft 1.21.1
* NeoForge 21.1 or newer
* No required dependencies. The fixes apply to whichever of these mods are installed:
  * McJtyLib 1.21-9.0.21 (RFTools, XNet, …)
  * Custom Machinery 0.10.74
  * Refined Types 1.21.1-0.3.2
  * Mekanism 1.21.1-10.7.19.85 with JEI 19.69.0.456

  These are the versions it was tested with; newer versions will probably work too.

### License
MIT

---

## 한국어

Mod UI Fixes for SB4는 **FTB StoneBlock 4** 모드팩용으로 만든 작은 클라이언트 전용 모드입니다. 같은 모드를 쓰는 NeoForge 1.21.1 모드팩이라면 어디서든 쓸 수 있습니다.

일부 모드는 화면 문구 일부를 번역 키가 아닌 영어 문자열로 직접 그립니다. 리소스팩으로는 이런 문구를 바꿀 수 없어서, 게임의 나머지가 번역돼 있어도 이 부분은 영어로 남습니다. 이 모드는 그런 곳이 번역 키를 읽도록 바꾸고, 관련된 표시 문제도 몇 가지 고칩니다. 블록, 아이템, 레시피는 추가하지 않습니다.

### 기능

**McJtyLib 기반 모드 (RFTools, XNet 등)**
* GUI 라벨, 버튼, 토글 버튼, 창 툴팁, 아이템 툴팁 줄을 번역할 수 있습니다. 각 문구는 `moduifixes.mcjty.<원문>` 키로 찾습니다.
* 아이템 툴팁의 "<Press F1 for help>" 줄을 번역할 수 있습니다.
* 필터 툴팁에서 아이템 아이콘이 글자 위에 겹치지 않고, 툴팁 아래쪽에 생기던 빈칸도 없어집니다.

**Custom Machinery**
* JEI에 나오는 레시피 조건 범위(예: 온도 "Greater than 450.0", "Between 1 and 5", "Any")를 `moduifixes.custommachinery.range.*` 키로 번역할 수 있습니다.
* 기계의 구조물 목록에 블록마다 그 블록을 추가한 모드 이름이 함께 나옵니다(예: `Casing (Mekanism)`). 이름이 같은 블록도 구별할 수 있습니다.

**Refined Types**
* Soul, Source 같은 자원 종류 이름이 JEI와 저장 장치 화면에서 Refined Types의 번역 키를 사용합니다. FE처럼 키가 없는 종류는 원래 이름이 그대로 나옵니다.

**Mekanism + JEI**
* Mekanism JEI 레시피의 유체·화학물질 게이지를 다시 클릭할 수 있습니다. 다른 JEI 재료처럼 왼쪽 클릭은 레시피, 오른쪽 클릭은 용도를 보여 줍니다. 전에는 게이지에서 R, U 키만 통했습니다.

### 언어
* **한국어** 번역이 모두 들어 있습니다.
* 다른 언어는 리소스팩에 키를 추가하면 됩니다. 키가 없으면 원래 영어 문구가 나오므로 문제가 생기지 않습니다.

### 안전성
* **클라이언트 전용입니다.** 서버에는 설치하지 않아도 되고, 이 모드가 없는 플레이어도 서버에 접속할 수 있습니다.
* **대상 모드는 선택 사항입니다.** 각 수정은 해당 모드가 설치돼 있을 때만 적용됩니다. 모드가 없거나 새 버전과 맞지 않으면 그 수정만 건너뛰고 게임은 정상적으로 켜집니다.

### 요구 사항
* Minecraft 1.21.1
* NeoForge 21.1 이상
* 꼭 필요한 선행 모드는 없습니다. 아래 모드 중 설치된 것에만 수정이 적용됩니다.
  * McJtyLib 1.21-9.0.21 (RFTools, XNet 등)
  * Custom Machinery 0.10.74
  * Refined Types 1.21.1-0.3.2
  * Mekanism 1.21.1-10.7.19.85 + JEI 19.69.0.456

  위 버전으로 테스트했으며, 더 새 버전에서도 대부분 동작할 것입니다.

### 라이선스
MIT
