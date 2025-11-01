package androidx.lifecycle;

import android.view.View;
import com.facebook.orca.R;
import p000X.C0CK;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public abstract class ViewTreeViewModelStoreOwner {
    public static final ViewModelStoreOwner get(View view) {
        ViewModelStoreOwner viewModelStoreOwner;
        C24750yX.A0G(view, 0);
        while (view != null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b1875);
            if ((tag instanceof ViewModelStoreOwner) && (viewModelStoreOwner = (ViewModelStoreOwner) tag) != null) {
                return viewModelStoreOwner;
            }
            Object objA00 = C0CK.A00(view);
            view = objA00 instanceof View ? (View) objA00 : null;
        }
        return null;
    }
}
