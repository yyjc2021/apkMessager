package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK5[] A01;
    public static final CK5 A02;
    public static final CK5 A03;
    public static final CK5 A04;
    public static final CK5 A05;
    public static final CK5 A06;

    static {
        CK5 ck5 = new CK5("LOADING", 0);
        A04 = ck5;
        CK5 ck52 = new CK5("PREVIEW", 1);
        A05 = ck52;
        CK5 ck53 = new CK5("IN_PROGRESS", 2);
        A03 = ck53;
        CK5 ck54 = new CK5("SUCCESS", 3);
        A06 = ck54;
        CK5 ck55 = new CK5("FAILURE", 4);
        A02 = ck55;
        CK5[] ck5Arr = {ck5, ck52, ck53, ck54, ck55};
        A01 = ck5Arr;
        A00 = AbstractC269016z.A00(ck5Arr);
    }

    public CK5(String str, int i) {
    }

    public static CK5 valueOf(String str) {
        return (CK5) Enum.valueOf(CK5.class, str);
    }

    public static CK5[] values() {
        return (CK5[]) A01.clone();
    }
}
