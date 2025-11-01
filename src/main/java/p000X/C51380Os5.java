package p000X;

import android.view.TextureView;
import android.view.View;

/* renamed from: X.Os5 */
/* loaded from: classes10.dex */
public final class C51380Os5 extends TextureView {
    public C52364Pm2 A00;

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C52364Pm2 c52364Pm2 = this.A00;
        float defaultSize = View.getDefaultSize(0, i);
        float defaultSize2 = View.getDefaultSize(0, i2);
        c52364Pm2.A00.A00.setMeasuredDimension(Math.round(defaultSize), Math.round(defaultSize2));
    }
}
