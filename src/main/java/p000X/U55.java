package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public final class U55 extends C0RQ implements Function3 {
    public static final U55 A00 = new U55();

    public U55() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
        int iA01 = AnonymousClass001.A01(obj3);
        C24750yX.A0G(obj, 0);
        if ((iA01 & 17) == 16 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C58641TaE c58641TaE = UCC.A00;
            UCC uccA02 = TNZ.A02(TUN.A02, 0.0f, 48.0f, 0.0f, 48.0f);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A02, interfaceC10960Sg, C58514TKj.A00, 54);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA02);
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
            String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132022902);
            S4M s4m = AbstractC57789SvB.A00;
            long j = TUZ.A02(c11000Sk, s4m).A0T;
            S4M s4m2 = AbstractC57791SvD.A00;
            TVj.A07(interfaceC10960Sg, TUZ.A03(c11000Sk, s4m2).A0B, strA00, j);
            TVj.A03(interfaceC10960Sg, TNZ.A02(c58641TaE, 24.0f, 8.0f, 24.0f, 0.0f), TUZ.A03(c11000Sk, s4m2).A00, AbstractC57726Su4.A00(interfaceC10960Sg, 2132022901), 3, 0, 0, 2016, TUZ.A02(c11000Sk, s4m).A0T);
            C11000Sk.A0p(c11000Sk, true);
        }
        return C0Es.A00;
    }
}
