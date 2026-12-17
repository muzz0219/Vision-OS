package com.nexus.xr

/** Actions without a parameter. [phrases] are the complete sentences that trigger them, English then Arabic. */
enum class Act(val group: String, vararg val phrases: String) {
    // Windows
    CLOSE_THIS("windows", "close this", "close window", "close this window", "close this page", "close page",
        "close this tab", "close this screen", "close this app", "close it", "band karo", "ye band karo",
        "isko band karo", "page band karo", "window band karo", "tab band karo", "hata do", "ye hata do",
        "اقفل دي", "اقفل النافذه", "اقفل الشباك", "اقفل الصفحه"),
    MINIMIZE("windows", "minimize", "minimize window", "hide window", "hide this", "chhupa do", "صغر النافذه خالص", "خبي النافذه"),
    RESTORE_ALL("windows", "restore all", "show all windows", "رجع الكل", "اظهر كل النوافذ"),
    BIGGER("windows", "bigger", "make it bigger", "enlarge", "كبر", "كبر النافذه"),
    SMALLER("windows", "smaller", "make it smaller", "shrink", "صغر", "صغر النافذه"),
    WIDER("windows", "wider", "make it wider", "وسع", "عرض اكتر"),
    NARROWER("windows", "narrower", "make it narrower", "ضيق", "عرض اقل"),
    TALLER("windows", "taller", "make it taller", "طول", "طول اكتر"),
    SHORTER("windows", "shorter", "make it shorter", "قصر", "طول اقل"),
    CLOSER("windows", "closer", "bring it closer", "come closer", "قرب", "قربها"),
    FARTHER("windows", "farther", "further", "move it away", "ابعد", "ابعدها"),
    MOVE_LEFT("windows", "move left", "move window left", "حرك شمال", "شمال"),
    MOVE_RIGHT("windows", "move right", "move window right", "حرك يمين", "يمين"),
    MOVE_UP("windows", "move up", "move window up", "حرك فوق", "ارفعها"),
    MOVE_DOWN("windows", "move down", "move window down", "حرك تحت", "نزلها"),
    BRING_HERE("windows", "bring here", "bring it here", "come here", "هاتها هنا", "تعالي هنا"),
    NEXT_WINDOW("windows", "next window", "switch window", "النافذه التاليه", "بدل النافذه"),
    LOCK_WINDOW("windows", "lock window", "lock this", "lock this window", "ثبت النافذه", "ثبت دي"),
    UNLOCK_WINDOW("windows", "unlock window", "unlock this", "unlock this window", "فك النافذه", "فك دي"),
    TILT_LEFT("windows", "tilt left", "tilt window left", "ميل شمال", "ميل النافذه شمال"),
    TILT_RIGHT("windows", "tilt right", "tilt window right", "ميل يمين", "ميل النافذه يمين"),
    LEVEL_WINDOW("windows", "level window", "straighten window", "level this", "عدل النافذه", "اعدل النافذه"),
    SAVE_LAYOUT("windows", "save layout", "احفظ الترتيب"),
    RESTORE_LAYOUT("windows", "restore layout", "load layout", "رجع الترتيب"),
    SHOW_DESKTOP("windows", "show desktop", "minimize all", "minimize all windows", "hide all windows", "صغر الكل", "اظهر سطح المكتب"),
    ALL_APPS("windows", "all apps", "show all apps", "open all apps", "app list", "كل التطبيقات", "قايمه التطبيقات"),
    SHOW_TASKBAR("windows", "show taskbar", "show dock", "اظهر شريط المهام"),
    HIDE_TASKBAR("windows", "hide taskbar", "hide dock", "اخفي شريط المهام"),

    // Pointing
    CLICK("pointer", "click", "select", "tap", "press", "اضغط", "دوس", "اختار"),
    LONG_CLICK("pointer", "long press", "long click", "hold", "ضغطه طويله", "اضغط مطول"),
    DOUBLE_CLICK("pointer", "double click", "double tap", "double press", "click twice", "دبل كليك", "ضغطتين", "دوس مرتين", "اضغط مرتين"),
    SCROLL_DOWN("pointer", "scroll down", "swipe up", "down", "انزل", "انزل تحت", "اسكرول تحت"),
    SCROLL_UP("pointer", "scroll up", "swipe down", "up", "اطلع", "اطلع فوق", "اسكرول فوق"),
    SCROLL_LEFT("pointer", "scroll left", "swipe right", "اسكرول شمال", "اسحب يمين"),
    SCROLL_RIGHT("pointer", "scroll right", "swipe left", "اسكرول يمين", "اسحب شمال"),
    AGAIN("pointer", "again", "repeat", "do it again", "do that again", "كمان مره", "تاني", "كرر"),
    PAGE_TOP("pointer", "go to top", "top of page", "scroll to top", "اول الصفحه", "فوق خالص"),
    PAGE_BOTTOM("pointer", "go to bottom", "bottom of page", "scroll to bottom", "اخر الصفحه", "تحت خالص"),

    // Typing
    DELETE("typing", "delete", "backspace", "امسح", "امسح حرف"),
    DELETE_WORD("typing", "delete word", "امسح كلمه", "امسح الكلمه"),
    CLEAR_TEXT("typing", "clear text", "clear all text", "delete all text", "امسح كل الكلام", "فضي الخانه"),
    ENTER("typing", "enter", "press enter", "submit", "new line", "انتر", "سطر جديد", "ابعت البحث"),
    SPACE("typing", "space", "add space", "مسافه"),
    SELECT_ALL("typing", "select all", "حدد الكل"),
    COPY("typing", "copy", "انسخ"),
    CUT("typing", "cut", "قص"),
    PASTE("typing", "paste", "الصق"),
    UNDO("typing", "undo", "تراجع"),
    SHOW_KEYBOARD("typing", "show keyboard", "اظهر الكيبورد"),
    HIDE_KEYBOARD("typing", "hide keyboard", "اخفي الكيبورد"),

