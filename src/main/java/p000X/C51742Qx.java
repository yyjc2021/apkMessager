package p000X;

/* renamed from: X.2Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51742Qx {
    public static final C51742Qx A02;
    public static final C51742Qx A03;
    public static final C51742Qx A04;
    public static final C51742Qx A05;
    public static final C51742Qx A06;
    public static final C51742Qx A07;
    public static final C51742Qx A08;
    public static final C51742Qx A09;
    public static final C51742Qx A0A;
    public final Integer A00;
    public final Integer A01;

    static {
        Integer num = C0RG.A0j;
        Integer num2 = C0RG.A00;
        A09 = new C51742Qx(num, num2);
        Integer num3 = C0RG.A01;
        A07 = new C51742Qx(num, num3);
        Integer num4 = C0RG.A0C;
        A08 = new C51742Qx(num, num4);
        Integer num5 = C0RG.A0Y;
        Integer num6 = C0RG.A0N;
        A06 = new C51742Qx(num5, num6);
        A05 = new C51742Qx(num2, num6);
        A0A = new C51742Qx(num6, num6);
        A02 = new C51742Qx(num3, num6);
        A04 = new C51742Qx(C0RG.A0u, num6);
        A03 = new C51742Qx(num4, num6);
    }

    public C51742Qx(Integer num, Integer num2) {
        this.A00 = num;
        this.A01 = num2;
    }

    public String toString() {
        return AbstractC10760Rg.A0x("loginType=", AbstractC51732Qw.A00(this.A00), " registrationResult=", AbstractC51752Qz.A00(this.A01));
    }
}
