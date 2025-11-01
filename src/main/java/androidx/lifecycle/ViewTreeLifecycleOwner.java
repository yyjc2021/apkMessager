package androidx.lifecycle;

import android.view.View;
import com.facebook.orca.R;
import p000X.C0CK;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public abstract class ViewTreeLifecycleOwner {
    public static final LifecycleOwner get(View view) {
        LifecycleOwner lifecycleOwner;
        C24750yX.A0G(view, 0);
        while (view != null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b1872);
            if ((tag instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) tag) != null) {
                return lifecycleOwner;
            }
            Object objA00 = C0CK.A00(view);
            view = objA00 instanceof View ? (View) objA00 : null;
        }
        return null;
    }
}
