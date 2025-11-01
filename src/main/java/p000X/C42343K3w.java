package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.K3w, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42343K3w implements OW4 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K4W A01;

    public C42343K3w(FbUserSession fbUserSession, K4W k4w) {
        this.A01 = k4w;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OW4
    public void BsF() {
    }

    @Override // p000X.OW4
    public void BsG() {
        K4W k4w = this.A01;
        CallerContext callerContext = K4W.A0B;
        C118295hQ.A00(this.A00, (C118295hQ) C273418w.A0D(k4w.A04), "report_a_problem_flow_launched");
    }
}
