package p000X;

import android.graphics.RuntimeShader;
import android.view.View;

/* loaded from: classes6.dex */
public final class DFM implements View.OnLayoutChangeListener {
    public final /* synthetic */ RuntimeShader A00;

    public DFM(RuntimeShader runtimeShader) {
        this.A00 = runtimeShader;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        float height;
        float width;
        if (view != null) {
            view.removeOnLayoutChangeListener(this);
            width = view.getWidth();
            height = view.getHeight();
        } else {
            height = 1000.0f;
            width = 1000.0f;
        }
        this.A00.setFloatUniform("iResolution", width, height);
    }
}
