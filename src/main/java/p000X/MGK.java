package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGK[] A01;
    public static final MGK A02;
    public static final MGK A03;
    public static final MGK A04;
    public static final MGK A05;

    static {
        MGK mgk = new MGK("APPROVED", 0);
        A02 = mgk;
        MGK mgk2 = new MGK("DENIED", 1);
        A04 = mgk2;
        MGK mgk3 = new MGK("DISMISSED", 2);
        A05 = mgk3;
        MGK mgk4 = new MGK("BACKED", 3);
        A03 = mgk4;
        MGK[] mgkArr = {mgk, mgk2, mgk3, mgk4};
        A01 = mgkArr;
        A00 = AbstractC269016z.A00(mgkArr);
    }

    public MGK(String str, int i) {
    }

    public static MGK valueOf(String str) {
        return (MGK) Enum.valueOf(MGK.class, str);
    }

    public static MGK[] values() {
        return (MGK[]) A01.clone();
    }
}
