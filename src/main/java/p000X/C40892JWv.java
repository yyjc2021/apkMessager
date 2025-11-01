package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;

/* renamed from: X.JWv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40892JWv {
    public final Handler A00;
    public final LayoutInflater A01;
    public final C43277Kc7 A02 = C43277Kc7.A02;
    public final Context A03;
    public final Handler.Callback A04;

    public C40892JWv(Context context) {
        C42119Jvm c42119Jvm = new C42119Jvm(this, 1);
        this.A04 = c42119Jvm;
        Context applicationContext = context.getApplicationContext();
        Resources.Theme theme = context.getTheme();
        C5Z2 c5z2 = new C5Z2(applicationContext);
        c5z2.A02 = theme;
        this.A03 = c5z2;
        this.A01 = new C37221Hkd(c5z2);
        this.A00 = new Handler(Looper.getMainLooper(), c42119Jvm);
    }

    public final void A00(C41184JdY c41184JdY, int i) throws InterruptedException {
        C24750yX.A0G(c41184JdY, 2);
        C43277Kc7 c43277Kc7 = this.A02;
        C40793JSn c40793JSn = (C40793JSn) c43277Kc7.A00.A3k();
        if (c40793JSn == null) {
            c40793JSn = new C40793JSn();
        }
        c40793JSn.A02 = this;
        c40793JSn.A00 = i;
        c40793JSn.A03 = c41184JdY;
        try {
            c43277Kc7.A01.put(c40793JSn);
        } catch (InterruptedException e) {
            throw C18N.A0r("Failed to enqueue async inflate request", e);
        }
    }
}
