package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK7[] A01;
    public static final CK7 A02;
    public static final CK7 A03;
    public static final CK7 A04;
    public static final CK7 A05;
    public static final CK7 A06;

    static {
        CK7 ck7 = new CK7("INITIAL", 0);
        A03 = ck7;
        CK7 ck72 = new CK7("IN_PROGRESS", 1);
        A04 = ck72;
        CK7 ck73 = new CK7("SUCCESS", 2);
        A06 = ck73;
        CK7 ck74 = new CK7("FAILURE", 3);
        A02 = ck74;
        CK7 ck75 = new CK7("NO_RC_IN_DEVICE", 4);
        A05 = ck75;
        CK7[] ck7Arr = {ck7, ck72, ck73, ck74, ck75};
        A01 = ck7Arr;
        A00 = AbstractC269016z.A00(ck7Arr);
    }

    public CK7(String str, int i) {
    }

    public static CK7 valueOf(String str) {
        return (CK7) Enum.valueOf(CK7.class, str);
    }

    public static CK7[] values() {
        return (CK7[]) A01.clone();
    }
}
