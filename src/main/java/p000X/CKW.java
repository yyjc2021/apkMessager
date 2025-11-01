package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKW[] A01;
    public static final CKW A02;
    public static final CKW A03;
    public static final CKW A04;
    public static final CKW A05;
    public static final CKW A06;
    public static final CKW A07;
    public static final CKW A08;
    public static final CKW A09;
    public static final CKW A0A;
    public static final CKW A0B;
    public static final CKW A0C;
    public static final CKW A0D;
    public static final CKW A0E;
    public static final CKW A0F;
    public static final CKW A0G;
    public static final CKW A0H;
    public static final CKW A0I;

    static {
        CKW ckw = new CKW("Setup", 0);
        A0H = ckw;
        CKW ckw2 = new CKW("Restore", 1);
        A0G = ckw2;
        CKW ckw3 = new CKW("InvalidPinReset", 2);
        A0A = ckw3;
        CKW ckw4 = new CKW("InvalidPinRestore", 3);
        A0B = ckw4;
        CKW ckw5 = new CKW("OptOut", 4);
        A0C = ckw5;
        CKW ckw6 = new CKW("SkipNux", 5);
        A0I = ckw6;
        CKW ckw7 = new CKW("Error", 6);
        A08 = ckw7;
        CKW ckw8 = new CKW("FinishNux", 7);
        A09 = ckw8;
        CKW ckw9 = new CKW("PasskeyUpsell", 8);
        A0D = ckw9;
        CKW ckw10 = new CKW("DefaultEbUpsell", 9);
        A05 = ckw10;
        CKW ckw11 = new CKW("DefaultEbUpsellPinHardBlock", 10);
        A06 = ckw11;
        CKW ckw12 = new CKW("AutoEbUpsellHardblock", 11);
        A03 = ckw12;
        CKW ckw13 = new CKW("AutoEbUpsellFirstNotice", 12);
        A02 = ckw13;
        CKW ckw14 = new CKW("AutoEbUpsellSecondNotice", 13);
        A04 = ckw14;
        CKW ckw15 = new CKW("EmployeeRcMigration", 14);
        A07 = ckw15;
        CKW ckw16 = new CKW("RcMigration", 15);
        A0F = ckw16;
        CKW ckw17 = new CKW("PinReminder", 16);
        A0E = ckw17;
        CKW[] ckwArr = {ckw, ckw2, ckw3, ckw4, ckw5, ckw6, ckw7, ckw8, ckw9, ckw10, ckw11, ckw12, ckw13, ckw14, ckw15, ckw16, ckw17};
        A01 = ckwArr;
        A00 = AbstractC269016z.A00(ckwArr);
    }

    public CKW(String str, int i) {
    }

    public static CKW valueOf(String str) {
        return (CKW) Enum.valueOf(CKW.class, str);
    }

    public static CKW[] values() {
        return (CKW[]) A01.clone();
    }
}
