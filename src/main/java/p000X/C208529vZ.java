package p000X;

import android.graphics.Point;
import android.view.Display;

/* renamed from: X.9vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208529vZ {
    public final C86093zc A00 = (C86093zc) C272118f.A01(131129);

    public boolean A00(Display display) {
        Point point = new Point();
        display.getRealSize(point);
        return point.x * point.y >= 614400 || this.A00.A00().A00 >= 536870912;
    }
}
