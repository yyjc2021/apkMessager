package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK3[] A01;
    public static final CK3 A02;
    public static final CK3 A03;
    public static final CK3 A04;
    public static final CK3 A05;
    public static final CK3 A06;

    static {
        CK3 ck3 = new CK3("AI_BOT_INSTRUCTION_EDITING", 0);
        A04 = ck3;
        CK3 ck32 = new CK3("AI_BOT_EXAMPLE_DIALOG_EDITING", 1);
        A02 = ck32;
        CK3 ck33 = new CK3("AI_BOT_INTRO_EDITING", 2);
        A05 = ck33;
        CK3 ck34 = new CK3("AI_BOT_ICEBREAKERS_EDITING", 3);
        A03 = ck34;
        CK3 ck35 = new CK3("AI_BOT_WELCOME_MESSAGES_EDITING", 4);
        A06 = ck35;
        CK3[] ck3Arr = {ck3, ck32, ck33, ck34, ck35};
        A01 = ck3Arr;
        A00 = AbstractC269016z.A00(ck3Arr);
    }

    public CK3(String str, int i) {
    }

    public static CK3 valueOf(String str) {
        return (CK3) Enum.valueOf(CK3.class, str);
    }

    public static CK3[] values() {
        return (CK3[]) A01.clone();
    }
}
