package com.example.data

internal fun defaultResearchMilestones(): List<ResearchMilestone> = listOf(
    ResearchMilestone(
        id = "res_test_time",
        title = "Test-Time Compute & Deep Reasoning",
        englishTag = "Test-Time Scaling & Reasoning",
        eraLabel = "2024–2026",
        category = ResearchCategory.REASONING,
        plainSummary = "Instead of blurting out the first likely sentence, modern reasoning models spend extra moments privately checking steps, testing hypotheses, and correcting errors before replying.",
        whyItMatters = "Math, coding, planning, and complex science answers became dramatically more reliable—even in smaller, faster models.",
        aiDeepDivePrompt = "Explain test-time compute and reasoning models in plain English using a vivid everyday story, then list two practical tasks where they shine most."
    ),
    ResearchMilestone(
        id = "res_agents_mcp",
        title = "AI Agents & Tool Protocols",
        englishTag = "AI Agents & Tool Protocols",
        eraLabel = "2024–2026",
        category = ResearchCategory.AGENTS,
        plainSummary = "Standardized protocols like MCP let AI agents connect cleanly to calendars, databases, code editors, and business tools instead of staying trapped inside a chat window.",
        whyItMatters = "AI moves from offering advice on screen to drafting complete multi-step workflows that wait for your final approval.",
        aiDeepDivePrompt = "Explain AI agents and tool protocols like MCP using a simple household analogy, and explain why human approval matters before important actions."
    ),
    ResearchMilestone(
        id = "res_rag",
        title = "Retrieval-Augmented Generation (RAG)",
        englishTag = "Retrieval-Augmented Generation",
        eraLabel = "Core Pattern",
        category = ResearchCategory.SAFETY,
        plainSummary = "Rather than guessing from frozen training memory, RAG searches trusted documents first and hands exact verified passages to the model before it writes a cited reply.",
        whyItMatters = "Cuts hallucinations sharply and lets workplaces keep AI up to date simply by refreshing their own docs.",
        aiDeepDivePrompt = "Explain Retrieval-Augmented Generation (RAG) simply using an open-book exam analogy, and share three everyday apps where it makes answers more trustworthy."
    ),
    ResearchMilestone(
        id = "res_small_models",
        title = "Compact On-Device Intelligence",
        englishTag = "Small & On-Device Models",
        eraLabel = "2024–2026",
        category = ResearchCategory.EFFICIENCY,
        plainSummary = "Careful distillation and better training data allow surprisingly capable compact models to run right on phones and laptops—fast, affordable, and private.",
        whyItMatters = "Instant everyday features like summaries, dictation, and quick edits can work offline without sending private notes to the cloud.",
        aiDeepDivePrompt = "Explain why small on-device AI models matter for speed, privacy, and battery life, using a clear everyday comparison."
    ),
    ResearchMilestone(
        id = "res_science_bio",
        title = "AI in Medicine & Scientific Discovery",
        englishTag = "AI for Science & Protein Folding",
        eraLabel = "Breakthrough Era",
        category = ResearchCategory.SCIENCE,
        plainSummary = "Specialized AI systems predict 3D protein shapes, screen candidate molecules, and help researchers spot subtle patterns in medical imaging far faster than manual trial alone.",
        whyItMatters = "Accelerates early lab research for new treatments and cleaner materials—always verified by human scientists and clinical trials.",
        aiDeepDivePrompt = "Explain how AI accelerates protein folding and drug discovery in plain English without hype, noting why real lab validation remains essential."
    ),
    ResearchMilestone(
        id = "res_multimodal_live",
        title = "Real-Time Voice & Vision Streaming",
        englishTag = "Native Multimodal Streaming",
        eraLabel = "2025–2026",
        category = ResearchCategory.EFFICIENCY,
        plainSummary = "Instead of stitching separate speech-to-text, vision, and voice apps together, native multimodal models hear tone, see live video frames, and reply smoothly in one unified loop.",
        whyItMatters = "Makes learning languages, accessibility tools, and hands-free troubleshooting feel natural and conversational.",
        aiDeepDivePrompt = "Explain native multimodal streaming in plain English and share three helpful real-world uses for live voice-and-vision assistants."
    )
)

