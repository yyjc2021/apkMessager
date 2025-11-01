package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Ogn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50907Ogn extends AbstractC50910Ogq {
    public long A00;
    public C0Js A01;
    public C50909Ogp A02;
    public Runnable A03;
    public ScheduledExecutorService A04;
    public boolean A05;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.Ogn) */
    public static synchronized void A00(C50907Ogn c50907Ogn) {
        synchronized (c50907Ogn) {
            if (!c50907Ogn.A05) {
                c50907Ogn.A05 = true;
                c50907Ogn.A04.schedule(c50907Ogn.A03, 1000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // p000X.AbstractC50910Ogq, p000X.InterfaceC56121RwM
    public boolean APh(Canvas canvas, Drawable drawable, int i) {
        this.A00 = this.A01.now();
        boolean zAPh = super.APh(canvas, drawable, i);
        A00(this);
        return zAPh;
    }
}
