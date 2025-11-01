package p000X;

import androidx.compose.foundation.layout.FillElement;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TI5 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, EnumC25918CJq enumC25918CJq, String str, Function0 function0, Function0 function02, Function0 function03, InterfaceC60216UDy interfaceC60216UDy, int i, boolean z, boolean z2) {
        int i2;
        InterfaceC10960Sg interfaceC10960Sg2;
        interfaceC10960Sg.DCg(-372947849);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, enumC25918CJq) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function02);
        }
        if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function03);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, str);
        }
        if ((196608 & i) == 0) {
            iA03 |= AbstractC56225RyY.A08(interfaceC10960Sg.AEi(interfaceC60216UDy) ? 1 : 0);
        }
        if ((1572864 & i) == 0) {
            iA03 |= AbstractC56225RyY.A06(interfaceC10960Sg.AEh(z) ? 1 : 0);
        }
        if ((12582912 & i) == 0) {
            iA03 |= AbstractC56225RyY.A0E(interfaceC10960Sg.AEh(z2) ? 1 : 0);
        }
        if ((4793491 & iA03) == 4793490 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C58641TaE c58641TaE = UCC.A00;
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            long j = c11000Sk.A03;
            int i3 = (int) (j ^ (j >>> 32));
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, c58641TaE);
            Function0 function04 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function04);
            Function2 function2 = C58513TKi.A02;
            TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function2);
            Function2 function22 = C58513TKi.A04;
            TNb.A02(interfaceC10960Sg, ue0A09, function22);
            Function2 function23 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, i3)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, i3);
            }
            Function2 function24 = C58513TKi.A03;
            TNb.A02(interfaceC10960Sg, uccA01, function24);
            int iOrdinal = enumC25918CJq.ordinal();
            if (iOrdinal == 1) {
                interfaceC10960Sg.DCf(962023273);
                TMU.A02.A00(interfaceC10960Sg, null, AbstractC57726Su4.A00(interfaceC10960Sg, 2132030353), 0, 6, false);
                AbstractC57360Sm0.A00(interfaceC10960Sg, TUN.A01(c58641TaE, 8.0f));
                if (z) {
                    interfaceC10960Sg.DCf(962224153);
                    TNj.A00(interfaceC10960Sg, TUN.A02, C58935TfJ.A00, EnumC56754SUo.A0A, null, 432, 24, false);
                } else {
                    interfaceC10960Sg.DCf(962434333);
                    FillElement fillElement = TUN.A02;
                    String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030349);
                    EnumC56754SUo enumC56754SUo = EnumC56754SUo.A0A;
                    boolean z3 = (iA03 & 896) == 256;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (z3 || objA0G == C10950Sf.A00) {
                        objA0G = new C22832AsQ(function02, 33);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    TNj.A01(interfaceC10960Sg, fillElement, enumC56754SUo, strA00, (Function0) objA0G, 432);
                }
            } else if (iOrdinal != 2) {
                interfaceC10960Sg.DCf(965185986);
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, true);
            } else {
                interfaceC10960Sg.DCf(962843502);
                if (str == null || str.length() == 0) {
                    interfaceC10960Sg.DCf(963150340);
                } else {
                    interfaceC10960Sg.DCf(962824561);
                    FillElement fillElement2 = TUN.A02;
                    InterfaceC60140UAg interfaceC60140UAgA002 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A02, 48);
                    int iA0B = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A092 = C11000Sk.A09(c11000Sk);
                    UCC uccA012 = TNd.A01(interfaceC10960Sg, fillElement2);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function04);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA002, function2);
                    TNb.A02(interfaceC10960Sg, ue0A092, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B);
                    }
                    TNb.A02(interfaceC10960Sg, uccA012, function24);
                    if (interfaceC60216UDy.isEmpty()) {
                        interfaceC10960Sg.DCf(502485797);
                    } else {
                        interfaceC10960Sg.DCf(502412761);
                        SpX.A00(interfaceC10960Sg, interfaceC60216UDy, (iA03 >> 15) & 14);
                    }
                    C11000Sk.A0p(c11000Sk, false);
                    TMU.A02.A00(interfaceC10960Sg, null, str, (iA03 >> 12) & 14, 6, false);
                    C11000Sk.A0p(c11000Sk, true);
                }
                C11000Sk.A0p(c11000Sk, false);
                if (z2) {
                    interfaceC10960Sg.DCf(963224647);
                    UCC uccA02 = TNZ.A02(TUN.A02, 0.0f, 8.0f, 0.0f, 0.0f);
                    InterfaceC60140UAg interfaceC60140UAgA003 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A03, 0);
                    int iA0B2 = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A093 = C11000Sk.A09(c11000Sk);
                    UCC uccA013 = TNd.A01(interfaceC10960Sg, uccA02);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function04);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA003, function2);
                    TNb.A02(interfaceC10960Sg, ue0A093, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B2)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B2);
                    }
                    TNb.A02(interfaceC10960Sg, uccA013, function24);
                    C58528TLd c58528TLd = C58528TLd.A00;
                    UCC uccA00 = c58528TLd.A00(c58641TaE);
                    String strA002 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030351);
                    EnumC56754SUo enumC56754SUo2 = EnumC56754SUo.A0A;
                    boolean zA1P = AnonymousClass001.A1P(iA03 & 7168, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                    Object objA0G2 = C11000Sk.A0G(c11000Sk);
                    if (zA1P || objA0G2 == C10950Sf.A00) {
                        objA0G2 = new C22832AsQ(function03, 34);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    TNj.A01(interfaceC10960Sg, uccA00, enumC56754SUo2, strA002, (Function0) objA0G2, 384);
                    AbstractC57360Sm0.A00(interfaceC10960Sg, TUN.A03(c58641TaE, 8.0f));
                    if (z) {
                        interfaceC10960Sg.DCf(503078920);
                        TNj.A00(interfaceC10960Sg, c58528TLd.A00(c58641TaE), C58935TfJ.A00, EnumC56754SUo.A07, null, 384, 24, false);
                    } else {
                        interfaceC10960Sg.DCf(503306770);
                        UCC uccA002 = c58528TLd.A00(c58641TaE);
                        String strA003 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030348);
                        EnumC56754SUo enumC56754SUo3 = EnumC56754SUo.A07;
                        boolean zA1P2 = AnonymousClass001.A1P(iA03 & 112, 32);
                        Object objA0G3 = C11000Sk.A0G(c11000Sk);
                        if (zA1P2 || objA0G3 == C10950Sf.A00) {
                            objA0G3 = new C22832AsQ(function0, 35);
                            C11000Sk.A0n(c11000Sk, objA0G3);
                        }
                        TNj.A01(interfaceC10960Sg, uccA002, enumC56754SUo3, strA003, (Function0) objA0G3, 384);
                    }
                    C11000Sk.A0p(c11000Sk, false);
                } else {
                    interfaceC10960Sg.DCf(964211718);
                    UCC uccA022 = TNZ.A02(TUN.A02, 0.0f, 8.0f, 0.0f, 0.0f);
                    InterfaceC60140UAg interfaceC60140UAgA004 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A03, 0);
                    int iA0B3 = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A094 = C11000Sk.A09(c11000Sk);
                    UCC uccA014 = TNd.A01(interfaceC10960Sg, uccA022);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function04);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA004, function2);
                    TNb.A02(interfaceC10960Sg, ue0A094, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B3)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B3);
                    }
                    TNb.A02(interfaceC10960Sg, uccA014, function24);
                    C58528TLd c58528TLd2 = C58528TLd.A00;
                    if (z) {
                        interfaceC10960Sg.DCf(503737608);
                        i2 = 384;
                        interfaceC10960Sg2 = interfaceC10960Sg;
                        TNj.A00(interfaceC10960Sg2, c58528TLd2.A00(c58641TaE), C58935TfJ.A00, EnumC56754SUo.A07, null, 384, 24, false);
                    } else {
                        interfaceC10960Sg.DCf(503965458);
                        UCC uccA003 = c58528TLd2.A00(c58641TaE);
                        String strA004 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030348);
                        EnumC56754SUo enumC56754SUo4 = EnumC56754SUo.A07;
                        boolean zA1P3 = AnonymousClass001.A1P(iA03 & 112, 32);
                        Object objA0G4 = C11000Sk.A0G(c11000Sk);
                        if (zA1P3 || objA0G4 == C10950Sf.A00) {
                            objA0G4 = new C22832AsQ(function0, 36);
                            C11000Sk.A0n(c11000Sk, objA0G4);
                        }
                        i2 = 384;
                        interfaceC10960Sg2 = interfaceC10960Sg;
                        TNj.A01(interfaceC10960Sg2, uccA003, enumC56754SUo4, strA004, (Function0) objA0G4, 384);
                    }
                    C11000Sk.A0p(c11000Sk, false);
                    AbstractC57360Sm0.A00(interfaceC10960Sg, TUN.A03(c58641TaE, 8.0f));
                    UCC uccA004 = c58528TLd2.A00(c58641TaE);
                    String strA005 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030351);
                    EnumC56754SUo enumC56754SUo5 = EnumC56754SUo.A0A;
                    boolean zA1P4 = AnonymousClass001.A1P(iA03 & 7168, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                    Object objA0G5 = C11000Sk.A0G(c11000Sk);
                    if (zA1P4 || objA0G5 == C10950Sf.A00) {
                        objA0G5 = new C22832AsQ(function03, 37);
                        C11000Sk.A0n(c11000Sk, objA0G5);
                    }
                    TNj.A01(interfaceC10960Sg2, uccA004, enumC56754SUo5, strA005, (Function0) objA0G5, i2);
                }
                C11000Sk.A0p(c11000Sk, true);
            }
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60010U3w(enumC25918CJq, str, function0, function02, function03, interfaceC60216UDy, i, z, z2));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, BQG bqg, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, boolean z) {
        U61 u61ARR;
        C60012U3y c60012U3y;
        C24750yX.A0G(bqg, 0);
        C18Q.A0J(1, function0, function02, function03, function04);
        C24750yX.A0G(function05, 5);
        interfaceC10960Sg.DCg(-318364924);
        int iA0C = (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, bqg, i & 8) ? 1 : 0) | i : i;
        if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A09(interfaceC10960Sg, function02);
        }
        if ((i & 3072) == 0) {
            iA0C |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function03);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA0C |= AbstractC56226RyZ.A0B(interfaceC10960Sg, function04);
        }
        if ((196608 & i) == 0) {
            iA0C |= AbstractC56225RyY.A08(interfaceC10960Sg.AEi(function05) ? 1 : 0);
        }
        if ((1572864 & i) == 0) {
            iA0C |= AbstractC56225RyY.A06(interfaceC10960Sg.AEh(z) ? 1 : 0);
        }
        if ((599187 & iA0C) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            EnumC25918CJq enumC25918CJq = bqg.A01;
            if (enumC25918CJq == EnumC25918CJq.A05 || enumC25918CJq == EnumC25918CJq.A04) {
                u61ARR = interfaceC10960Sg.ARR();
                if (u61ARR != null) {
                    c60012U3y = new C60012U3y(bqg, function0, function02, function03, function04, function05, i, 0, z);
                    C58610TZj.A00(u61ARR, c60012U3y);
                }
                return;
            }
            boolean zA1P = AnonymousClass001.A1P(458752 & iA0C, 131072);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G == C10950Sf.A00) {
                objA0G = new C22494AmY(function05, null, 18);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TUE.A02(interfaceC10960Sg, true, (Function2) objA0G);
            TNl.A01(interfaceC10960Sg, null, null, function04, AbstractC58461THe.A00(interfaceC10960Sg, new C29996E4l(new C56550SHh(UserKey.A01(bqg.A04), bqg.A02), 11), 1671127940), AbstractC58461THe.A00(interfaceC10960Sg, new C29996E4l(bqg, 12), -1405559739), AbstractC58461THe.A00(interfaceC10960Sg, new E4G(0, enumC25918CJq, function0, function02, function03, bqg, z), 1030999495), (3670016 & (iA0C << 6)) | 3126, 52, false);
        }
        u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            c60012U3y = new C60012U3y(bqg, function0, function02, function03, function04, function05, i, 1, z);
            C58610TZj.A00(u61ARR, c60012U3y);
        }
    }
}
