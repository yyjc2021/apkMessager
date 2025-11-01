package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes6.dex */
public final class DYX implements InterfaceC44541KyN {
    public final /* synthetic */ View A00;

    public DYX(View view) {
        this.A00 = view;
    }

    @Override // p000X.InterfaceC44541KyN
    public void AOm() {
        AbstractC1072652a.A01(this.A00);
    }

    @Override // p000X.InterfaceC44541KyN
    public void BSV() {
        View rootView;
        ViewOverlay overlay;
        View view = this.A00;
        if (view == null || (rootView = view.getRootView()) == null || (overlay = rootView.getOverlay()) == null) {
            return;
        }
        overlay.clear();
    }

    @Override // p000X.InterfaceC44541KyN
    public void DAO(ColorDrawable colorDrawable) {
        View rootView;
        View view = this.A00;
        if (view == null || (rootView = view.getRootView()) == null) {
            return;
        }
        colorDrawable.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
        rootView.getOverlay().add(colorDrawable);
    }
}
