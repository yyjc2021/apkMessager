package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.THy */
/* loaded from: classes11.dex */
public abstract class AbstractC58475THy {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHY shy, InterfaceC60065U6a interfaceC60065U6a, Function0 function0, Function2 function2, Function2 function22, Function2 function23, int i, int i2, boolean z) {
        Function0 function02 = function0;
        SHY shy2 = shy;
        boolean z2 = z;
        InterfaceC60065U6a interfaceC60065U6a2 = interfaceC60065U6a;
        Function2 function24 = function23;
        Function2 function25 = function22;
        Function2 function26 = function2;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1198332542);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function26);
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function25);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function24);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, interfaceC60065U6a);
        }
        int i8 = i2 & 32;
        int iA0J = 196608;
        if (i8 != 0) {
            iA03 |= iA0J;
        } else if ((196608 & i) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z2);
            iA03 |= iA0J;
        }
        int i9 = i2 & 64;
        int iA06 = 1572864;
        if (i9 != 0) {
            iA03 |= iA06;
        } else if ((1572864 & i) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(shy) ? 1 : 0);
            iA03 |= iA06;
        }
        int i10 = i2 & 128;
        int iA0E = 12582912;
        if (i10 != 0) {
            iA03 |= iA0E;
        } else if ((12582912 & i) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEi(function02) ? 1 : 0);
            iA03 |= iA0E;
        }
        if ((4793491 & iA03) == 4793490 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                function26 = null;
            }
            if (i5 != 0) {
                function25 = null;
            }
            if (i6 != 0) {
                function24 = null;
            }
            if (i7 != 0) {
                interfaceC60065U6a2 = C58938TfM.A00;
            }
            if (i8 != 0) {
                z2 = true;
            }
            if (i9 != 0) {
                shy2 = SHY.A07;
            }
            if (i10 != 0) {
                function02 = null;
            }
            z = z2;
            AbstractC58494TJn.A00(interfaceC10960Sg, "i", "MdsListCell", AbstractC58461THe.A00(interfaceC10960Sg, new C60013U3z(1, ucc2, shy2, function02, interfaceC60065U6a2, function26, function25, function24, z), -739420086), 438);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U40(ucc2, shy2, interfaceC60065U6a2, function02, function26, function25, function24, i, i2, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, InterfaceC60065U6a interfaceC60065U6a, int i, boolean z) {
        interfaceC10960Sg.DCg(1813636619);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60065U6a) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEh(z) ? 1 : 0);
        }
        if ((iA03 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (interfaceC60065U6a instanceof C58938TfM) {
                interfaceC10960Sg.DCf(1454271124);
            } else if (interfaceC60065U6a instanceof C56547SHe) {
                interfaceC10960Sg.DCf(-1754202422);
                AbstractC57477SoA.A00(interfaceC10960Sg, null, null, ((C56547SHe) interfaceC60065U6a).A00, null, null, 0, 62, 0L);
            } else if (interfaceC60065U6a instanceof C56548SHf) {
                C56548SHf c56548SHf = (C56548SHf) interfaceC60065U6a;
                int i2 = c56548SHf.f3322$t;
                if (i2 == 1) {
                    interfaceC10960Sg.DCf(-1754200374);
                    AbstractC57482SoF.A00(interfaceC10960Sg, null, null, (iA03 << 3) & 896, 9, c56548SHf.A01, z);
                } else if (i2 == 0) {
                    interfaceC10960Sg.DCf(-1754197433);
                    AbstractC57476So9.A00(interfaceC10960Sg, null, null, (iA03 << 3) & 896, 9, c56548SHf.A01, z);
                } else if (i2 == 2) {
                    interfaceC10960Sg.DCf(-1754194651);
                    AbstractC57485SoI.A00(interfaceC10960Sg, null, (iA03 << 3) & 896, 1, c56548SHf.A01, z);
                }
            } else {
                if (!(interfaceC60065U6a instanceof InterfaceC60196UDb)) {
                    throw AbstractC56226RyZ.A15(interfaceC10960Sg, -1754204334);
                }
                interfaceC10960Sg.DCf(-1754191659);
                ((InterfaceC60196UDb) interfaceC60065U6a).A3Q(interfaceC10960Sg);
            }
            AbstractC56225RyY.A1H(interfaceC10960Sg);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3X(interfaceC60065U6a, i, 0, z));
        }
    }
}
