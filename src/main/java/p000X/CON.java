package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CON implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CON[] A01;
    public static final CON A02;
    public static final CON A03;
    public static final CON A04;
    public final String text;

    static {
        CON con = new CON("SHOW_MENTIONS", 0, "show_mentions");
        A03 = con;
        CON con2 = new CON("TRIGGER_MENTIONS", 1, "trigger_mentions");
        A04 = con2;
        CON con3 = new CON("SELECT_MENTION", 2, "select_mention");
        A02 = con3;
        CON[] conArr = {con, con2, con3};
        A01 = conArr;
        A00 = AbstractC269016z.A00(conArr);
    }

    public CON(String str, int i, String str2) {
        this.text = str2;
    }

    public static CON valueOf(String str) {
        return (CON) Enum.valueOf(CON.class, str);
    }

    public static CON[] values() {
        return (CON[]) A01.clone();
    }
}
