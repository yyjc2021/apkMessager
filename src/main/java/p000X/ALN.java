package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class ALN implements InterfaceC22059Aev {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C196499Ns A01;
    public final /* synthetic */ boolean A02;

    public ALN(C2JG c2jg, C196499Ns c196499Ns, boolean z) {
        this.A02 = z;
        this.A01 = c196499Ns;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC22059Aev
    public void Bna(C41681s6 c41681s6, String str) {
        C24750yX.A0G(str, 1);
        if (!this.A02) {
            this.A00.A05(C21831Ab6.A00);
            return;
        }
        C196499Ns c196499Ns = this.A01;
        FbUserSession fbUserSession = c196499Ns.A00;
        ThreadKey threadKey = c196499Ns.A01;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0G(fbUserSession, 0);
        C5O2 c5o2A00 = C7VZ.A00(fbUserSession, threadKey);
        C130536Ch c130536Ch = (C130536Ch) c5o2A00.A02.get();
        if (c130536Ch == null) {
            c130536Ch = C130536Ch.A01;
        }
        c5o2A00.A01.A00(new C130536Ch(AbstractC12100Xa.A10(c130536Ch.A00, C18N.A13(str))));
    }
}
