package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMU {
    public static final SHY A00;
    public static final SHY A01;
    public static final TMU A02 = new TMU();

    static {
        SHY shy = SHY.A07;
        float f = shy.A02;
        float f2 = shy.A00;
        float f3 = shy.A06;
        float f4 = shy.A04;
        float f5 = shy.A05;
        float f6 = shy.A03;
        SHY shy2 = new SHY();
        shy2.A01 = 56.0f;
        shy2.A02 = f;
        shy2.A00 = f2;
        shy2.A06 = f3;
        shy2.A04 = f4;
        shy2.A05 = f5;
        shy2.A03 = f6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = shy2;
        A01 = shy;
    }

    public final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, String str, int i, int i2, boolean z) {
        boolean z2 = z;
        UCC ucc2 = ucc;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(399300783);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z2);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                z2 = true;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            TVj.A05(interfaceC10960Sg, ucc2, TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A02, str, (iA03 & 14) | 12582912 | (iA03 & 112), AbstractC57479SoC.A00(interfaceC10960Sg, null, 4, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T, z2));
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60000U3m(this, ucc2, str, i, i2, 1, z2));
        }
    }

    public final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, String str, int i, int i2, boolean z) {
        boolean z2 = z;
        UCC ucc2 = ucc;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(-941497461);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z2);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                z2 = true;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            TVj.A05(interfaceC10960Sg, ucc2, TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A0A, str, (iA03 & 14) | 12582912 | (iA03 & 112), AbstractC57479SoC.A00(interfaceC10960Sg, null, 4, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0O, z2));
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60000U3m(this, ucc2, str, i, i2, 2, z2));
        }
    }
}
