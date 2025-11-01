package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLT[] A01;
    public static final CLT A02;
    public static final CLT A03;
    public static final CLT A04;
    public static final CLT A05;
    public static final CLT A06;
    public static final CLT A07;
    public static final CLT A08;
    public static final CLT A09;
    public static final CLT A0A;
    public static final CLT A0B;
    public static final CLT A0C;
    public static final CLT A0D;
    public static final CLT A0E;
    public static final CLT A0F;
    public static final CLT A0G;
    public static final CLT A0H;
    public static final CLT A0I;
    public final EnumC25916CJo type;

    static {
        EnumC25916CJo enumC25916CJo = EnumC25916CJo.A05;
        CLT clt = new CLT(enumC25916CJo, "SoftNux", 0);
        A0I = clt;
        EnumC25916CJo enumC25916CJo2 = EnumC25916CJo.A02;
        CLT clt2 = new CLT(enumC25916CJo2, "HardNux", 1);
        A0A = clt2;
        CLT clt3 = new CLT(enumC25916CJo, "GDriveSoftNux", 2);
        A09 = clt3;
        CLT clt4 = new CLT(enumC25916CJo2, "GDriveHardNux", 3);
        A08 = clt4;
        CLT clt5 = new CLT(enumC25916CJo, "ResetPinSoftNux", 4);
        A0H = clt5;
        CLT clt6 = new CLT(enumC25916CJo2, "ResetPinHardNux", 5);
        A0G = clt6;
        CLT clt7 = new CLT(enumC25916CJo, "ConfirmPinSoftNux", 6);
        A07 = clt7;
        CLT clt8 = new CLT(enumC25916CJo2, "ConfirmPinHardNux", 7);
        A06 = clt8;
        EnumC25916CJo enumC25916CJo3 = EnumC25916CJo.A03;
        CLT clt9 = new CLT(enumC25916CJo3, "LeakageGDriveHardNux", 8);
        A0B = clt9;
        CLT clt10 = new CLT(enumC25916CJo3, "LeakageHsmHardNux", 9);
        A0C = clt10;
        EnumC25916CJo enumC25916CJo4 = EnumC25916CJo.A04;
        CLT clt11 = new CLT(enumC25916CJo4, "NewUserOnboardingNux", 10);
        A0E = clt11;
        CLT clt12 = new CLT(enumC25916CJo4, "NewUserEducationalOnboardingNux", 11);
        A0D = clt12;
        CLT clt13 = new CLT(enumC25916CJo, "AutoEbFirstNoticeNux", 12);
        A02 = clt13;
        CLT clt14 = new CLT(enumC25916CJo, "AutoEbSecondNoticeNux", 13);
        A05 = clt14;
        CLT clt15 = new CLT(enumC25916CJo2, "AutoEbHardNux", 14);
        A03 = clt15;
        CLT clt16 = new CLT(enumC25916CJo4, "AutoEbNewUserNux", 15);
        A04 = clt16;
        CLT clt17 = new CLT(enumC25916CJo, "NoEligibleTouchPoint", 16);
        A0F = clt17;
        CLT[] cltArr = {clt, clt2, clt3, clt4, clt5, clt6, clt7, clt8, clt9, clt10, clt11, clt12, clt13, clt14, clt15, clt16, clt17};
        A01 = cltArr;
        A00 = AbstractC269016z.A00(cltArr);
    }

    public CLT(EnumC25916CJo enumC25916CJo, String str, int i) {
        this.type = enumC25916CJo;
    }

    public static CLT valueOf(String str) {
        return (CLT) Enum.valueOf(CLT.class, str);
    }

    public static CLT[] values() {
        return (CLT[]) A01.clone();
    }
}
