package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* renamed from: X.HnN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37317HnN extends ImageView {
    public boolean A00;
    public boolean A01;

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C37102HiZ c37102HiZ;
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        this.A00 = AnonymousClass001.A1O(i);
        Drawable drawable = getDrawable();
        if (!(drawable instanceof C37102HiZ) || (c37102HiZ = (C37102HiZ) drawable) == null) {
            return;
        }
        if (i == 0) {
            if (this.A01) {
                c37102HiZ.start();
                this.A01 = false;
                return;
            }
            return;
        }
        if (c37102HiZ.isRunning()) {
            c37102HiZ.stop();
            this.A01 = true;
        }
    }
}
