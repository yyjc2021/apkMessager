package p000X;

import android.graphics.Typeface;
import android.os.Handler;

/* renamed from: X.Psh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52747Psh {
    public Handler A00;
    public C53364QDy A01;

    public void A00(QH3 qh3) {
        Handler handler;
        Runnable runnableC54905RSk;
        int i = qh3.A00;
        if (i == 0) {
            Typeface typeface = qh3.A01;
            C53364QDy c53364QDy = this.A01;
            handler = this.A00;
            runnableC54905RSk = new RunnableC54904RSj(typeface, c53364QDy, this);
        } else {
            C53364QDy c53364QDy2 = this.A01;
            handler = this.A00;
            runnableC54905RSk = new RunnableC54905RSk(c53364QDy2, this, i);
        }
        handler.post(runnableC54905RSk);
    }
}
