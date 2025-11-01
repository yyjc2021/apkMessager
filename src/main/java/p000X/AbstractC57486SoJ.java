package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.SoJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57486SoJ {
    @Deprecated(message = "Use MdsText with standard text styles if possible instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TNE tne, String str, Function1 function1, int i, int i2, int i3, int i4, int i5, boolean z) {
        Function1 function12 = function1;
        boolean z2 = z;
        int i6 = i3;
        int i7 = i2;
        int i8 = i;
        UCC ucc2 = ucc;
        AbstractC93754aD.A1K(str, tne);
        interfaceC10960Sg.DCg(-1157896569);
        int iA03 = (i5 & 1) != 0 ? i4 | 6 : (i4 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i4 : i4;
        int i9 = i5 & 2;
        if (i9 != 0) {
            iA03 |= 48;
        } else if ((i4 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((i5 & 4) != 0) {
            iA03 |= 384;
        } else if ((i4 & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tne);
        }
        int i10 = i5 & 8;
        if (i10 != 0) {
            iA03 |= 3072;
        } else if ((i4 & 3072) == 0) {
            iA03 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEe(i8) ? 1 : 0);
        }
        int i11 = i5 & 16;
        if (i11 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i4 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEe(i7) ? 1 : 0);
        }
        int i12 = i5 & 32;
        int iA08 = 196608;
        if (i12 != 0) {
            iA03 |= iA08;
        } else if ((i4 & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEe(i6) ? 1 : 0);
            iA03 |= iA08;
        }
        int i13 = i5 & 64;
        int iA06 = 1572864;
        if (i13 != 0) {
            iA03 |= iA06;
        } else if ((i4 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEh(z2) ? 1 : 0);
            iA03 |= iA06;
        }
        int i14 = i5 & 128;
        int iA0E = 12582912;
        if (i14 != 0) {
            iA03 |= iA0E;
        } else if ((i4 & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEi(function12) ? 1 : 0);
            iA03 |= iA0E;
        }
        if ((4793491 & iA03) == 4793490 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i9 != 0) {
                ucc2 = UCC.A00;
            }
            if (i10 != 0) {
                i8 = 2;
            }
            if (i11 != 0) {
                i7 = 1;
            }
            if (i12 != 0) {
                i6 = Integer.MAX_VALUE;
            }
            if (i13 != 0) {
                z2 = true;
            }
            if (i14 != 0) {
                function12 = null;
            }
            int i15 = iA03 << 3;
            z = z2;
            TSQ.A03(interfaceC10960Sg, ucc2, null, tne, str, function12, i8, i6, i7, (iA03 & 14) | (iA03 & 112) | (iA03 & 896) | ((iA03 >> 12) & 7168) | (57344 & i15) | ((iA03 >> 3) & 458752) | (3670016 & i15) | ((iA03 << 9) & 29360128), 768, z);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U41(ucc2, tne, str, function12, i8, i7, i6, i4, i5, z));
        }
    }
}
