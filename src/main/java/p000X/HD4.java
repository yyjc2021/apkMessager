package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HD4 implements Runnable {
    public static final String __redex_internal_original_name = "TopThreadsLoader$maybeReplaceScoresInDb$1";
    public final /* synthetic */ C32755Faw A00;
    public final /* synthetic */ C34655Gd8 A01;

    public HD4(C32755Faw c32755Faw, C34655Gd8 c34655Gd8) {
        this.A01 = c34655Gd8;
        this.A00 = c32755Faw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception excA01;
        C34655Gd8 c34655Gd8 = this.A01;
        FOT fot = C34655Gd8.A0I;
        C34326GIh c34326GIh = (C34326GIh) C273418w.A0D(c34655Gd8.A0C);
        FbUserSession fbUserSession = c34655Gd8.A02;
        C32755Faw c32755Faw = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C3IA c3ia = c32755Faw.A01;
        if (c3ia == null || (excA01 = ((C36621i4) C273418w.A0D(c34326GIh.A02)).A01(fbUserSession, c3ia)) == null) {
            return;
        }
        C18960nH.A0J("BroadcastFlowTopThreadsRealTimeScoresFetcher", "Replace scores throws exception : ", excA01);
    }
}
