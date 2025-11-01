package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGC[] A01;
    public static final MGC A02;
    public static final MGC A03;
    public static final MGC A04;
    public static final MGC A05;

    static {
        MGC mgc = new MGC("NoConnection", 0);
        A03 = mgc;
        MGC mgc2 = new MGC("Wifi", 1);
        A05 = mgc2;
        MGC mgc3 = new MGC("Mobile", 2);
        A02 = mgc3;
        MGC mgc4 = new MGC("Other", 3);
        A04 = mgc4;
        MGC[] mgcArr = {mgc, mgc2, mgc3, mgc4};
        A01 = mgcArr;
        A00 = AbstractC269016z.A00(mgcArr);
    }

    public MGC(String str, int i) {
    }

    public static MGC valueOf(String str) {
        return (MGC) Enum.valueOf(MGC.class, str);
    }

    public static MGC[] values() {
        return (MGC[]) A01.clone();
    }
}
