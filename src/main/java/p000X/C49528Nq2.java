package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nq2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49528Nq2 implements OWN {

    /* renamed from: $t */
    public final int f2892$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C49528Nq2(int i, Object obj, Object obj2, Object obj3) {
        this.f2892$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.OWN
    public /* synthetic */ void CCL() {
    }

    @Override // p000X.OWN
    public void CCn() {
        int i = this.f2892$t;
        Object obj = this.A01;
        switch (i) {
            case 0:
                new OB0((C48087MtP) this.A00, (FbUserSession) obj).run();
                break;
            case 1:
                new RunnableC50083OBv((AuthenticationResult) obj, (C48087MtP) this.A00).run();
                break;
            default:
                new RunnableC50084OBw((C48087MtP) this.A00, (FbUserSession) obj).run();
                break;
        }
    }
}
