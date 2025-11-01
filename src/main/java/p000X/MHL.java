package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHL[] A01;
    public static final MHL A02;
    public static final MHL A03;
    public static final MHL A04;
    public final String value;

    static {
        MHL mhl = new MHL("OPT_IN", 0, "opt_in");
        A03 = mhl;
        MHL mhl2 = new MHL("NOT_OPT_IN", 1, "not_opt_in");
        A02 = mhl2;
        MHL mhl3 = new MHL("OPT_OUT", 2, "opt_out");
        A04 = mhl3;
        MHL[] mhlArr = {mhl, mhl2, mhl3};
        A01 = mhlArr;
        A00 = AbstractC269016z.A00(mhlArr);
    }

    public MHL(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHL valueOf(String str) {
        return (MHL) Enum.valueOf(MHL.class, str);
    }

    public static MHL[] values() {
        return (MHL[]) A01.clone();
    }
}
