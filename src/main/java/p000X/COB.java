package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COB implements E6B {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COB[] A01;
    public static final COB A02;
    public static final COB A03;

    static {
        COB cob = new COB("TEXT", 0);
        A02 = cob;
        COB cob2 = new COB("VOICE", 1);
        A03 = cob2;
        COB[] cobArr = {cob, cob2};
        A01 = cobArr;
        A00 = AbstractC269016z.A00(cobArr);
    }

    public COB(String str, int i) {
    }

    public static COB valueOf(String str) {
        return (COB) Enum.valueOf(COB.class, str);
    }

    public static COB[] values() {
        return (COB[]) A01.clone();
    }
}
