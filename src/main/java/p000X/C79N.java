package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* renamed from: X.79N, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79N implements HRF {
    @Override // p000X.HRF
    public void AFK(String str) {
        if (this instanceof C1073752o) {
            C1073752o c1073752o = (C1073752o) this;
            FbUserSession fbUserSessionA01 = C1BN.A01();
            if (((AnonymousClass535) c1073752o.A03.get()).A02()) {
                return;
            }
            C5Vq c5Vq = (C5Vq) c1073752o.A02.get();
            C24750yX.A0G(fbUserSessionA01, 0);
            Intent intentPutExtra = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_CLEAR_ALL_UNSEEN_THREADS").putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
            C24750yX.A0C(intentPutExtra);
            C5Vq.A01(intentPutExtra, fbUserSessionA01, c5Vq);
        }
    }

    @Override // p000X.HRF
    public void AFV() {
    }

    @Override // p000X.HRF
    public void AFZ(String str) {
    }

    @Override // p000X.HRF
    public void AFe() {
    }

    @Override // p000X.HRF
    public void AFf(ImmutableList immutableList) {
    }

    @Override // p000X.HRF
    public void AFh(List list) {
    }

    @Override // p000X.HRF
    public void AFj(EnumC83273tb enumC83273tb) {
    }

    @Override // p000X.HRF
    public void AFm() {
    }

    @Override // p000X.HRF
    public void AFv() {
    }

    @Override // p000X.HRF
    public void AFx(ThreadKey threadKey) {
    }

    @Override // p000X.HRF
    public void AFy(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (this instanceof C1073752o) {
            C1073752o c1073752o = (C1073752o) this;
            if (((AnonymousClass535) c1073752o.A03.get()).A02()) {
                return;
            }
            C5Vq c5Vq = (C5Vq) c1073752o.A02.get();
            C24750yX.A0G(fbUserSession, 0);
            Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_CLEAR_UNREAD_THREAD");
            intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_INTERNAL_THREAD_KEY", threadKey);
            intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
            C5Vq.A01(intentA00, fbUserSession, c5Vq);
            return;
        }
        if (this instanceof C1073952q) {
            C1073952q c1073952q = (C1073952q) this;
            if (C18N.A1X(C18N.A0N(c1073952q.A05), 2342155866779817940L) && ((AnonymousClass466) c1073952q.A07.get()).A01()) {
                ListenableFuture listenableFutureA01 = C1073952q.A01(fbUserSession, threadKey, c1073952q);
                C1E6.A0C(c1073952q.A02, new C3VN(fbUserSession, c1073952q, str, 1), listenableFutureA01);
            }
        }
    }
}
