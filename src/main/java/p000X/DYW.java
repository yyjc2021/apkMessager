package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* loaded from: classes6.dex */
public final class DYW implements InterfaceC44541KyN {
    public final /* synthetic */ C18 A00;

    public DYW(C18 c18) {
        this.A00 = c18;
    }

    @Override // p000X.InterfaceC44541KyN
    public void AOm() {
        EBB ebb = this.A00.A0A;
        if (ebb != null) {
            ((C136726b0) ebb).A00.A1e();
        }
    }

    @Override // p000X.InterfaceC44541KyN
    public void BSV() {
        View view;
        EBB ebb = this.A00.A0A;
        if (ebb == null || (view = ((C136726b0) ebb).A00.mView) == null) {
            return;
        }
        view.getRootView().getOverlay().clear();
    }

    @Override // p000X.InterfaceC44541KyN
    public void DAO(ColorDrawable colorDrawable) {
        View view;
        EBB ebb = this.A00.A0A;
        if (ebb == null || (view = ((C136726b0) ebb).A00.mView) == null) {
            return;
        }
        View rootView = view.getRootView();
        colorDrawable.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
        rootView.getOverlay().add(colorDrawable);
    }
}
