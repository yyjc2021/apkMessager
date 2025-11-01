package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class OA1 implements Runnable {
    public static final String __redex_internal_original_name = "TTRCTraceFlash$flashContentRootView$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ TextView A01;

    public OA1(View view, TextView textView) {
        this.A00 = view;
        this.A01 = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = (ViewGroup) this.A00;
        TextView textView = this.A01;
        viewGroup.addView(textView);
        viewGroup.postDelayed(new OA2(viewGroup, textView), 2000L);
    }
}
