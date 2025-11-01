package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes5.dex */
public final class AAO implements AnonymousClass495 {
    public final /* synthetic */ C9XU A00;
    public final /* synthetic */ C207959tx A01;

    public AAO(C9XU c9xu, C207959tx c207959tx) {
        this.A00 = c9xu;
        this.A01 = c207959tx;
    }

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) {
        try {
            C9XU c9xu = this.A00;
            C207959tx c207959tx = this.A01;
            C183388k3 c183388k3 = c207959tx.A04;
            FbUserSession fbUserSession = c207959tx.A00;
            C2CD c2cd = c207959tx.A02;
            CallerContext callerContext = c207959tx.A01;
            C183398k4 c183398k4 = c207959tx.A03;
            c9xu.setFuture(C2AA.A01(new O48(0, c183398k4, callerContext, c183388k3), C183388k3.A00(fbUserSession, callerContext, c2cd, c183388k3, "image/gif", c207959tx.A05)));
        } catch (Throwable th) {
            C9XU c9xu2 = this.A00;
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            c9xu2.setException(th);
        }
        c4ag.AGF();
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) {
        if (c4ag.BXc()) {
            if (!c4ag.BRo()) {
                C4U(c4ag);
                return;
            }
            C9XU c9xu = this.A00;
            boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
            if (c9xu.set(c4ag)) {
                return;
            }
            c4ag.AGF();
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
    }
}
