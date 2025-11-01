package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.facebook.orca.R;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57434SnD;
import p000X.S8g;
import p000X.T9Z;
import p000X.TY9;

/* loaded from: classes11.dex */
public class SwitchPreference extends TwoStatePreference {
    public CharSequence A00;
    public CharSequence A01;
    public final TY9 A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iA00 = AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f040cf2, android.R.attr.switchPreferenceStyle);
        super(context, attributeSet, iA00);
        this.A02 = new TY9(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A0B, iA00, 0);
        ((TwoStatePreference) this).A01 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 7, 0);
        if (((TwoStatePreference) this).A02) {
            A08();
        }
        ((TwoStatePreference) this).A00 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 6, 1);
        if (!((TwoStatePreference) this).A02) {
            A08();
        }
        this.A01 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 9, 3);
        A08();
        this.A00 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 8, 4);
        A08();
        ((TwoStatePreference) this).A03 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(View view, SwitchPreference switchPreference) {
        boolean z = view instanceof Switch;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(((TwoStatePreference) switchPreference).A02);
        }
        if (z) {
            Switch r3 = (Switch) view;
            r3.setTextOn(switchPreference.A01);
            r3.setTextOff(switchPreference.A00);
            r3.setOnCheckedChangeListener(switchPreference.A02);
        }
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) {
        super.A0G(s8g);
        A00(s8g.A0A(android.R.id.switch_widget), this);
        A0S(s8g.A0A(android.R.id.summary));
    }
}
