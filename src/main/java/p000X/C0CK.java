package p000X;

import android.view.View;
import android.view.ViewParent;
import com.facebook.orca.R;

/* renamed from: X.0CK, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CK {
    public static final ViewParent A00(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b1871);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }
}
