package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: X.8z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191108z8 implements InterfaceC44384Kvn {
    public static final WeakHashMap A01 = new WeakHashMap();
    public final WeakReference A00;

    public C191108z8(View view) {
        this.A00 = AbstractC93734aB.A1C(view);
    }

    @Override // p000X.InterfaceC44384Kvn
    public boolean BOK(Rect rect, Rect rect2, Rect rect3) {
        C24750yX.A0G(rect, 0);
        C24750yX.A0G(rect2, 1);
        C24750yX.A0G(rect3, 2);
        View view = (View) this.A00.get();
        if (view != null) {
            Point point = AnonymousClass999.A00;
            if (view.isShown()) {
                Point point2 = AnonymousClass999.A00;
                if (view.getGlobalVisibleRect(rect, point2) && rect.intersect(rect3)) {
                    int i = point2.x;
                    rect2.set(i, point2.y, i + view.getWidth(), point2.y + view.getHeight());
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

    public boolean equals(Object obj) {
        Object obj2;
        return obj == this || (obj != null && C24750yX.A0T(obj, this) && (obj2 = this.A00.get()) != null && obj2 == ((C191108z8) obj).A00.get());
    }

    public int hashCode() {
        Object obj = this.A00.get();
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
