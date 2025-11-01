package p000X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TK9 {
    public static final C0K4 A00 = AnonymousClass016.A00(C0RG.A0C, new C59815Ty7(16));

    /* JADX WARN: Multi-variable type inference failed */
    public static final THC A00(Drawable drawable, InterfaceC10960Sg interfaceC10960Sg) {
        S6i s6i;
        interfaceC10960Sg.DCf(1756822313);
        interfaceC10960Sg.DCf(289266787);
        boolean zAEg = interfaceC10960Sg.AEg(drawable);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        S6i s6iA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || s6iA0G == C10950Sf.A00) {
            if (drawable == null) {
                s6iA0G = C56433S6g.A00;
            } else {
                if (drawable instanceof ColorDrawable) {
                    long jA0I = AbstractC56224RyX.A0I(((ColorDrawable) drawable).getColor());
                    long j = TVs.A01;
                    C56431S6e c56431S6e = new C56431S6e();
                    c56431S6e.A01 = jA0I;
                    c56431S6e.A00 = 1.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    s6i = c56431S6e;
                } else {
                    Drawable drawableMutate = drawable.mutate();
                    C24750yX.A0C(drawableMutate);
                    s6i = new S6i(drawableMutate);
                }
                s6iA0G = s6i;
            }
            C11000Sk.A0n(c11000Sk, s6iA0G);
        }
        THC thc = (THC) s6iA0G;
        C11000Sk.A0p(c11000Sk, false);
        C11000Sk.A0p(c11000Sk, false);
        return thc;
    }
}
