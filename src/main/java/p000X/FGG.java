package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class FGG extends C7M2 {
    public long A00;
    public Context A01;
    public F8B A02;
    public FbUserSession A03;
    public C273418w A04;

    @Override // p000X.AnonymousClass794
    public void A0B() {
        F8B f8b = this.A02;
        if (f8b != null) {
            f8b.DGk();
        }
        this.A02 = null;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        C273418w.A0E(this.A04).execute(new RunnableC35980HAa(this));
    }
}
