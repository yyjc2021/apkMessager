package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import java.util.List;

/* renamed from: X.DFf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC27932DFf implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C27428Cuv A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public ViewTreeObserverOnGlobalLayoutListenerC27932DFf(View view, C27428Cuv c27428Cuv, List list, List list2, List list3) {
        this.A01 = c27428Cuv;
        this.A00 = view;
        this.A02 = list;
        this.A04 = list2;
        this.A03 = list3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Context context = this.A01.A00;
        Resources resources = context.getResources();
        View view = this.A00;
        float height = view.getHeight();
        C24750yX.A0G(resources, 0);
        float f = (int) (height / resources.getDisplayMetrics().density);
        int i = 0;
        while (true) {
            List list = this.A02;
            if (i >= list.size()) {
                return;
            }
            TextView textView = (TextView) view.findViewById(AbstractC93754aD.A06(list, i));
            if (textView != null) {
                textView.setTextSize(0, context.getResources().getDimension(AbstractC93754aD.A06(f < 300.0f ? this.A04 : this.A03, i)));
            }
            i++;
        }
    }
}
