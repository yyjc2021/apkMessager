package p000X;

import android.util.SparseArray;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;

/* renamed from: X.KRc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42924KRc implements Runnable {
    public static final String __redex_internal_original_name = "VideoStripController$1";
    public final /* synthetic */ K4R A00;

    public RunnableC42924KRc(K4R k4r) {
        this.A00 = k4r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        DraweeStripView draweeStripView = this.A00.A08;
        if (draweeStripView != null) {
            for (int i = 0; i < draweeStripView.A00; i++) {
                SparseArray sparseArray = draweeStripView.A04;
                C64U c64u = (C64U) sparseArray.valueAt(i);
                J5Z j5z = draweeStripView.A08;
                c64u.A00(((K4M) j5z.A04.get(sparseArray.keyAt(i))).A03);
                C64W.A00(c64u);
            }
        }
    }
}
