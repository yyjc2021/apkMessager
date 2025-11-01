package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.SwitchCompat;

/* renamed from: X.M2l */
/* loaded from: classes9.dex */
public class C46456M2l extends LIL {
    public boolean A00;
    public SwitchCompat A01;

    public C46456M2l(Context context) {
        super(context);
        setWidgetLayoutResource(C01932._name_removed__res_0x7f1e0788);
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040cf3, typedValue, true) && typedValue.type == 18) {
            this.A00 = Boolean.valueOf(typedValue.coerceToString().toString()).booleanValue();
        } else {
            this.A00 = true;
        }
    }

    @Override // p000X.LIL, android.preference.CheckBoxPreference, android.preference.Preference
    public void onBindView(View view) {
        int i;
        Resources resources;
        Object[] objArr;
        super.onBindView(view);
        View viewFindViewById = view.findViewById(android.R.id.checkbox);
        String string = this.A00 ? AbstractC165607oQ.A0B(view, android.R.id.summary).getText().toString() : null;
        boolean zIsEmpty = TextUtils.isEmpty(string);
        boolean zIsChecked = isChecked();
        if (zIsEmpty) {
            i = zIsChecked ? 2132017786 : 2132017785;
            resources = view.getResources();
            objArr = new Object[]{getTitle()};
        } else {
            i = zIsChecked ? 2132017788 : 2132017787;
            resources = view.getResources();
            objArr = new Object[]{getTitle(), string};
        }
        view.setContentDescription(resources.getString(i, objArr));
        if (viewFindViewById == null || !(viewFindViewById instanceof SwitchCompat)) {
            return;
        }
        SwitchCompat switchCompat = (SwitchCompat) viewFindViewById;
        this.A01 = switchCompat;
        switchCompat.setClickable(false);
        this.A01.setChecked(isChecked());
        this.A01.setOnCheckedChangeListener(new C48846Nby(this, 4));
    }

    @Override // android.preference.Preference
    public void setSummary(CharSequence charSequence) {
        if (this.A00) {
            super.setSummary(charSequence);
        }
    }

    @Override // android.preference.TwoStatePreference
    public void setSummaryOff(CharSequence charSequence) {
        if (this.A00) {
            super.setSummaryOff(charSequence);
        }
    }

    @Override // android.preference.TwoStatePreference
    public void setSummaryOn(CharSequence charSequence) {
        if (this.A00) {
            super.setSummaryOn(charSequence);
        }
    }
}
