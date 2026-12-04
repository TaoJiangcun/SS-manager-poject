在 GitHub 上找到了 5 个高星的 Codex 指令资源。星数是 2026 年 12 月 3 日查询的仓库总星数。
- Ponytail · 20.4 万星。有现成的 AGENTS.md，强调先读调用方、优先复用现有代码、做最小完整改动，并交代哪些地方没验证。查看 AGENTS.md
- Andrej Karpathy Skills · 23.8 万星。和你贴出的前四条最接近：编码前思考、保持简单、只改必要的地方、用可验证目标驱动。原文是 CLAUDE.md，规则正文可以摘进 Codex 的 AGENTS.md。查看原文
- Superpowers · 33.2 万星。支持 Codex App 和 CLI。其中的系统化调试指令要求先查明根因再动手，适合反复出现的 bug 或难定位的测试失败。查看调试指令
- Matt Pocock Skills · 33.8 万星。它的 TDD 指令强调通过公开接口验证业务行为，让测试在重构后仍然有效，和你写的「测试验证意图」很契合。查看 TDD 指令
- Addy Osmani Agent Skills · 12.2 万星。其中的代码审查指令从正确性、可读性、架构、安全和性能五个方面检查改动，适合审 PR 或 diff。查看代码审查指令
按你现有的规则，我会先看 Ponytail 的 AGENTS.md，再挑 Superpowers 的调试指令补充具体工作流。当前工作区没有 AGENTS 目录，本次只做了查找和核对。

    
17:31








PR和diff是什么







17:40





**PR（Pull Request，合并请求）**是 GitHub 上的一条提议，比如「我修好了登录问题，请审核这次改动，再合并到主分支」。PR 页面里可以写改动说明、讨论问题、查看测试结果。

**diff（差异）**是两个版本之间的改动明细。比如把重试次数从 3 改成 5，diff 会显示：
- maxRetries = 3
+ maxRetries = 5
- 是删掉的旧行，`+` 是加上的新行。在 GitHub 的 PR 页面里，点 Files changed（更改的文件） 就能看到这次改动的 diff。

    
17:40








Superpowers ·  修bug，Matt Pocock Skills  git管理







17:43





你已停止，已用时 1分钟 24秒


我按你的两个用途查 GitHub 原文，找出 Superpowers 的修 bug 指令，以及 Matt Pocock Skills 里最贴近 Git 管理的指令。




运行了命令











- Superpowers 修 Bug → systematic-debugging。先复现问题，收集证据定位根因，再用回归测试验证修复。
- Matt Pocock Skills 写 PR → pr。它负责起草 PR 正文，写清改了什么、修复前后的验证结果，以及合并风险。
- Git 分支管理 → 如果你指的是开发完怎么处理分支，Superpowers 的 finishing-a-development-branch 更贴合，覆盖测试后合并、开 PR 或保留分支的流程。

    
17:44







在GitHub里找一个最适合日常写代码的codex指令







17:45





用时 1分钟 2秒

我选 Ponytail 的 AGENTS.md。按你强调的最小改动、遵守项目约定、验证结果这三个标准，它适合日常加功能、修小 bug 和修改现有代码。仓库约 20.4 万星。查看 GitHub 原文

它把这些原则写成了具体动作：动手前先读调用方、测试和配置，优先复用项目已有的实现，把改动控制在完成任务所需的范围内。新增非平凡逻辑时补一个小测试或自检，交付时说明哪些地方还没验证。

    
17:46