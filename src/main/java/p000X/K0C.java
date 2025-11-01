package p000X;

import android.view.View;
import com.facebook.messaging.photos.editing.layer.Layer;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class K0C implements View.OnFocusChangeListener {
    public final /* synthetic */ C42348K4b A00;

    public K0C(C42348K4b c42348K4b) {
        this.A00 = c42348K4b;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            return;
        }
        C42348K4b c42348K4b = this.A00;
        Iterator itA0u = C18O.A0u(c42348K4b.A0f);
        while (itA0u.hasNext()) {
            AbstractC42001JtZ abstractC42001JtZ = (AbstractC42001JtZ) itA0u.next();
            if (abstractC42001JtZ.A05 == view) {
                Layer layer = abstractC42001JtZ.A06;
                if (layer.A04()) {
                    c42348K4b.A0W.A06(layer);
                    return;
                }
                AbstractC42001JtZ abstractC42001JtZA06 = C42348K4b.A06(c42348K4b, layer);
                if (abstractC42001JtZA06 != null) {
                    abstractC42001JtZA06.A0F();
                    return;
                }
                return;
            }
        }
    }
}
