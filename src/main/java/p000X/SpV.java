package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class SpV {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, C42271tO c42271tO, InterfaceC30154EAo interfaceC30154EAo, InterfaceC30164EAy interfaceC30164EAy, MigColorScheme migColorScheme, Function0 function0, Function0 function02, C0WF c0wf, C0WF c0wf2, int i, boolean z, boolean z2) {
        C24750yX.A0G(c0wf, 0);
        C18Q.A0J(1, c0wf2, function0, interfaceC30154EAo, interfaceC30164EAy);
        AbstractC22360AkL.A1P(migColorScheme, c42271tO);
        interfaceC10960Sg.DCg(-772024936);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c0wf) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c0wf2);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function0);
        }
        if ((i & 3072) == 0) {
            iA07 |= AbstractC56225RyY.A05(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC30154EAo, i & 4096) ? 1 : 0);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56225RyY.A0A(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC30164EAy, i & Constants.LOAD_RESULT_PGO) ? 1 : 0);
        }
        if ((196608 & i) == 0) {
            iA07 |= AbstractC56226RyZ.A0J(interfaceC10960Sg, z);
        }
        if ((1572864 & i) == 0) {
            iA07 |= AbstractC56225RyY.A06(interfaceC10960Sg.AEi(migColorScheme) ? 1 : 0);
        }
        if ((12582912 & i) == 0) {
            iA07 |= AbstractC56225RyY.A0E(interfaceC10960Sg.AEg(c42271tO) ? 1 : 0);
        }
        if ((100663296 & i) == 0) {
            iA07 |= AbstractC56225RyY.A09(interfaceC10960Sg.AEh(z2) ? 1 : 0);
        }
        if ((i & 805306368) == 0) {
            iA07 |= AbstractC56225RyY.A07(interfaceC10960Sg.AEi(function02) ? 1 : 0);
        }
        if ((iA07 & 306783379) == 306783378 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            Object value = AbstractC57435SnF.A00(interfaceC10960Sg, c0wf).getValue();
            Object value2 = AbstractC57435SnF.A00(interfaceC10960Sg, c0wf2).getValue();
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            UCC uccA00 = AbstractC57347Sln.A00(TUN.A01, AbstractC57760Sui.A00, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0W);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            if (z) {
                interfaceC10960Sg.DCf(-1329653102);
                SpU.A00(interfaceC10960Sg, null, c42271tO, migColorScheme, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022458), function0, function02, ((iA07 >> 21) & 14) | (iA07 & 896) | ((iA07 >> 9) & 7168) | ((iA07 >> 12) & 458752), 16);
            } else {
                interfaceC10960Sg.DCf(-1329375063);
                AbstractC58559TSd.A03(interfaceC10960Sg, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022458), function0, iA07 & 896);
            }
            C11000Sk.A0p(c11000Sk, false);
            boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, value2, interfaceC10960Sg.AEi(value) | ((iA07 & 7168) == 2048 || ((iA07 & 4096) != 0 && interfaceC10960Sg.AEi(interfaceC30154EAo))), AnonymousClass001.A1P(234881024 & iA07, 67108864)) | ((57344 & iA07) == 16384 || ((iA07 & Constants.LOAD_RESULT_PGO) != 0 && interfaceC10960Sg.AEi(interfaceC30164EAy)));
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1S || objA0G == C10950Sf.A00) {
                objA0G = new C29733DxR(1, value, interfaceC30154EAo, value2, interfaceC30164EAy, z2);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TSP.A03(interfaceC10960Sg, (Function1) objA0G);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U44(c42271tO, interfaceC30154EAo, interfaceC30164EAy, migColorScheme, function0, function02, c0wf, c0wf2, i, z, z2));
        }
    }
}
