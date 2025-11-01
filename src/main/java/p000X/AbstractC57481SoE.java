package p000X;

import kotlin.Deprecated;

/* renamed from: X.SoE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57481SoE {
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHT sht, InterfaceC60066U6b interfaceC60066U6b, C53292Zf c53292Zf, int i, int i2) {
        SHT sht2 = sht;
        C53292Zf c53292Zf2 = c53292Zf;
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60066U6b, 0);
        interfaceC10960Sg.DCg(775397474);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60066U6b) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, c53292Zf2);
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, sht);
        }
        if ((iA03 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                c53292Zf2 = AbstractC53282Ze.A0A;
            }
            if (i5 != 0) {
                sht2 = SHT.A02;
            }
            int i6 = iA03 >> 3;
            AbstractC58551TNn.A00(interfaceC10960Sg, ucc2, sht2, interfaceC60066U6b, c53292Zf2, (iA03 & 14) | (i6 & 112) | (i6 & 896) | ((iA03 << 6) & 7168), 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59999U3l(i, i2, 0, interfaceC60066U6b, ucc2, c53292Zf2, sht2));
        }
    }
}
