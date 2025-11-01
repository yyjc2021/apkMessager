package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Window;
import com.facebook.resources.compat.RedexResourcesCompat;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NMh {
    public static int A00(Activity activity) {
        int dimensionPixelSize;
        Resources resources = activity.getResources();
        int identifier = RedexResourcesCompat.getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (identifier > 0 && (dimensionPixelSize = resources.getDimensionPixelSize(identifier)) != -1) {
            return dimensionPixelSize;
        }
        Window window = activity.getWindow();
        Rect rect = new Rect();
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public static int A01(Activity activity, AbstractC120455m1 abstractC120455m1) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        C48612NCg c48612NCg = C48612NCg.A01;
        int i = displayMetrics.widthPixels;
        C47853MpO c47853MpO = c48612NCg.A00;
        String strA0Y = AnonymousClass001.A0Y(abstractC120455m1);
        Map mapA0w = c47853MpO.A00;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            c47853MpO.A00 = mapA0w;
        }
        return mapA0w.containsKey(strA0Y) ? AnonymousClass001.A01(((C82663sU) mapA0w.get(strA0Y)).A00) : i;
    }

    public static int A02(Activity activity, AbstractC120455m1 abstractC120455m1, int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        C48612NCg c48612NCg = C48612NCg.A01;
        int i2 = displayMetrics.heightPixels - i;
        C47853MpO c47853MpO = c48612NCg.A00;
        String strA0Y = AnonymousClass001.A0Y(abstractC120455m1);
        Map mapA0w = c47853MpO.A00;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            c47853MpO.A00 = mapA0w;
        }
        return mapA0w.containsKey(strA0Y) ? AnonymousClass001.A01(((C82663sU) mapA0w.get(strA0Y)).A01) : i2;
    }

    public static Activity A03(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return A03(AbstractC36435HSq.A0R(context));
        }
        return null;
    }
}
