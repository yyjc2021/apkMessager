package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HBo */
/* loaded from: classes7.dex */
public final class RunnableC36020HBo implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadsOpenHelper$openDiveHead$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48192Aj A01;

    public RunnableC36020HBo(FbUserSession fbUserSession, C48192Aj c48192Aj) {
        this.A01 = c48192Aj;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5Vq c5Vq = (C5Vq) C273418w.A0D(this.A01.A05);
        C5Vq.A01(C5Vq.A00(c5Vq, AnonymousClass000.A00(62)), this.A00, c5Vq);
    }
}
