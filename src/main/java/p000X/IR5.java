package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IR5 extends C1H4 {
    public final EnumC40032Iyw A00;
    public final String A01;
    public final String A02;
    public final Function1 A03;
    public final long A04;
    public final C29X A05;
    public final C29X A06;
    public final EnumC40033Iyx A07;
    public final EnumC40033Iyx A08;
    public final Integer A09;
    public final String A0A;
    public final Function0 A0B;
    public final boolean A0C;

    public IR5(C29X c29x, C29X c29x2, EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, Integer num, String str, String str2, String str3, Function0 function0, Function1 function1, long j, boolean z) {
        C24750yX.A0G(num, 10);
        this.A02 = str;
        this.A00 = enumC40032Iyw;
        this.A05 = c29x;
        this.A07 = enumC40033Iyx;
        this.A08 = enumC40033Iyx2;
        this.A04 = j;
        this.A0A = str2;
        this.A0C = z;
        this.A03 = function1;
        this.A09 = num;
        this.A0B = function0;
        this.A01 = str3;
        this.A06 = c29x2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0046 A[PHI: r1 r3
      0x0046: PHI (r1v2 X.2qy) = (r1v1 X.2qy), (r1v5 X.2qy) binds: [B:35:0x0043, B:29:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r3v1 X.29X) = (r3v0 X.29X), (r3v4 X.29X) binds: [B:35:0x0043, B:29:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C38575IQr A05(C1GB c1gb, Function0 function0) {
        C61692qy c61692qyA0t;
        String str = this.A01;
        C29X c29x = null;
        C29X c29xA0d = this.A06;
        String str2 = this.A0A;
        if (str != null) {
            if (str2 != null) {
                C61692qy c61692qyA0t2 = AbstractC165607oQ.A0t(C0RG.A0N, str2, 0);
                if (c29xA0d == C29X.A02) {
                    c29xA0d = null;
                }
                c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61692qyA0t2);
            }
            c61692qyA0t = AbstractC165617oR.A0S(C0RG.A0D, str);
            if (c29xA0d != C29X.A02) {
                c29x = c29xA0d;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        } else if (str2 != null) {
            c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0N, str2, 0);
            if (c29xA0d != C29X.A02) {
            }
            c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        }
        Integer num = C0RG.A00;
        return AbstractC36435HSq.A16(c1gb, c29xA0d, new KKZ(num, num, C0RG.A0C), function0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0130 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dd  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer num;
        int iIntValue;
        double d;
        long jDoubleToRawLongBits;
        long jA0G;
        boolean z;
        C2H4 c2h4A0V;
        C1GB c1gb;
        int iIntValue2;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4A02);
        EnumC40033Iyx enumC40033Iyx = this.A07;
        boolean zBWM = interfaceC44222Kt4A02.BWM();
        int iAGo = interfaceC44803L6iA00.AGo(enumC40033Iyx, zBWM);
        int iAGo2 = interfaceC44803L6iA00.AGo(this.A08, zBWM);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(50.0d);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setColor(iAGo2);
        gradientDrawableA09.setCornerRadius(AbstractC22358AkJ.A01(c479229a, jDoubleToRawLongBits2));
        EnumC40032Iyw enumC40032Iyw = this.A00;
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, new C22500Ame(iAGo, 23, c479229a, this), AnonymousClass001.A1a(enumC40032Iyw, iAGo));
        String str = this.A02;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            if (enumC40032Iyw == null) {
                if (!AbstractC18130li.A0Q(str)) {
                    num = C0RG.A01;
                }
                iIntValue = num.intValue();
                if (iIntValue != 1) {
                }
                jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
                jA0G = AbstractC165627oS.A0G();
                C29Y c29y = C29X.A02;
                C29X c29xA0U = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, jA0G);
                Integer num2 = C0RG.A00;
                C29X c29xA0M = AbstractC22362AkN.A0M(C61692qy.A01(c29xA0U, num2, gradientDrawableA09, 2), 32.0d, 0);
                z = this.A0C;
                C29X c29xA00 = AbstractC120875mq.A00(c29xA0M, z ? 1.0f : 0.45f).A00(this.A06);
                C41681s6 c41681s6 = c479229a.A06;
                c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                c1gb = (C1GB) this.A0B.invoke();
                if (c1gb != null) {
                }
                if (str != null) {
                }
                AnonymousClass271 anonymousClass271A0Z = C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
                if (!z) {
                }
            }
            iIntValue = num.intValue();
            if (iIntValue != 1) {
            }
            jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
            jA0G = AbstractC165627oS.A0G();
            C29Y c29y2 = C29X.A02;
            C29X c29xA0U2 = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, jA0G);
            Integer num22 = C0RG.A00;
            C29X c29xA0M2 = AbstractC22362AkN.A0M(C61692qy.A01(c29xA0U2, num22, gradientDrawableA09, 2), 32.0d, 0);
            z = this.A0C;
            C29X c29xA002 = AbstractC120875mq.A00(c29xA0M2, z ? 1.0f : 0.45f).A00(this.A06);
            C41681s6 c41681s62 = c479229a.A06;
            c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            c1gb = (C1GB) this.A0B.invoke();
            if (c1gb != null) {
            }
            if (str != null) {
            }
            AnonymousClass271 anonymousClass271A0Z2 = C2H5.A0Z(c41681s62, c2h4A0V, c29xA002);
            if (!z) {
            }
        } else {
            if (enumC40032Iyw == null) {
                C18960nH.A0F("MetaAiOverlayButton", "Button has no label or icon.");
                return null;
            }
            if (str != null) {
            }
            iIntValue = num.intValue();
            if (iIntValue != 1) {
                d = 12.0d;
            } else {
                if (iIntValue != 2) {
                    if (iIntValue != 0) {
                        throw C18N.A16();
                    }
                    jDoubleToRawLongBits = AbstractC165617oR.A04();
                    jA0G = jDoubleToRawLongBits;
                    C29Y c29y22 = C29X.A02;
                    C29X c29xA0U22 = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, jA0G);
                    Integer num222 = C0RG.A00;
                    C29X c29xA0M22 = AbstractC22362AkN.A0M(C61692qy.A01(c29xA0U22, num222, gradientDrawableA09, 2), 32.0d, 0);
                    z = this.A0C;
                    C29X c29xA0022 = AbstractC120875mq.A00(c29xA0M22, z ? 1.0f : 0.45f).A00(this.A06);
                    C41681s6 c41681s622 = c479229a.A06;
                    c2h4A0V = AbstractC165627oS.A0V(c41681s622);
                    c1gb = (C1GB) this.A0B.invoke();
                    if (c1gb != null) {
                        c2h4A0V.A00(c1gb);
                    } else if (drawableA01 != null) {
                        AbstractC22363AkO.A0w(drawableA01, c2h4A0V.A00, c2h4A0V, C61682qx.A00(null, C0RG.A0B, 0, num == num222 ? AbstractC165617oR.A04() : this.A04).A00(this.A05), 0);
                    }
                    if (str != null && !AbstractC18130li.A0Q(str)) {
                        iIntValue2 = this.A09.intValue();
                        if (iIntValue2 == 0 && iIntValue2 != 1) {
                            throw C18N.A16();
                        }
                        c2h4A0V.A00(new IQW(null, null, EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, new C42755KKc(EnumC40033Iyx.A27, EnumC40028Iys.A0l, null), C39408IoY.A00, str, null, null, 0, 0, false));
                    }
                    AnonymousClass271 anonymousClass271A0Z22 = C2H5.A0Z(c41681s622, c2h4A0V, c29xA0022);
                    if (!z) {
                        return anonymousClass271A0Z22;
                    }
                    String str2 = this.A01;
                    if (str2 == null) {
                        return A05(anonymousClass271A0Z22, C43762Kkk.A01(this, 29));
                    }
                    C43984Kob c43984KobA00 = C43984Kob.A00(this, 11);
                    C41744Jmp c41744JmpA00 = C41744Jmp.A00(str2);
                    C57162hE c57162hE = c41744JmpA00.A00;
                    C38575IQr c38575IQrA05 = A05(anonymousClass271A0Z22, C43754Kkc.A00(c41744JmpA00, c43984KobA00, 24));
                    AbstractC138016dJ.A00(c38575IQrA05, c57162hE);
                    return c38575IQrA05;
                }
                d = 10.0d;
            }
            jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
            jA0G = AbstractC165627oS.A0G();
            C29Y c29y222 = C29X.A02;
            C29X c29xA0U222 = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, jA0G);
            Integer num2222 = C0RG.A00;
            C29X c29xA0M222 = AbstractC22362AkN.A0M(C61692qy.A01(c29xA0U222, num2222, gradientDrawableA09, 2), 32.0d, 0);
            z = this.A0C;
            C29X c29xA00222 = AbstractC120875mq.A00(c29xA0M222, z ? 1.0f : 0.45f).A00(this.A06);
            C41681s6 c41681s6222 = c479229a.A06;
            c2h4A0V = AbstractC165627oS.A0V(c41681s6222);
            c1gb = (C1GB) this.A0B.invoke();
            if (c1gb != null) {
            }
            if (str != null) {
                iIntValue2 = this.A09.intValue();
                if (iIntValue2 == 0) {
                }
                c2h4A0V.A00(new IQW(null, null, EnumC65342xb.TEXT_START, null, EnumC36706Hbu.TOP, new C42755KKc(EnumC40033Iyx.A27, EnumC40028Iys.A0l, null), C39408IoY.A00, str, null, null, 0, 0, false));
            }
            AnonymousClass271 anonymousClass271A0Z222 = C2H5.A0Z(c41681s6222, c2h4A0V, c29xA00222);
            if (!z) {
            }
        }
        num = AbstractC18130li.A0Q(str) ? C0RG.A00 : C0RG.A0C;
        iIntValue = num.intValue();
        if (iIntValue != 1) {
        }
        jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        jA0G = AbstractC165627oS.A0G();
        C29Y c29y2222 = C29X.A02;
        C29X c29xA0U2222 = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, jA0G);
        Integer num22222 = C0RG.A00;
        C29X c29xA0M2222 = AbstractC22362AkN.A0M(C61692qy.A01(c29xA0U2222, num22222, gradientDrawableA09, 2), 32.0d, 0);
        z = this.A0C;
        C29X c29xA002222 = AbstractC120875mq.A00(c29xA0M2222, z ? 1.0f : 0.45f).A00(this.A06);
        C41681s6 c41681s62222 = c479229a.A06;
        c2h4A0V = AbstractC165627oS.A0V(c41681s62222);
        c1gb = (C1GB) this.A0B.invoke();
        if (c1gb != null) {
        }
        if (str != null) {
        }
        AnonymousClass271 anonymousClass271A0Z2222 = C2H5.A0Z(c41681s62222, c2h4A0V, c29xA002222);
        if (!z) {
        }
    }
}
