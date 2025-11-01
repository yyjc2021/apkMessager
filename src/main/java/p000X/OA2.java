package p000X;

import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class OA2 implements Runnable {
    public static final String __redex_internal_original_name = "TTRCTraceFlash$flashContentRootView$2";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ TextView A01;

    public OA2(ViewGroup viewGroup, TextView textView) {
        this.A00 = viewGroup;
        this.A01 = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.removeView(this.A01);
    }
}
