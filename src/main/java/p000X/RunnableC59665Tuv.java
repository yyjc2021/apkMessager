package p000X;

import android.util.SparseArray;

/* renamed from: X.Tuv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59665Tuv implements Runnable {
    public static final String __redex_internal_original_name = "MqttPublishQueue$1";
    public final /* synthetic */ C59153TjH A00;
    public final /* synthetic */ SkX A01;

    public RunnableC59665Tuv(C59153TjH c59153TjH, SkX skX) {
        this.A01 = skX;
        this.A00 = c59153TjH;
    }

    @Override // java.lang.Runnable
    public void run() {
        SparseArray sparseArray = this.A01.A00;
        synchronized (sparseArray) {
            sparseArray.remove(this.A00.A00);
        }
    }
}
