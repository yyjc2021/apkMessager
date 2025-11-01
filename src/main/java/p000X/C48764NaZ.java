package p000X;

import android.preference.Preference;
import android.preference.PreferenceGroup;
import com.facebook.abtest.gkprefs.GkSettingsListActivityLike;
import com.facebook.debug.saddataoverlay.SadDataOverlaySettingsActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerActivity;
import com.facebook.quickpromotion.debug.SeguePreviewSettingsActivity;
import com.facebook.zero.internal.ZeroInternSettingsActivity;
import com.google.common.base.Platform;

/* renamed from: X.NaZ */
/* loaded from: classes9.dex */
public final class C48764NaZ implements Preference.OnPreferenceChangeListener {

    /* renamed from: $t */
    public final int f2817$t;
    public final Object A00;

    public C48764NaZ(Object obj, int i) {
        this.f2817$t = i;
        this.A00 = obj;
    }

    public static void A00(Preference preference, PreferenceGroup preferenceGroup, Object obj, int i) {
        preference.setOnPreferenceChangeListener(new C48764NaZ(obj, i));
        preferenceGroup.addPreference(preference);
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        Integer num;
        String string;
        String string2;
        switch (this.f2817$t) {
            case 0:
                AbstractC44810L6p.A1J(obj);
                String str = (String) obj;
                int length = str.length();
                GkSettingsListActivityLike gkSettingsListActivityLike = (GkSettingsListActivityLike) this.A00;
                if (length < 3) {
                    AbstractC165607oQ.A1G(AbstractC22353AkE.A08(gkSettingsListActivityLike.A03()), "Query must be >= 3 char long.", 0);
                    return false;
                }
                gkSettingsListActivityLike.A00 = str;
                GkSettingsListActivityLike.A01(gkSettingsListActivityLike);
                return false;
            case 1:
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                boolean zA1U = AnonymousClass001.A1U(obj);
                String str2 = "sadDataOverlayController";
                SadDataOverlaySettingsActivity sadDataOverlaySettingsActivity = (SadDataOverlaySettingsActivity) this.A00;
                if (zA1U) {
                    C0M4 c0m4 = sadDataOverlaySettingsActivity.A02;
                    if (c0m4 != null) {
                        C48378N0w c48378N0w = (C48378N0w) c0m4.get();
                        AbstractC93754aD.A0I(c48378N0w.A03).post(new RunnableC49995O7p(c48378N0w));
                        return true;
                    }
                } else {
                    C0M4 c0m42 = sadDataOverlaySettingsActivity.A02;
                    if (c0m42 != null) {
                        C48378N0w c48378N0w2 = (C48378N0w) c0m42.get();
                        if (sadDataOverlaySettingsActivity.A00 != null) {
                            c48378N0w2.A00();
                            return true;
                        }
                        str2 = "fbUserSession";
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 2:
                MessengerInternalBurnerActivity messengerInternalBurnerActivity = (MessengerInternalBurnerActivity) this.A00;
                AbstractC44810L6p.A1J(obj);
                String str3 = (String) obj;
                if (str3.equals("TEXT")) {
                    num = C0RG.A00;
                } else if (str3.equals("GIF")) {
                    num = C0RG.A01;
                } else if (str3.equals("IMAGE")) {
                    num = C0RG.A0C;
                } else if (str3.equals("VIDEO")) {
                    num = C0RG.A0N;
                } else if (str3.equals("FILE")) {
                    num = C0RG.A0Y;
                } else if (str3.equals("STICKER")) {
                    num = C0RG.A0j;
                } else {
                    if (!str3.equals("XMA")) {
                        throw AnonymousClass001.A0L(str3);
                    }
                    num = C0RG.A0u;
                }
                C24750yX.A0G(num, 0);
                messengerInternalBurnerActivity.A03 = num;
                return true;
            case 3:
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                ((MessengerInternalBurnerActivity) this.A00).A06 = AnonymousClass001.A1U(obj);
                return true;
            case 4:
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                SeguePreviewSettingsActivity seguePreviewSettingsActivity = (SeguePreviewSettingsActivity) this.A00;
                C24750yX.A0F(preference);
                preference.setSummary(Platform.stringIsNullOrEmpty(string) ? "No filter applied" : AbstractC10760Rg.A0Z("Filtered by: ", string));
                if (C24750yX.areEqual(seguePreviewSettingsActivity.A01, string)) {
                    return true;
                }
                seguePreviewSettingsActivity.A01 = string;
                SeguePreviewSettingsActivity.A05(seguePreviewSettingsActivity);
                return true;
            case 5:
                if (obj == null || (string2 = obj.toString()) == null) {
                    string2 = "";
                }
                SeguePreviewSettingsActivity seguePreviewSettingsActivity2 = (SeguePreviewSettingsActivity) this.A00;
                ((GSD) C273418w.A0D(seguePreviewSettingsActivity2.A03)).A05(seguePreviewSettingsActivity2, string2);
                return true;
            default:
                ((C77543iv) ((ZeroInternSettingsActivity) this.A00).A0M.get()).A01(AbstractC42381tc.A01(String.valueOf(obj)), true);
                return true;
        }
    }
}
