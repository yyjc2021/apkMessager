package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;

/* renamed from: X.1ev */
/* loaded from: classes2.dex */
public final class C34911ev implements CallerContextable {
    public static final String __redex_internal_original_name = "AnalyticsTagger";

    public static final CallerContext A00(View view) {
        CallerContext callerContext = (CallerContext) view.getTag(R.id._name_removed__res_0x7f0b0104);
        if (callerContext == null) {
            while (true) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    return null;
                }
                callerContext = (CallerContext) ((View) parent).getTag(R.id._name_removed__res_0x7f0b0104);
                if (callerContext != null) {
                    break;
                }
                view = (View) parent;
            }
        }
        return callerContext;
    }

    public final void A01(View view, Fragment fragment, String str) {
        C24750yX.A0G(view, 0);
        view.setTag(R.id._name_removed__res_0x7f0b0104, new CallerContext(C03T.A00(fragment.getClass()), str, str, str));
    }
}
