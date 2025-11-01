package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MG8 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MG8[] A01;
    public static final MG8 A02;
    public static final MG8 A03;
    public static final MG8 A04;

    static {
        MG8 mg8 = new MG8("UPDATE", 0);
        A04 = mg8;
        MG8 mg82 = new MG8("IGNORE", 1);
        A02 = mg82;
        MG8 mg83 = new MG8("REMOVE", 2);
        A03 = mg83;
        MG8[] mg8Arr = {mg8, mg82, mg83};
        A01 = mg8Arr;
        A00 = AbstractC269016z.A00(mg8Arr);
    }

    public MG8(String str, int i) {
        super(str, i);
    }

    public static MG8 valueOf(String str) {
        return (MG8) Enum.valueOf(MG8.class, str);
    }

    public static MG8[] values() {
        return (MG8[]) A01.clone();
    }
}
