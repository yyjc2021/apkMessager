package p000X;

import android.graphics.PointF;
import android.graphics.Rect;
import java.util.List;

/* renamed from: X.JlZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41675JlZ {
    public PointF A00;
    public JNG A01;
    public final List A02 = C18N.A11();

    public static void A00(PointF pointF, Rect rect, float f) {
        float f2 = pointF.x;
        int iFloor = (int) Math.floor(f2 - f);
        float f3 = pointF.y;
        rect.union(iFloor, (int) Math.floor(f3 - f), (int) Math.ceil(f2 + f), (int) Math.ceil(f3 + f));
    }

    public final void A01(PointF pointF) {
        PointF pointF2;
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw;
        InterfaceC44524Ky6 interfaceC44524Ky6;
        this.A02.add(pointF);
        JNG jng = this.A01;
        if (jng != null && (pointF2 = this.A00) != null && (interfaceC44524Ky6 = (viewOnTouchListenerC37125Hiw = jng.A00).A02) != null) {
            float fBEE = interfaceC44524Ky6.BEE();
            Rect rect = viewOnTouchListenerC37125Hiw.A05;
            A00(pointF2, rect, fBEE);
            A00(pointF, rect, fBEE);
            viewOnTouchListenerC37125Hiw.invalidateSelf();
        }
        this.A00 = pointF;
    }
}
