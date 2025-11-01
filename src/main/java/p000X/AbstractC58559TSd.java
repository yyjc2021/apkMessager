package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TSd */
/* loaded from: classes11.dex */
public abstract class AbstractC58559TSd {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60068U6d interfaceC60068U6d, EnumC681338p enumC681338p, SU3 su3, String str, String str2, Function0 function0, int i, int i2) {
        C58941TfP c58941TfP;
        String str3 = str2;
        SU3 su32 = su3;
        String str4 = str;
        InterfaceC60068U6d interfaceC60068U6d2 = interfaceC60068U6d;
        Function0 function02 = function0;
        EnumC681338p enumC681338p2 = enumC681338p;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-646460970);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, enumC681338p2);
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function02);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, str4);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, su32);
        }
        int i8 = i2 & 32;
        int iA0G = 196608;
        if (i8 != 0) {
            iA03 |= iA0G;
        } else if ((i & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, str3);
            iA03 |= iA0G;
        }
        int i9 = i2 & 64;
        int iA06 = 1572864;
        if (i9 != 0) {
            iA03 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60068U6d2, 2097152 & i) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((599187 & iA03) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                enumC681338p2 = EnumC681338p.A02;
            }
            if (i5 != 0) {
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (objA0G == C10950Sf.A00) {
                    objA0G = C59956U1u.A00;
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                function02 = (Function0) objA0G;
            }
            if (i6 != 0) {
                str4 = null;
            }
            if (i7 != 0) {
                su32 = SU3.A03;
            }
            if (i8 != 0) {
                str3 = null;
            }
            if (i9 != 0) {
                interfaceC60068U6d2 = C58939TfN.A00;
            }
            int iA0A = AbstractC165627oS.A0A(enumC681338p2, function02, 1);
            C56556SHn c56556SHn = new C56556SHn();
            c56556SHn.A00 = enumC681338p2;
            c56556SHn.A01 = function02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (str4 == null || str4.length() == 0) {
                c58941TfP = C58941TfP.A00;
            } else {
                C24750yX.A0G(su32, iA0A);
                C56557SHo c56557SHo = new C56557SHo();
                c56557SHo.A02 = str4;
                c56557SHo.A01 = str3;
                c56557SHo.A00 = su32;
                if (str3 != null && str3.length() != 0 && su32 != SU3.A03) {
                    throw AnonymousClass001.A0P("Subtitles can only be added for REGULAR title sizes");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58941TfP = c56557SHo;
            }
            A01(interfaceC10960Sg, ucc2, interfaceC60068U6d2, c56556SHn, c58941TfP, ((iA03 >> 9) & 7168) | ((iA03 << 3) & 112), 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U43(ucc2, enumC681338p2, function02, su32, interfaceC60068U6d2, str4, str3, i, i2, 1));
        }
    }

    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60068U6d interfaceC60068U6d, InterfaceC60069U6e interfaceC60069U6e, InterfaceC60070U6f interfaceC60070U6f, int i, int i2) {
        InterfaceC60068U6d interfaceC60068U6d2 = interfaceC60068U6d;
        InterfaceC60070U6f interfaceC60070U6f2 = interfaceC60070U6f;
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60069U6e, 0);
        interfaceC10960Sg.DCg(1383305320);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60069U6e, i & 8) ? 1 : 0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA0C |= 384;
        } else if ((i & 384) == 0) {
            iA0C |= AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60070U6f2, i & 512) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            iA0C |= 3072;
        } else if ((i & 3072) == 0) {
            iA0C |= AbstractC56225RyY.A05(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60068U6d2, i & 4096) ? 1 : 0);
        }
        if ((iA0C & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                interfaceC60070U6f2 = C58941TfP.A00;
            }
            if (i5 != 0) {
                interfaceC60068U6d2 = C58939TfN.A00;
            }
            U64 u64 = C58514TKj.A02;
            UCC uccDEr = TUN.A00(ucc2, 56.0f).DEr(TUN.A02);
            InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A01, interfaceC10960Sg, u64, 48);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            C58528TLd c58528TLd = C58528TLd.A00;
            TI1.A01(interfaceC10960Sg, null, interfaceC60069U6e, iA0C & 14, 2);
            TI2.A01(interfaceC10960Sg, TNZ.A02(c58528TLd.A00(UCC.A00), AbstractC58509TKe.A02, 0.0f, 0.0f, 0.0f), interfaceC60070U6f2, (iA0C >> 6) & 14, 0);
            AbstractC58558TSc.A03(interfaceC10960Sg, null, interfaceC60068U6d2, (iA0C >> 9) & 14, 2);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59999U3l(i, i2, 2, interfaceC60069U6e, ucc2, interfaceC60070U6f2, interfaceC60068U6d2));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, InterfaceC60068U6d interfaceC60068U6d) {
        A00(interfaceC10960Sg, null, interfaceC60068U6d, null, null, "Title", null, null, 1575936, 55);
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, String str, Function0 function0, int i) {
        A00(interfaceC10960Sg, null, null, null, null, str, null, function0, i, 115);
    }
}
