package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.reddeletemenuitem.RedDeleteMenuItemImplementation;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class GnX implements InterfaceC36376HQb {

    /* renamed from: $t */
    public final int f1883$t;
    public final Object A00;
    public final Object A01;

    public GnX(Object obj, Object obj2, int i) {
        this.f1883$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        if (this.f1883$t == 0) {
            RedDeleteMenuItemImplementation.A02((FbUserSession) this.A00, (ThreadSummary) this.A01, false);
        }
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        if (this.f1883$t == 0) {
            RedDeleteMenuItemImplementation.A02((FbUserSession) this.A00, (ThreadSummary) this.A01, true);
            return;
        }
        EDM edmA00 = EDM.A00(this, 80);
        C35939H8d c35939H8d = (C35939H8d) this.A00;
        C6UQ c6uq = (C6UQ) c35939H8d.A00;
        ImmutableSet immutableSet = C6UQ.A0V;
        C34645Gcx c34645Gcx = (C34645Gcx) c6uq.A0F.get();
        Object obj = c35939H8d.A01;
        String str = c35939H8d.A05;
        Object obj2 = c35939H8d.A02;
        SettableFuture settableFutureA0f = C18N.A0f();
        C8LX c8lx = c34645Gcx.A00;
        UserKey userKeyA0a = C18N.A0a(str);
        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A05;
        CallerContext callerContext = C34645Gcx.A03;
        C24750yX.A0G(callerContext, 3);
        C1EZ c1ezA00 = C8LX.A00(callerContext, c8lx, enumC28211Dd, new SingletonImmutableSet(userKeyA0a), false);
        H7N h7n = H7N.A00;
        Preconditions.checkNotNull(c1ezA00);
        Preconditions.checkNotNull(h7n);
        C1E6.A0E(new C30357EJp(14, c34645Gcx, settableFutureA0f, obj, obj2), new AOY(h7n, c1ezA00), c34645Gcx.A02);
        C1E6.A0C(c6uq.A04, new C30640EYz(this, edmA00, 2), settableFutureA0f);
    }
}
