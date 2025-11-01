package p000X;

import com.spotify.sdk.android.auth.LoginActivity;

/* renamed from: X.OCn */
/* loaded from: classes9.dex */
public final class RunnableC50101OCn implements Runnable {
    public static final String __redex_internal_original_name = "LoginActivity$1$2";
    public final /* synthetic */ OFF A00;
    public final /* synthetic */ Exception A01;

    public RunnableC50101OCn(OFF off, Exception exc) {
        this.A00 = off;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        OFF off = this.A00;
        C48373N0q c48373N0q = off.A01;
        c48373N0q.A01 = C0RG.A0C;
        c48373N0q.A04 = AbstractC10760Rg.A1C("Token exchange failed: ", this.A01);
        LoginActivity loginActivity = off.A02;
        C48361N0b c48361N0b = loginActivity.A01;
        c48361N0b.A01 = loginActivity;
        c48361N0b.A01(c48373N0q.A00());
    }
}
