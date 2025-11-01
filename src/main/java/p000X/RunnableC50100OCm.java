package p000X;

import android.util.Log;
import com.spotify.sdk.android.auth.LoginActivity;

/* renamed from: X.OCm */
/* loaded from: classes9.dex */
public final class RunnableC50100OCm implements Runnable {
    public static final String __redex_internal_original_name = "LoginActivity$1$1";
    public final /* synthetic */ OFF A00;
    public final /* synthetic */ C48166Mv8 A01;

    public RunnableC50100OCm(OFF off, C48166Mv8 c48166Mv8) {
        this.A00 = off;
        this.A01 = c48166Mv8;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48166Mv8 c48166Mv8 = this.A01;
        boolean z = c48166Mv8.A05;
        OFF off = this.A00;
        C48373N0q c48373N0q = off.A01;
        if (z) {
            c48373N0q.A01 = C0RG.A01;
            c48373N0q.A02 = c48166Mv8.A01;
            c48373N0q.A00 = c48166Mv8.A00;
            c48373N0q.A05 = c48166Mv8.A04;
        } else {
            c48373N0q.A01 = C0RG.A0C;
            String str = c48166Mv8.A02;
            String str2 = c48166Mv8.A03;
            String strA0Z = AbstractC10760Rg.A0Z(str, str2 != null ? AbstractC10760Rg.A0Z(": ", str2) : "");
            c48373N0q.A04 = strA0Z;
            Log.e("com.spotify.sdk.android.auth.LoginActivity", AbstractC10760Rg.A0Z("PKCE token exchange failed: ", strA0Z));
        }
        LoginActivity loginActivity = off.A02;
        C48361N0b c48361N0b = loginActivity.A01;
        c48361N0b.A01 = loginActivity;
        c48361N0b.A01(c48373N0q.A00());
    }
}
