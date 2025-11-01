package p000X;

import com.facebook.orca.R$dimen.C01882;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2IH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2IH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2IH[] A01;
    public static final C2IH A02;
    public static final C2IH A03;
    public static final C2IH A04;
    public static final C2IH A05;
    public static final C2IH A06;
    public static final C2IH A07;
    public static final C2IH A08;
    public static final C2IH A09;
    public static final C2IH A0A;
    public static final C2IH A0B;
    public static final C2IH A0C;
    public final int textSizeResId;
    public final int textSizeSp;

    static {
        C2IH c2ih = new C2IH("SIZE_48", 0, C01882._name_removed__res_0x7f190105, 48);
        A0C = c2ih;
        C2IH c2ih2 = new C2IH("SIZE_28", 1, C01882._name_removed__res_0x7f1900ca, 28);
        A0B = c2ih2;
        C2IH c2ih3 = new C2IH("SIZE_24", 2, C01882._name_removed__res_0x7f19005f, 24);
        A0A = c2ih3;
        C2IH c2ih4 = new C2IH("SIZE_20", 3, C01882._name_removed__res_0x7f190062, 20);
        A09 = c2ih4;
        C2IH c2ih5 = new C2IH("SIZE_18", 4, C01882._name_removed__res_0x7f19007e, 18);
        A08 = c2ih5;
        C2IH c2ih6 = new C2IH("SIZE_16", 5, C01882._name_removed__res_0x7f190031, 16);
        A07 = c2ih6;
        C2IH c2ih7 = new C2IH("SIZE_14", 6, C01882._name_removed__res_0x7f190017, 14);
        A06 = c2ih7;
        C2IH c2ih8 = new C2IH("SIZE_13", 7, C01882._name_removed__res_0x7f19001d, 13);
        A05 = c2ih8;
        C2IH c2ih9 = new C2IH("SIZE_12", 8, C01882._name_removed__res_0x7f190030, 12);
        A04 = c2ih9;
        C2IH c2ih10 = new C2IH("SIZE_11", 9, C01882._name_removed__res_0x7f190034, 11);
        A03 = c2ih10;
        C2IH c2ih11 = new C2IH("SIZE_10", 10, C01882._name_removed__res_0x7f1900b9, 10);
        A02 = c2ih11;
        C2IH[] c2ihArr = {c2ih, c2ih2, c2ih3, c2ih4, c2ih5, c2ih6, c2ih7, c2ih8, c2ih9, c2ih10, c2ih11};
        A01 = c2ihArr;
        A00 = AbstractC269016z.A00(c2ihArr);
    }

    public C2IH(String str, int i, int i2, int i3) {
        this.textSizeResId = i2;
        this.textSizeSp = i3;
    }

    public static C2IH valueOf(String str) {
        return (C2IH) Enum.valueOf(C2IH.class, str);
    }

    public static C2IH[] values() {
        return (C2IH[]) A01.clone();
    }
}
