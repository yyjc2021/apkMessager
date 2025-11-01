package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import java.util.List;

/* renamed from: X.HcS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36740HcS {
    public static List A00;
    public static List A01;

    public static void A00(Canvas canvas, Paint paint, Path path, Layout layout) {
        if (path != null) {
            if (A01 == null) {
                A01 = AnonymousClass001.A0t();
            }
            if (A00 == null) {
                A00 = AnonymousClass001.A0t();
            }
        }
        layout.draw(canvas, A01, A00, path, paint, 0);
    }
}
