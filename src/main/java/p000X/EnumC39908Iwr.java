package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39908Iwr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39908Iwr[] A01;
    public static final EnumC39908Iwr A02;
    public static final EnumC39908Iwr A03;
    public static final EnumC39908Iwr A04;
    public static final EnumC39908Iwr A05;
    public static final EnumC39908Iwr A06;
    public static final EnumC39908Iwr A07;
    public static final EnumC39908Iwr A08;
    public static final EnumC39908Iwr A09;
    public static final EnumC39908Iwr A0A;
    public static final EnumC39908Iwr A0B;
    public static final EnumC39908Iwr A0C;
    public static final EnumC39908Iwr A0D;
    public final String value;

    static {
        EnumC39908Iwr enumC39908Iwr = new EnumC39908Iwr("IMAGINE", 0, "imagine");
        A05 = enumC39908Iwr;
        EnumC39908Iwr enumC39908Iwr2 = new EnumC39908Iwr("RESPONSE_CARD", 1, "response_card");
        A09 = enumC39908Iwr2;
        EnumC39908Iwr enumC39908Iwr3 = new EnumC39908Iwr("WRITE_WITH_AI", 2, "write_with_ai");
        A0B = enumC39908Iwr3;
        EnumC39908Iwr enumC39908Iwr4 = new EnumC39908Iwr("WRITE_WITH_AI_MMLLM", 3, "write_with_ai_mmllm");
        A0D = enumC39908Iwr4;
        EnumC39908Iwr enumC39908Iwr5 = new EnumC39908Iwr("IMAGINE_EDIT", 4, "imagine_edit");
        A06 = enumC39908Iwr5;
        EnumC39908Iwr enumC39908Iwr6 = new EnumC39908Iwr("IMAGINE_EDIT_BACKDROP", 5, "imagine_edit_backdrop");
        A07 = enumC39908Iwr6;
        EnumC39908Iwr enumC39908Iwr7 = new EnumC39908Iwr("WRITE_WITH_AI_E2EE", 6, "write_with_ai_e2ee");
        A0C = enumC39908Iwr7;
        EnumC39908Iwr enumC39908Iwr8 = new EnumC39908Iwr("IG_STORIES_AI_CREATIVE_TOOLS", 7, "ig_stories_ai_creative_tools");
        A04 = enumC39908Iwr8;
        EnumC39908Iwr enumC39908Iwr9 = new EnumC39908Iwr("MUSIC_ASSISTANT", 8, "music_assistant");
        A08 = enumC39908Iwr9;
        EnumC39908Iwr enumC39908Iwr10 = new EnumC39908Iwr("VOICE", 9, "voice");
        A0A = enumC39908Iwr10;
        EnumC39908Iwr enumC39908Iwr11 = new EnumC39908Iwr("FAB_VOICE", 10, "fab_voice");
        A03 = enumC39908Iwr11;
        EnumC39908Iwr enumC39908Iwr12 = new EnumC39908Iwr("BIZ_VOICE_AGENT", 11, "biz_voice_agent");
        A02 = enumC39908Iwr12;
        EnumC39908Iwr[] enumC39908IwrArr = {enumC39908Iwr, enumC39908Iwr2, enumC39908Iwr3, enumC39908Iwr4, enumC39908Iwr5, enumC39908Iwr6, enumC39908Iwr7, enumC39908Iwr8, enumC39908Iwr9, enumC39908Iwr10, enumC39908Iwr11, enumC39908Iwr12, new EnumC39908Iwr("CONTEXTUAL_VOICE", 12, "contextual_voice")};
        A01 = enumC39908IwrArr;
        A00 = AbstractC269016z.A00(enumC39908IwrArr);
    }

    public EnumC39908Iwr(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC39908Iwr valueOf(String str) {
        return (EnumC39908Iwr) Enum.valueOf(EnumC39908Iwr.class, str);
    }

    public static EnumC39908Iwr[] values() {
        return (EnumC39908Iwr[]) A01.clone();
    }
}
