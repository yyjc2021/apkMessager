package p000X;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.Map;

/* loaded from: classes11.dex */
public final class S8m extends AbstractC59561TsQ {
    public static final String[] A05 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property A04 = new C56316S0k(0);
    public static final Property A01 = new C56316S0k(1);
    public static final Property A00 = new C56316S0k(2);
    public static final Property A03 = new C56316S0k(3);
    public static final Property A02 = new C56316S0k(4);

    public static void A00(TN1 tn1) {
        View view = tn1.A00;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        Map map = tn1.A02;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }
}
