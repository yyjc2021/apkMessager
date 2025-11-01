package p000X;

import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class SpX {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, InterfaceC60216UDy interfaceC60216UDy, int i) {
        C24750yX.A0G(interfaceC60216UDy, 0);
        interfaceC10960Sg.DCg(-1940570179);
        if ((((i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, interfaceC60216UDy) | i : i) & 3) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(interfaceC60216UDy);
            Iterator<E> it = interfaceC60216UDy.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(UserKey.A01(((C186438pz) it.next()).A01));
            }
            TNk.A01(interfaceC10960Sg, TNZ.A02(UCC.A00, 0.0f, 0.0f, 4.0f, 0.0f), new SHU(arrayListA1R, 1), null, 0.0f, 0.0f, 0.0f, 2, 196656, 220, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E42(i, 1, interfaceC60216UDy));
        }
    }
}
