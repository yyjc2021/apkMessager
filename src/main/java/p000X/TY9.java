package p000X;

import android.widget.CompoundButton;
import androidx.preference.SwitchPreference;

/* loaded from: classes11.dex */
public final class TY9 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ SwitchPreference A00;

    public TY9(SwitchPreference switchPreference) {
        this.A00 = switchPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.A00.A0T(z);
    }
}
