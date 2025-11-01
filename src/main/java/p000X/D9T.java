package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes6.dex */
public abstract class D9T {
    public static final RectF A00 = new RectF();

    public static final Activity A00(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        C24750yX.A0C(baseContext);
        return A00(baseContext);
    }

    public static final void A01(Activity activity, boolean z) {
        C24750yX.A0G(activity, 0);
        int systemUiVisibility = AbstractC22355AkG.A0B(activity).getSystemUiVisibility();
        int i = systemUiVisibility & (-3);
        if (!z) {
            i = systemUiVisibility | 256 | 512 | 2;
        }
        AbstractC22355AkG.A0B(activity).setSystemUiVisibility(i);
    }

    public static final void A02(Activity activity, boolean z) {
        C24750yX.A0G(activity, 0);
        View viewA0B = AbstractC22355AkG.A0B(activity);
        C24750yX.A0C(viewA0B);
        int systemUiVisibility = viewA0B.getSystemUiVisibility();
        if (z) {
            viewA0B.setSystemUiVisibility(systemUiVisibility & (-5));
            activity.getWindow().clearFlags(1024);
        } else {
            viewA0B.setSystemUiVisibility(systemUiVisibility | 260);
            activity.getWindow().setFlags(1024, 1024);
        }
    }
}
