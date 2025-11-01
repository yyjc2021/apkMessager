package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob;

/* renamed from: X.OBq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50078OBq implements Runnable {
    public static final String __redex_internal_original_name = "M4ANERAppJob$init$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ M4ANERAppJob A01;

    public RunnableC50078OBq(FbUserSession fbUserSession, M4ANERAppJob m4ANERAppJob) {
        this.A01 = m4ANERAppJob;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4ANERAppJob.A00(this.A00);
    }
}
