package p000X;

import android.content.Context;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.5wc */
/* loaded from: classes4.dex */
public final class C126125wc {
    public final FbNetworkManager A00;
    public final C49Y A01;

    public C126125wc() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C49Y c49y = (C49Y) C28231Dh.A01(contextA00, 65619);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        this.A01 = c49y;
        this.A00 = fbNetworkManager;
    }

    public final C28301Dr A00(Integer num, Runnable runnable) {
        C24750yX.A0G(num, 0);
        C1Dq c1Dq = new C1Dq((C4DX) this.A01);
        c1Dq.A05(new AnonymousClass792(0, this, num, runnable), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        C28301Dr c28301DrA02 = c1Dq.A02();
        c28301DrA02.Cm1();
        return c28301DrA02;
    }
}
