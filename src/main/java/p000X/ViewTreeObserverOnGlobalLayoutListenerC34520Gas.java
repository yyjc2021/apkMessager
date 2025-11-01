package p000X;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: X.Gas */
/* loaded from: classes7.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC34520Gas implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FK2 A02;

    public ViewTreeObserverOnGlobalLayoutListenerC34520Gas(View view, FK2 fk2, float f) {
        this.A01 = view;
        this.A02 = fk2;
        this.A00 = f;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view = this.A01;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        float f = this.A00;
        view.setScaleX(f);
        view.setScaleY(f);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight() / 2.0f);
    }
}
