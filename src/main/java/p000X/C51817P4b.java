package p000X;

import android.content.Context;
import android.util.TypedValue;
import com.facebook.orca.R;

/* renamed from: X.P4b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51817P4b extends AbstractC32376FDm {
    public static final String __redex_internal_original_name = "DefaultIdPermissionsFragment";

    @Override // p000X.AbstractC32376FDm
    public CharSequence A01() {
        Context contextRequireContext = requireContext();
        TypedValue typedValue = new TypedValue();
        contextRequireContext.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407d1, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.length() > 0) {
            return charSequence;
        }
        CharSequence text = getText(R.string._name_removed__res_0x7f1400c3);
        C24750yX.A0F(text);
        return text;
    }
}