    // Browser
    BACK("browser", "go back", "back", "ارجع", "رجوع"),
    FORWARD("browser", "go forward", "forward", "قدام", "للامام"),
    RELOAD("browser", "reload", "refresh", "حدث", "اعمل تحديث"),
    STOP_LOADING("browser", "stop loading", "وقف التحميل"),
    NEW_TAB("browser", "new tab", "تبويب جديد", "افتح تبويب"),
    CLOSE_TAB("browser", "close tab", "اقفل التبويب"),
    NEXT_TAB("browser", "next tab", "التبويب التالي"),
    PREVIOUS_TAB("browser", "previous tab", "last tab", "التبويب اللي فات"),
    BOOKMARK("browser", "bookmark", "bookmark this page", "save page", "احفظ الصفحه", "ضيفها للمفضله"),
    SHOW_BOOKMARKS("browser", "show bookmarks", "bookmarks", "المفضله", "اعرض المفضله"),
    SHOW_HISTORY("browser", "show history", "history", "السجل", "اعرض السجل"),
    SHOW_DOWNLOADS("browser", "show downloads", "downloads", "التنزيلات", "اعرض التنزيلات"),
    CLOSE_FIND("browser", "close find", "stop finding", "اقفل البحث في الصفحه"),
    FIND_NEXT("browser", "find next", "next result", "النتيجه التاليه"),
    ZOOM_IN("browser", "zoom in", "كبر الصفحه", "زوم ان"),
    ZOOM_OUT("browser", "zoom out", "صغر الصفحه", "زوم اوت"),
    HOME_PAGE("browser", "home page", "الصفحه الرئيسيه"),

    // Media and sound
    PLAY("media", "play", "resume", "شغل الفيديو", "كمل"),
    PAUSE("media", "pause", "stop video", "وقف الفيديو", "ايقاف مؤقت"),
    SKIP("media", "skip", "skip forward", "قدم", "قدم الفيديو"),
    REWIND("media", "rewind", "skip back", "رجع الفيديو", "اخر الفيديو"),
    VOLUME_UP("media", "volume up", "louder", "علي الصوت", "ارفع الصوت"),
    VOLUME_DOWN("media", "volume down", "quieter", "وطي الصوت", "اخفض الصوت"),
    MUTE("media", "mute", "اكتم الصوت", "صامت"),
    UNMUTE("media", "unmute", "رجع الصوت"),

    // View
    BRIGHTER("view", "brighter", "increase brightness", "نور اكتر", "زود الاضاءه"),
    DIMMER("view", "dimmer", "decrease brightness", "نور اقل", "قلل الاضاءه"),
    DIM_MORE("view", "darker background", "dim more", "عتم الخلفيه"),
    DIM_LESS("view", "lighter background", "dim less", "فتح الخلفيه"),
    GAP_WIDER("view", "wider gap", "screens apart", "وسع المسافه", "بعد الشاشتين"),
    GAP_NARROWER("view", "smaller gap", "screens closer", "ضيق المسافه", "قرب الشاشتين"),
    SCREENS_BIGGER("view", "bigger screens", "كبر الشاشتين"),
    SCREENS_SMALLER("view", "smaller screens", "صغر الشاشتين"),
    HEADSET_ON("view", "headset mode", "headset on", "وضع النضاره"),
    HEADSET_OFF("view", "flat mode", "headset off", "وضع الموبايل"),
    CAMERA_VIEW("view", "camera view", "show real world", "اعرض الحقيقه", "وضع الكاميرا"),
    VIRTUAL_VIEW("view", "virtual world", "virtual environment", "العالم الافتراضي"),
    NEXT_SCENE("view", "next scene", "change scene", "غير المنظر"),
    NIGHT_MODE("view", "night mode", "night view", "raat karo", "andhera karo"),
    DAY_MODE("view", "day mode", "day view", "din karo", "roshni karo"),
    WALK_ON("view", "walk mode on", "start walk mode", "شغل وضع المشي", "وضع المشي"),
    WALK_OFF("view", "walk mode off", "stop walk mode", "اقفل وضع المشي", "وقف وضع المشي"),

    // Capture and system
    START_RECORDING("system", "start recording", "record video", "ابدا التسجيل", "سجل فيديو"),
    STOP_RECORDING("system", "stop recording", "وقف التسجيل"),
    TIME("system", "what time is it", "the time", "الساعه كام", "الوقت"),
    BATTERY("system", "battery", "battery level", "البطاريه", "الشحن كام"),
    HELP("system", "what can i say", "voice commands", "commands", "اقول ايه", "الاوامر"),
    STOP_LISTENING("system", "stop listening", "voice off", "بطل تسمع", "وقف الصوت");
}

