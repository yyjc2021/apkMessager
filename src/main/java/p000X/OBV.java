package p000X;

import android.preference.Preference;
import android.preference.PreferenceScreen;
import com.facebook.messaging.internalprefs.omnistore.preference.MessengerInternalOmnistoreCollectionInfoActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class OBV implements Runnable {
    public static final String __redex_internal_original_name = "MessengerInternalOmnistoreCollectionInfoActivity$updateDebugInfo$1";
    public final /* synthetic */ MessengerInternalOmnistoreCollectionInfoActivity A00;
    public final /* synthetic */ HashMap A01;

    public OBV(MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity, HashMap map) {
        this.A00 = messengerInternalOmnistoreCollectionInfoActivity;
        this.A01 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity = this.A00;
        HashMap map = this.A01;
        C1CI c1ci = messengerInternalOmnistoreCollectionInfoActivity.A01;
        if (c1ci != null) {
            c1ci.A01();
        }
        PreferenceScreen preferenceScreen = messengerInternalOmnistoreCollectionInfoActivity.A00;
        if (preferenceScreen != null) {
            int preferenceCount = preferenceScreen.getPreferenceCount();
            HashMap map2 = new HashMap(preferenceCount);
            for (int i = 0; i < preferenceCount; i++) {
                Preference preference = preferenceScreen.getPreference(i);
                map2.put(preference.getTitle().toString(), preference);
            }
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String strA0i = AnonymousClass001.A0i(entryA13);
                if (map2.containsKey(strA0j)) {
                    Preference preference2 = (Preference) map2.get(strA0j);
                    if (preference2 != null) {
                        preference2.setSummary(strA0i);
                    }
                } else {
                    Preference preference3 = new Preference(messengerInternalOmnistoreCollectionInfoActivity);
                    preference3.setTitle(strA0j);
                    preference3.setSummary(strA0i);
                    preference3.setOnPreferenceClickListener(new C48765Naa(messengerInternalOmnistoreCollectionInfoActivity, strA0j));
                    preferenceScreen.addPreference(preference3);
                }
            }
            Iterator itA102 = AnonymousClass001.A10(map2);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                Object key = entryA132.getKey();
                Preference preference4 = (Preference) entryA132.getValue();
                if (!map.containsKey(key)) {
                    preferenceScreen.removePreference(preference4);
                }
            }
        }
    }
}
