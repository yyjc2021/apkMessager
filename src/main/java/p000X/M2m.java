package p000X;

import android.view.View;

/* loaded from: classes9.dex */
public class M2m extends LIP implements InterfaceC50465OUa {
    @Override // p000X.InterfaceC50465OUa
    public void CAt() {
        int iFindIndexOfValue = findIndexOfValue(getValue());
        if (iFindIndexOfValue == -1) {
            iFindIndexOfValue = 0;
        }
        setSummary(getEntries()[iFindIndexOfValue]);
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        int iFindIndexOfValue = findIndexOfValue(getValue());
        if (iFindIndexOfValue == -1) {
            iFindIndexOfValue = 0;
        }
        setSummary(getEntries()[iFindIndexOfValue]);
        super.onBindView(view);
    }
}