/** The only things speech or the AI model can make the shell do. There is no free-form execution. */
sealed interface VoiceCommand {
    data class Open(val app: AppType) : VoiceCommand
    data class Close(val app: AppType) : VoiceCommand
    data object CloseAll : VoiceCommand
    data object Exit : VoiceCommand
    data object Recenter : VoiceCommand
    data object Arrange : VoiceCommand
    data object Cinema : VoiceCommand
    data object Photo : VoiceCommand
    data class Do(val act: Act) : VoiceCommand
    /** Text goes into the focused field, exactly as spoken. */
    data class Type(val text: String) : VoiceCommand
    data class Search(val query: String) : VoiceCommand
    data class GoTo(val address: String) : VoiceCommand
    /** Looks for the words inside the web page that is open. */
    data class Find(val text: String) : VoiceCommand
    data class ClickLabel(val label: String) : VoiceCommand
    data class Timer(val minutes: Int) : VoiceCommand
    data class AddTask(val text: String) : VoiceCommand
    /** Shows [text] again after [minutes], even if spatial mode is closed by then. */
    data class Remind(val minutes: Int, val text: String) : VoiceCommand
    /** Switches to a saved set of windows, or saves the current ones into it. */
    data class Workspace(val space: Space, val save: Boolean) : VoiceCommand
    /** JULIE natural control: amounts are fractions of the standard step (1 = one "move right"). */
    data class MoveWindow(val dx: Float, val dy: Float) : VoiceCommand
    data class ScaleWindow(val factor: Float) : VoiceCommand
    data class ResizeWindow(val width: Float, val height: Float) : VoiceCommand
    /** Positive is farther from the user, negative closer, in standard steps. */
    data class DistanceWindow(val steps: Float) : VoiceCommand
    data class TiltWindow(val steps: Float) : VoiceCommand
    /** Built-in place by index; see Places in the app module. */
    data class SceneNamed(val scene: Int) : VoiceCommand
}

enum class Space { WORK, STUDY, CINEMA }

sealed interface CommandResult {
    data class Run(val command: VoiceCommand) : CommandResult
    /** The command loses work or acts for the user, so they must confirm it first. */
    data class AskToConfirm(val command: VoiceCommand) : CommandResult
    data object Cancelled : CommandResult
}

/**
 * Matches a whole English or Arabic sentence, or a sentence starting with a command that takes
 * text ("type ...", "search for ..."). Anything else is left for the AI model.
 */
class VoiceCommands(private val confirmWindowMs: Long = 20_000) {
    private var pending: VoiceCommand? = null
    private var pendingSince = 0L

    fun handle(sentence: String, nowMs: Long): CommandResult? {
        val text = normalize(sentence)
        val waiting = pending?.takeIf { nowMs - pendingSince <= confirmWindowMs }
        pending = null
        if (waiting != null) {
            if (text in CONFIRM) return CommandResult.Run(waiting)
            if (text in CANCEL) return CommandResult.Cancelled
        }
        val command = parse(sentence) ?: return null
        if (command is VoiceCommand.CloseAll || command is VoiceCommand.Exit) return askFirst(command, nowMs)
        return CommandResult.Run(command)
    }

    /** Drops a command that was waiting to be confirmed. */
    fun forget() { pending = null }

    /** Holds [command] until the user says "confirm". */
    fun askFirst(command: VoiceCommand, nowMs: Long): CommandResult.AskToConfirm {
        pending = command
        pendingSince = nowMs
        return CommandResult.AskToConfirm(command)
    }

    fun parse(sentence: String): VoiceCommand? {
        val original = sentence.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        val exact = normalize(sentence)
        // Whole sentences are matched first with every word, then without politeness words.
        fixed(exact)?.let { return it }
        val words = exact.split(' ').filter { it.isNotEmpty() && it !in FILLER }
        fixed(words.joinToString(" "))?.let { return it }
        compoundSearch(exact)?.let { return it }
        appCommand(words)?.let { return it }
        grammar(exact)?.let { return it }
        natural(sentence)?.let { return it }
        return withText(original)
    }

    private fun fixed(text: String): VoiceCommand? =
        FIXED[text] ?: ACTS[text]?.let { VoiceCommand.Do(it) }

    /**
     * Compound spoken requests, understood offline however they are phrased:
     * "browser and search youtube", "open youtube and search lofi", "search lofi on youtube",
     * "youtube par lofi search karo", "lofi search karo". A search always wins over treating
     * the site name as a phone app to open.
     */
    private fun compoundSearch(exact: String): VoiceCommand? {
        if (!exact.contains("search") && !exact.contains("dhund") && !exact.contains("khoj") &&
            !exact.contains("youtube") && !exact.contains("google")) return null
        var t = exact
        for (pre in listOf("julie please ", "julie ", "please ", "zara ", "yaar ", "bhai ", "eyra "))
            t = t.removePrefix(pre)
        fun youtube(query: String) =
            if (query.isBlank()) VoiceCommand.GoTo("youtube.com")
            else VoiceCommand.GoTo("youtube.com/results?search_query=" + query.replace(' ', '+'))
        // "(open) youtube/browser/google (and/aur/phir) search (for) X"
        Regex("""(?:open |kholo )?(youtube|browser|google)(?: kholo| open karo)? (?:and |aur |phir |then )?search (?:for |karo )?(.+)""")
            .matchEntire(t)?.let { m ->
                val query = m.groupValues[2].removeSuffix(" karo").trim()
                return if (m.groupValues[1] == "youtube") youtube(query) else VoiceCommand.Search(query)
            }
        // "search (for) X on youtube/google/browser"
        Regex("""search (?:for )?(.+) (?:on|par|pe) (youtube|google|browser)""").matchEntire(t)?.let { m ->
            return if (m.groupValues[2] == "youtube") youtube(m.groupValues[1]) else VoiceCommand.Search(m.groupValues[1])
        }
        // "youtube par X search karo" / "google pe X dhundo"
        Regex("""(youtube|google|browser) (?:par|pe|mein|me) (.+) (?:search karo|search|dhundo|dhundho|dhoondho|khojo)""")
            .matchEntire(t)?.let { m ->
                return if (m.groupValues[1] == "youtube") youtube(m.groupValues[2]) else VoiceCommand.Search(m.groupValues[2])
            }
        // "X search karo" / "X dhundo"
        Regex("""(.+) (?:search karo|search kar do|dhundo|dhundho|dhoondho|khojo|khoj karo)""").matchEntire(t)?.let { m ->
            val query = m.groupValues[1].removePrefix("julie ").trim()
            if (query.isNotEmpty() && query !in setOf("ye", "isko", "this", "it")) return VoiceCommand.Search(query)
        }
        // Bare site names asked as a search/open: go straight there in the browser window.
        if (t == "search youtube") return youtube("") // "open youtube" stays a phone-app request, confirmed by pinch
        if (t in setOf("search google", "google kholo")) return VoiceCommand.GoTo("google.com")
        return null
    }

