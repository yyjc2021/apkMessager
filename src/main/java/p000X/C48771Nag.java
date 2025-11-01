package p000X;

import android.preference.Preference;
import com.facebook.abtest.gkprefs.GkSettingsListActivityLike;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.p014gk.store.GatekeeperWriter;

/* renamed from: X.Nag, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48771Nag implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ GkSettingsListActivityLike A00;
    public final /* synthetic */ C1A9 A01;
    public final /* synthetic */ GatekeeperWriter A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C48771Nag(GkSettingsListActivityLike gkSettingsListActivityLike, C1A9 c1a9, GatekeeperWriter gatekeeperWriter, String str, boolean z) {
        this.A01 = c1a9;
        this.A03 = str;
        this.A02 = gatekeeperWriter;
        this.A00 = gkSettingsListActivityLike;
        this.A04 = z;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        C1A9 c1a9 = this.A01;
        String str = this.A03;
        boolean zAsBoolean = c1a9.A04(str).asBoolean(false);
        boolean z = !zAsBoolean;
        C1A9 c1a92 = (C1A9) this.A02;
        int iB2l = c1a92.A06.B2l();
        TriState[] triStateArr = new TriState[iB2l];
        TriState[] triStateArr2 = new TriState[iB2l];
        triStateArr2[C1A9.A00(c1a92, str)] = TriState.valueOf(z);
        C1A9.A02(c1a92, triStateArr, triStateArr2, true);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%1$s has been updated to %2$s, please restart the app for the change to take effect", str, String.valueOf(z));
        GkSettingsListActivityLike gkSettingsListActivityLike = this.A00;
        AbstractC165607oQ.A1G(AbstractC22353AkE.A08(gkSettingsListActivityLike.A03()), strLocaleSafe, 0);
        GkSettingsListActivityLike.A02(gkSettingsListActivityLike, str, this.A04);
        preference.setSummary(!zAsBoolean ? "YES" : "NO");
        return false;
    }
}
