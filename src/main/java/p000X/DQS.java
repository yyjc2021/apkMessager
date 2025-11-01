package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DQS implements AnonymousClass475 {
    public C33881cw A00;
    public InterfaceC880948m A01;
    public final LifecycleOwner A02;
    public final C273418w A03;

    @NeverInline
    public DQS(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        this.A02 = lifecycleOwner;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66035);
    }

    @Override // p000X.AnonymousClass475
    public void A6O(C33881cw c33881cw) {
        C24750yX.A0G(c33881cw, 0);
        this.A00 = c33881cw;
        this.A01 = AbstractC42681u7.A02(null, null, new C22436Ala(this, null, 45), AbstractC22356AkH.A13(this.A02), 3);
    }

    @Override // p000X.AnonymousClass475
    public C62082rd ALw() {
        return new C23332B4b();
    }

    @Override // p000X.AnonymousClass475
    public void Cop() {
        this.A00 = null;
        InterfaceC880948m interfaceC880948m = this.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A01 = null;
    }

    @Override // p000X.AnonymousClass475
    public boolean D8n(FbUserSession fbUserSession) {
        return ((C43021uj) C273418w.A0D(this.A03)).A09();
    }
}
