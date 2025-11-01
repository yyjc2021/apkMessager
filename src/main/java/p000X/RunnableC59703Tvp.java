package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tvp */
/* loaded from: classes11.dex */
public final class RunnableC59703Tvp implements Runnable {
    public static final String __redex_internal_original_name = "ClickableToastCoordinator$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C57336Sla A01;
    public final /* synthetic */ C58374TCa A02;

    public RunnableC59703Tvp(FbUserSession fbUserSession, C57336Sla c57336Sla, C58374TCa c58374TCa) {
        this.A02 = c58374TCa;
        this.A01 = c57336Sla;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A01();
        this.A02.A01 = true;
    }
}
