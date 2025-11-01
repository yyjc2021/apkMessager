package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tvb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59689Tvb implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadNuxBubbleWindow$showAutoDismiss$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ SAB A01;
    public final /* synthetic */ TAZ A02;

    public RunnableC59689Tvb(FbUserSession fbUserSession, SAB sab, TAZ taz) {
        this.A01 = sab;
        this.A00 = fbUserSession;
        this.A02 = taz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A03();
        C48c c48cEdit = this.A02.A00.A07.edit();
        c48cEdit.putBoolean(C1DM.A0W, true);
        c48cEdit.commit();
    }
}