    private fun appCommand(words: List<String>): VoiceCommand? {
        if (words.size < 2 || words.size > 5) return null
        // Verb first ("open browser", "browser band karo" is verb last).
        val firstName = words.drop(1).joinToString(" ")
        NAMES.entries.firstOrNull { firstName in it.value }?.key?.let { app ->
            when (words.first()) {
                in OPEN -> return VoiceCommand.Open(app)
                in CLOSE -> return VoiceCommand.Close(app)
            }
        }
        val lastName = words.dropLast(1).joinToString(" ")
        val app = NAMES.entries.firstOrNull { lastName in it.value }?.key ?: return null
        return when (words.last()) {
            in OPEN_LAST -> VoiceCommand.Open(app)
            in CLOSE_LAST -> VoiceCommand.Close(app)
            else -> null
        }
    }

    /** Commands that carry the rest of the sentence. The user's own spelling is kept. */
    private fun withText(original: List<String>): VoiceCommand? {
        // One entry per original word that has any letters, so positions stay aligned.
        val spoken = original.filter { normalize(it).isNotEmpty() }
        var start = 0
        while (start < spoken.size && normalize(spoken[start]) in POLITE) start++
        val clean = spoken.drop(start).map { normalize(it) }
        fun rest(prefix: List<String>) = spoken.drop(start + prefix.size).joinToString(" ").trim().trimEnd('.', '،')
        timer(clean)?.let { return it }
        reminder(clean, spoken.drop(start))?.let { return it }
        for ((prefix, build) in PREFIXES) {
            if (clean.size > prefix.size && clean.subList(0, prefix.size) == prefix) {
                val value = rest(prefix)
                if (value.isNotEmpty()) return build(value)
            }
        }
        return null
    }

    /** "remind me in 10 minutes to call home" and the same with the time at the end. */
    private fun reminder(words: List<String>, spoken: List<String>): VoiceCommand? {
        val lead = REMIND_LEADS.firstOrNull { words.size > it.size && words.subList(0, it.size) == it }?.size ?: return null
        /** A duration starting at [at]: its minutes and how many words it took. */
        fun duration(at: Int): Pair<Int, Int>? {
            if (words.getOrNull(at) !in AFTER) return null
            val first = words.getOrNull(at + 1) ?: return null
            ONE_UNIT[first]?.let { return it to 2 }
            val count = number(first) ?: return null
            val unit = UNITS[words.getOrNull(at + 2)] ?: return null
            return count * unit to 3
        }
        fun result(minutes: Int, from: Int, to: Int): VoiceCommand? {
            var begin = from
            if (begin < to && words[begin] in LINKS) begin++
            val text = spoken.subList(begin, to).joinToString(" ").trim().trimEnd('.', '،')
            return if (minutes in 1..MAX_REMIND_MINUTES && text.isNotEmpty()) VoiceCommand.Remind(minutes, text) else null
        }
        duration(lead)?.let { (minutes, used) -> return result(minutes, lead + used, words.size) }
        for (at in words.size - 2 downTo lead + 1) {
            val (minutes, used) = duration(at) ?: continue
            if (at + used == words.size) return result(minutes, lead, at)
        }
        return null
    }

    private fun number(word: String): Int? =
        NUMBERS[word] ?: word.map { if (it in '٠'..'٩') '0' + (it - '٠') else it }.joinToString("").toIntOrNull()

    private fun timer(words: List<String>): VoiceCommand? {
        val joined = words.joinToString(" ")
        val match = TIMER.firstNotNullOfOrNull { it.matchEntire(joined) } ?: return null
        val raw = match.groupValues[1]
        val minutes = number(raw)
        return minutes?.takeIf { it in 1..600 }?.let { VoiceCommand.Timer(it) }
    }


