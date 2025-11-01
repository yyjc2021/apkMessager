package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.530 */
/* loaded from: classes4.dex */
public final class AnonymousClass530 {
    public final C273418w A00;

    public AnonymousClass530() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = C273318u.A01(contextA00, 67054);
    }

    public final void A00(String str, int i) {
        try {
            if (str == null) {
                ((AnonymousClass531) this.A00.A00.get()).A06(i);
            } else {
                ((AnonymousClass531) this.A00.A00.get()).A09(str, i);
            }
        } catch (NullPointerException unused) {
        }
    }
}
