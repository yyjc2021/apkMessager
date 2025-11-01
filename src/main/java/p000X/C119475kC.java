package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.5kC */
/* loaded from: classes4.dex */
public final class C119475kC implements InterfaceC162377id {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public volatile C119495kE A03;
    public volatile C1737989p A04;

    public C119475kC(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(16436);
        this.A02 = C273518x.A00(16421);
    }

    @Override // p000X.InterfaceC162377id
    public C119495kE ALp() {
        C119495kE c119495kE = this.A03;
        if (c119495kE != null) {
            return c119495kE;
        }
        this.A03 = new C119495kE((C119485kD) AbstractC29061Hl.A06(this.A00, 82893), (Executor) this.A01.A00.get(), (Executor) this.A02.A00.get());
        C119495kE c119495kE2 = this.A03;
        if (c119495kE2 != null) {
            return c119495kE2;
        }
        C24750yX.A0K(c119495kE2, "null cannot be cast to non-null type com.facebook.locationsharing.core.LiveLocationSessionRepositoryProxy");
        throw C0RU.createAndThrow();
    }
}
