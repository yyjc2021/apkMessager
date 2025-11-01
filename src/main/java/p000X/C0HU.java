package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.inject.FbInjector;

/* renamed from: X.0HU */
/* loaded from: classes.dex */
public final class C0HU {
    public Context A00;
    public final C072109v A01;
    public final C49Y A02;

    public void A00(C15Q c15q) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme("package");
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        try {
            C1Dq c1DqBn0 = this.A02.Bn0();
            c1DqBn0.A05(new C17X(c15q, this, 4), "android.intent.action.PACKAGE_FULLY_REMOVED");
            c1DqBn0.A03(intentFilter);
            c1DqBn0.A02().Cm1();
        } catch (SecurityException unused) {
        }
    }

    public C0HU() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A02 = (C49Y) C28231Dh.A01(contextA00, 65620);
        C271818c c271818cA00 = C272118f.A00(65727);
        Context contextA002 = FbInjector.A00();
        C072009u c072009u = C072009u.A00;
        C0NH c0nh = (C0NH) c271818cA00.get();
        if (contextA002 != null) {
            this.A01 = new C072109v(contextA002, c0nh, c072009u, null);
        } else {
            C11M.A01(contextA002);
            throw C0RU.createAndThrow();
        }
    }
}
