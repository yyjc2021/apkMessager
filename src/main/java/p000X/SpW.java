package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class SpW {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, InterfaceC30154EAo interfaceC30154EAo, Function0 function0, C0WF c0wf, int i, boolean z) {
        boolean zA1a = AbstractC22361AkM.A1a(c0wf, interfaceC30154EAo, function0);
        interfaceC10960Sg.DCg(-1042832202);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c0wf) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56225RyY.A0D(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC30154EAo, i & 64) ? 1 : 0);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function0);
        }
        if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z);
        }
        if ((iA07 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            Boolean boolValueOf = Boolean.valueOf(zA1a);
            int i2 = iA07 & 112;
            boolean z2 = i2 == 32 || ((iA07 & 64) != 0 && interfaceC10960Sg.AEi(interfaceC30154EAo));
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (z2 || objA0G == C10950Sf.A00) {
                objA0G = new C22494AmY(interfaceC30154EAo, null, 16);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TUE.A02(interfaceC10960Sg, boolValueOf, (Function2) objA0G);
            UCC uccA00 = AbstractC57347Sln.A00(TUN.A01, AbstractC57760Sui.A00, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0W);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            int iA0B = AbstractC56224RyX.A0B(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function02 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function02);
            Function2 function2 = C58513TKi.A02;
            TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function2);
            Function2 function22 = C58513TKi.A04;
            TNb.A02(interfaceC10960Sg, ue0A09, function22);
            Function2 function23 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B);
            }
            Function2 function24 = C58513TKi.A03;
            TNb.A02(interfaceC10960Sg, uccA01, function24);
            AbstractC58559TSd.A03(interfaceC10960Sg, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022458), function0, iA07 & 896);
            BTN btn = (BTN) AbstractC57435SnF.A00(interfaceC10960Sg, c0wf).getValue();
            if (btn.A01) {
                interfaceC10960Sg.DCf(-674013447);
                UCC uccA002 = TNZ.A00(TUN.A02, 16.0f);
                InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A07, false);
                int iA0B2 = AbstractC56224RyX.A0B(c11000Sk);
                UE0 ue0A092 = C11000Sk.A09(c11000Sk);
                UCC uccA012 = TNd.A01(interfaceC10960Sg, uccA002);
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function02);
                TNb.A02(interfaceC10960Sg, interfaceC60140UAgA01, function2);
                TNb.A02(interfaceC10960Sg, ue0A092, function22);
                if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B2)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B2);
                }
                TNb.A02(interfaceC10960Sg, uccA012, function24);
                TI0.A00(interfaceC10960Sg);
                C11000Sk.A0p(c11000Sk, zA1a);
            } else {
                interfaceC10960Sg.DCf(-673803546);
                Object obj = btn.A00;
                boolean zAEi = interfaceC10960Sg.AEi(obj) | (i2 == 32 || ((iA07 & 64) != 0 && interfaceC10960Sg.AEi(interfaceC30154EAo))) | ((iA07 & 7168) == 2048);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (zAEi || objA0G2 == C10950Sf.A00) {
                    objA0G2 = new C22400Al0(11, obj, interfaceC30154EAo, z);
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                TSP.A03(interfaceC10960Sg, (Function1) objA0G2);
            }
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, zA1a);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E4B(c0wf, function0, interfaceC30154EAo, i, 0, z));
        }
    }
}
