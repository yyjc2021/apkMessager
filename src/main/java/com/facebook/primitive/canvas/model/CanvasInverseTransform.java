package com.facebook.primitive.canvas.model;

import android.graphics.Matrix;
import p000X.C1HA;
import p000X.C28901Gt;
import p000X.InterfaceC44326Kul;

/* loaded from: classes8.dex */
public final class CanvasInverseTransform implements InterfaceC44326Kul {
    public static final CanvasInverseTransform A00 = new CanvasInverseTransform();

    @Override // p000X.InterfaceC44326Kul
    public void A9G(Matrix matrix) {
        if (matrix.invert(matrix)) {
            return;
        }
        C28901Gt.A01(C1HA.A03, "com.facebook.primitive.canvas.model.CanvasInverseTransform", "The matrix supplied cannot be inverted", null);
    }
}
