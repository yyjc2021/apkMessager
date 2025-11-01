package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.CheckBoxPreference;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes9.dex */
public class LIL extends CheckBoxPreference {
    public C46986MZh A00;

    public LIL(Context context) {
        super(context);
        this.A00 = ((HTL) AbstractC93744aC.A0a(391)).A1D(this);
    }

    private void A00(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A00(viewGroup.getChildAt(i));
            }
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setSingleLine(false);
            textView.setEllipsize(null);
        }
    }

    public void A01(C28051Cd c28051Cd) {
        setKey(c28051Cd.A01());
    }

    @Override // android.preference.Preference
    public boolean getPersistedBoolean(boolean z) {
        return this.A00.A03(z);
    }

    @Override // android.preference.Preference
    public SharedPreferences getSharedPreferences() {
        return this.A00.A02;
    }

    @Override // android.preference.CheckBoxPreference, android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        A00(view);
    }

    @Override // android.preference.Preference
    public boolean persistBoolean(boolean z) {
        if (!shouldPersist()) {
            return false;
        }
        C46986MZh c46986MZh = this.A00;
        if (z == c46986MZh.A03(!z)) {
            return true;
        }
        C48c c48cA0A = C273418w.A0A(c46986MZh.A01);
        c48cA0A.putBoolean(AbstractC44812L6r.A0m(c46986MZh.A00), z);
        c48cA0A.commit();
        return true;
    }
}
