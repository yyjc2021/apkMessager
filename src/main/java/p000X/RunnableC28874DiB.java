package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DiB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28874DiB implements Runnable {
    public static final String __redex_internal_original_name = "AdminReportingLaunchHelper$openUrlOnBackgroundThread$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ D8z A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public RunnableC28874DiB(Context context, FbUserSession fbUserSession, D8z d8z, String str, String str2) {
        this.A02 = d8z;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C45611zV) C273418w.A0D(this.A02.A01)).A0C(this.A00, AbstractC93734aB.A0G(this.A04), Uri.parse(this.A03), this.A01, C0RG.A01);
    }
}
