package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHG[] A01;
    public static final MHG A02;
    public static final MHG A03;
    public final int value;

    static {
        MHG mhg = new MHG("LIBSODIUM_SECRETBOX", 0, 1);
        A03 = mhg;
        MHG mhg2 = new MHG("INVALID", 1, 0);
        A02 = mhg2;
        MHG[] mhgArr = {mhg, mhg2};
        A01 = mhgArr;
        A00 = AbstractC269016z.A00(mhgArr);
    }

    public MHG(String str, int i, int i2) {
        this.value = i2;
    }

    public static MHG valueOf(String str) {
        return (MHG) Enum.valueOf(MHG.class, str);
    }

    public static MHG[] values() {
        return (MHG[]) A01.clone();
    }
}