    /**
     * Combinatorial intent grammar, not fixed sentences. Slots multiply: politeness
     * (julie/please/zara/yaar...) x verb synonyms (close/band/hatao/shut/remove/khatam...)
     * x objects (this/ye/isko/window/page/tab/screen/app...) x fillers (ko/ka/me/par/wala...)
     * x word orders (verb-first, object-first, Hinglish verb-last) x suffixes (karo/do/na...).
     * That is millions of Hinglish+English phrasings understood offline, no AI key in the APK.
     * Questions ("how do I close...") are not commands and return null.
     */
    private fun grammar(exact: String): VoiceCommand? {
        val tokens = exact.split(' ').filter { it.isNotEmpty() }
        if (tokens.isEmpty() || tokens.any { it in QUESTION_LEADS }) return null
        val core = tokens.filter { it !in FILLER && it !in POLITE }
        if (core.isEmpty()) return null
        val joined = " " + core.joinToString(" ") + " "
        fun anyOf(words: Set<String>) = core.any { it in words }
        // App named anywhere + open/close verb anywhere, any order.
        val app = NAMES.entries.firstOrNull { (_, names) ->
            names.any { name -> name.length > 2 && " $name " in joined }
        }?.key
        if ("mode" in core) return null // night/day/walk/headset mode: natural() owns those
        if (anyOf(MUTE_WORDS) || (anyOf(SOUND_WORDS) && anyOf(CLOSE_VERBS)))
            return VoiceCommand.Do(if (anyOf(UNMUTE_WORDS)) Act.UNMUTE else Act.MUTE)
        val closing = anyOf(CLOSE_VERBS)
        val opening = anyOf(OPEN_VERBS)
        if (app != null && closing && !opening) return VoiceCommand.Close(app)
        if (app != null && opening && !closing) return VoiceCommand.Open(app)
        if (closing && anyOf(ALL_WORDS)) return VoiceCommand.CloseAll
        if (closing && (anyOf(THIS_WORDS) || core.size <= 3)) return VoiceCommand.Do(Act.CLOSE_THIS)
        if (anyOf(MINIMIZE_VERBS) && (anyOf(THIS_WORDS) || core.size <= 3)) return VoiceCommand.Do(Act.MINIMIZE)
        if (anyOf(BACK_WORDS) && (anyOf(GO_VERBS) || core.size <= 3)) return VoiceCommand.Do(Act.BACK)
        if (anyOf(RELOAD_WORDS)) return VoiceCommand.Do(Act.RELOAD)
        if (anyOf(PAUSE_WORDS)) return VoiceCommand.Do(Act.PAUSE)
        if (anyOf(PLAY_WORDS) && !closing) return VoiceCommand.Do(Act.PLAY)
        return null
    }

