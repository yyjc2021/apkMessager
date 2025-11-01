package p000X;

import android.content.DialogInterface;
import android.preference.DialogPreference;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.debug.saddataoverlay.SadDataOverlaySettingsActivity;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LIM extends DialogPreference {
    public final /* synthetic */ SadDataOverlaySettingsActivity A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LIM(SadDataOverlaySettingsActivity sadDataOverlaySettingsActivity) {
        super(sadDataOverlaySettingsActivity, null);
        this.A00 = sadDataOverlaySettingsActivity;
        setDialogTitle(2132024356);
        setDialogMessage(2132024355);
    }

    @Override // android.preference.DialogPreference, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        super.onClick(dialogInterface, i);
        if (i == -1) {
            SadDataOverlaySettingsActivity sadDataOverlaySettingsActivity = this.A00;
            C0M4 c0m4 = sadDataOverlaySettingsActivity.A02;
            if (c0m4 == null) {
                str = "sadDataOverlayController";
            } else {
                C48378N0w c48378N0w = (C48378N0w) c0m4.get();
                if (sadDataOverlaySettingsActivity.A00 != null) {
                    c48378N0w.A07.clear();
                    Iterator it = c48378N0w.A06.iterator();
                    while (it.hasNext()) {
                        for (C61662qv c61662qv : ((C1KE) it.next()).A00()) {
                            C48c c48cA0A = C273418w.A0A(c48378N0w.A02);
                            c48cA0A.Ck8(AbstractC48601NBr.A00(c61662qv), 0);
                            c48cA0A.commit();
                        }
                    }
                    c48378N0w.A00();
                    Preference preference = sadDataOverlaySettingsActivity.getPreferenceScreen().getPreference(1);
                    C24750yX.A0K(preference, "null cannot be cast to non-null type android.preference.PreferenceCategory");
                    PreferenceCategory preferenceCategory = (PreferenceCategory) preference;
                    preferenceCategory.removeAll();
                    SadDataOverlaySettingsActivity.A05(preferenceCategory, sadDataOverlaySettingsActivity);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
