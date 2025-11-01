package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.facebook.orca.R;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57434SnD;
import p000X.S8g;
import p000X.T9Z;
import p000X.TY8;

/* loaded from: classes11.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final TY8 A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        int iA00 = AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f0401e2, android.R.attr.checkBoxPreferenceStyle);
        super(context, attributeSet, iA00);
        this.A00 = new TY8(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A01, iA00, 0);
        ((TwoStatePreference) this).A01 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 5, 0);
        if (((TwoStatePreference) this).A02) {
            A08();
        }
        ((TwoStatePreference) this).A00 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 4, 1);
        if (!((TwoStatePreference) this).A02) {
            A08();
        }
        ((TwoStatePreference) this).A03 = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(View view, CheckBoxPreference checkBoxPreference) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(((TwoStatePreference) checkBoxPreference).A02);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(checkBoxPreference.A00);
        }
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) {
        super.A0G(s8g);
        A00(s8g.A0A(android.R.id.checkbox), this);
        A0S(s8g.A0A(android.R.id.summary));
    }
}