    /**
     * JULIE's general understanding, not fixed sentences: any wording that carries a clear
     * intent (direction / size / distance / scene / feature) with an optional amount works,
     * in English or Roman Hinglish. Amounts: a bit/thoda 0.35, normal 1, a lot/bahut 2,
     * N percent = N/25 steps, N degrees = N/17 steps. Unclear speech returns null for the AI.
     */
    private fun natural(sentence: String): VoiceCommand? {
        var t = " " + normalize(sentence.replace("%", " percent ")) + " "
        // Text-carrying commands keep their exact wording; never reinterpret them.
        if (t.trim().split(' ').any { it in QUESTION_LEADS }) return null
        val lead = t.trim().split(' ').firstOrNull()
        if (lead in setOf("type", "write", "search", "google", "find", "click", "tap", "press")) return null
        if (t.startsWith(" go to ") || t.startsWith(" add task ") || t.startsWith(" remind ")) return null
        for (w in listOf("julie", "eyra", "nexus", "please", "zara", "plz")) t = t.replace(" $w ", " ")
        fun has(vararg w: String) = w.any { " $it " in t || t.contains(" $it ") }
        fun amount(): Float {
            Regex("""(\d+(?:\.\d+)?) ?(%|percent|pratishat)""").find(t)?.let {
                return (it.groupValues[1].toFloat() / 25f).coerceIn(0.05f, 4f)
            }
            Regex("""(\d+(?:\.\d+)?) ?(degree|degrees)""").find(t)?.let {
                return (it.groupValues[1].toFloat() / 17f).coerceIn(0.05f, 4f)
            }
            for ((w, v) in WORD_NUMBERS) if (" $w percent " in t || " $w pratishat " in t)
                return (v / 25f).coerceIn(0.05f, 4f)
            return when {
                has("a bit", "a little", "slightly", "thoda", "thodi", "halka", "halki", "kam", "thora", "zara sa", "thoda sa") -> 0.35f
                has("a lot", "much more", "bahut", "bohat", "zyada", "far", "bahut zyada", "khoob", "full") -> 2.0f
                has("half", "aadha") -> 0.5f
                has("double", "dugna") -> 2.0f
                else -> 1.0f
            }
        }
        val a = amount()
        val percent = "%" in t || has("percent", "pratishat")
        // Organised features, opened the same way however they are asked for.
        val opening = has("open", "show", "start", "launch", "kholo", "khol", "chalao", "lagao", "dikhao", "le aao", "bring")
        if (opening || has("window", "tab")) {
            when {
                has("music", "song", "songs", "gaana", "gana") -> return VoiceCommand.Open(AppType.MEDIA)
                has("air writing", "air write", "likhna", "drawing", "paint") -> return VoiceCommand.Open(AppType.PAINT)
                has("photo 3d", "3d photo", "gallery", "photos", "tasveer") -> return VoiceCommand.Open(AppType.PHOTOS)
                has("timer", "clock", "ghadi") -> return VoiceCommand.Open(AppType.CLOCK)
                has("map", "maps", "rasta", "location") -> return VoiceCommand.GoTo("maps.google.com")
                has("call", "phone", "dial", "phone karo") -> return VoiceCommand.Open(AppType.NATIVE_APPS)
                has("game streaming", "streaming", "moonlight", "steam link", "remote play") ->
                    return VoiceCommand.Open(AppType.NATIVE_APPS)
                has("julie") -> return VoiceCommand.Open(AppType.ASSISTANT)
            }
        }
        // Close / hide / back, however it is said: "close this page", "ye band kar do",
        // "isko hatao", "window chhupa do", "peeche jao".
        val closing = has("close", "band", "hatao", "hata", "shut", "dismiss")
        if (closing && has("all", "sab", "saari", "saare", "everything")) return VoiceCommand.CloseAll
        if (closing && has("this", "it", "page", "window", "tab", "screen", "app", "ye", "isko", "ise", "wali", "wala"))
            return VoiceCommand.Do(Act.CLOSE_THIS)
        if (closing && t.trim().split(' ').size <= 3) return VoiceCommand.Do(Act.CLOSE_THIS)
        if (has("minimize", "minimise", "chhupa", "chhupao", "hide") &&
            has("this", "it", "window", "page", "ye", "isko")) return VoiceCommand.Do(Act.MINIMIZE)
        if (has("go back", "peeche jao", "piche jao", "wapas jao", "back karo", "peeche karo"))
            return VoiceCommand.Do(Act.BACK)
        if (has("reload", "refresh", "dobara load", "phir se load")) return VoiceCommand.Do(Act.RELOAD)
        if (has("pause", "roko", "rok do", "video roko", "gaana roko")) return VoiceCommand.Do(Act.PAUSE)
        if (has("play karo", "chalao", "resume", "phir chalao", "video chalao")) return VoiceCommand.Do(Act.PLAY)
        if (has("volume up", "awaaz badhao", "awaz badhao", "sound badhao", "louder")) return VoiceCommand.Do(Act.VOLUME_UP)
        if (has("volume down", "awaaz kam", "awaz kam", "sound kam", "quieter")) return VoiceCommand.Do(Act.VOLUME_DOWN)
        if (has("screenshot", "screen shot", "photo lo", "photo kheecho")) return VoiceCommand.Photo
        if (has("arrange", "tidy", "organise", "organize", "saja", "sajao", "theek se rakho", "sahi se rakho", "line me lagao"))
            return VoiceCommand.Arrange
        // Places by name.
        for ((name, index) in SCENES) if (has(name) && has("scene", "place", "background", "view", "environment", "lagao", "karo", "chal", "go", "change", "badlo", "dikhao"))
            return VoiceCommand.SceneNamed(index)
        if (has("next scene", "scene change", "scene badlo", "dusra scene")) return VoiceCommand.Do(Act.NEXT_SCENE)
        if (has("night mode", "night view", "raat karo", "raat kar do", "andhera karo")) return VoiceCommand.Do(Act.NIGHT_MODE)
        if (has("day mode", "day view", "din karo", "din kar do", "roshni karo")) return VoiceCommand.Do(Act.DAY_MODE)
        // Centre / bring here.
        if (has("centre", "center", "beech me", "middle", "saamne", "samne") &&
            has("move", "bring", "put", "le", "karo", "kar", "lao", "rakho")) return VoiceCommand.Do(Act.BRING_HERE)
        // Direction with any move wording, or a bare amount + direction ("20% right").
        val right = has("right", "daayein", "dayein", "dahine", "daahine", "daayen", "dahina")
        val left = has("left", "baayein", "bayein", "bahine", "baahine", "baayen", "bahina")
        val up = has("up", "upar", "oopar", "ooncha", "upr", "uper")
        val down = has("down", "neeche", "niche", "neecha", "nichay", "neechay")
        val moving = has("move", "shift", "slide", "push", "pull", "take", "bring", "put", "le", "karo", "kar",
            "hatao", "sarkao", "ghumao", "rakho", "lao", "jao", "bhejo", "sarkao", "dhakelo", "kheecho", "khicho")
        if ((right || left || up || down) && (moving || percent)) {
            if (has("tilt", "tedha", "jhukao")) return VoiceCommand.TiltWindow(if (left) a else -a)
            return VoiceCommand.MoveWindow(
                dx = (if (right) a else 0f) - (if (left) a else 0f),
                dy = (if (up) a else 0f) - (if (down) a else 0f)
            )
        }
        // Size: overall, width-only, height-only.
        val bigger = has("bigger", "larger", "enlarge", "bada", "badi", "badhao", "barhao", "zoom in", "bada karo", "badi karo")
        val smaller = has("smaller", "shrink", "chota", "choti", "ghatao", "zoom out", "chota karo", "choti karo")
        if (bigger || smaller) {
            val factor = if (percent) {
                if (bigger) 1f + a * 0.25f else (1f - a * 0.25f).coerceAtLeast(0.2f)
            } else if (bigger) 1f + 0.2f * a else 1f / (1f + 0.2f * a)
            return when {
                has("wide", "wider", "width", "chauda", "chaudi") -> VoiceCommand.ResizeWindow(factor, 1f)
                has("tall", "taller", "height", "lamba", "lambi", "oonchai") -> VoiceCommand.ResizeWindow(1f, factor)
                else -> VoiceCommand.ScaleWindow(factor)
            }
        }
        if (has("wider", "chauda karo")) return VoiceCommand.ResizeWindow(1f + 0.2f * a, 1f)
        if (has("narrower", "patla")) return VoiceCommand.ResizeWindow(1f / (1f + 0.2f * a), 1f)
        // Distance.
        if (has("closer", "paas", "nazdeek", "near", "qareeb")) return VoiceCommand.DistanceWindow(-a)
        if (has("farther", "further", "away", "door le", "dur le", "peeche")) return VoiceCommand.DistanceWindow(a)
        return null
    }

