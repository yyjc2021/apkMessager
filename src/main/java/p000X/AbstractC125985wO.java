package p000X;

import android.view.View;
import android.view.ViewParent;

/* renamed from: X.5wO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125985wO {
    public static void A00(View view, C125895wF c125895wF) {
        C125915wH c125915wH = c125895wF.A00.A0J;
        if (c125915wH == null || !c125915wH.A03) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        C125905wG c125905wG = c125895wF.A00;
        if (c125905wG.A02 != elevation) {
            c125905wG.A02 = elevation;
            C125895wF.A04(c125895wF);
        }
    }
}
