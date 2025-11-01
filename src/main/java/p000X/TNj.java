package p000X;

import androidx.compose.p002ui.semantics.ClearAndSetSemanticsElement;
import com.facebook.common.dextricks.DalvikInternals;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNj {
    /* JADX WARN: Removed duplicated region for block: B:250:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0288  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, U6Y u6y, EnumC56754SUo enumC56754SUo, Function0 function0, int i, int i2, boolean z) {
        TMx tMx;
        float f;
        float f2;
        long j;
        int i3;
        EnumC56749SUj enumC56749SUj;
        C11000Sk c11000Sk;
        long j2;
        int i4;
        Function0 function02 = function0;
        boolean z2 = z;
        EnumC56754SUo enumC56754SUo2 = enumC56754SUo;
        UCC ucc2 = ucc;
        C24750yX.A0G(u6y, 0);
        interfaceC10960Sg.DCg(1122391431);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, u6y, i & 8) ? 1 : 0) | i : i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            iA0C |= 384;
        } else if ((i & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A0D(interfaceC10960Sg, enumC56754SUo2);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            iA0C |= 3072;
        } else if ((i & 3072) == 0) {
            iA0C |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z2);
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            iA0C |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA0C |= AbstractC56226RyZ.A0B(interfaceC10960Sg, function02);
        }
        if ((iA0C & 9363) == 9362 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i5 != 0) {
                ucc2 = UCC.A00;
            }
            if (i6 != 0) {
                enumC56754SUo2 = EnumC56754SUo.A07;
            }
            if (i7 != 0) {
                z2 = true;
            }
            if (i8 != 0) {
                C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk2);
                if (objA0G == C10950Sf.A00) {
                    objA0G = C59948U1m.A00;
                    C11000Sk.A0n(c11000Sk2, objA0G);
                }
                function02 = (Function0) objA0G;
            }
            if (enumC56754SUo2 == EnumC56754SUo.A09 || enumC56754SUo2 == EnumC56754SUo.A0C || enumC56754SUo2 == EnumC56754SUo.A0F || enumC56754SUo2 == EnumC56754SUo.A04) {
                tMx = null;
            } else {
                if (z2) {
                    interfaceC10960Sg.DCf(-783243090);
                    c11000Sk = (C11000Sk) interfaceC10960Sg;
                    C11000Sk.A0p(c11000Sk, false);
                    switch (enumC56754SUo2.ordinal()) {
                        case 0:
                        case 10:
                            interfaceC10960Sg.DCf(-1964925279);
                            j2 = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0M;
                            C11000Sk.A0p(c11000Sk, false);
                            tMx = new TMx();
                            tMx.A00 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        case 1:
                        case 11:
                            interfaceC10960Sg.DCf(-1964921755);
                            j2 = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A07;
                            C11000Sk.A0p(c11000Sk, false);
                            tMx = new TMx();
                            tMx.A00 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        case 2:
                        case 6:
                        case 9:
                        case 12:
                            interfaceC10960Sg.DCf(-1964917688);
                            C11000Sk.A0p(c11000Sk, false);
                            throw AnonymousClass001.A0P("Unreachable");
                        case 3:
                            interfaceC10960Sg.DCf(-1964915619);
                            j2 = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0g;
                            C11000Sk.A0p(c11000Sk, false);
                            tMx = new TMx();
                            tMx.A00 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 13:
                        case 14:
                            i4 = -1964907965;
                            break;
                        default:
                            interfaceC10960Sg.DCf(-1964927456);
                            C11000Sk.A0p(c11000Sk, false);
                            throw C18N.A16();
                    }
                } else {
                    i4 = -783296906;
                }
                interfaceC10960Sg.DCf(i4);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j2 = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0R;
                C11000Sk.A0p(c11000Sk, false);
                tMx = new TMx();
                tMx.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            int iOrdinal = enumC56754SUo2.ordinal();
            switch (iOrdinal) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    f = 10.0f;
                    break;
                case 7:
                case 8:
                case 9:
                    f = 100.0f;
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    f = 15.0f;
                    break;
                default:
                    throw C18N.A16();
            }
            UCC uccA00 = AbstractC57385SmP.A00(ucc2, AbstractC58476TIf.A00(f));
            if (tMx != null) {
                uccA00 = uccA00.DEr(AbstractC57347Sln.A00(UCC.A00, AbstractC57760Sui.A00, tMx.A00));
            }
            switch (iOrdinal) {
                case 7:
                case 8:
                case 9:
                    f2 = 32.0f;
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    f2 = 48.0f;
                    break;
                default:
                    f2 = 36.0f;
                    break;
            }
            UCC uccA01 = TNZ.A01(AbstractC57350Slq.A00(TUN.A00(uccA00, f2), new TGG(0), function02, z2), 16.0f, 0.0f);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A02, interfaceC10960Sg, C58514TKj.A00, 54);
            C11000Sk c11000Sk3 = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk3);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk3);
            UCC uccA012 = TNd.A01(interfaceC10960Sg, uccA01);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk3.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk3, function03);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk3.A0W || !AbstractC56224RyX.A1T(c11000Sk3, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk3, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA012);
            if (u6y instanceof C56546SHd) {
                interfaceC10960Sg.DCf(778652030);
                C56546SHd c56546SHd = (C56546SHd) u6y;
                String str = c56546SHd.A01;
                S4M s4m = AbstractC57791SvD.A00;
                TVj.A03(interfaceC10960Sg, null, TUZ.A03(c11000Sk3, s4m).A01, str, 3, 1, 12582912, 1890, enumC56754SUo2.A00(interfaceC10960Sg, z2));
                String str2 = c56546SHd.A00;
                if (str2 == null || str2.length() == 0) {
                    interfaceC10960Sg.DCf(779176488);
                } else {
                    interfaceC10960Sg.DCf(778951614);
                    switch (iOrdinal) {
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                            interfaceC10960Sg.DCf(1433361052);
                            TNE tne = TUZ.A03(c11000Sk3, s4m).A02;
                            C11000Sk.A0p(c11000Sk3, false);
                            TVj.A03(interfaceC10960Sg, null, tne, str2, 3, 1, 12582912, 1890, enumC56754SUo2.A00(interfaceC10960Sg, z2));
                            break;
                        default:
                            interfaceC10960Sg.DCf(1433352625);
                            C11000Sk.A0p(c11000Sk3, false);
                            throw AnonymousClass001.A0P("Subtitle only supported for Large button variants");
                    }
                }
                C11000Sk.A0p(c11000Sk3, false);
            } else if (u6y instanceof C56545SHc) {
                interfaceC10960Sg.DCf(779228227);
                TGb tGb = ((C56545SHc) u6y).A00;
                TVj.A01(interfaceC10960Sg, null, null, tGb.A00, TUZ.A03(c11000Sk3, AbstractC57791SvD.A00).A01, tGb.A01, null, 3, 0, 0, 1, 12582912, 0, 1890, enumC56754SUo2.A00(interfaceC10960Sg, z2), false);
            } else {
                if (!(u6y instanceof C58935TfJ)) {
                    interfaceC10960Sg.DCf(717853980);
                    C11000Sk.A0p(c11000Sk3, false);
                    throw C18N.A16();
                }
                interfaceC10960Sg.DCf(779552549);
                String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132025339);
                UCC uccA013 = TNZ.A01(UCC.A00, AbstractC58509TKe.A00, 0.0f);
                boolean zAEg = interfaceC10960Sg.AEg(strA00);
                Object objA0G2 = C11000Sk.A0G(c11000Sk3);
                if (zAEg || objA0G2 == C10950Sf.A00) {
                    objA0G2 = new C22373AkZ(strA00, 17);
                    C11000Sk.A0n(c11000Sk3, objA0G2);
                }
                ClearAndSetSemanticsElement clearAndSetSemanticsElement = new ClearAndSetSemanticsElement();
                clearAndSetSemanticsElement.A00 = (Function1) objA0G2;
                UCC uccA0X = AbstractC56225RyY.A0X(uccA013, clearAndSetSemanticsElement);
                if (z2) {
                    interfaceC10960Sg.DCf(-768329792);
                    C11000Sk.A0p(c11000Sk3, false);
                    switch (iOrdinal) {
                        case 0:
                        case 1:
                        case 10:
                        case 11:
                            j = TUZ.A01(interfaceC10960Sg, c11000Sk3, -2102989039).A03;
                            break;
                        case 2:
                        case 6:
                        case 9:
                        case 12:
                            i3 = -2102984529;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        default:
                            j = TUZ.A01(interfaceC10960Sg, c11000Sk3, -2102975923).A0N;
                            break;
                    }
                    C11000Sk.A0p(c11000Sk3, false);
                    switch (iOrdinal) {
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                            enumC56749SUj = EnumC56749SUj.A03;
                            break;
                        default:
                            enumC56749SUj = EnumC56749SUj.A02;
                            break;
                    }
                    TI0.A01(interfaceC10960Sg, uccA0X, enumC56749SUj, null, 0, 4, j);
                } else {
                    i3 = -768381686;
                }
                j = TUZ.A01(interfaceC10960Sg, c11000Sk3, i3).A0S;
                C11000Sk.A0p(c11000Sk3, false);
                switch (iOrdinal) {
                }
                TI0.A01(interfaceC10960Sg, uccA0X, enumC56749SUj, null, 0, 4, j);
            }
            C11000Sk.A0p(c11000Sk3, false);
            C11000Sk.A0p(c11000Sk3, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59996U3i(ucc2, u6y, enumC56754SUo2, function02, i, i2, z2));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, EnumC56754SUo enumC56754SUo, String str, Function0 function0, int i) {
        A02(interfaceC10960Sg, ucc, enumC56754SUo, str, function0, i, 8, false);
    }

    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, EnumC56754SUo enumC56754SUo, String str, Function0 function0, int i, int i2, boolean z) {
        Function0 function02 = function0;
        boolean z2 = z;
        EnumC56754SUo enumC56754SUo2 = enumC56754SUo;
        UCC ucc2 = ucc;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(779017119);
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
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, enumC56754SUo2);
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z2);
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0B(interfaceC10960Sg, function02);
        }
        if ((iA03 & 9363) == 9362 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                enumC56754SUo2 = EnumC56754SUo.A07;
            }
            if (i5 != 0) {
                z2 = true;
            }
            if (i6 != 0) {
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (objA0G == C10950Sf.A00) {
                    objA0G = C59947U1l.A00;
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                function02 = (Function0) objA0G;
            }
            A00(interfaceC10960Sg, ucc2, new C56546SHd(str, null), enumC56754SUo2, function02, (iA03 & 112) | (iA03 & 896) | (iA03 & 7168) | (iA03 & 57344), 0, z2);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59995U3h(ucc2, enumC56754SUo2, str, function02, i, i2, z2));
        }
    }
}
