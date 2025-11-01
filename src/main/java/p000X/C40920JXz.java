package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JXz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40920JXz {
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C0M4 A01 = ECG.A0M();
    public final C0M4 A03 = C271918d.A00(115051);
    public final C0M4 A02 = AbstractC93744aC.A0G();

    public String A00(String str, int i, int i2, boolean z, boolean z2) {
        String str2;
        if (!C18N.A1X(C18N.A0N(this.A01), 18309759116793148L) && !z2 && C18N.A1W(C18N.A0Q(this.A00), JK7.A0A)) {
            ((C48648NEk) this.A03.get()).A01(EnumC40074Izo.A08, "HeaderRequestController", null, i, i2, true, z);
            return "opted_out";
        }
        if (z2) {
            return null;
        }
        int iIntValue = (i != 2 ? i != 3 ? i != 4 ? i != 5 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N : C0RG.A0C : C0RG.A01).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                if (AbstractC41983JtE.A03(C18N.A0I(this.A02), C18N.A0Q(this.A00), str, i2, false)) {
                    return null;
                }
                str2 = "banner_not_seen_for_consent_based_normal_transparency";
            } else {
                if (iIntValue != 0 || AbstractC41983JtE.A04(C18N.A0Q(this.A00))) {
                    return null;
                }
                str2 = "banner_not_seen_for_normal_transparency";
            }
        } else {
            if (A01(i2, str, z)) {
                return null;
            }
            str2 = "not_consented";
        }
        ((C48648NEk) this.A03.get()).A01(EnumC40074Izo.A07, "HeaderTransparencyConsent", null, i, i2, false, z);
        return str2;
    }

    public boolean A01(int i, String str, boolean z) {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A00.get();
        return z ? AbstractC41983JtE.A02(C18N.A0I(this.A02), fbSharedPreferences, str, i) : AbstractC41983JtE.A04(fbSharedPreferences);
    }
}
