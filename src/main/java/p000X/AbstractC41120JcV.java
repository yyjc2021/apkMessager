package p000X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* renamed from: X.JcV */
/* loaded from: classes8.dex */
public abstract class AbstractC41120JcV {
    public static int A00(Context context, String str, int i) {
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        if (context.getTheme().resolveAttribute(i, typedValueA0g, true)) {
            return typedValueA0g.data;
        }
        throw C18O.A0T("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i)});
    }

    public static int A01(View view, int i) {
        return A00(view.getContext(), view.getClass().getCanonicalName(), i);
    }
}
