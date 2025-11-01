package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class HUZ implements InterfaceC44384Kvn, InterfaceC44160Ks4 {
    public HX8 A00;
    public final String A01;
    public final String A02;
    public final WeakReference A03;

    @NeverInline
    public HUZ(View view, HX8 hx8, String str, String str2) {
        C24750yX.A0G(hx8, 2);
        this.A00 = hx8;
        this.A02 = str;
        this.A01 = str2;
        this.A03 = AbstractC93734aB.A1C(view);
    }

    @Override // p000X.InterfaceC44384Kvn
    public boolean BOK(Rect rect, Rect rect2, Rect rect3) {
        C24750yX.A0G(rect, 0);
        C24750yX.A0G(rect2, 1);
        C24750yX.A0G(rect3, 2);
        View view = (View) this.A03.get();
        if (view != null) {
            Point point = new Point();
            if (view.isShown()) {
                if (view.getGlobalVisibleRect(rect, point) && rect.intersect(rect3)) {
                    int i = point.x;
                    rect2.set(i, point.y, i + view.getWidth(), point.y + view.getHeight());
                    return true;
                }
                rect2.setEmpty();
                rect.setEmpty();
                return false;
            }
            rect.setEmpty();
            rect2.setEmpty();
        }
        return false;
    }
}
