package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Sr3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57569Sr3 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, String str, Function0 function0, C0WF c0wf, int i) {
        C24750yX.A0G(c0wf, 0);
        C18P.A1I(function0, str);
        interfaceC10960Sg.DCg(2085387256);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c0wf) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, str);
        }
        if ((iA07 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            Object value = AbstractC57435SnF.A00(interfaceC10960Sg, c0wf).getValue();
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            UCC uccA00 = AbstractC57347Sln.A00(TUN.A01, AbstractC57760Sui.A00, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0W);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function02 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function02);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            int i2 = iA07 << 3;
            AbstractC58559TSd.A03(interfaceC10960Sg, str, function0, (i2 & 896) | (i2 & 7168));
            boolean zAEi = interfaceC10960Sg.AEi(value);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G == C10950Sf.A00) {
                objA0G = new C22404Al4(value, 8);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TSP.A03(interfaceC10960Sg, (Function1) objA0G);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3V(str, function0, c0wf, i));
        }
    }
}
