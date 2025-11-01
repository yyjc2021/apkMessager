package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK8[] A01;
    public static final CK8 A02;
    public static final CK8 A03;
    public static final CK8 A04;
    public static final CK8 A05;
    public static final CK8 A06;

    static {
        CK8 ck8 = new CK8("Pin", 0);
        A04 = ck8;
        CK8 ck82 = new CK8("Gdrive", 1);
        A03 = ck82;
        CK8 ck83 = new CK8("StoreLocally", 2);
        A06 = ck83;
        CK8 ck84 = new CK8("FortyDigitCode", 3);
        A02 = ck84;
        CK8 ck85 = new CK8("RemindMeLater", 4);
        A05 = ck85;
        CK8[] ck8Arr = {ck8, ck82, ck83, ck84, ck85};
        A01 = ck8Arr;
        A00 = AbstractC269016z.A00(ck8Arr);
    }

    public CK8(String str, int i) {
    }

    public static CK8 valueOf(String str) {
        return (CK8) Enum.valueOf(CK8.class, str);
    }

    public static CK8[] values() {
        return (CK8[]) A01.clone();
    }
}
