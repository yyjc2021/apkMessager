package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ODv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50135ODv implements Runnable {
    public static final String __redex_internal_original_name = "FcmRegistrar$register$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C5JD A01;
    public final /* synthetic */ String A02;

    public RunnableC50135ODv(FbUserSession fbUserSession, C5JD c5jd, String str) {
        this.A01 = c5jd;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5JD.A02(this.A00, this.A01, this.A02);
    }
}
