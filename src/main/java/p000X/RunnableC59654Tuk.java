package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tuk */
/* loaded from: classes11.dex */
public final class RunnableC59654Tuk implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadNuxController$doShowSideNux$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C58538TMj A01;

    public RunnableC59654Tuk(FbUserSession fbUserSession, C58538TMj c58538TMj) {
        this.A01 = c58538TMj;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58538TMj c58538TMj = this.A01;
        C48c c48cEdit = c58538TMj.A07.edit();
        c48cEdit.putBoolean(C1DM.A0Y, true);
        c48cEdit.commit();
        c58538TMj.A0A = false;
        c58538TMj.A02(this.A00);
    }
}
