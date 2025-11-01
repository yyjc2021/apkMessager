package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.6zf */
/* loaded from: classes4.dex */
public final class C150636zf implements InterfaceC163067jq {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final boolean A04;
    public final Context A05;

    public C150636zf(Context context, FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = context;
        this.A00 = fbUserSession;
        this.A04 = z;
        this.A03 = C273318u.A01(context, 82599);
        this.A01 = C273518x.A00(284);
        this.A02 = C273518x.A00(16436);
    }

    @Override // p000X.InterfaceC163067jq
    public ListenableFuture ATP(FbUserSession fbUserSession, ThreadKey threadKey, long j) {
        SettableFuture settableFutureA0f = C18N.A0f();
        ((C113045Rr) AbstractC29061Hl.A06(this.A00, 66234)).A01(new DT0(1, j, threadKey, this, settableFutureA0f));
        return settableFutureA0f;
    }
}
