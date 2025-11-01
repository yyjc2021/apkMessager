package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class JXW {
    public void A00(View view) {
        if (view == null || view.getLayerType() == 0) {
            return;
        }
        view.setLayerType(0, null);
    }

    public void A01(View view) {
        if (view == null || view.getLayerType() == 2) {
            return;
        }
        view.setLayerType(2, null);
    }
}
