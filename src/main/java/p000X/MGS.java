package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGS[] A01;
    public static final MGS A02;
    public static final MGS A03;
    public static final MGS A04;
    public static final MGS A05;
    public static final MGS A06;

    static {
        MGS mgs = new MGS("SUCCESS", 0);
        A05 = mgs;
        MGS mgs2 = new MGS("CRYPTO_ERROR", 1);
        A02 = mgs2;
        MGS mgs3 = new MGS("NATIVE_ARRAY_ERROR", 2);
        A04 = mgs3;
        MGS mgs4 = new MGS("INPUT_SIZE_ERROR", 3);
        A03 = mgs4;
        MGS mgs5 = new MGS("VERSION_NOT_SUPPORTED", 4);
        A06 = mgs5;
        MGS[] mgsArr = {mgs, mgs2, mgs3, mgs4, mgs5, new MGS("MESSAGE_ERROR", 5)};
        A01 = mgsArr;
        A00 = AbstractC269016z.A00(mgsArr);
    }

    public MGS(String str, int i) {
    }

    public static MGS valueOf(String str) {
        return (MGS) Enum.valueOf(MGS.class, str);
    }

    public static MGS[] values() {
        return (MGS[]) A01.clone();
    }
}
