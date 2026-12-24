# 控制台 21 点（Blackjack）

回声实验室 2026 年 Java 方向招新阶段性项目，选题：选项五 控制台人机对战 21 点游戏。

## 功能

- 开局 100 筹码，每局先下注，筹码输光结束
- 玩家和庄家各发两张牌，庄家第二张为暗牌
- 玩家输入 `h` 要牌、`s` 停牌，超过 21 点爆牌即输
- 玩家停牌后庄家翻开暗牌，不足 17 点必须继续要牌
- 双方都没爆牌时比点数，大者赢，相同退回筹码
- Ace 默认算 11 点，手牌超过 21 点时自动改按 1 点计算
- 所有输入都做校验，输错可重输，程序不会崩

## 项目结构

```text
src/com/blackjack/
├── Main.java                 程序入口，组装各对象后启动
├── model/
│   ├── Suit.java             花色枚举，带符号
│   ├── Rank.java             点数枚举，带分值和显示名称
│   ├── Card.java             一张牌（花色 + 点数）
│   ├── Deck.java             牌堆，洗牌和发牌
│   ├── Hand.java             手牌，算点数和判断爆牌
│   ├── Player.java           玩家，管筹码和下注
│   └── Dealer.java           庄家，按 17 点规则决定要不要牌
├── service/
│   └── Game.java             一局和整场的流程控制
├── view/
│   └── ConsoleView.java      控制台输出
└── util/
    └── InputUtil.java        输入读取和校验
```

## 各层职责

model 只放数据和规则，不打印：`Hand.getValue()` 负责算点数，`Dealer.shouldHit()` 负责判断庄家要不要补牌，`Player` 负责筹码加减。

service 只串流程：`Game` 决定什么时候洗牌、发牌、问玩家、庄家补牌、结算，不直接读写控制台。

view 只打印，util 只读输入，两者都不含游戏规则。

## 编译和运行

```bash
cd src
javac -encoding UTF-8 -d ../out com/blackjack/*.java com/blackjack/*/*.java
java -cp ../out com.blackjack.Main
```

或者在 IDEA 里把 `src` 标记为源码根目录，直接运行 `Main`。

## 遇到的困难

**牌面打印成 SIX 和小写 j** 枚举默认的 `toString()` 输出常量名。重写 `Rank.toString()` 后才显示成 `♠6`、`♥J`。

**A 的点数要动态调整** 一开始在循环里遇到 A 就判断，结果顺序不同答案就不同。改成先全部按 11 算并统计 A 的张数，最后再根据是否超过 21 逐张减 10，三张 A 也能算对。

**结算方法被放进了循环** `settle()` 先被写在 `playDealerTurn` 的 `while` 里，庄家不补牌时根本不会结算，补两次牌又会结算两次。最后移到 `playRound` 里，在庄家回合结束后只调用一次。

