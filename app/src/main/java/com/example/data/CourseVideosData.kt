package com.example.data

internal fun defaultVideoLessons(): List<AiVideoLesson> = listOf(
    AiVideoLesson(
        id = "vid_ai_intro",
        title = "A Calm Introduction to AI for Beginners",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Core Guide",
        category = VideoCategory.ARABIC,
        summary = "See in under two minutes how modern AI learns patterns from examples—no math or coding required.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. From Rigid Rules to Learning",
                narration = "Classic software followed strict instructions word for word. Modern AI flips that by studying thousands of examples and discovering patterns on its own.",
                visualCaption = "Examples replace rigid rulebooks",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Patterns in Everyday Life",
                narration = "Whenever your map predicts traffic ahead or your phone spots a familiar face in low light, pattern recognition is quietly lending a hand.",
                visualCaption = "Spotting patterns everywhere",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. A Tool Guided by You",
                narration = "AI shines brightest as a fast collaborator. Clear goals, curiosity, and human judgment keep you firmly in the driver's seat.",
                visualCaption = "Human judgment leads the way",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_arabic_basics",
        title = "Practical Essentials for Language Models",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Core Guide",
        category = VideoCategory.ARABIC,
        summary = "Understand context, follow-ups, and quick verification so every chat feels crisp and reliable.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Share Context Up Front",
                narration = "Skip single-word queries. Give the model a short picture of your goal, your audience, and the format you want back.",
                visualCaption = "Context transforms every answer",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Refine in Two Turns",
                narration = "Treat message one as a first draft. Ask to trim length, add an everyday example, or challenge weak spots in a quick follow-up.",
                visualCaption = "Iteration sharpens the result",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Check What Matters",
                narration = "Models write smoothly even when unsure. A thirty-second fact check on dates and numbers keeps your work trustworthy.",
                visualCaption = "Smooth prose still needs review",
                stageType = VisualStageType.NEURAL_NODES
            )
        )
    ),
    AiVideoLesson(
        id = "vid_3b1b_llm_brief",
        title = "How Large Language Models Work in Brief",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Visual",
        category = VideoCategory.VISUAL,
        summary = "Follow a prompt from tiny text tokens to probability weights and fluent replies.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Splitting Text Into Tokens",
                narration = "Before reading your prompt, the model slices words into compact numerical pieces called tokens so math can process language rapidly.",
                visualCaption = "Words become numerical tokens",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "2. Weighing Full Context",
                narration = "Layers of neural switches compare every token against every other token, capturing nuance, pronouns, and intent across the whole paragraph.",
                visualCaption = "Attention connects every clue",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Predicting the Next Piece",
                narration = "Guided by probability, the model picks the strongest next token and repeats the dance until a complete, readable reply appears.",
                visualCaption = "One fitting token at a time",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_3b1b_neural",
        title = "What Are Neural Networks? A Visual Tour",
        creator = "AI Mastery Narration",
        durationLabel = "2 scenes · Visual & Voice",
        languageBadge = "Visual",
        category = VideoCategory.VISUAL,
        summary = "Watch how simple connected nodes stack into layers capable of recognizing shapes, sounds, and meaning.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Layers Passing Signals",
                narration = "Think of a neural network as rows of tiny dimmers wired together. Early rows notice simple edges while deeper rows assemble whole ideas.",
                visualCaption = "Simple nodes, layered understanding",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Tuning Through Error",
                narration = "Each training mistake nudges thousands of dimmer dials slightly closer to truth—turning random guesses into steady recognition.",
                visualCaption = "Small nudges build precision",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_3b1b_transformers",
        title = "Inside Transformers: The Engine of Modern AI",
        creator = "AI Mastery Narration",
        durationLabel = "2 scenes · Visual & Voice",
        languageBadge = "Deep Dive",
        category = VideoCategory.DEEP,
        summary = "Why reading a whole sentence in parallel changed everything for speed and understanding.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Reading Everything Together",
                narration = "Older models read one word at a time and forgot early clues. Transformers look across the entire sentence simultaneously.",
                visualCaption = "Parallel context at massive scale",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "2. Unlocking Giant Scale",
                narration = "Because parallel math runs briskly on modern chips, labs scaled Transformers into the versatile models powering apps today.",
                visualCaption = "Parallelism powered the leap",
                stageType = VisualStageType.NEURAL_NODES
            )
        )
    ),
    AiVideoLesson(
        id = "vid_karpathy_llm",
        title = "The Big Picture of LLMs & Future Agents",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Deep Dive",
        category = VideoCategory.DEEP,
        summary = "Zoom out to see how training, fine-tuning, and tool use fit together like an operating system.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Broad Reading First",
                narration = "Pre-training builds wide general knowledge across books, code, and the web—creating a capable foundation.",
                visualCaption = "Pre-training builds intuition",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Helpful Alignment",
                narration = "Next, careful coaching teaches the raw model to follow instructions politely, reason clearly, and stay safe.",
                visualCaption = "Coaching turns raw text helpful",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "3. Connecting Real Tools",
                narration = "Finally, linking memory, search, and software tools transforms a lone thinker into a dependable digital partner.",
                visualCaption = "Tools unlock real-world action",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_3b1b_attention",
        title = "Visual Guide to the Attention Mechanism",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Deep Dive",
        category = VideoCategory.DEEP,
        summary = "See how a model spotlights the exact words that unlock a sentence's true meaning.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Same Word, Different Meaning",
                narration = "The word 'bank' shifts entirely between 'river bank' and 'savings bank.' Attention lets surrounding clues decide instantly.",
                visualCaption = "Neighbors shape every word's meaning",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "2. Queries, Keys & Focus",
                narration = "Each token quietly asks who matters most nearby, brightening the strongest links while dimming unrelated noise.",
                visualCaption = "Spotlighting vital connections",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Stacked Understanding",
                narration = "Dozens of attention heads work in harmony—one tracking grammar, another tone, another who did what to whom.",
                visualCaption = "Many lenses working together",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_prompt_craft",
        title = "Prompt Engineering Step by Step",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Core Guide",
        category = VideoCategory.ARABIC,
        summary = "A calm four-part blueprint for getting crisp, useful replies from your very first message.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Set Role & Goal",
                narration = "Open by naming the perspective you want and the single clear outcome you need finished today.",
                visualCaption = "Role + goal anchors the reply",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Add Real Context",
                narration = "Share constraints like audience, budget, or tone so advice fits your life instead of sounding generic.",
                visualCaption = "Context cuts out fluff",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Shape the Format",
                narration = "Ask for a short email, three bullet checks, or a crisp table—format guides readability effortlessly.",
                visualCaption = "Format delivers ready drafts",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_ai_agents_story",
        title = "AI Agents: From Chat to Action",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Core Guide",
        category = VideoCategory.ARABIC,
        summary = "Follow how agents plan multi-step tasks, use software tools, and pause for human approval.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Breaking Down a Goal",
                narration = "Rather than stopping at one reply, an agent maps a clear sequence of small manageable steps.",
                visualCaption = "Plan before taking action",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "2. Calling Real Tools",
                narration = "It reaches out to calendars, search, or spreadsheets to gather real numbers instead of guessing.",
                visualCaption = "Live tools keep facts exact",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Human Sign-Off",
                narration = "Smart workflows pause before sending payments or emails, keeping final control securely in your hands.",
                visualCaption = "You always hold the final yes",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_rag_explained",
        title = "Stopping Made-Up Facts With RAG",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Visual",
        category = VideoCategory.VISUAL,
        summary = "See how retrieval-augmented generation anchors answers inside your own trusted documents.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Search Your Library First",
                narration = "When a question arrives, the app instantly pulls matching snippets from your verified PDFs or handbook.",
                visualCaption = "Retrieve facts before speaking",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "2. Hand Over the Evidence",
                narration = "Those exact quotes travel alongside your question, narrowing the model's job to clear synthesis.",
                visualCaption = "Grounded inside real passages",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Cited & Up to Date",
                narration = "Swap in new files tomorrow and answers update immediately—no costly retraining needed.",
                visualCaption = "Fresh facts, clear citations",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_diffusion_images",
        title = "How AI Paints Images From Words",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Visual",
        category = VideoCategory.VISUAL,
        summary = "Step inside diffusion models as random static gradually crystallizes into vivid artwork.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Starting From Pure Noise",
                narration = "Diffusion models begin with a canvas of random static, much like snow on a classic television.",
                visualCaption = "Every image starts as noise",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Guided by Your Words",
                narration = "Over dozens of tiny passes, your prompt steers what noise gets smoothed away into light, form, and color.",
                visualCaption = "Words sculpt light and shape",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Lighting Beats Buzzwords",
                narration = "Specific cues about camera angle, golden hour light, and texture bring scenes alive with remarkable clarity.",
                visualCaption = "Direct it like a photographer",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_ai_privacy_safety",
        title = "Privacy & Safety Guide for Everyday AI",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Deep Dive",
        category = VideoCategory.DEEP,
        summary = "Simple, reassuring habits that protect sensitive details while you learn and build confidently.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Guard Sensitive Secrets",
                narration = "Never paste passwords, IDs, or confidential client records into public chat windows.",
                visualCaption = "Keep private data private",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Pause on Viral Media",
                narration = "If a dramatic voice note or image sparks panic, verify directly through a trusted second channel.",
                visualCaption = "Verify before sharing or acting",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Stay Accountable",
                narration = "AI drafts rapidly; your careful review guarantees fairness, accuracy, and real integrity.",
                visualCaption = "Human review completes the work",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_what_to_build",
        title = "What Can You Build With AI? 5 Real Projects",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Five approachable projects solo beginners launch today without massive budgets or big teams.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Clean Local Websites",
                narration = "Craft modern landing pages for cafés, tutors, or repair shops that never had a crisp web presence.",
                visualCaption = "Fast value for local businesses",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Focused Mini-Apps",
                narration = "Turn one repetitive niche chore into a neat pocket tool—like habit trackers or quote calculators.",
                visualCaption = "Small tools solve real pains",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Smart Workflows & Guides",
                narration = "Pair templates, summaries, and light automation to save busy teams hours every single week.",
                visualCaption = "Time saved creates real value",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_ai_freelance_income",
        title = "Turning AI Skills Into Freelance Income",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Package tangible outcomes clients understand and care about—instead of selling jargon.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Sell Results, Not Tools",
                narration = "Clients don't care which model you opened. They value faster turnarounds, clean design, and extra leads.",
                visualCaption = "Outcomes win every client",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Show Two Crisp Demos",
                narration = "Build a pair of real sample pages or automations before pitching so people trust your craft instantly.",
                visualCaption = "Proof beats long promises",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Communicate Warmly",
                narration = "Clear updates, honest timelines, and thoughtful polishing make clients return again and again.",
                visualCaption = "Reliability builds referrals",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_build_ai_apps",
        title = "Building & Publishing Simple AI Apps",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Go from one clear pain point to a friendly mobile or web tool people happily keep using.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. One Core Job",
                narration = "The cleanest apps nail one single workflow instead of burying users under thirty half-finished tabs.",
                visualCaption = "Focus creates delight",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Hide the Prompting",
                narration = "Replace intimidating blank boxes with smart buttons, preset examples, and instant previews.",
                visualCaption = "Effortless UI hides complexity",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "3. Polish & Ship",
                narration = "Test every screen on a real phone, fix rough edges quickly, and gather honest feedback from early users.",
                visualCaption = "Ship small, improve fast",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_digital_products_ai",
        title = "Creating Digital Products & Niche Guides",
        creator = "AI Mastery Narration",
        durationLabel = "3 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Build thoughtfully curated kits, templates, and handbooks once so they keep helping readers over time.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Pick a Proven Niche",
                narration = "Start inside a topic you already practice—teaching, design, fitness, or small-shop bookkeeping.",
                visualCaption = "Lived experience adds depth",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "2. Curate & Simplify",
                narration = "Use AI to draft and structure quickly, then trim fluff ruthlessly until every page earns its spot.",
                visualCaption = "Curation is your real edge",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "3. Update With Feedback",
                narration = "Listen to the first ten questions buyers ask and fold crisp answers straight into version two.",
                visualCaption = "Buyers show you what to add",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_ai_client_roadmap",
        title = "4-Step Plan to Your First AI Income",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "A calm, repeatable four-step sequence from picking a niche to landing your first happy customer.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Spot One Friction Point",
                narration = "Listen for tasks local shops or friends complain about weekly—slow quotes, messy pages, or repetitive replies.",
                visualCaption = "Pain points reveal opportunities",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Craft a Tiny Sample",
                narration = "Build a working preview tailored to that exact problem in a single focused afternoon.",
                visualCaption = "Show, don't just tell",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Share With 10 People",
                narration = "Send a short, polite note showing how your sample saves real time—no pushy sales scripts needed.",
                visualCaption = "Thoughtful outreach opens doors",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "4. Deliver & Ask for Feedback",
                narration = "Over-deliver on clarity for your first client, then turn their honest testimonial into steady momentum.",
                visualCaption = "Great service compounds trust",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_build_websites_ai",
        title = "How to Build & Sell Websites With AI",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Plan crisp layouts, draft clear copy, verify mobile polish, and hand over sites clients proudly share.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Structure Before Design",
                narration = "Start with one clear goal per page: who it serves, what problem it solves, and one unmistakable contact button.",
                visualCaption = "Clarity drives every conversion",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Draft Real Copy",
                narration = "Shape headlines around customer benefits rather than empty slogans, keeping paragraphs airy and scannable.",
                visualCaption = "Simple copy builds trust",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Test on Mobile First",
                narration = "Most visitors browse on phones. Verify spacing, button sizes, and load speed on smaller screens first.",
                visualCaption = "Mobile polish sets you apart",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "4. Offer Gentle Maintenance",
                narration = "A small monthly care plan for updates and backups turns one-off builds into steady recurring revenue.",
                visualCaption = "Ongoing care sustains growth",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_build_mobile_apps_ai",
        title = "Building Mobile & Web Apps Step by Step",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "From sketching the first screen to testing flows and shipping a reliable product.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Sketch the Main Flow",
                narration = "Draw three rough boxes on paper showing what happens when someone opens the app and completes one task.",
                visualCaption = "Paper sketches save hours",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Build One Slice at a Time",
                narration = "Finish one screen completely before jumping to the next—steady slices keep bugs small and morale high.",
                visualCaption = "Small milestones build momentum",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Handle Edge Cases Kindly",
                narration = "Plan clean loading spinners, empty states, and helpful messages when internet drops.",
                visualCaption = "Polish lives in edge cases",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "4. Watch Real Users Try It",
                narration = "Watching one friend tap silently through your app reveals more than ten hours of guessing.",
                visualCaption = "Real tests guide version two",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_essential_ai_tools",
        title = "Essential Toolkit for Building Sites & Apps",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Organize your workflow into four clean roles—planning, building, visuals, and hosting.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Planning & Copy Partner",
                narration = "Use a fast chat model to outline screens, sharpen headlines, and challenge confusing user flows.",
                visualCaption = "Think clearly before building",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            ),
            VideoScene(
                sceneTitle = "2. Coding & Layout Assistant",
                narration = "Modern AI coding workspaces turn clean specs into working prototypes you inspect and refine calmly.",
                visualCaption = "Prototype ideas in hours",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "3. Custom Visuals & Icons",
                narration = "Generate cohesive illustrations and matching palettes so your project feels intentional from day one.",
                visualCaption = "Cohesive style earns trust",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "4. Simple Hosting & Analytics",
                narration = "Pick reliable, low-maintenance hosting so you spend time improving value instead of chasing servers.",
                visualCaption = "Simple stacks stay healthy",
                stageType = VisualStageType.AGENT_PIPELINE
            )
        )
    ),
    AiVideoLesson(
        id = "vid_no_code_automation_tools",
        title = "Building AI Automations for Small Teams",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Connect forms, summaries, and polite follow-ups so routine busywork runs smoothly behind the scenes.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Map the Repetitive Loop",
                narration = "Spot copy-paste chores a team repeats daily—like summarizing inquiries or updating spreadsheets.",
                visualCaption = "Find costly copy-paste loops",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "2. Keep Workflows Tiny",
                narration = "A reliable three-step automation beats a fragile twenty-step maze every single day.",
                visualCaption = "Simple flows rarely break",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "3. Add a Safety Review",
                narration = "Save outgoing drafts for a quick human glance whenever tone or accuracy matters.",
                visualCaption = "Human eyes protect quality",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "4. Document It Cleanly",
                narration = "Leave a one-page guide showing how the flow works so clients feel confident and supported.",
                visualCaption = "Clarity makes handovers smooth",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_monetize_websites_apps",
        title = "Four Practical Ways to Monetize AI Projects",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Compare client services, subscriptions, one-time digital kits, and helpful freemium utilities.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Client Builds & Retainers",
                narration = "The fastest path to first revenue: solve a specific problem for one business and support it monthly.",
                visualCaption = "Fastest start: real client value",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "2. One-Time Digital Kits",
                narration = "Charge a fair single fee for templates, guides, or offline utilities buyers keep forever.",
                visualCaption = "Simple, transparent one-time value",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Focused Subscriptions",
                narration = "When your tool delivers ongoing fresh help every week, modest recurring plans keep it sustainable.",
                visualCaption = "Ongoing value earns renewals",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "4. Try Before Buying",
                narration = "Give newcomers a genuinely useful free core so trust builds naturally before they upgrade.",
                visualCaption = "Generosity earns lasting loyalty",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    ),
    AiVideoLesson(
        id = "vid_launch_first_project",
        title = "Two-Week Launch Plan: Idea to First Users",
        creator = "AI Mastery Narration",
        durationLabel = "4 scenes · Visual & Voice",
        languageBadge = "Build & Earn",
        category = VideoCategory.BUILD_AND_EARN,
        summary = "Follow a realistic 14-day schedule that ships a clean first version and puts it in real hands.",
        scenes = listOf(
            VideoScene(
                sceneTitle = "1. Days 1–3: Clear Scope & V1",
                narration = "Write down one sentence defining who you help and build the smallest working screen right away.",
                visualCaption = "Days 1–3: clear idea & first build",
                stageType = VisualStageType.NEURAL_NODES
            ),
            VideoScene(
                sceneTitle = "2. Days 4–7: Test & Simplify",
                narration = "Tap every button on your phone, fix rough spots calmly, and remove anything that distracts from the main goal.",
                visualCaption = "Week 1: clean, dependable core",
                stageType = VisualStageType.TOKEN_FLOW
            ),
            VideoScene(
                sceneTitle = "3. Week 2: Share a Short Demo",
                narration = "Publish your page or prototype, record a one-minute walkthrough, and share it with ten people who truly need it.",
                visualCaption = "Week 2: launch & honest outreach",
                stageType = VisualStageType.AGENT_PIPELINE
            ),
            VideoScene(
                sceneTitle = "4. Keep Refining With Users",
                narration = "Your first few users always reveal the smartest next feature. Listen warmly, polish steadily, and enjoy the momentum.",
                visualCaption = "Feedback turns sparks into products",
                stageType = VisualStageType.PROMPT_TO_ANSWER
            )
        )
    )
)
