package com.example.data

internal fun advancedModules(): List<CourseModule> = listOf(
    CourseModule(
        number = 5,
        title = "Real Impact in Study & Work",
        description = "Use AI to learn faster, communicate clearly, serve customers better, and unlock visual creativity.",
        lessons = listOf(
            Lesson(
                id = "l9_ai_for_learning",
                moduleNumber = 5,
                moduleTitle = "Real Impact in Study & Work",
                orderInModule = 1,
                title = "The Patient Tutor: Learning Without Shortcuts",
                subtitle = "How to ask for intuition, practice quizzes, and hints instead of copying answers",
                durationMinutes = 4,
                levelLabel = "For Learners",
                simpleExplanation = listOf(
                    "Using AI to copy homework feels fast today and leaves you stuck tomorrow. Using it as a patient personal tutor flips that outcome completely.",
                    "Try prompts like: 'Guide me toward solving this step by step with one hint at a time—don't give me the final answer yet.' Or: 'Quiz me on this chapter with three tricky questions and explain my mistakes kindly.'",
                    "The magic of an AI tutor is infinite patience: you can ask the same concept five different ways until it genuinely clicks."
                ),
                everydayAnalogy = "A coach who carries your weights teaches your muscles nothing. A coach who spots your form and pushes you gently builds lasting strength.",
                keyTakeaways = listOf(
                    "Ask for hints, analogies, and feedback—not finished assignments.",
                    "Turn study notes into short active-recall quizzes to lock in memory.",
                    "Explaining a concept back to AI quickly reveals any weak spots."
                ),
                examplePrompt = "Act as a patient tutor helping me learn compound interest. Start with a quick real-world analogy, then ask me one easy practice question.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q9_1",
                        question = "Which habit makes AI a great study partner instead of a crutch?",
                        options = listOf(
                            "Having it write your entire assignment untouched",
                            "Asking for step-by-step hints, analogies, and quick self-check quizzes",
                            "Skipping reading the topic altogether"
                        ),
                        correctIndex = 1,
                        explanation = "Active questioning and practice build durable understanding."
                    )
                )
            ),
            Lesson(
                id = "l10_ai_for_business",
                moduleNumber = 5,
                moduleTitle = "Real Impact in Study & Work",
                orderInModule = 2,
                title = "AI for Everyday Business & Projects",
                subtitle = "Sharper offers, warmer customer replies, and faster planning for small teams",
                durationMinutes = 5,
                levelLabel = "Business",
                simpleExplanation = listOf(
                    "Small businesses rarely struggle from lack of care—they struggle from wearing ten hats at once. AI helps clear the repetitive writing and brainstorming so owners can spend more energy serving customers.",
                    "Use it to polish product descriptions, turn blunt notes into gracious customer support replies, brainstorm seasonal promotions, or spot patterns in customer feedback.",
                    "Keep your brand voice warm and genuine: share two short lines describing how you talk to customers so the drafts sound like you, not a generic brochure."
                ),
                everydayAnalogy = "Like adding a reliable organizer behind the counter who preps clean drafts and neatly sorts requests while you welcome every guest personally.",
                keyTakeaways = listOf(
                    "Clear writing and quick customer responses turn browsers into loyal buyers.",
                    "Share a sample of your real voice so drafts sound authentic.",
                    "Automate routine paperwork so you stay focused on human relationships."
                ),
                examplePrompt = "Help me draft a warm, honest reply to a customer whose handmade order arrived one day late, offering a small thank-you discount on their next visit.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q10_1",
                        question = "How do you keep AI-drafted customer messages sounding authentic?",
                        options = listOf(
                            "Make them as long and formal as possible",
                            "Provide context and a quick example of your natural brand tone",
                            "Send drafts without ever reading them"
                        ),
                        correctIndex = 1,
                        explanation = "Voice examples and personal review preserve real human warmth."
                    )
                )
            ),
            Lesson(
                id = "l11_image_video_ai",
                moduleNumber = 5,
                moduleTitle = "Real Impact in Study & Work",
                orderInModule = 3,
                title = "Painting With Words: Image & Video AI",
                subtitle = "How diffusion models turn noisy static into sharp visual concepts",
                durationMinutes = 4,
                levelLabel = "Creative",
                simpleExplanation = listOf(
                    "Image generators don't clip stickers from a giant collage. Models known as diffusion networks start from pure random snow—like static on an old TV—and gently sculpt away noise step by step until a crisp image matches your words.",
                    "Writing strong visual prompts feels like directing a photographer: describe the main subject, setting, lighting mood, camera angle, and style instead of piling on buzzwords.",
                    "Use generated visuals thoughtfully for storyboards, mockups, blog covers, and creative exploration—and stay transparent when an image is synthetic."
                ),
                everydayAnalogy = "Picture a sculptor looking at a rough block of marble and slowly brushing away dust until the exact figure emerges under soft morning light.",
                keyTakeaways = listOf(
                    "Diffusion models refine random noise into structured imagery guided by your prompt.",
                    "Clear lighting, framing, and mood cues dramatically improve visual results.",
                    "Label realistic AI visuals openly to maintain audience trust."
                ),
                examplePrompt = "Write three vivid, photographer-style image prompts for a cozy neighborhood coffee shop opening banner during golden hour.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q11_1",
                        question = "What improves an AI image prompt the most?",
                        options = listOf(
                            "Repeating the word 'cool' ten times",
                            "Describing subject, lighting, framing, and visual mood clearly",
                            "Writing only one vague noun"
                        ),
                        correctIndex = 1,
                        explanation = "Specific visual direction helps the model compose a cohesive scene."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 6,
        title = "Craft & Precision Techniques",
        description = "Step up from casual user to confident builder with examples, creativity dials, and smart workflows.",
        lessons = listOf(
            Lesson(
                id = "l12_pro_prompt_systems",
                moduleNumber = 6,
                moduleTitle = "Craft & Precision Techniques",
                orderInModule = 1,
                title = "Pro Prompting: Few-Shot & Structured Steps",
                subtitle = "Showing two quick examples beats writing pages of abstract rules",
                durationMinutes = 5,
                levelLabel = "Pro Craft",
                simpleExplanation = listOf(
                    "When you need consistent formatting or tone across dozens of tasks, rules alone sometimes drift. Few-shot prompting solves that effortlessly: include two or three tiny before-and-after examples right inside your prompt.",
                    "Models are extraordinary pattern matchers. Seeing two clean samples instantly anchors rhythm, length, vocabulary, and structure far tighter than abstract instructions.",
                    "Pair examples with a quick request to think step by step on complex decisions, and you unlock remarkably steady output."
                ),
                everydayAnalogy = "Showing a new apprentice two finished wooden joints communicates exact craftsmanship faster than reading them a ten-page manual.",
                keyTakeaways = listOf(
                    "Two concrete examples anchor style and format better than long rules.",
                    "Reusable prompt templates save hours on recurring weekly tasks.",
                    "Combine structure with clear evaluation checks for consistent quality."
                ),
                examplePrompt = "Show me a neat reusable few-shot prompt that turns messy product notes into clean 2-line storefront descriptions.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q12_1",
                        question = "What is 'few-shot prompting'?",
                        options = listOf(
                            "Asking the model the same thing with zero context",
                            "Giving 2–3 short examples of desired input/output before your real request",
                            "Closing the chat after three seconds"
                        ),
                        correctIndex = 1,
                        explanation = "Small concrete examples lock in pattern, tone, and structure reliably."
                    )
                )
            ),
            Lesson(
                id = "l13_pro_eval_temperature",
                moduleNumber = 6,
                moduleTitle = "Craft & Precision Techniques",
                orderInModule = 2,
                title = "Temperature: Balancing Precision & Creativity",
                subtitle = "Knowing when you want rock-solid repeatability versus fresh brainstorming",
                durationMinutes = 4,
                levelLabel = "Pro Craft",
                simpleExplanation = listOf(
                    "Temperature is the creativity dial inside language models. A low setting makes the model choose the safest, most predictable words—ideal for extracting invoice fields, summarizing contracts, or writing clean code.",
                    "A higher setting widens the pool of candidate words, sparking fresher metaphors, punchier headlines, and surprising angles for brainstorming.",
                    "Great builders adjust mindset to match the task: strict and reproducible for facts and workflows, playful and exploratory for naming and storytelling."
                ),
                everydayAnalogy = "Low temperature is a precise architect's ruler. High temperature is a wide paintbrush during the first sketch on canvas.",
                keyTakeaways = listOf(
                    "Use low temperature for accuracy, data extraction, and repeatable tasks.",
                    "Use higher temperature for brainstorming, slogans, and creative variation.",
                    "Always test prompts on several real cases before trusting them widely."
                ),
                examplePrompt = "Give me three tasks that benefit from low temperature (strict precision) and three where high temperature shines.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q13_1",
                        question = "When is a low temperature setting the best choice?",
                        options = listOf(
                            "Writing wild sci-fi poetry",
                            "Extracting exact dates and totals from an invoice reliably",
                            "Brainstorming quirky band names"
                        ),
                        correctIndex = 1,
                        explanation = "Lower randomness delivers steady, dependable results for factual extraction."
                    )
                )
            ),
            Lesson(
                id = "l14_pro_building_solutions",
                moduleNumber = 6,
                moduleTitle = "Craft & Precision Techniques",
                orderInModule = 3,
                title = "Anatomy of a Smart AI App",
                subtitle = "How real products combine prompts, context, tools, and clean design",
                durationMinutes = 5,
                levelLabel = "Builder View",
                simpleExplanation = listOf(
                    "Behind every polished AI app sits a surprisingly approachable trio: a clear system instruction defining its role, clean context from the user or trusted files, and a friendly interface that turns responses into something useful.",
                    "Instead of forcing users to invent perfect prompts from scratch, great apps hide the prompt engineering behind simple buttons, forms, and visual workflows.",
                    "Once you spot that blueprint, you stop feeling like a passive spectator and start recognizing small problems in your own field you could solve cleanly."
                ),
                everydayAnalogy = "A great coffee maker hides water temperature and pressure science behind a single clean morning button.",
                keyTakeaways = listOf(
                    "Most useful AI apps solve one small workflow remarkably well.",
                    "System instructions + context + clear UI beat a blank chat box for specific jobs.",
                    "Focus on user trust, speed, and clear fallback states from day one."
                ),
                examplePrompt = "Break down how a simple AI recipe helper app works behind the scenes in plain English—system prompt, inputs, and interface.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q14_1",
                        question = "Why do dedicated AI apps often beat blank chat boxes for specific tasks?",
                        options = listOf(
                            "They use brighter screen colors",
                            "They package context, smart defaults, and tailored UI around one clear workflow",
                            "They remove all user interaction"
                        ),
                        correctIndex = 1,
                        explanation = "Thoughtful UX turns raw AI capability into an effortless daily tool."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 7,
        title = "From Idea to Sustainable Project",
        description = "Turn practical AI skills into helpful services, lightweight tools, and real income.",
        lessons = listOf(
            Lesson(
                id = "l15_what_you_can_build",
                moduleNumber = 7,
                moduleTitle = "From Idea to Sustainable Project",
                orderInModule = 1,
                title = "What You Can Build With AI Today",
                subtitle = "Real, achievable ideas for solo creators without a massive budget",
                durationMinutes = 4,
                levelLabel = "Build & Earn",
                simpleExplanation = listOf(
                    "You don't need to invent the next giant foundation model to build something valuable. The biggest practical opportunities live in solving modest, specific headaches for real people.",
                    "Solo creators today launch clean websites for local businesses, build focused study or productivity mini-apps, automate tedious spreadsheet work, and craft sharp educational kits—all in days instead of months.",
                    "Pick one niche you already understand—a trade, hobby, or local community—because real-world taste beats flashy tech tricks every time."
                ),
                everydayAnalogy = "You don't need to build the power plant to earn a living—opening a cozy, well-lit bakery that uses electricity reliably serves people right away.",
                keyTakeaways = listOf(
                    "Small, specific tools beat broad 'do-everything' platforms for solo builders.",
                    "Combine AI speed with real knowledge of a niche you already care about.",
                    "Ship a tiny working prototype fast and learn from real feedback."
                ),
                examplePrompt = "Suggest four realistic weekend AI projects tailored to someone who loves local restaurants or home fitness.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q15_1",
                        question = "Which project idea usually succeeds fastest for a solo beginner?",
                        options = listOf(
                            "Rebuilding a giant competing search engine from scratch",
                            "Solving one clear, specific problem for a niche audience you understand",
                            "Waiting two years until perfection before talking to anyone"
                        ),
                        correctIndex = 1,
                        explanation = "Narrow focus lets you build quickly, serve deeply, and earn trust early."
                    )
                )
            ),
            Lesson(
                id = "l16_freelancing_services",
                moduleNumber = 7,
                moduleTitle = "From Idea to Sustainable Project",
                orderInModule = 2,
                title = "Offering Practical AI Freelance Services",
                subtitle = "Packaging outcomes clients understand—faster sites, cleaner workflows, better copy",
                durationMinutes = 5,
                levelLabel = "Build & Earn",
                simpleExplanation = listOf(
                    "Clients rarely buy 'prompt engineering'—they buy saved hours, sharper websites, cleaner customer replies, and organized workflows.",
                    "Use AI to speed up your craft while bringing human reliability, taste, and communication. A small business owner happily pays for a tidy booking page or automated lead summary that just works.",
                    "Start by building two sample demos for real niches you admire so prospects can see tangible results before hiring you."
                ),
                everydayAnalogy = "Homeowners don't pay for the carpenter's drill—they pay for a sturdy, level shelf hung neatly on their wall.",
                keyTakeaways = listOf(
                    "Pitch tangible outcomes and saved time, not buzzwords.",
                    "Two crisp demo projects build far more trust than a long résumé.",
                    "Human judgment and dependable communication remain your strongest edge."
                ),
                examplePrompt = "Help me write a short, friendly outreach message offering a free 1-page website mockup to a local dental clinic or café.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q16_1",
                        question = "What do freelance clients actually pay for?",
                        options = listOf(
                            "How many AI buzzwords appear in your pitch",
                            "Clear, reliable outcomes that save them time or earn more business",
                            "How long your prompt is"
                        ),
                        correctIndex = 1,
                        explanation = "Results and trust always win over technical jargon."
                    )
                )
            ),
            Lesson(
                id = "l17_digital_products_apps",
                moduleNumber = 7,
                moduleTitle = "From Idea to Sustainable Project",
                orderInModule = 3,
                title = "Digital Products: Build Once, Help Many",
                subtitle = "Templates, micro-apps, and focused guides that compound over time",
                durationMinutes = 4,
                levelLabel = "Build & Earn",
                simpleExplanation = listOf(
                    "Unlike hourly client work, a digital asset—such as a thoughtfully designed template kit, pocket utility app, or crisp field guide—can help hundreds of people from the same core effort.",
                    "AI shortens drafting, prototyping, and visual polish dramatically, yet the real magic stays yours: curating what actually works and removing clutter.",
                    "Launch small, listen closely to early buyers, and sharpen the product based on questions they genuinely ask."
                ),
                everydayAnalogy = "Trading hours is baking one custom cake per order; a digital product is publishing a tested recipe book that brings joy to kitchens everywhere.",
                keyTakeaways = listOf(
                    "Digital products decouple your income from selling hours directly.",
                    "Tight curation and clear instructions make people recommend your work.",
                    "Version 1 only needs to solve one problem cleanly."
                ),
                examplePrompt = "Outline three simple, high-value digital products a busy teacher or designer could build in a weekend.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q17_1",
                        question = "What makes a digital product truly stand out when anyone can generate text?",
                        options = listOf(
                            "Making it as long as possible",
                            "Real-world testing, clean curation, and saving buyers genuine effort",
                            "Using fancy fonts exclusively"
                        ),
                        correctIndex = 1,
                        explanation = "Taste, clarity, and proven utility remain scarce and valuable."
                    )
                )
            ),
            Lesson(
                id = "l18_monetization_roadmap",
                moduleNumber = 7,
                moduleTitle = "From Idea to Sustainable Project",
                orderInModule = 4,
                title = "Your 30-Day Builder Roadmap",
                subtitle = "Four calm weekly steps from curiosity to your first shipped project",
                durationMinutes = 5,
                levelLabel = "Action Plan",
                simpleExplanation = listOf(
                    "Week one: observe real friction in your daily work or community and jot down three repetitive headaches worth simplifying. Week two: craft a tiny working prototype or sample demo.",
                    "Week three: share it openly with five to ten real people who face that problem—listen closely to what confuses them instead of defending every feature.",
                    "Week four: trim the clutter, polish the sharpest value, and invite your first paying pilot or early adopters. Momentum compounds once something real leaves your laptop."
                ),
                everydayAnalogy = "Crossing a river isn't one heroic leap—it's four steady stepping stones placed close enough to walk across calmly.",
                keyTakeaways = listOf(
                    "Action beats endless watching of tutorials.",
                    "Real user feedback in week three saves months of guessing.",
                    "Small shipped milestones build genuine confidence fast."
                ),
                examplePrompt = "Turn the 30-day builder roadmap into a gentle 20-minute daily checklist tailored for a beginner with a full-time job.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q18_1",
                        question = "What is the smartest goal for week three of your first project?",
                        options = listOf(
                            "Keeping it secret until it has 50 features",
                            "Putting a simple version in front of a few real users and listening closely",
                            "Buying an expensive logo before testing the idea"
                        ),
                        correctIndex = 1,
                        explanation = "Early honest feedback steers your effort toward what people actually value."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 8,
        title = "Real-World Success Stories: What They Built & How They Succeeded",
        description = "Practical, grounded examples of what solo founders, small shops, students, and employees actually built with AI—and how they succeeded step by step.",
        lessons = listOf(
            Lesson(
                id = "l19_solo_founders_story",
                moduleNumber = 8,
                moduleTitle = "Real-World Success Stories: What They Built & How They Succeeded",
                orderInModule = 1,
                title = "Solo Founders: From Everyday Friction to First Tool",
                subtitle = "Invoice-sorting tools, review flashcards, booking pages, and price quotes built with a simple 4-step loop",
                durationMinutes = 5,
                levelLabel = "Case Study",
                simpleExplanation = listOf(
                    "Instead of chasing massive platforms or flashy trends, practical solo founders start with one repetitive headache they see up close. Using AI to speed up drafting, structuring, and prototyping, they build small, dependable tools such as invoice-sorting utilities that group receipts automatically, interactive review flashcards for niche exams, clean single-page booking sites for local services, and instant price-quote estimators.",
                    "What makes these solo builders succeed is not a secret prompt or a big budget—it is a calm, repeatable workflow: spot a concrete problem, build a tiny working first version (V1), test it directly with 10 real users, then refine the confusing parts and offer it for sale.",
                    "Every small improvement guided by those first 10 people removes guesswork and turns a rough weekend draft into a tool people genuinely rely on and recommend."
                ),
                everydayAnalogy = "It is like opening a small neighborhood repair bench that fixes one annoying problem cleanly—earning trust from the first ten neighbors before expanding to the next block.",
                keyTakeaways = listOf(
                    "Concrete builds that work: invoice-sorting tools, review flashcards, booking pages, and price quotes.",
                    "Proven path: Problem → First Version (V1) → Test With 10 Users → Refine & Sell.",
                    "Honest feedback from 10 real users beats months of guessing alone."
                ),
                examplePrompt = "I want to build a small AI-assisted tool as a solo founder (for example: an invoice sorter, flashcard builder, booking page, or quote estimator). Walk me through the exact steps from picking the problem to creating V1 and testing it with my first 10 users.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q19_1",
                        question = "What step-by-step path helps solo founders turn a small AI tool into a real product?",
                        options = listOf(
                            "Build 30 features in secret for a year before showing anyone",
                            "Problem → First Version (V1) → Test With 10 Users → Refine & Sell",
                            "Copy a giant platform and spend heavily on ads on day one"
                        ),
                        correctIndex = 1,
                        explanation = "Validating a tiny V1 with 10 real users keeps effort grounded in what people actually use and pay for."
                    )
                )
            ),
            Lesson(
                id = "l20_small_business_story",
                moduleNumber = 8,
                moduleTitle = "Real-World Success Stories: What They Built & How They Succeeded",
                orderInModule = 2,
                title = "Small Shops & Craft Owners: Practical Wins",
                subtitle = "Building a product description catalog, quick-reply bank, content calendar, and weekly sales summary",
                durationMinutes = 5,
                levelLabel = "Case Study",
                simpleExplanation = listOf(
                    "Local shops, workshops, and independent makers rarely need complicated software. What actually helps them save hours and serve buyers better are four simple assets built with AI: a clean product description catalog that highlights benefits clearly, a quick-reply bank for recurring customer questions, a realistic monthly content calendar for social posts, and a concise weekly sales summary highlighting top sellers and slow items.",
                    "Step by step, they succeed by starting with one bottleneck—like answering the same shipping and sizing questions every afternoon—drafting clear templates with AI, checking every price and policy detail manually, and reusing those refined assets week after week.",
                    "Regaining a few quiet hours each week lets owners focus on product quality, warmer customer care, and thoughtful follow-up."
                ),
                everydayAnalogy = "A neat set of labeled workshop drawers doesn't change the craftsperson's skill—it simply keeps the right tool within reach so every order goes out smoother and faster.",
                keyTakeaways = listOf(
                    "Four high-impact shop assets: product catalog copy, quick-reply bank, content calendar, and sales summary.",
                    "Start with one recurring bottleneck, verify all facts and prices, and turn drafts into reusable templates.",
                    "Small weekly time savings compound into steadier service and clearer decisions."
                ),
                examplePrompt = "I run a small shop or craft business. Help me create a simple starter kit containing: 3 product description templates, 5 polite quick replies for common customer questions, and a 2-week content calendar.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q20_1",
                        question = "Which practical combination of AI assets helps a small shop owner right away?",
                        options = listOf(
                            "A product description catalog, quick-reply bank, content calendar, and weekly sales summary",
                            "Buying expensive custom server hardware before organizing daily work",
                            "Sending unedited automated messages without checking prices or policies"
                        ),
                        correctIndex = 0,
                        explanation = "Simple, reusable communication and planning assets save hours every week while keeping quality high."
                    )
                )
            ),
            Lesson(
                id = "l21_career_shift_learners",
                moduleNumber = 8,
                moduleTitle = "Real-World Success Stories: What They Built & How They Succeeded",
                orderInModule = 3,
                title = "Students & Employees: Turning Learning Into Opportunity",
                subtitle = "Building a focused résumé, hands-on portfolio, daily language routine, and mock interview practice",
                durationMinutes = 5,
                levelLabel = "Case Study",
                simpleExplanation = listOf(
                    "Students and professionals who stand out don't rely on copying homework or spamming generic cover letters. Instead, they use AI to build four tangible career assets: a tailored, clear résumé aligned with each role, a practical portfolio showcasing small finished projects, a short daily language-practice routine, and realistic mock interviews with candid feedback on weak answers.",
                    "Step by step, they paste the job description alongside their real experience, ask AI to highlight gaps honestly, practice explaining their own projects out loud, and keep every final claim 100% truthful and personal.",
                    "That steady preparation builds real confidence—because when an interview starts, they actually know the work behind every line."
                ),
                everydayAnalogy = "A sparring partner helps a boxer sharpen timing and footwork before match night—yet the athlete still steps into the ring prepared on their own strength.",
                keyTakeaways = listOf(
                    "Four career builders: focused résumé, hands-on portfolio, daily language practice, and mock interviews.",
                    "Always keep facts truthful and personalize drafts in your own voice.",
                    "Practicing aloud with constructive critique builds calm interview confidence."
                ),
                examplePrompt = "Act as an honest hiring manager. I'm applying for a junior role and want to improve my résumé, pick one weekend portfolio project, and run a 3-question mock interview with feedback after each answer.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q21_1",
                        question = "What makes students and job seekers genuinely stand out using AI?",
                        options = listOf(
                            "Submitting identical unedited cover letters to hundreds of jobs",
                            "Tailoring a truthful résumé, building a hands-on portfolio, practicing language daily, and rehearsing mock interviews",
                            "Listing AI tool names without building anything concrete"
                        ),
                        correctIndex = 1,
                        explanation = "Real preparation and concrete portfolio work earn trust far faster than buzzwords."
                    )
                )
            ),
            Lesson(
                id = "l22_common_traits_of_winners",
                moduleNumber = 8,
                moduleTitle = "Real-World Success Stories: What They Built & How They Succeeded",
                orderInModule = 4,
                title = "The Unified 4-Stage Blueprint to Repeat Their Success",
                subtitle = "Four calm, repeatable stages that work for solo projects, shops, and career growth",
                durationMinutes = 5,
                levelLabel = "Blueprint",
                simpleExplanation = listOf(
                    "Put solo founders, local shop owners, and ambitious learners side by side, and the exact same four-stage map appears behind every grounded success story.",
                    "Stage 1 — Pick one clear, real friction point you actually understand. Stage 2 — Build the simplest useful first version or template with AI instead of over-engineering. Stage 3 — Test it with real people (10 users, loyal customers, or a mentor) and listen honestly to what confuses them. Stage 4 — Verify every detail, simplify, polish, and keep improving.",
                    "You don't need hype, celebrity shortcuts, or dozens of new tools each week. Picking one real task and moving calmly through all four stages creates momentum you can repeat again and again."
                ),
                everydayAnalogy = "A good compass doesn't promise instant arrival—it gives you four reliable bearings so every step moves steadily in the right direction.",
                keyTakeaways = listOf(
                    "Stage 1: Identify one concrete problem worth solving.",
                    "Stage 2: Build a small, working V1 or reusable asset.",
                    "Stage 3: Test with real users and gather honest feedback.",
                    "Stage 4: Verify facts, simplify rough edges, and refine steadily."
                ),
                examplePrompt = "Guide me through the 4-stage blueprint right now for one real task in my work, shop, or studies—help me define Stage 1, draft a tiny Stage 2 asset, and list 3 questions to test it in Stage 3.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q22_1",
                        question = "What sits at the core of the unified 4-stage blueprint across all three stories?",
                        options = listOf(
                            "Chasing every new AI headline without finishing a single project",
                            "Spotting a real problem, building a simple V1, testing with real people, and refining carefully",
                            "Promising guaranteed results before testing anything"
                        ),
                        correctIndex = 1,
                        explanation = "Clear problems, small shipped versions, honest testing, and careful verification create repeatable results."
                    )
                )
            )
        )
    )
)
