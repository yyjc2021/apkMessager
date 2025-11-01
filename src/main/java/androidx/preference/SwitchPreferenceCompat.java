package androidx.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.facebook.orca.R;
import p000X.AbstractC56225RyY;
import p000X.S8g;
import p000X.T9Z;
import p000X.TYA;

/* loaded from: classes11.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public CharSequence A00;
    public CharSequence A01;
    public final TYA A02;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr._name_removed__res_0x7f040cf1);
        this.A02 = new TYA(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A0C, R.attr._name_removed__res_0x7f040cf1, 0);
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
    public static void A00(View view, SwitchPreferenceCompat switchPreferenceCompat) throws Resources.NotFoundException {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(((TwoStatePreference) switchPreferenceCompat).A02);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.A09(switchPreferenceCompat.A01);
            switchCompat.A08(switchPreferenceCompat.A00);
            switchCompat.setOnCheckedChangeListener(switchPreferenceCompat.A02);
        }
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) throws Resources.NotFoundException {
        super.A0G(s8g);
        A00(s8g.A0A(R.id._name_removed__res_0x7f0b1626), this);
        A0S(s8g.A0A(android.R.id.summary));
    }
}
