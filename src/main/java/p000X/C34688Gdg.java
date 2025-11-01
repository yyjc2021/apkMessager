package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gdg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34688Gdg implements InterfaceC162027i4 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ EGS A01;

    public C34688Gdg(Context context, EGS egs) {
        this.A01 = egs;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC162027i4
    public void CRj(boolean z) {
        if (z) {
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
            EGS egs = this.A01;
            ThreadSummary threadSummary = egs.A04;
            if (threadSummary != null) {
                EGS.A00(fbUserSessionA0N, egs, threadSummary);
                egs.A04 = null;
            }
        }
    }
}
