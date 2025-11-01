package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK1[] A01;
    public static final CK1 A02;
    public static final CK1 A03;
    public static final CK1 A04;
    public static final CK1 A05;
    public static final CK1 A06;

    static {
        CK1 ck1 = new CK1("ON_CONFIGURE", 0);
        A02 = ck1;
        CK1 ck12 = new CK1("ON_CREATE", 1);
        A03 = ck12;
        CK1 ck13 = new CK1("ON_UPGRADE", 2);
        A06 = ck13;
        CK1 ck14 = new CK1("ON_DOWNGRADE", 3);
        A04 = ck14;
        CK1 ck15 = new CK1("ON_OPEN", 4);
        A05 = ck15;
        CK1[] ck1Arr = {ck1, ck12, ck13, ck14, ck15};
        A01 = ck1Arr;
        A00 = AbstractC269016z.A00(ck1Arr);
    }

    public CK1(String str, int i) {
    }

    public static CK1 valueOf(String str) {
        return (CK1) Enum.valueOf(CK1.class, str);
    }

    public static CK1[] values() {
        return (CK1[]) A01.clone();
    }
}
