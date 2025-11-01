package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KUW implements Runnable {
    public static final String __redex_internal_original_name = "MultimediaVideoEditingController$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41801Jno A01;

    public KUW(FbUserSession fbUserSession, C41801Jno c41801Jno) {
        this.A01 = c41801Jno;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0PT.A02(this.A01.A03(this.A00));
    }
}
