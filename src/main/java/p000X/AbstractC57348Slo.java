package p000X;

import androidx.compose.p002ui.draw.DrawBehindElement;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Slo */
/* loaded from: classes11.dex */
public abstract class AbstractC57348Slo {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, Function1 function1, int i) {
        interfaceC10960Sg.DCg(-932836462);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function1);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(iA03 & 19, 18))) {
            DrawBehindElement drawBehindElement = new DrawBehindElement();
            drawBehindElement.A00 = function1;
            AbstractC57360Sm0.A00(interfaceC10960Sg, AbstractC56225RyY.A0X(ucc, drawBehindElement));
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59834TyQ(i, 0, ucc, function1));
        }
    }
}
