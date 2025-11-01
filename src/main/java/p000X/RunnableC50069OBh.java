package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OBh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50069OBh implements Runnable {
    public static final String __redex_internal_original_name = "GlobalNotificationPrefsSynchronizer$scheduleOperation$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48693NKv A01;

    public RunnableC50069OBh(FbUserSession fbUserSession, C48693NKv c48693NKv) {
        this.A01 = c48693NKv;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48693NKv.A00(this.A00, this.A01);
    }
}
