package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;

/* renamed from: X.Di3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28866Di3 implements Runnable {
    public static final String __redex_internal_original_name = "M4APSIAppJob$init$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ M4APSIAppJob A02;
    public final /* synthetic */ C28051Cd A03;

    public RunnableC28866Di3(FbUserSession fbUserSession, C273418w c273418w, M4APSIAppJob m4APSIAppJob, C28051Cd c28051Cd) {
        this.A02 = m4APSIAppJob;
        this.A00 = fbUserSession;
        this.A03 = c28051Cd;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4APSIAppJob.A00(this.A00, AbstractC22356AkH.A0Z(this.A01), this.A02, this.A03);
    }
}
