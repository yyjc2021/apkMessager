package p000X;

import kotlin.Deprecated;

/* renamed from: X.So9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57476So9 {
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SU0 su0, int i, int i2, boolean z, boolean z2) {
        C11000Sk c11000Sk;
        long j;
        SU0 su02 = su0;
        boolean z3 = z2;
        boolean z4 = z;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1112554653);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEh(z4) ? 1 : 0);
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z3);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, su02);
        }
        if ((iA03 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                z4 = false;
            }
            if (i5 != 0) {
                z3 = true;
            }
            if (i6 != 0) {
                su02 = SU0.A02;
            }
            if (!z3) {
                interfaceC10960Sg.DCf(-997395505);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A09;
            } else if (!z4) {
                interfaceC10960Sg.DCf(-997393750);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0S;
            } else if (su02 == SU0.A03) {
                interfaceC10960Sg.DCf(-997391636);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A08;
            } else {
                interfaceC10960Sg.DCf(-997390105);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A00;
            }
            C11000Sk.A0p(c11000Sk, false);
            AbstractC57477SoA.A00(interfaceC10960Sg, ucc2, null, z4 ? EnumC34131dQ.A1p : EnumC34131dQ.A1z, EnumC45771zl.SIZE_32, null, ((iA03 << 3) & 112) | 199680, 16, j);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59998U3k(ucc2, su02, i, i2, 0, z4, z3));
        }
    }
}
