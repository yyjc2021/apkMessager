package p000X;

import android.widget.CompoundButton;
import androidx.preference.CheckBoxPreference;

/* loaded from: classes11.dex */
public final class TY8 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ CheckBoxPreference A00;

    public TY8(CheckBoxPreference checkBoxPreference) {
        this.A00 = checkBoxPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.A00.A0T(z);
    }
}
