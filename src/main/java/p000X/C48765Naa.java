package p000X;

import android.preference.Preference;
import com.facebook.messaging.internalprefs.omnistore.preference.MessengerInternalOmnistoreCollectionInfoActivity;

/* renamed from: X.Naa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48765Naa implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ MessengerInternalOmnistoreCollectionInfoActivity A00;
    public final /* synthetic */ String A01;

    public C48765Naa(MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity, String str) {
        this.A00 = messengerInternalOmnistoreCollectionInfoActivity;
        this.A01 = str;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity = this.A00;
        String str = this.A01;
        AbstractC18000lS.A02(messengerInternalOmnistoreCollectionInfoActivity, str, null);
        C133746Pz c133746Pz = messengerInternalOmnistoreCollectionInfoActivity.A03;
        if (c133746Pz == null) {
            return true;
        }
        AbstractC22355AkG.A1V(c133746Pz, AbstractC10760Rg.A0k("Copied \"", str, "\" to clipboard"));
        return true;
    }
}
