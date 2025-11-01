package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes7.dex */
public final class GzE implements HQM {
    public final C273418w A00 = C273518x.A00(67424);
    public final C273418w A01 = C273318u.A00(99762);

    @Override // p000X.HQM
    public void ANX(FbUserSession fbUserSession, List list) {
        C273418w.A0G(this.A00);
        ((GzF) C273418w.A0D(this.A01)).ANX(fbUserSession, list);
    }

    @Override // p000X.HQM
    public ListenableFuture BLz(FbUserSession fbUserSession, ThreadKey threadKey) {
        C273418w.A0G(this.A00);
        return ((GzF) C273418w.A0D(this.A01)).BLz(fbUserSession, threadKey);
    }

    @Override // p000X.HQM
    public void BiH(FbUserSession fbUserSession, ThreadKey threadKey) {
        C273418w.A0G(this.A00);
        ((GzF) C273418w.A0D(this.A01)).BiH(fbUserSession, threadKey);
    }
}
