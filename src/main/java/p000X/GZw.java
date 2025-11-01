package p000X;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import com.facebook.messaging.memories.appsettingsui.MemoriesAppSettingsActivity;

/* loaded from: classes7.dex */
public final class GZw implements Preference.OnPreferenceClickListener {

    /* renamed from: $t */
    public final int f1776$t;
    public final Object A00;

    public GZw(C40311pR c40311pR, int i) {
        this.f1776$t = i;
        this.A00 = c40311pR;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0135: INVOKE (r4 I:X.1pR), (r0 I:java.lang.String) STATIC call: X.1pR.A0G(X.1pR, java.lang.String):void A[MD:(X.1pR, java.lang.String):void (m)], block:B:40:0x0133 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0138: RETURN (r5 I:boolean), block:B:41:0x0138 */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        C40311pR c40311pRA0G;
        boolean z;
        C40311pR c40311pR;
        Intent intentA08;
        Context context;
        C40311pR c40311pR2;
        String str;
        try {
            switch (this.f1776$t) {
                case 0:
                    c40311pR = (C40311pR) this.A00;
                    C40311pR.A0G(c40311pR, "Click on Configure notifications");
                    intentA08 = AnonymousClass001.A08("android.settings.APP_NOTIFICATION_SETTINGS");
                    context = c40311pR.A07;
                    intentA08.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                    ((C06I) C273418w.A0D(c40311pR.A0c)).A01().A0B(context, intentA08);
                    break;
                case 1:
                    c40311pR = (C40311pR) this.A00;
                    C40311pR.A0G(c40311pR, "Click on Configure customizing notifications on app level");
                    C34305GHj.A00(null, (C34305GHj) C273418w.A0D(c40311pR.A0V), "customize_notifications");
                    intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(134));
                    context = c40311pR.A07;
                    intentA08.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                    NotificationChannel notificationChannelA0E = ((C40341pU) C273418w.A0D(c40311pR.A0S)).A0E(AbstractC76793hO.A00(37));
                    if (notificationChannelA0E != null && notificationChannelA0E.getId() != null) {
                        intentA08.putExtra(AbstractC76793hO.A00(133), notificationChannelA0E.getId());
                    }
                    ((C06I) C273418w.A0D(c40311pR.A0c)).A01().A0B(context, intentA08);
                    break;
                case 2:
                    if (preference instanceof C46455M2k) {
                        C18N.A1I(C40311pR.A02((C40311pR) this.A00).edit(), C24N.A09, ((TwoStatePreference) preference).isChecked());
                        break;
                    }
                    break;
                case 3:
                    C40311pR c40311pR3 = (C40311pR) this.A00;
                    Context context2 = c40311pR3.A07;
                    AbstractC22362AkN.A15(context2, C18N.A0E(context2, MemoriesAppSettingsActivity.class), c40311pR3.A0c);
                    break;
                case 4:
                    c40311pR2 = (C40311pR) this.A00;
                    str = "Click on Notification Sound";
                    C40311pR.A0G(c40311pR2, str);
                    break;
                case 5:
                    if (preference instanceof C46455M2k) {
                        C40311pR c40311pR4 = (C40311pR) this.A00;
                        TwoStatePreference twoStatePreference = (TwoStatePreference) preference;
                        C18N.A1I(C40311pR.A02(c40311pR4).edit(), C1DM.A0H, twoStatePreference.isChecked());
                        if (twoStatePreference.isChecked()) {
                            AudioManager audioManager = c40311pR4.A08;
                            if (audioManager.getRingerMode() <= 1 || audioManager.getStreamVolume(5) <= 0) {
                                audioManager.setStreamVolume(5, audioManager.getStreamMaxVolume(5), 0);
                                audioManager.setRingerMode(2);
                                break;
                            }
                        }
                    }
                    break;
                case 6:
                    if (preference instanceof C46455M2k) {
                        C40311pR c40311pR5 = (C40311pR) this.A00;
                        TwoStatePreference twoStatePreference2 = (TwoStatePreference) preference;
                        C18N.A1I(C40311pR.A02(c40311pR5).edit(), C1DM.A0I, twoStatePreference2.isChecked());
                        if (twoStatePreference2.isChecked()) {
                            AudioManager audioManager2 = c40311pR5.A08;
                            if (audioManager2.getRingerMode() <= 0) {
                                audioManager2.setRingerMode(1);
                                break;
                            }
                        }
                    }
                    break;
                default:
                    c40311pR2 = (C40311pR) this.A00;
                    str = "Click on Free Call Ringtone";
                    C40311pR.A0G(c40311pR2, str);
                    break;
            }
            return true;
        } catch (SecurityException unused) {
            C40311pR.A0G(c40311pRA0G, "Click to update ringer mode ");
            return z;
        }
    }
}
