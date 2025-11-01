package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1BH */
/* loaded from: classes2.dex */
public final class C1BH extends AnonymousClass477 implements InterfaceC76673fl {
    public static final Integer A04 = 65655;
    public C4BJ A00;
    public final ViewerContext A01;
    public final ReentrantLock A02;
    public final Context A03;

    public C1BH(FbUserSession fbUserSession, FbInjector fbInjector) {
        super(fbInjector);
        this.A02 = new ReentrantLock();
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = C1CL.A02(fbUserSession);
        this.A00 = (C4BJ) C272118f.A01(66262);
    }

    @Override // p000X.InterfaceC90134Il
    public C272318h ARv() {
        C272318h c272318hAtA = ((AnonymousClass477) this).A00.AtA();
        c272318hAtA.A00.add(this);
        return c272318hAtA;
    }

    @Override // p000X.InterfaceC90134Il
    public void ASm(Object obj) {
        ((C272318h) obj).A01();
    }

    @Override // p000X.InterfaceC76673fl
    public Context At9() {
        return this.A03;
    }
}