internal fun defaultGlossaryTerms(): List<GlossaryTerm> = listOf(
    GlossaryTerm(
        id = "g_llm",
        termName = "Large Language Model",
        englishTerm = "LLM",
        category = "Basics",
        simpleDefinition = "An AI system trained on vast amounts of text to understand context and write coherent human-like replies.",
        everydayAnalogy = "A widely read scholar who absorbs patterns of language and crafts fresh answers on the spot."
    ),
    GlossaryTerm(
        id = "g_prompt",
        termName = "Prompt",
        englishTerm = "Prompt",
        category = "Using AI",
        simpleDefinition = "The question, instruction, or context you type—or image you attach—to guide an AI model's response.",
        everydayAnalogy = "Briefing a skilled chef clearly on your taste and dietary needs before cooking begins."
    ),
    GlossaryTerm(
        id = "g_token",
        termName = "Token",
        englishTerm = "Token",
        category = "Basics",
        simpleDefinition = "A small piece of text (roughly a word or syllable) that models read and generate one step at a time.",
        everydayAnalogy = "Individual Lego bricks used to build sentences, paragraphs, and whole stories."
    ),
    GlossaryTerm(
        id = "g_hallucination",
        termName = "Hallucination",
        englishTerm = "Hallucination",
        category = "Safety",
        simpleDefinition = "When an AI confidently generates a false fact, date, or citation that sounds completely plausible.",
        everydayAnalogy = "A charismatic storyteller smoothly inventing a missing detail instead of saying 'I don't know.'"
    ),
    GlossaryTerm(
        id = "g_rag",
        termName = "Retrieval-Augmented Generation",
        englishTerm = "RAG",
        category = "Research",
        simpleDefinition = "A technique that looks up relevant passages in trusted files before asking the model to write an answer.",
        everydayAnalogy = "Taking an open-book exam where you check the exact chapter before writing your reply."
    ),
    GlossaryTerm(
        id = "g_agent",
        termName = "AI Agent",
        englishTerm = "AI Agent",
        category = "Research",
        simpleDefinition = "An AI workflow that breaks a goal into steps and calls real tools—like search or calendars—to get things done.",
        everydayAnalogy = "An assistant who plans errands and drafts the paperwork instead of just handing you a checklist."
    ),
    GlossaryTerm(
        id = "g_context_window",
        termName = "Context Window",
        englishTerm = "Context Window",
        category = "Basics",
        simpleDefinition = "The maximum amount of conversation text, files, and images a model can hold in working memory at once.",
        everydayAnalogy = "The size of the desk where you lay out every page you're actively reading together."
    ),
    GlossaryTerm(
        id = "g_finetuning",
        termName = "Fine-Tuning",
        englishTerm = "Fine-tuning",
        category = "Training",
        simpleDefinition = "Extra targeted training on specialized examples so an existing model masters a particular style or task.",
        everydayAnalogy = "A general physician completing a focused residency to specialize in cardiology."
    ),
    GlossaryTerm(
        id = "g_multimodal",
        termName = "Multimodal",
        englishTerm = "Multimodal",
        category = "Using AI",
        simpleDefinition = "A model capable of understanding and generating across text, images, audio, and video inside one system.",
        everydayAnalogy = "A teammate who can listen to your voice while reading the chart sitting in front of you."
    ),
    GlossaryTerm(
        id = "g_benchmark",
        termName = "Benchmark",
        englishTerm = "Benchmark",
        category = "Research",
        simpleDefinition = "A standardized test suite used to compare how accurately different AI models handle specific skills.",
        everydayAnalogy = "A controlled test track—helpful for comparisons, though city driving still tells the full story."
    ),
    GlossaryTerm(
        id = "g_open_weights",
        termName = "Open Weights",
        englishTerm = "Open Weights",
        category = "Research",
        simpleDefinition = "AI models whose trained parameters are released publicly so developers can run, study, or customize them locally.",
        everydayAnalogy = "Publishing a kitchen recipe openly so anyone can bake and adapt it in their own home."
    ),
    GlossaryTerm(
        id = "g_inference",
        termName = "Inference",
        englishTerm = "Inference",
        category = "Basics",
        simpleDefinition = "The live moment an already-trained model processes your prompt and generates an answer.",
        everydayAnalogy = "Training is years of study; inference is calmly answering a question on stage."
    ),
    GlossaryTerm(
        id = "g_system_prompt",
        termName = "System Prompt",
        englishTerm = "System Prompt",
        category = "Pro Craft",
        simpleDefinition = "Hidden standing instructions set by an app builder defining the AI's role, tone, and safety guardrails.",
        everydayAnalogy = "The house playbook handed to a guide before doors open each morning."
    ),
    GlossaryTerm(
        id = "g_few_shot",
        termName = "Few-Shot Prompting",
        englishTerm = "Few-Shot Prompting",
        category = "Pro Craft",
        simpleDefinition = "Including two or three tiny sample input/output pairs inside your prompt to lock in format and tone.",
        everydayAnalogy = "Showing a painter two small swatch tiles before asking them to match your living room."
    ),
    GlossaryTerm(
        id = "g_temperature",
        termName = "Temperature",
        englishTerm = "Temperature",
        category = "Pro Craft",
        simpleDefinition = "A control dial adjusting how predictable versus adventurous a model's word choices are.",
        everydayAnalogy = "Switching between a crisp drafting ruler (low) and a wide creative brush (high)."
    ),
    GlossaryTerm(
        id = "g_tool_calling",
        termName = "Tool Calling",
        englishTerm = "Tool Calling",
        category = "Pro Craft",
        simpleDefinition = "The ability for a model to ask external software—like a calculator, API, or search—to run an exact step.",
        everydayAnalogy = "A writer pausing to check a pocket calculator instead of guessing a long sum in their head."
    )
)
