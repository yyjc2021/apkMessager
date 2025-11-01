package p000X;

import android.util.TypedValue;
import com.facebook.orca.R;

/* renamed from: X.M2k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C46455M2k extends C46456M2l {
    @Override // android.preference.Preference
    public void setWidgetLayoutResource(int i) {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040db8, typedValue, true) && typedValue.data == 1) {
            super.setWidgetLayoutResource(i);
        }
    }
}
