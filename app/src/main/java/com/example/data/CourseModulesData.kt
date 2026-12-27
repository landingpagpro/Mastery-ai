package com.example.data

internal fun foundationModules(): List<CourseModule> = listOf(
    CourseModule(
        number = 1,
        title = "Core Foundations: How Machines Think",
        description = "Discover the real difference between software that follows rigid rules and systems that learn from experience.",
        lessons = listOf(
            Lesson(
                id = "l1_what_is_ai",
                moduleNumber = 1,
                moduleTitle = "Core Foundations: How Machines Think",
                orderInModule = 1,
                title = "What Is AI at Its Core?",
                subtitle = "How accumulated examples turn into digital intuition that adapts to new situations",
                durationMinutes = 4,
                levelLabel = "Step One",
                simpleExplanation = listOf(
                    "For decades, computers worked like strict clerks who never left the instruction manual. If a programmer wrote a rule, the computer obeyed it word for word—and if a new situation wasn't in the manual, it froze.",
                    "Modern artificial intelligence flips that formula. Instead of writing a thousand rigid rules to describe a cat, engineers show a system hundreds of thousands of examples and let it discover the patterns of whiskers, ears, lighting, and shape on its own.",
                    "Every time a map app predicts traffic before it builds up, or your phone recognizes your face in dim evening light, you are seeing pattern learning at work rather than fixed rules."
                ),
                everydayAnalogy = "You don't teach a child to recognize an apple using geometry formulas about redness and curves. You simply show them dozens of apples in different bowls and lights until their eye naturally recognizes the pattern.",
                keyTakeaways = listOf(
                    "The heart of AI is discovering patterns from examples, not memorizing hand-coded rules.",
                    "Richer, more diverse training examples produce stronger judgment on unfamiliar cases.",
                    "AI excels at pattern recognition, without possessing human feelings or self-awareness."
                ),
                examplePrompt = "Explain the difference between traditional programming and modern AI using an everyday scene from cooking or driving, in vivid plain English.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q1_1",
                        question = "What is the key difference between traditional software and modern AI?",
                        options = listOf(
                            "Traditional software needs internet while AI does not",
                            "AI learns patterns from examples instead of relying only on rigid hand-written rules",
                            "AI only runs inside giant supercomputers"
                        ),
                        correctIndex = 1,
                        explanation = "The breakthrough is shifting from fixed instructions to learning adaptable patterns from data."
                    ),
                    QuizQuestion(
                        id = "q1_2",
                        question = "Why do labs feed diverse examples when training a model?",
                        options = listOf(
                            "So it learns resilient patterns that generalize across varied situations",
                            "Because modern phone screens are larger",
                            "To change the color theme of the app"
                        ),
                        correctIndex = 0,
                        explanation = "Variety during training builds flexibility when the model faces something brand new."
                    )
                )
            ),
            Lesson(
                id = "l2_how_llms_work",
                moduleNumber = 1,
                moduleTitle = "Core Foundations: How Machines Think",
                orderInModule = 2,
                title = "How Language Models Read & Reply",
                subtitle = "The journey from tiny text chunks to fluent answers—and why models sometimes slip",
                durationMinutes = 5,
                levelLabel = "Core Basics",
                simpleExplanation = listOf(
                    "Large language models (LLMs) have studied vast libraries of books, articles, and conversations—not to copy them verbatim, but to absorb how ideas flow across human language.",
                    "When you ask a question, the model doesn't open a filing cabinet looking for a pre-written answer. It weighs your entire context and predicts the most fitting piece of text next, weaving a coherent reply one fragment at a time.",
                    "Because it reads in small chunks called tokens and works by probability, it can occasionally write a polished sentence that sounds completely sure yet states a false fact. Researchers call that a hallucination—which is why checking key facts matters."
                ),
                everydayAnalogy = "Picture a widely read scholar who has spent decades in libraries. The moment you say, 'The sky cleared this morning, so everyone walked out to…', they instantly catch the rhythm and finish the thought naturally without memorizing your exact sentence.",
                keyTakeaways = listOf(
                    "Language models build answers chunk by chunk (tokens) guided by the full context.",
                    "They generate fresh phrasing rather than pasting from a static answer sheet.",
                    "Quickly verifying numbers, dates, and sources keeps you safe from confident mistakes."
                ),
                examplePrompt = "Explain tokens and AI hallucinations using a vivid sensory image that a 14-year-old would grasp instantly, without heavy jargon.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q2_1",
                        question = "What do researchers mean by a 'hallucination' in an AI language model?",
                        options = listOf(
                            "Your phone battery shutting down unexpectedly",
                            "The model generating an inaccurate claim wrapped in smooth, confident prose",
                            "Translating a paragraph into another language"
                        ),
                        correctIndex = 1,
                        explanation = "Because models optimize for fluent consistency, they may fill gaps with plausible fiction unless grounded in trusted sources."
                    )
                )
            ),
            Lesson(
                id = "l2b_neural_networks",
                moduleNumber = 1,
                moduleTitle = "Core Foundations: How Machines Think",
                orderInModule = 3,
                title = "Neural Networks: Learning Through Feedback",
                subtitle = "How tiny repeated corrections create systems that hear speech and recognize images",
                durationMinutes = 5,
                levelLabel = "Core Basics",
                simpleExplanation = listOf(
                    "Pioneers borrowed the metaphor of neural networks from interconnected neurons in the brain, turning it into layers of mathematical switches that pass signals from one level to the next.",
                    "At the start of training, a network guesses wildly and gets almost everything wrong. Each time, it measures the gap between its guess and the right answer, then nudges its internal weights slightly in the right direction.",
                    "Repeat that quiet cycle of guess, measure, and adjust millions of times, and the layers gradually sharpen—spotting edges first, then shapes, then whole faces or spoken words."
                ),
                everydayAnalogy = "Think of an archer practicing on a range. Her first arrow drifts wide; she adjusts her stance and aim slightly, shoots again, and over hundreds of quiet rounds her arrows settle near the bullseye.",
                keyTakeaways = listOf(
                    "Network intelligence grows through a simple loop: try, measure error, adjust slightly.",
                    "Early layers detect simple details while deeper layers assemble broader meaning.",
                    "Clean, representative training data is the biggest driver of real-world accuracy."
                ),
                examplePrompt = "Tell a short story from sports or craftsmanship that shows how a neural network adjusts its weights without using any math equations.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q2b_1",
                        question = "What actually improves a neural network's accuracy during training?",
                        options = listOf(
                            "Increasing the monitor brightness",
                            "Measuring error and gently adjusting internal weights across many rounds",
                            "Deleting all training examples before starting"
                        ),
                        correctIndex = 1,
                        explanation = "Steady, incremental weight adjustments after each mistake are the engine of deep learning."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 2,
        title = "Prompting & Talking to AI",
        description = "Move beyond search-engine keywords and learn how to collaborate with AI like a thoughtful partner.",
        lessons = listOf(
            Lesson(
                id = "l2a_how_to_talk_to_ai",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 1,
                title = "How to Start a Useful AI Conversation",
                subtitle = "The mindset shift that turns AI from a blunt search box into a sharp collaborator",
                durationMinutes = 5,
                levelLabel = "Beginner",
                simpleExplanation = listOf(
                    "Many beginners treat AI like a classic search bar—typing one word like 'marketing' or 'travel' and wondering why the reply feels flat. AI isn't digging up a list of web links; it is tailoring a direct response to your exact situation.",
                    "Speak in full, natural sentences as if briefing a knowledgeable colleague sitting across from you: share who you are, what you want to achieve, and what you already know so it skips obvious filler.",
                    "Start a fresh chat whenever you switch topics so earlier context doesn't bleed into new questions. Treat every reply as a conversation: build on what works and gently steer what misses the mark."
                ),
                everydayAnalogy = "A search engine is a library catalog that hands you book titles for a single keyword. AI is a specialist sitting across the coffee table—the clearer you explain your context and goal, the sharper the advice.",
                keyTakeaways = listOf(
                    "Write a clear sentence explaining your goal instead of dropping a single keyword.",
                    "Plain, natural language works far better than stiff robotic phrasing.",
                    "Open a new chat for each unrelated topic to keep the context crisp."
                ),
                examplePrompt = "I'm brand new to AI and want to spend 15 minutes a day using it for practical everyday tasks. Give me a calm, simple starter plan with real examples.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q2a_1",
                        question = "What is the best way to kick off a helpful conversation with AI?",
                        options = listOf(
                            "Type a single keyword like 'budget'",
                            "Describe your goal and situation clearly, as if briefing a teammate",
                            "Wait for the model to guess what you meant"
                        ),
                        correctIndex = 1,
                        explanation = "Clear intent and context immediately turn generic filler into focused help."
                    ),
                    QuizQuestion(
                        id = "q2a_2",
                        question = "When should you open a new chat thread?",
                        options = listOf(
                            "When switching to a completely new topic",
                            "After every single sentence on the same project",
                            "Never—keep everything in one thread forever"
                        ),
                        correctIndex = 0,
                        explanation = "Separate threads prevent old assumptions from muddying your next task."
                    )
                )
            ),
            Lesson(
                id = "l3_prompting",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 2,
                title = "Prompt Craft: Half the Answer Is the Question",
                subtitle = "Four simple building blocks that turn vague drafts into ready-to-use results",
                durationMinutes = 5,
                levelLabel = "Practical",
                simpleExplanation = listOf(
                    "When you ask something broad like 'Write me a plan,' the model has to guess your audience, tone, budget, and timeline—so it delivers bland advice meant for nobody in particular.",
                    "Strong prompts combine four natural ingredients: the role or perspective you want, the exact goal, the real-world context and constraints, and the format you want back.",
                    "Don't stop at the first draft either. Ask it to trim wordiness, swap in concrete examples, or tighten the tone until the result feels genuinely yours."
                ),
                everydayAnalogy = "Walking into a chef's kitchen and saying 'Feed me' earns a random plate. Sharing what you love, what ingredients you avoid, and how much time you have brings out a dish tailored to your taste.",
                keyTakeaways = listOf(
                    "Great output starts with clarity on role, goal, context, and output format.",
                    "Treat the first reply as draft one, then refine through quick follow-ups.",
                    "One brief sample of the style you want beats a long paragraph describing it."
                ),
                examplePrompt = "Act like a down-to-earth marketing advisor: suggest five low-budget ways to introduce a home bakery to neighbors, with one concrete action step for each idea.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q3_1",
                        question = "Which prompt is most likely to give you a usable result on the first try?",
                        options = listOf(
                            "Write an email",
                            "Write a brief, polite email rescheduling tomorrow's client call to Thursday due to a family conflict",
                            "Work email"
                        ),
                        correctIndex = 1,
                        explanation = "Specifying intent, tone, and constraints right away eliminates guesswork."
                    )
                )
            ),
            Lesson(
                id = "l3a_followup_questions",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 3,
                title = "The Power of Follow-Up Prompts",
                subtitle = "Why pros shine in message two and three—simplifying, critiquing, and iterating",
                durationMinutes = 5,
                levelLabel = "Practical",
                simpleExplanation = listOf(
                    "The real gap between casual users and confident power users rarely shows up in message one—it shows up in how they steer message two and message three.",
                    "If a reply feels long or dense, ask: 'Distill this into three crisp takeaways' or 'Explain point two using a kitchen analogy.' If you want stronger work, invite critique: 'Read this plan like a candid editor and flag weak spots.'",
                    "You can even flip the script and tell AI: 'Before you write the plan, ask me four short questions so you understand my situation.' That single habit lifts quality dramatically."
                ),
                everydayAnalogy = "A sculptor never finishes a statue with one strike. The first rough swing reveals the silhouette; the patient taps that follow bring out every realistic detail.",
                keyTakeaways = listOf(
                    "Use follow-ups to shorten, simplify, challenge, or compare versions.",
                    "Ask 'What am I missing?' to uncover blind spots early.",
                    "Invite AI to interview you first whenever an idea is still fuzzy."
                ),
                examplePrompt = "I want to start a weekend newsletter teaching quick healthy meals, though my idea is still fuzzy. Ask me 4 quick clarifying questions first, then help me draft a starter plan.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q3a_1",
                        question = "What should you do when an AI response feels too long or complicated?",
                        options = listOf(
                            "Close the app and assume it can't help",
                            "Follow up asking it to shorten and clarify with a real-life example",
                            "Paste the exact same prompt ten more times"
                        ),
                        correctIndex = 1,
                        explanation = "Targeted follow-ups quickly reshape the reply to fit what you need."
                    ),
                    QuizQuestion(
                        id = "q3a_2",
                        question = "How can AI sharpen an idea you already drafted?",
                        options = listOf(
                            "Ask it only to praise your idea",
                            "Ask it for constructive critique and practical improvements",
                            "Hide the details so it can't judge"
                        ),
                        correctIndex = 1,
                        explanation = "Constructive critique reveals blind spots before you share your work."
                    )
                )
            ),
            Lesson(
                id = "l3b_common_mistakes_asking",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 4,
                title = "Common Prompt Mistakes to Avoid",
                subtitle = "Steering clear of vague requests, overloaded messages, and blind trust",
                durationMinutes = 4,
                levelLabel = "Practical",
                simpleExplanation = listOf(
                    "Mistake one is extreme vagueness—asking 'Explain marketing' or 'Give me a business idea' with zero details. Sharing your niche, budget, and audience in two short lines fixes it instantly.",
                    "Mistake two is stuffing five unrelated tasks into one prompt: translating a contract, drafting a schedule, writing an ad, and building a budget all at once. Splitting big work into short steps yields noticeably sharper answers.",
                    "Mistake three is trusting confident prose blindly on sensitive numbers, medical questions, or legal decisions. Always verify critical claims with authoritative sources—and never paste passwords or private secrets into a chat."
                ),
                everydayAnalogy = "You wouldn't climb into a cab with no destination and blame the driver for wandering. Nor would you rely on a summary without checking the original receipt on important decisions.",
                keyTakeaways = listOf(
                    "Replace generic prompts with who, what, and key constraints.",
                    "Break big requests into focused, sequential steps.",
                    "Verify high-stakes facts independently and protect private data."
                ),
                examplePrompt = "Compare the weak prompt 'Give me a study plan' with an improved version for the same goal, explaining briefly why the second gets far better results.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q3b_1",
                        question = "Which habit tends to weaken AI output quality?",
                        options = listOf(
                            "Splitting a large project into focused steps",
                            "Cramming several unrelated requests into one vague message",
                            "Naming your target audience and desired length"
                        ),
                        correctIndex = 1,
                        explanation = "Bundling unrelated tasks dilutes focus across every part of the reply."
                    ),
                    QuizQuestion(
                        id = "q3b_2",
                        question = "How should you handle an important statistic or sensitive claim from AI?",
                        options = listOf(
                            "Accept it immediately because it sounds authoritative",
                            "Cross-check it against a trusted primary source before using it",
                            "Repeat the prompt and trust whichever number shows up twice"
                        ),
                        correctIndex = 1,
                        explanation = "Confident tone never guarantees accuracy—verification is essential."
                    )
                )
            ),
            Lesson(
                id = "l4_multimodal",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 5,
                title = "Multimodal AI: Reading Photos & Docs",
                subtitle = "Going beyond typing to understand charts, invoices, sketches, and textbook pages",
                durationMinutes = 4,
                levelLabel = "Practical",
                simpleExplanation = listOf(
                    "Not long ago, every medium required a separate app: one for text, another for images, another for audio. Today's multimodal models take words, photos, and audio in one shared space.",
                    "Snap a picture of a dense table, a foreign street sign, a handwritten sketch, or ingredients on your counter, and you get a calm, structured explanation in seconds.",
                    "Right inside this app, the Tutor tab lets you attach any photo from your device and ask questions about it as naturally as pointing at a page."
                ),
                everydayAnalogy = "Like sitting with a helpful friend who can both listen to your question and glance at the paper you lay on the table—no need to read every line aloud.",
                keyTakeaways = listOf(
                    "Attaching a photo often replaces paragraphs of clumsy description.",
                    "Combining vision and language speeds up studying, reviewing, and troubleshooting."
                ),
                examplePrompt = "Give me five concrete everyday moments where attaching a single photo to an AI chat saves me from typing long explanations.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q4_1",
                        question = "What does 'multimodal' mean when describing an AI model?",
                        options = listOf(
                            "It works on multiple phone brands",
                            "It understands and responds across text, images, audio, and video together",
                            "It only translates between two languages"
                        ),
                        correctIndex = 1,
                        explanation = "Unified sensory understanding makes everyday AI interaction feel much more natural."
                    )
                )
            ),
            Lesson(
                id = "l4b_daily_productivity",
                moduleNumber = 2,
                moduleTitle = "Prompting & Talking to AI",
                orderInModule = 6,
                title = "Saving Hours: Summaries & Crisp Writing",
                subtitle = "Turning messy notes and long readings into clear decisions and clean drafts",
                durationMinutes = 5,
                levelLabel = "Very Practical",
                simpleExplanation = listOf(
                    "One of the quickest everyday wins with AI is cutting through clutter—turning scattered meeting notes or long articles into concise takeaways and clear action items.",
                    "Try pasting raw bullet notes from a busy meeting and asking for three outputs: the key decisions made, who owns each next step, and a polite recap email ready to review.",
                    "This isn't about replacing your judgment—it's about reclaiming focus for work that matters, while giving every final draft your personal human polish."
                ),
                everydayAnalogy = "Like having a sharp assistant beside your desk: you hand over rough scribbles and loose ideas, and receive a clean draft ready for your final signature.",
                keyTakeaways = listOf(
                    "Lean on AI for sorting, condensing, and first drafts.",
                    "Naming the output format avoids rambling walls of text.",
                    "Your final edit gives the message warmth, accuracy, and accountability."
                ),
                examplePrompt = "I have three focused hours today, a rough report draft to tighten, and a new client meeting this afternoon. Organize my time into a calm, realistic plan.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q4b_1",
                        question = "What is the best way to summarize a long article without losing its main point?",
                        options = listOf(
                            "Type just 'summarize' with no guidance",
                            "Specify the format and length, like 'five crisp takeaways in plain English'",
                            "Leave out the article text entirely"
                        ),
                        correctIndex = 1,
                        explanation = "Clear scope helps the model keep the core point and drop filler."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 3,
        title = "The Modern AI Shift",
        description = "See how AI evolved beyond chat boxes into reasoning carefully and taking action with real tools.",
        lessons = listOf(
            Lesson(
                id = "l5_agents",
                moduleNumber = 3,
                moduleTitle = "The Modern AI Shift",
                orderInModule = 1,
                title = "From Chatbot to AI Agents",
                subtitle = "Shifting from answering questions to planning steps and using real tools",
                durationMinutes = 5,
                levelLabel = "Modern AI",
                simpleExplanation = listOf(
                    "For years, we typed questions on a screen and received paragraphs back. An AI agent goes further: it takes a whole goal, breaks it into steps, and uses real tools—like search, calendars, or files—to move the task forward.",
                    "Instead of simply listing tips about planning a trip or organizing customer requests, an agent can compare options, draft summaries, check schedules, and bring back a finished proposal for your review.",
                    "One guiding principle remains non-negotiable: agents gain flexibility while humans keep ethical oversight and explicit approval over consequential actions."
                ),
                everydayAnalogy = "A consultant hands you a printed checklist at your door. A trusted assistant makes the calls, compares schedules, and brings back a neat folder waiting for your final nod.",
                keyTakeaways = listOf(
                    "AI agents combine language understanding, multi-step planning, and tool calling.",
                    "Agent workflows are driving the biggest wave of practical AI apps today.",
                    "Always keep human approval in the loop for financial or irreversible actions."
                ),
                examplePrompt = "Compare a regular chatbot and an AI agent using the story of a small bookstore owner organizing weekly supplier orders.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q5_1",
                        question = "What sets an AI agent apart from a basic chatbot?",
                        options = listOf(
                            "Agents always respond more slowly",
                            "They plan across multiple steps and call tools to complete a goal",
                            "They display answers in a larger font"
                        ),
                        correctIndex = 1,
                        explanation = "Connecting reasoning to real tools turns conversation into completed work."
                    )
                )
            ),
            Lesson(
                id = "l6_reasoning",
                moduleNumber = 3,
                moduleTitle = "The Modern AI Shift",
                orderInModule = 2,
                title = "Thinking Before Speaking: Reasoning Models",
                subtitle = "How pausing to double-check boosts accuracy in math, code, and tough choices",
                durationMinutes = 5,
                levelLabel = "New Research",
                simpleExplanation = listOf(
                    "Early models blurted out the very first word that looked likely, which tripped them up on tricky logic puzzles, multi-step math, and subtle coding bugs.",
                    "Researchers then tapped the power of pausing—known as test-time compute or reasoning. Models now spend extra moments testing assumptions quietly, backtracking when a path fails, and presenting a cleaner answer.",
                    "As a result, a nimble model given structured thinking time can often match a much larger model rushing through an answer."
                ),
                everydayAnalogy = "It's the difference between blurting out the first guess on a riddle and taking sixty quiet seconds with scratch paper to verify every step before answering.",
                keyTakeaways = listOf(
                    "Internal self-checking raises reliability on logic, coding, and science.",
                    "Smart apps match thinking depth to task difficulty to keep responses fast.",
                    "Reasoning turned AI into a genuine analytical partner, not just a text generator."
                ),
                examplePrompt = "Walk me through a short logic riddle to show why pausing step by step succeeds where rushing falls into a trap.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q6_1",
                        question = "What does a reasoning model do during the brief pause before showing its reply?",
                        options = listOf(
                            "Waits for a random timer to expire",
                            "Works through intermediate steps, checks hypotheses, and corrects mistakes",
                            "Reloads the entire app from scratch"
                        ),
                        correctIndex = 1,
                        explanation = "Structured internal checking dramatically improves multi-step accuracy."
                    )
                )
            ),
            Lesson(
                id = "l6b_rag_memory",
                moduleNumber = 3,
                moduleTitle = "The Modern AI Shift",
                orderInModule = 3,
                title = "RAG: Grounding Answers in Your Docs",
                subtitle = "How Retrieval-Augmented Generation keeps answers faithful to verified sources",
                durationMinutes = 5,
                levelLabel = "New Research",
                simpleExplanation = listOf(
                    "A general AI model doesn't know what changed inside your company handbook yesterday or what's written in your personal PDF notes.",
                    "Retrieval-Augmented Generation—RAG—solves this cleanly. First, the app searches your trusted documents for the exact relevant passages. Then it hands those excerpts to the model and says: answer using these verified facts.",
                    "That simple two-step pattern slashes made-up answers and lets systems cite the exact page or policy behind each claim."
                ),
                everydayAnalogy = "A closed-book exam forces memory alone, where guessing creeps in. An open-book exam lets you flip straight to the exact chapter before writing a precise, cited answer.",
                keyTakeaways = listOf(
                    "RAG pairs smart search with language generation for grounded answers.",
                    "Updating knowledge is as simple as refreshing the documents—no retraining needed.",
                    "It is the backbone of reliable customer support and workplace assistants."
                ),
                examplePrompt = "Explain RAG using the story of a careful librarian helping a student answer a history question with citations.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q6b_1",
                        question = "Why is RAG so effective at cutting down AI hallucinations?",
                        options = listOf(
                            "It lets the model search verified reference passages before writing its answer",
                            "It hides all dates and numbers from replies",
                            "It disconnects the app from every database"
                        ),
                        correctIndex = 0,
                        explanation = "Grounding responses in real retrieved passages anchors claims in evidence."
                    )
                )
            )
        )
    ),
    CourseModule(
        number = 4,
        title = "Critical Thinking & Digital Safety",
        description = "Read AI headlines with calm judgment, spot synthetic media, and protect your privacy.",
        lessons = listOf(
            Lesson(
                id = "l7_reading_studies",
                moduleNumber = 4,
                moduleTitle = "Critical Thinking & Digital Safety",
                orderInModule = 1,
                title = "Reading AI News Without the Hype",
                subtitle = "Simple questions that separate real breakthroughs from flashy demos",
                durationMinutes = 4,
                levelLabel = "Digital Wisdom",
                simpleExplanation = listOf(
                    "Every week brings dramatic headlines claiming a model 'crushed' an exam or 'solved' a whole profession. A calm reader asks three quick questions before buying in.",
                    "First: was this measured in a real-world workflow or a narrow benchmark test? Second: who ran the test, and did independent reviewers reproduce it? Third: what kinds of mistakes still happen in edge cases?",
                    "That gentle skepticism lets you celebrate genuine progress without falling for marketing noise."
                ),
                everydayAnalogy = "Just as a car's track speed on a sunny empty road doesn't tell you how it handles icy city traffic, a lab benchmark doesn't tell the full story of daily use.",
                keyTakeaways = listOf(
                    "High benchmark scores don't guarantee flawless performance in messy real life.",
                    "Look for independent testing and honest notes about limitations.",
                    "Balanced curiosity beats both blind hype and dismissive fear."
                ),
                examplePrompt = "Give me a 3-question checklist I can use whenever I see a dramatic headline claiming a 'revolutionary' AI breakthrough.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q7_1",
                        question = "Why shouldn't you trust a single high benchmark score on its own?",
                        options = listOf(
                            "Because benchmarks are always fake",
                            "Because narrow lab tests can miss real-world messiness and edge cases",
                            "Because newer tests use smaller fonts"
                        ),
                        correctIndex = 1,
                        explanation = "Real-world reliability matters far more than a single controlled leaderboard number."
                    )
                )
            ),
            Lesson(
                id = "l8_safety_privacy",
                moduleNumber = 4,
                moduleTitle = "Critical Thinking & Digital Safety",
                orderInModule = 2,
                title = "Privacy & Keeping Humans in Charge",
                subtitle = "What never to paste into a prompt and how to stay safely in control",
                durationMinutes = 4,
                levelLabel = "Essential",
                simpleExplanation = listOf(
                    "Working comfortably with AI starts with clear boundaries. Treat public chat tools thoughtfully: never paste passwords, bank numbers, private IDs, or confidential client secrets into a prompt.",
                    "Whenever a task carries real stakes—health, legal contracts, finances, or publishing facts under your name—treat AI as a research assistant whose draft you review yourself.",
                    "AI multiplies speed and creativity, yet empathy, judgment, and accountability always belong to humans."
                ),
                everydayAnalogy = "Power tools transform woodworking in skilled hands—and nobody uses a circular saw without wearing safety glasses and keeping both hands steady on the guide.",
                keyTakeaways = listOf(
                    "Keep passwords, IDs, and sensitive secrets out of AI prompts.",
                    "Review AI output closely whenever accuracy or reputation is on the line.",
                    "Good technology amplifies human judgment rather than replacing it."
                ),
                examplePrompt = "List five practical privacy habits every beginner should follow when using AI apps on their phone.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q8_1",
                        question = "Which of these should you NEVER paste into an AI chat?",
                        options = listOf(
                            "A brainstorming idea for a birthday party",
                            "Your bank password or private government ID number",
                            "A draft email asking for feedback on tone"
                        ),
                        correctIndex = 1,
                        explanation = "Sensitive personal credentials and private records must stay strictly protected."
                    )
                )
            ),
            Lesson(
                id = "l8b_deepfakes_bias",
                moduleNumber = 4,
                moduleTitle = "Critical Thinking & Digital Safety",
                orderInModule = 3,
                title = "Spotting Deepfakes & Model Bias",
                subtitle = "Practical habits for verifying images, voices, and one-sided summaries",
                durationMinutes = 5,
                levelLabel = "Digital Wisdom",
                simpleExplanation = listOf(
                    "Modern generative models can produce remarkably convincing photos, voices, and video clips. When a viral image or urgent voice message sparks strong emotion, pause before sharing.",
                    "Check trusted news outlets for corroboration, inspect small visual clues like awkward text or hands, and call family members back on a known number if a voice request asks for money.",
                    "Remember also that models absorb cultural skews from the internet data they train on—so on debated topics, asking for multiple perspectives produces a much fairer picture."
                ),
                everydayAnalogy = "Think of yourself as a thoughtful newsroom editor: dramatic scoops always get a second source check before going to print.",
                keyTakeaways = listOf(
                    "Strong emotional urgency in a viral clip is a cue to pause and verify.",
                    "Use an independent call-back channel for any suspicious voice request.",
                    "Ask AI to present opposing viewpoints to balance out hidden data bias."
                ),
                examplePrompt = "Give me four quick checks to verify whether a shocking viral photo or voice message might be AI-generated.",
                quiz = listOf(
                    QuizQuestion(
                        id = "q8b_1",
                        question = "What is the safest step when you receive an urgent voice note asking for money?",
                        options = listOf(
                            "Send the money quickly to be helpful",
                            "Verify by calling the person directly on a trusted known number",
                            "Forward the note to a group chat"
                        ),
                        correctIndex = 1,
                        explanation = "Independent verification protects you against convincing AI voice clones."
                    )
                )
            )
        )
    )
)
