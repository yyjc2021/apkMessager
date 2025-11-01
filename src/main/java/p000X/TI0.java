package p000X;

import kotlin.Deprecated;

/* loaded from: classes11.dex */
public abstract class TI0 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg) {
        A01(interfaceC10960Sg, null, null, null, 0, 15, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0028  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, EnumC56749SUj enumC56749SUj, Float f, int i, int i2, long j) {
        EnumC56749SUj enumC56749SUj2 = enumC56749SUj;
        Float f2 = f;
        long j2 = j;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(496463966);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                int i4 = interfaceC10960Sg.AEf(j2) ? 32 : 16;
                iA03 |= i4;
            }
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, f2);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, enumC56749SUj2);
        }
        if ((iA03 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i3 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i2 & 2) != 0) {
                    j2 = TUZ.A02((C11000Sk) interfaceC10960Sg, AbstractC57789SvB.A00).A0N;
                    iA03 &= -113;
                }
                if (i5 != 0) {
                    f2 = null;
                }
                if (i6 != 0) {
                    enumC56749SUj2 = EnumC56749SUj.A03;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 2) != 0) {
                    iA03 &= -113;
                }
            }
            interfaceC10960Sg.ARK();
            if (f2 == null) {
                interfaceC10960Sg.DCf(2014339762);
                float f3 = enumC56749SUj2.size;
                TUK.A01(interfaceC10960Sg, TUN.A01(TUN.A03(ucc2, f3), f3), enumC56749SUj2.strokeWidth, 0, 0, j2);
            } else {
                interfaceC10960Sg.DCf(2014527684);
                float f4 = enumC56749SUj2.size;
                TUK.A02(interfaceC10960Sg, TUN.A01(TUN.A03(ucc2, f4), f4), null, f2.floatValue(), enumC56749SUj2.strokeWidth, 0.0f, ((iA03 >> 6) & 14) | 27648, 192, j2, TVs.A04, false);
            }
            AbstractC56225RyY.A1H(interfaceC10960Sg);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59993U3f(ucc2, enumC56749SUj2, f2, i, i2, j2));
        }
    }
}
