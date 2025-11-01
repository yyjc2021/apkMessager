package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gk7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35075Gk7 implements InterfaceC36287HMn {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ AbstractC36523HXa A03;
    public final /* synthetic */ C273418w A04;

    public C35075Gk7(Context context, FbUserSession fbUserSession, AbstractC36523HXa abstractC36523HXa, C273418w c273418w, long j) {
        this.A00 = j;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A04 = c273418w;
        this.A03 = abstractC36523HXa;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        C2BR c2brA0L = AbstractC165617oR.A0L(this.A04);
        UserKey userKeyA0P = AbstractC93744aC.A0P(this.A00);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        c2brA0L.A00(context, fbUserSession, userKeyA0P).A02(new C35085GkJ(2, context, fbUserSession, this.A03, threadSummary));
    }
}
