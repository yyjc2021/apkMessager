package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TNl {
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60065U6a interfaceC60065U6a, InterfaceC60066U6b interfaceC60066U6b, String str, String str2, Function0 function0, int i, int i2, boolean z) {
        SHY shy;
        Function0 function02 = function0;
        boolean z2 = z;
        InterfaceC60065U6a interfaceC60065U6a2 = interfaceC60065U6a;
        String str3 = str2;
        UCC ucc2 = ucc;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC60066U6b, str);
        interfaceC10960Sg.DCg(1483498413);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60066U6b) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, str3);
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, interfaceC60065U6a2);
        }
        int i6 = i2 & 32;
        int iA0J = 196608;
        if (i6 != 0) {
            iA03 |= iA0J;
        } else if ((i & 196608) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z2);
            iA03 |= iA0J;
        }
        int i7 = i2 & 64;
        int iA06 = 1572864;
        if (i7 != 0) {
            iA03 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEi(function02) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((599187 & iA03) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            C59874Tz5 c59874Tz5A00 = null;
            if (i4 != 0) {
                str3 = null;
            }
            if (i5 != 0) {
                interfaceC60065U6a2 = C58938TfM.A00;
            }
            if (i6 != 0) {
                z2 = true;
            }
            if (i7 != 0) {
                function02 = null;
            }
            if (str3 == null || AbstractC18130li.A0Q(str3)) {
                interfaceC10960Sg.DCf(267130551);
                C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
                if (str3 == null) {
                    shy = TMU.A00;
                }
                AbstractC58475THy.A00(interfaceC10960Sg, ucc2, shy, interfaceC60065U6a2, function02, AbstractC58461THe.A00(interfaceC10960Sg, new C22602AoL(interfaceC60066U6b, 4), 1796567194), AbstractC58461THe.A00(interfaceC10960Sg, new U3R(str, z2, zA0Q ? 1 : 0), 1112336889), c59874Tz5A00, ((iA03 >> 6) & 14) | 432 | (57344 & iA03) | (458752 & iA03) | ((iA03 << 3) & 29360128), 0, z2);
            } else {
                interfaceC10960Sg.DCf(-545574591);
                c59874Tz5A00 = AbstractC58461THe.A00(interfaceC10960Sg, new U3R(str3, z2, 0), 1442178990);
                C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
            }
            shy = TMU.A01;
            AbstractC58475THy.A00(interfaceC10960Sg, ucc2, shy, interfaceC60065U6a2, function02, AbstractC58461THe.A00(interfaceC10960Sg, new C22602AoL(interfaceC60066U6b, 4), 1796567194), AbstractC58461THe.A00(interfaceC10960Sg, new U3R(str, z2, zA0Q ? 1 : 0), 1112336889), c59874Tz5A00, ((iA03 >> 6) & 14) | 432 | (57344 & iA03) | (458752 & iA03) | ((iA03 << 3) & 29360128), 0, z2);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60008U3u(ucc2, interfaceC60065U6a2, interfaceC60066U6b, str, str3, function02, i, i2, z2));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60065U6a interfaceC60065U6a, Function0 function0, Function2 function2, Function2 function22, Function2 function23, int i, int i2, boolean z) {
        Function0 function02 = function0;
        boolean z2 = z;
        InterfaceC60065U6a interfaceC60065U6a2 = interfaceC60065U6a;
        Function2 function24 = function23;
        UCC ucc2 = ucc;
        C18O.A1K(function2, 0, function22);
        interfaceC10960Sg.DCg(-20070653);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function2) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function22);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc);
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function24);
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, interfaceC60065U6a2);
        }
        int i6 = i2 & 32;
        int iA0J = 196608;
        if (i6 != 0) {
            iA07 |= iA0J;
        } else if ((i & 196608) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z2);
            iA07 |= iA0J;
        }
        int i7 = i2 & 64;
        int iA06 = 1572864;
        if (i7 != 0) {
            iA07 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEi(function02) ? 1 : 0);
            iA07 |= iA06;
        }
        if ((599187 & iA07) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                function24 = null;
            }
            if (i5 != 0) {
                interfaceC60065U6a2 = C58938TfM.A00;
            }
            if (i6 != 0) {
                z2 = true;
            }
            if (i7 != 0) {
                function02 = null;
            }
            int i8 = iA07 << 3;
            AbstractC58475THy.A00(interfaceC10960Sg, ucc2, function24 != null ? TMU.A01 : TMU.A00, interfaceC60065U6a2, function02, function2, function22, function24, ((iA07 >> 6) & 14) | (i8 & 112) | (i8 & 896) | (iA07 & 7168) | (57344 & iA07) | (458752 & iA07) | (i8 & 29360128), 0, z2);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60009U3v(ucc2, interfaceC60065U6a2, function02, function2, function22, function24, i, i2, z2));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, InterfaceC60065U6a interfaceC60065U6a, InterfaceC60066U6b interfaceC60066U6b, String str, String str2, Function0 function0, int i, int i2) {
        A00(interfaceC10960Sg, null, interfaceC60065U6a, interfaceC60066U6b, str, str2, function0, i, i2, false);
    }
}
