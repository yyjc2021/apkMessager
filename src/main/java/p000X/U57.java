package p000X;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p002ui.Alignment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public final class U57 extends C0RQ implements Function3 {
    public static final U57 A00 = new U57();

    public U57() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
        if ((AnonymousClass001.A01(obj3) & 17) == 16 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            Alignment alignment = C58514TKj.A07;
            FillElement fillElement = TUN.A02;
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(alignment, false);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, fillElement);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA01, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            TI0.A00(interfaceC10960Sg);
            C11000Sk.A0p(c11000Sk, true);
        }
        return C0Es.A00;
    }
}
