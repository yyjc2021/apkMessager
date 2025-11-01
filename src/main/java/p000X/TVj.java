package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TVj {
    public static int A00(int i, int i2) {
        int i3 = i >> 3;
        return (i & 14) | (i & 112) | ((i2 << 9) & 7168) | (57344 & i3) | ((i >> 9) & 458752) | (i3 & 3670016);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0078  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C58449TGk c58449TGk, C59557TsM c59557TsM, TNE tne, Map map, Function1 function1, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z) {
        boolean z2;
        int i8;
        C57307Sku c57307Sku;
        C58449TGk c58449TGk2 = c58449TGk;
        TNE tne2 = tne;
        int i9 = i2;
        long j2 = j;
        int i10 = i;
        UCC ucc2 = ucc;
        int i11 = i3;
        int i12 = i4;
        Map mapA0E = map;
        Function1 function12 = function1;
        C24750yX.A0G(c59557TsM, 0);
        interfaceC10960Sg.DCg(176372485);
        int iA03 = (i7 & 1) != 0 ? i5 | 6 : (i5 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c59557TsM) | i5 : i5;
        int i13 = i7 & 2;
        if (i13 != 0) {
            iA03 |= 48;
        } else if ((i5 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((i5 & 384) == 0) {
            if ((i7 & 4) != 0) {
                i8 = 128;
                iA03 |= i8;
            } else {
                if (tne != null) {
                    c57307Sku = new C57307Sku();
                    c57307Sku.A00 = tne2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c57307Sku = null;
                }
                i8 = 256;
                if (!interfaceC10960Sg.AEg(c57307Sku)) {
                }
                iA03 |= i8;
            }
        }
        if ((i5 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                boolean zAEf = interfaceC10960Sg.AEf(j2);
                int i14 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                if (!zAEf) {
                    i14 = 1024;
                }
                iA03 |= i14;
            }
        }
        if ((i5 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if ((i7 & 16) == 0) {
                boolean zAEe = interfaceC10960Sg.AEe(i10);
                int i15 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                if (!zAEe) {
                    i15 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
                iA03 |= i15;
            }
        }
        int i16 = i7 & 32;
        int iA08 = 196608;
        if (i16 != 0) {
            iA03 |= iA08;
        } else if ((i5 & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEe(i9) ? 1 : 0);
            iA03 |= iA08;
        }
        int i17 = i7 & 64;
        int iA06 = 1572864;
        if (i17 != 0) {
            iA03 |= iA06;
        } else if ((i5 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEe(i11) ? 1 : 0);
            iA03 |= iA06;
        }
        int i18 = i7 & 128;
        int iA0E = 12582912;
        if (i18 != 0) {
            iA03 |= iA0E;
        } else if ((i5 & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEe(i12) ? 1 : 0);
            iA03 |= iA0E;
        }
        int i19 = i7 & 256;
        int iA09 = 100663296;
        if (i19 != 0) {
            iA03 |= iA09;
        } else if ((i5 & 100663296) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEh(z) ? 1 : 0);
            iA03 |= iA09;
        }
        int i20 = i7 & 512;
        int iA07 = 805306368;
        if (i20 != 0) {
            iA03 |= iA07;
        } else if ((i5 & 805306368) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEg(c58449TGk2) ? 1 : 0);
            iA03 |= iA07;
        }
        int i21 = i7 & 1024;
        int iA072 = i21 != 0 ? i6 | 6 : (i6 & 6) == 0 ? i6 | AbstractC56226RyZ.A07(interfaceC10960Sg, function12) : i6;
        int i22 = i7 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        if (i22 != 0) {
            iA072 |= 48;
        } else if ((i6 & 48) == 0) {
            iA072 |= AbstractC56226RyZ.A08(interfaceC10960Sg, mapA0E);
        }
        if ((iA03 & 306783379) == 306783378 && (iA072 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
            z2 = z;
        } else {
            interfaceC10960Sg.DBz();
            if ((i5 & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i13 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i7 & 4) != 0) {
                    tne2 = TUZ.A03((C11000Sk) interfaceC10960Sg, AbstractC57791SvD.A00).A00;
                    iA03 &= -897;
                }
                if ((i7 & 8) != 0) {
                    j2 = TUZ.A02((C11000Sk) interfaceC10960Sg, AbstractC57789SvB.A00).A0O;
                    iA03 &= -7169;
                }
                if ((i7 & 16) != 0) {
                    i10 = 5;
                    iA03 &= -57345;
                }
                if (i16 != 0) {
                    i9 = 2;
                }
                if (i17 != 0) {
                    i11 = 1;
                }
                if (i18 != 0) {
                    i12 = Integer.MAX_VALUE;
                }
                z2 = i19 == 0 ? z : true;
                if (i20 != 0) {
                    c58449TGk2 = null;
                }
                if (i21 != 0) {
                    function12 = null;
                }
                if (i22 != 0) {
                    mapA0E = C05A.A0E();
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i7 & 4) != 0) {
                    iA03 &= -897;
                }
                if ((i7 & 8) != 0) {
                    iA03 &= -7169;
                }
                if ((i7 & 16) != 0) {
                    iA03 &= -57345;
                }
                z2 = z;
            }
            interfaceC10960Sg.ARK();
            TNE tne3 = tne2;
            TNE tne4 = TNE.A03;
            long j3 = C58567TSv.A01;
            long j4 = TVs.A05;
            C58741Tbs c58741Tbs = tne2.A02;
            C58741Tbs c58741TbsA00 = TRg.A00(c58449TGk2, null, c58741Tbs, null, null, null, null, null, null, null, null, null, j2, j3, j3, j4);
            C58740Tbr c58740Tbr = tne2.A00;
            C58740Tbr c58740TbrA00 = AbstractC58554TNy.A00(c58740Tbr, i10, j3);
            if (c58741Tbs != c58741TbsA00 || c58740Tbr != c58740TbrA00) {
                tne3 = new TNE(c58740TbrA00, c58741TbsA00);
            }
            TSQ.A02(interfaceC10960Sg, ucc2, null, c59557TsM, tne3, mapA0E, function12, i9, i12, i11, ((iA03 << 3) & 29360128) | A00(iA03, iA072) | ((iA072 << 21) & 234881024), 0, 1536, z2);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U49(ucc2, c58449TGk2, c59557TsM, tne2, mapA0E, function12, i10, i9, i11, i12, i5, i6, i7, j2, z2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0074  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C58449TGk c58449TGk, TNE tne, String str, Function1 function1, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z) {
        boolean z2;
        int i8;
        C57307Sku c57307Sku;
        TNE tne2 = tne;
        int i9 = i2;
        long j2 = j;
        int i10 = i;
        UCC ucc2 = ucc;
        int i11 = i3;
        int i12 = i4;
        C58449TGk c58449TGk2 = c58449TGk;
        Function1 function12 = function1;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(203398487);
        int iA03 = (i7 & 1) != 0 ? i5 | 6 : (i5 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i5 : i5;
        int i13 = i7 & 2;
        if (i13 != 0) {
            iA03 |= 48;
        } else if ((i5 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((i5 & 384) == 0) {
            if ((i7 & 4) != 0) {
                i8 = 128;
                iA03 |= i8;
            } else {
                if (tne != null) {
                    c57307Sku = new C57307Sku();
                    c57307Sku.A00 = tne2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c57307Sku = null;
                }
                i8 = 256;
                if (!interfaceC10960Sg.AEg(c57307Sku)) {
                }
                iA03 |= i8;
            }
        }
        if ((i5 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                boolean zAEf = interfaceC10960Sg.AEf(j2);
                int i14 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                if (!zAEf) {
                    i14 = 1024;
                }
                iA03 |= i14;
            }
        }
        if ((i5 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if ((i7 & 16) == 0) {
                boolean zAEe = interfaceC10960Sg.AEe(i10);
                int i15 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                if (!zAEe) {
                    i15 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
                iA03 |= i15;
            }
        }
        int i16 = i7 & 32;
        int iA08 = 196608;
        if (i16 != 0) {
            iA03 |= iA08;
        } else if ((i5 & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEe(i9) ? 1 : 0);
            iA03 |= iA08;
        }
        int i17 = i7 & 64;
        int iA06 = 1572864;
        if (i17 != 0) {
            iA03 |= iA06;
        } else if ((i5 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEe(i11) ? 1 : 0);
            iA03 |= iA06;
        }
        int i18 = i7 & 128;
        int iA0E = 12582912;
        if (i18 != 0) {
            iA03 |= iA0E;
        } else if ((i5 & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEe(i12) ? 1 : 0);
            iA03 |= iA0E;
        }
        int i19 = i7 & 256;
        int iA09 = 100663296;
        if (i19 != 0) {
            iA03 |= iA09;
        } else if ((i5 & 100663296) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEh(z) ? 1 : 0);
            iA03 |= iA09;
        }
        int i20 = i7 & 512;
        int iA07 = 805306368;
        if (i20 != 0) {
            iA03 |= iA07;
        } else if ((i5 & 805306368) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEg(c58449TGk2) ? 1 : 0);
            iA03 |= iA07;
        }
        int i21 = i7 & 1024;
        int iA072 = i21 != 0 ? i6 | 6 : (i6 & 6) == 0 ? i6 | AbstractC56226RyZ.A07(interfaceC10960Sg, function12) : i6;
        if ((iA03 & 306783379) == 306783378 && (iA072 & 3) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
            z2 = z;
        } else {
            interfaceC10960Sg.DBz();
            if ((i5 & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i13 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i7 & 4) != 0) {
                    tne2 = TUZ.A03((C11000Sk) interfaceC10960Sg, AbstractC57791SvD.A00).A00;
                    iA03 &= -897;
                }
                if ((i7 & 8) != 0) {
                    j2 = TUZ.A02((C11000Sk) interfaceC10960Sg, AbstractC57789SvB.A00).A0O;
                    iA03 &= -7169;
                }
                if ((i7 & 16) != 0) {
                    i10 = 5;
                    iA03 &= -57345;
                }
                if (i16 != 0) {
                    i9 = 2;
                }
                if (i17 != 0) {
                    i11 = 1;
                }
                if (i18 != 0) {
                    i12 = Integer.MAX_VALUE;
                }
                z2 = i19 == 0 ? z : true;
                if (i20 != 0) {
                    c58449TGk2 = null;
                }
                if (i21 != 0) {
                    function12 = null;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i7 & 4) != 0) {
                    iA03 &= -897;
                }
                if ((i7 & 8) != 0) {
                    iA03 &= -7169;
                }
                if ((i7 & 16) != 0) {
                    iA03 &= -57345;
                }
                z2 = z;
            }
            interfaceC10960Sg.ARK();
            TNE tne3 = tne2;
            TNE tne4 = TNE.A03;
            long j3 = C58567TSv.A01;
            long j4 = TVs.A05;
            C58741Tbs c58741Tbs = tne2.A02;
            C58741Tbs c58741TbsA00 = TRg.A00(c58449TGk2, null, c58741Tbs, null, null, null, null, null, null, null, null, null, j2, j3, j3, j4);
            C58740Tbr c58740Tbr = tne2.A00;
            C58740Tbr c58740TbrA00 = AbstractC58554TNy.A00(c58740Tbr, i10, j3);
            if (c58741Tbs != c58741TbsA00 || c58740Tbr != c58740TbrA00) {
                tne3 = new TNE(c58740TbrA00, c58741TbsA00);
            }
            TSQ.A03(interfaceC10960Sg, ucc2, null, tne3, str, function12, i9, i12, i11, A00(iA03, iA072) | ((iA03 << 3) & 29360128), 768, z2);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U48(ucc2, c58449TGk2, tne2, str, function12, i10, i9, i11, i12, i5, i6, i7, j2, z2));
        }
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TNE tne, String str, int i, int i2, int i3, int i4, long j) {
        A02(interfaceC10960Sg, ucc, null, tne, str, null, i, 0, 0, i2, i3, 0, i4, j, false);
    }

    public static final void A04(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TNE tne, String str, int i, int i2, long j) {
        A02(interfaceC10960Sg, ucc, null, tne, str, null, 0, 0, 0, 0, i, 0, i2, j, false);
    }

    public static final void A05(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TNE tne, String str, int i, long j) {
        A02(interfaceC10960Sg, ucc, null, tne, str, null, 0, 0, 0, 1, i, 0, 1904, j, false);
    }

    public static final void A06(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TNE tne, String str, long j) {
        A02(interfaceC10960Sg, ucc, null, tne, str, null, 0, 0, 0, 1, 12582912, 0, 1904, j, false);
    }

    public static final void A07(InterfaceC10960Sg interfaceC10960Sg, TNE tne, String str, long j) {
        A02(interfaceC10960Sg, null, null, tne, str, null, 0, 0, 0, 0, 0, 0, 2034, j, false);
    }

    public static final void A08(InterfaceC10960Sg interfaceC10960Sg, TNE tne, String str, long j) {
        A02(interfaceC10960Sg, null, null, tne, str, null, 0, 0, 0, 0, 6, 0, 2034, j, false);
    }
}
