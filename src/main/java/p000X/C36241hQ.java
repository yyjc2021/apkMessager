package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1hQ */
/* loaded from: classes2.dex */
public final class C36241hQ {
    public final C273418w A00;
    public final ConcurrentHashMap A01;

    public C36241hQ() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = C27791Ba.A00(contextA00, 65619);
        this.A01 = new ConcurrentHashMap();
        C36581i0 c36581i0 = new AbstractC28321Dt(this) { // from class: X.1i0
            public C36581i0(C36241hQ this) {
                super(this);
            }
        };
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A00.A00.get()));
        c1Dq.A05(c36581i0, "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
        c1Dq.A02().Cm1();
    }
}
