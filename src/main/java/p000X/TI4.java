package p000X;

import androidx.compose.foundation.layout.FillElement;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TI4 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, C23931BRi c23931BRi, String str, Function0 function0, Function0 function02, InterfaceC60216UDy interfaceC60216UDy, int i, boolean z) {
        TMU tmu;
        int i2;
        U61 u61ARR;
        int i3;
        interfaceC10960Sg.DCg(522099801);
        int iA0C = (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, c23931BRi, i & 8) ? 1 : 0) | i : i;
        if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A09(interfaceC10960Sg, function02);
        }
        if ((i & 3072) == 0) {
            iA0C |= AbstractC56226RyZ.A0E(interfaceC10960Sg, str);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA0C |= AbstractC56226RyZ.A0B(interfaceC10960Sg, interfaceC60216UDy);
        }
        if ((196608 & i) == 0) {
            iA0C |= AbstractC56226RyZ.A0J(interfaceC10960Sg, z);
        }
        if ((74899 & iA0C) == 74898 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            Object obj = c23931BRi.A01;
            if (obj == EnumC25917CJp.A05) {
                u61ARR = interfaceC10960Sg.ARR();
                if (u61ARR != null) {
                    i3 = 0;
                    C58610TZj.A00(u61ARR, new C60006U3s(c23931BRi, str, function0, function02, interfaceC60216UDy, i, i3, z));
                }
                return;
            }
            C58641TaE c58641TaE = UCC.A00;
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            long j = c11000Sk.A03;
            int i4 = (int) (j ^ (j >>> 32));
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, c58641TaE);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
            Function2 function2 = C58513TKi.A02;
            TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function2);
            Function2 function22 = C58513TKi.A04;
            TNb.A02(interfaceC10960Sg, ue0A09, function22);
            Function2 function23 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, i4)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, i4);
            }
            Function2 function24 = C58513TKi.A03;
            TNb.A02(interfaceC10960Sg, uccA01, function24);
            if (obj == EnumC25917CJp.A02) {
                interfaceC10960Sg.DCf(-1592828421);
                tmu = TMU.A02;
                i2 = 2132022895;
            } else if (obj == EnumC25917CJp.A03) {
                interfaceC10960Sg.DCf(-1592645924);
                tmu = TMU.A02;
                i2 = 2132022903;
            } else {
                interfaceC10960Sg.DCf(-1592466341);
                if (str == null || str.length() == 0) {
                    interfaceC10960Sg.DCf(-1592158728);
                } else {
                    interfaceC10960Sg.DCf(-1592467209);
                    FillElement fillElement = TUN.A02;
                    InterfaceC60140UAg interfaceC60140UAgA002 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A02, 48);
                    int iA0B = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A092 = C11000Sk.A09(c11000Sk);
                    UCC uccA012 = TNd.A01(interfaceC10960Sg, fillElement);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA002, function2);
                    TNb.A02(interfaceC10960Sg, ue0A092, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B);
                    }
                    TNb.A02(interfaceC10960Sg, uccA012, function24);
                    if (interfaceC60216UDy.isEmpty()) {
                        interfaceC10960Sg.DCf(1703821273);
                    } else {
                        interfaceC10960Sg.DCf(1703752081);
                        SpX.A00(interfaceC10960Sg, interfaceC60216UDy, (iA0C >> 12) & 14);
                    }
                    C11000Sk.A0p(c11000Sk, false);
                    TMU.A02.A00(interfaceC10960Sg, null, str, (iA0C >> 9) & 14, 6, false);
                    C11000Sk.A0p(c11000Sk, true);
                }
                C11000Sk.A0p(c11000Sk, false);
                if (z) {
                    interfaceC10960Sg.DCf(-1592096325);
                    UCC uccA02 = TNZ.A02(TUN.A02, 0.0f, 8.0f, 0.0f, 0.0f);
                    InterfaceC60140UAg interfaceC60140UAgA003 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A03, 0);
                    int iA0B2 = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A093 = C11000Sk.A09(c11000Sk);
                    UCC uccA013 = TNd.A01(interfaceC10960Sg, uccA02);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA003, function2);
                    TNb.A02(interfaceC10960Sg, ue0A093, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B2)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B2);
                    }
                    TNb.A02(interfaceC10960Sg, uccA013, function24);
                    C58528TLd c58528TLd = C58528TLd.A00;
                    TNj.A01(interfaceC10960Sg, c58528TLd.A00(c58641TaE), EnumC56754SUo.A0A, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022914), function02, ((iA0C << 6) & 57344) | 384);
                    AbstractC57360Sm0.A00(interfaceC10960Sg, TUN.A03(c58641TaE, 8.0f));
                    TNj.A01(interfaceC10960Sg, c58528TLd.A00(c58641TaE), EnumC56754SUo.A07, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022912), function0, ((iA0C << 9) & 57344) | 384);
                } else {
                    interfaceC10960Sg.DCf(-1591426725);
                    UCC uccA022 = TNZ.A02(TUN.A02, 0.0f, 8.0f, 0.0f, 0.0f);
                    InterfaceC60140UAg interfaceC60140UAgA004 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A03, 0);
                    int iA0B3 = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A094 = C11000Sk.A09(c11000Sk);
                    UCC uccA014 = TNd.A01(interfaceC10960Sg, uccA022);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA004, function2);
                    TNb.A02(interfaceC10960Sg, ue0A094, function22);
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B3)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B3);
                    }
                    TNb.A02(interfaceC10960Sg, uccA014, function24);
                    C58528TLd c58528TLd2 = C58528TLd.A00;
                    TNj.A01(interfaceC10960Sg, c58528TLd2.A00(c58641TaE), EnumC56754SUo.A07, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022912), function0, ((iA0C << 9) & 57344) | 384);
                    AbstractC57360Sm0.A00(interfaceC10960Sg, TUN.A03(c58641TaE, 8.0f));
                    TNj.A01(interfaceC10960Sg, c58528TLd2.A00(c58641TaE), EnumC56754SUo.A0A, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022914), function02, ((iA0C << 6) & 57344) | 384);
                }
                C11000Sk.A0p(c11000Sk, true);
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, true);
            }
            tmu.A00(interfaceC10960Sg, null, AbstractC57726Su4.A00(interfaceC10960Sg, i2), 0, 6, false);
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, true);
        }
        u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            i3 = 1;
            C58610TZj.A00(u61ARR, new C60006U3s(c23931BRi, str, function0, function02, interfaceC60216UDy, i, i3, z));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, C23931BRi c23931BRi, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, boolean z) {
        C24750yX.A0G(c23931BRi, 0);
        C18Q.A0J(1, function0, function02, function03, function04);
        interfaceC10960Sg.DCg(-368874548);
        int iA0C = (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, c23931BRi, i & 8) ? 1 : 0) | i : i;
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
            iA0C |= AbstractC56226RyZ.A0J(interfaceC10960Sg, z);
        }
        if ((74899 & iA0C) == 74898 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            boolean zA1P = AnonymousClass001.A1P(57344 & iA0C, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G == C10950Sf.A00) {
                objA0G = new C22494AmY(function04, null, 14);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TUE.A02(interfaceC10960Sg, true, (Function2) objA0G);
            TNl.A01(interfaceC10960Sg, null, null, function03, AbstractC58461THe.A00(interfaceC10960Sg, new C29996E4l(new C56550SHh(UserKey.A01(c23931BRi.A05), c23931BRi.A03), 9), -680567988), AbstractC58461THe.A00(interfaceC10960Sg, new C29996E4l(c23931BRi, 10), -1107837717), AbstractC58461THe.A00(interfaceC10960Sg, new U3U(c23931BRi, function0, function02, z), -1962377175), ((iA0C << 9) & 3670016) | 3126, 52, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59997U3j(c23931BRi, function0, function02, function03, function04, i, z));
        }
    }
}
