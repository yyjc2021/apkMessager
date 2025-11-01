package p000X;

import android.graphics.Typeface;

/* renamed from: X.RSj */
/* loaded from: classes10.dex */
public final class RunnableC54904RSj implements Runnable {
    public static final String __redex_internal_original_name = "CallbackWithHandler$1";
    public final /* synthetic */ Typeface A00;
    public final /* synthetic */ C53364QDy A01;
    public final /* synthetic */ C52747Psh A02;

    public RunnableC54904RSj(Typeface typeface, C53364QDy c53364QDy, C52747Psh c52747Psh) {
        this.A02 = c52747Psh;
        this.A01 = c53364QDy;
        this.A00 = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53364QDy c53364QDy = this.A01;
        Typeface typeface = this.A00;
        C0TO c0to = c53364QDy.A00;
        if (c0to != null) {
            c0to.A03(typeface);
        }
    }
}