    companion object {
        /** A reply to a question the shell asked. */
        fun isAnswer(text: String) = normalize(text).let { it in CONFIRM || it in CANCEL }

        const val MAX_REMIND_MINUTES = 7 * 24 * 60

        private val WORD_NUMBERS = mapOf(
            "five" to 5f, "ten" to 10f, "fifteen" to 15f, "twenty" to 20f, "twenty five" to 25f,
            "thirty" to 30f, "forty" to 40f, "fifty" to 50f, "hundred" to 100f,
            "paanch" to 5f, "das" to 10f, "bees" to 20f, "pachees" to 25f, "tees" to 30f,
            "pachaas" to 50f, "sau" to 100f
        )
        /** Place names to scene index; must match Places.PANORAMAS / CINEMA in the app. */
        private val SCENES = listOf(
            "swiss spring" to 0, "switzerland" to 0, "swiss" to 0, "swiss peaks" to 1, "alps" to 1,
            "mountains" to 1, "pahad" to 1, "alpine lake" to 2, "lake" to 2, "jheel" to 2,
            "meadow" to 3, "beach" to 4, "samundar" to 4, "venice" to 5, "times square" to 6,
            "new york" to 6, "dubai" to 7, "city" to 8, "forest" to 9, "jungle" to 9,
            "canyon" to 10, "room" to 11, "kamra" to 11, "universe" to 12, "space" to 12,
            "ebenalp" to 13, "cinema" to 14
        )

        /** Lower case, no punctuation, and Arabic spelling variants folded together. */
        fun normalize(text: String): String = text.lowercase()
            .replace(Regex("[\\u064B-\\u0652\\u0640]"), "")
            .replace('أ', 'ا').replace('إ', 'ا').replace('آ', 'ا').replace('ة', 'ه').replace('ى', 'ي')
            .replace("'", "")
            .replace(Regex("[^\\p{L}\\p{N} ]"), " ")
            .replace(Regex("\\s+"), " ").trim()

        private fun set(vararg values: String) = values.map { normalize(it) }.toSet()

        private val FILLER = set("please", "the", "app", "julie", "eyra", "nexus", "karo", "kar", "do", "na", "yaar",
            "ko", "ka", "ki", "ke", "me", "mein", "par", "pe", "wala", "wali", "zara", "toh", "bhi", "plz", "bhai", "ek", "baar", "sa", "si", "لو", "سمحت", "من", "فضلك", "تطبيق", "برنامج", "يا", "نكسس")
        private val POLITE = set("please", "julie", "eyra", "nexus", "لو", "سمحت", "من", "فضلك", "يا", "نكسس")
        private val OPEN = set("open", "show", "start", "launch", "kholo", "khol", "chalao", "dikhao", "افتح", "شغل", "اعرض", "وريني")
        private val CLOSE = set("close", "hide", "band", "hatao", "اقفل", "قفل", "اغلق", "اخفي")
        /** Hinglish puts the verb last: "browser kholo", "notes band karo" (karo is filler-dropped). */
        private val QUESTION_LEADS = set("how", "why", "when", "where", "what", "kaise", "kyun", "kyu", "kab", "kahan", "kya")
        private val CLOSE_VERBS = set("close", "band", "shut", "hatao", "hata", "remove", "dismiss", "khatam", "off", "exit", "quit")
        private val OPEN_VERBS = set("open", "kholo", "khol", "chalao", "start", "launch", "dikhao", "lagao", "show", "bring", "on")
        private val THIS_WORDS = set("this", "it", "ye", "isko", "ise", "window", "page", "tab", "screen", "app", "wali", "wala", "cheez")
        private val ALL_WORDS = set("all", "sab", "saari", "saare", "everything", "sabh")
        private val MINIMIZE_VERBS = set("minimize", "minimise", "chhupa", "chhupao", "hide", "chhupana")
        private val BACK_WORDS = set("back", "peeche", "piche", "wapas", "peechhe")
        private val GO_VERBS = set("go", "jao", "ja", "le", "aao", "karo", "kar")
        private val RELOAD_WORDS = set("reload", "refresh")
        private val PAUSE_WORDS = set("pause", "roko", "rok", "ruko")
        private val PLAY_WORDS = set("play", "resume", "chalao", "chala")
        private val MUTE_WORDS = set("mute", "chup")
        private val UNMUTE_WORDS = set("unmute")
        private val SOUND_WORDS = set("sound", "awaaz", "awaz", "volume")
        private val OPEN_LAST = set("kholo", "khol", "chalao", "dikhao", "lagao", "open")
        private val CLOSE_LAST = set("band", "hatao", "close")
        private val CONFIRM = set("confirm", "yes confirm", "تأكيد", "أكد", "ايوه اكد", "نعم تأكيد")
        private val CANCEL = set("cancel", "no", "الغي", "الغاء", "لا")

        private val ACTS: Map<String, Act> = buildMap {
            for (act in Act.entries) for (phrase in act.phrases) put(normalize(phrase), act)
        }

        private val REMIND_LEADS = listOf("remind me", "فكرني", "ذكرني").map { normalize(it).split(' ') }
        private val AFTER = set("in", "after", "بعد", "كمان")
        private val LINKS = set("to", "that", "about", "ان", "اني", "انا")
        private val UNITS = buildMap {
            for (word in set("minute", "minutes", "دقيقه", "دقايق", "دقائق")) put(word, 1)
            for (word in set("hour", "hours", "ساعه", "ساعات")) put(word, 60)
        }
        /** Durations said as a single word after "after". */
        private val ONE_UNIT = mapOf(normalize("ساعة") to 60, normalize("ساعتين") to 120, normalize("دقيقة") to 1, normalize("دقيقتين") to 2)

        private val FIXED: Map<String, VoiceCommand> = buildMap {
            fun add(command: VoiceCommand, vararg phrases: String) = phrases.forEach { put(normalize(it), command) }
            add(VoiceCommand.CloseAll, "close all", "close all windows", "close everything", "اقفل كل حاجه", "اقفل الكل", "اغلق الكل", "اقفل كل النوافذ")
            add(VoiceCommand.Exit, "exit", "exit spatial mode", "quit", "اخرج", "خروج", "اطلع بره")
            add(VoiceCommand.Recenter, "recenter", "recentre", "re center", "center view", "وسط العرض", "ظبط المنتصف")
            add(VoiceCommand.Arrange, "arrange", "arrange windows", "رتب", "رتب النوافذ", "رتب الشبابيك")
            add(VoiceCommand.Cinema, "cinema", "cinema mode", "وضع السينما", "سينما")
            add(VoiceCommand.Photo, "take photo", "take a photo", "screenshot", "take screenshot", "صور", "خد صوره", "صور الشاشه")
            add(VoiceCommand.Open(AppType.HOME), "go home", "home", "الرئيسيه")
            add(VoiceCommand.Workspace(Space.WORK, false), "work space", "work mode", "مساحه الشغل", "وضع الشغل")
            add(VoiceCommand.Workspace(Space.STUDY, false), "study space", "study mode", "مساحه المذاكره", "وضع المذاكره")
            add(VoiceCommand.Workspace(Space.CINEMA, false), "cinema space", "movie mode", "مساحه الافلام", "وضع الافلام")
            add(VoiceCommand.Workspace(Space.WORK, true), "save work space", "احفظ مساحه الشغل")
            add(VoiceCommand.Workspace(Space.STUDY, true), "save study space", "احفظ مساحه المذاكره")
            add(VoiceCommand.Workspace(Space.CINEMA, true), "save cinema space", "احفظ مساحه الافلام")
        }

        private val PREFIXES: List<Pair<List<String>, (String) -> VoiceCommand>> = buildList<Pair<List<String>, (String) -> VoiceCommand>> {
            fun add(build: (String) -> VoiceCommand, vararg prefixes: String) =
                prefixes.forEach { add(normalize(it).split(' ') to build) }
            add({ VoiceCommand.Type(it) }, "type", "write", "اكتب")
            add({ VoiceCommand.Search(it) }, "search for", "search", "google", "ابحث عن", "ابحث علي", "دور علي", "ابحث", "سيرش علي")
            add({ VoiceCommand.Find(it) }, "find in page", "find on page", "find", "دور في الصفحه", "ابحث في الصفحه")
            add({ VoiceCommand.GoTo(it) }, "go to", "visit", "open website", "افتح موقع", "روح علي موقع", "روح لموقع", "ادخل علي")
            add({ VoiceCommand.ClickLabel(it) }, "click on", "click", "tap on", "press on", "اضغط علي", "دوس علي")
            add({ VoiceCommand.AddTask(it) }, "add task", "new task", "ضيف مهمه", "مهمه جديده")
        }.sortedByDescending { it.first.size }

        private val TIMER = listOf(
            Regex("(?:set (?:a )?)?timer (?:for )?(\\S+) minutes?"), Regex("(\\S+) minutes? timer"),
            Regex("(?:اعمل |شغل )?(?:مؤقت|تايمر) (\\S+) (?:دقيقه|دقايق|دقائق)")
        )
        private val NUMBERS = mapOf(
            "one" to 1, "two" to 2, "three" to 3, "five" to 5, "ten" to 10, "fifteen" to 15, "twenty" to 20,
            "thirty" to 30, "واحد" to 1, "خمس" to 5, "خمسه" to 5, "عشر" to 10, "عشره" to 10
        )

        /** App names, English first. */
        val NAMES: Map<AppType, Set<String>> = mapOf(
            AppType.HOME to set("home", "الرئيسيه", "هوم"),
            AppType.BROWSER to set("browser", "web browser", "المتصفح", "متصفح"),
            AppType.NOTES to set("notes", "note", "الملاحظات", "ملاحظات", "النوتس"),
            AppType.CALCULATOR to set("calculator", "الاله الحاسبه", "اله حاسبه", "الحاسبه"),
            AppType.CLOCK to set("clock", "timer", "stopwatch", "timer window", "الساعه", "المؤقت"),
            AppType.MEDIA to set("player", "video player", "media", "music", "song", "gaana", "المشغل", "مشغل الفيديو"),
            AppType.SETTINGS to set("settings", "الاعدادات", "اعدادات"),
            AppType.CENTER to set("control center", "controls", "مركز التحكم"),
            AppType.KEYBOARD to set("keyboard", "الكيبورد", "لوحه المفاتيح"),
            AppType.TUTORIAL to set("tutorial", "help", "التدريب", "المساعده"),
            AppType.PHOTOS to set("photos", "gallery", "photo 3d", "3d photo", "الصور", "المعرض"),
            AppType.FILES to set("files", "my files", "الملفات", "ملفات", "ملفاتي"),
            AppType.CAMERA to set("camera", "capture", "الكاميرا", "التصوير"),
            AppType.PRACTICE to set("practice", "hand practice", "gestures", "التدريب", "تدريب اليد"),
            AppType.CHECKUP to set("check up", "checkup", "performance", "الفحص", "الاداء"),
            AppType.SPACES to set("shortcuts", "my shortcuts", "spaces", "اختصاراتي", "المساحات"),
            AppType.FIT to set("screen fit", "headset fit", "fit screens", "lens settings", "ضبط الشاشتين", "ضبط النضاره"),
            AppType.TASKS to set("tasks", "to do", "todo list", "to do list", "المهام", "مهامي"),
            AppType.CALENDAR to set("calendar", "التقويم", "النتيجه"),
            AppType.PAINT to set("paint", "drawing", "draw", "air writing", "air write", "الرسم", "الرسام"),
            AppType.CONVERTER to set("converter", "unit converter", "المحول", "محول الوحدات"),
            AppType.GAMES to set("games", "game", "الالعاب", "العاب"),
            AppType.WEATHER to set("weather", "الطقس", "الجو"),
            AppType.VOICE to set("voice", "voice control", "التحكم الصوتي", "الصوت"),
            AppType.ASSISTANT to set("assistant", "julie", "المساعد")
        )
    }
}
