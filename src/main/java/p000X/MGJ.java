package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGJ[] A01;
    public static final MGJ A02;
    public static final MGJ A03;
    public static final MGJ A04;
    public static final MGJ A05;

    static {
        MGJ mgj = new MGJ("APPROVED", 0);
        A02 = mgj;
        MGJ mgj2 = new MGJ("DENIED", 1);
        A04 = mgj2;
        MGJ mgj3 = new MGJ("DISMISSED", 2);
        A05 = mgj3;
        MGJ mgj4 = new MGJ("BACKED", 3);
        A03 = mgj4;
        MGJ[] mgjArr = {mgj, mgj2, mgj3, mgj4};
        A01 = mgjArr;
        A00 = AbstractC269016z.A00(mgjArr);
    }

    public MGJ(String str, int i) {
    }

    public static MGJ valueOf(String str) {
        return (MGJ) Enum.valueOf(MGJ.class, str);
    }

    public static MGJ[] values() {
        return (MGJ[]) A01.clone();
    }
}
