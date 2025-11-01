package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.facebook.voltron.p117ui.impl.AppModuleDownloadActivity2;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Jju */
/* loaded from: classes8.dex */
public abstract class AbstractC41578Jju {
    public Context A00;

    public static final Intent A00(Intent intent, AbstractC41578Jju abstractC41578Jju) {
        String str;
        String className;
        if (intent.getBooleanExtra("app_module_download_redirect", false)) {
            intent.getExtras();
        } else {
            ComponentName component = intent.getComponent();
            int intExtra = intent.getIntExtra("target_fragment", -1);
            String strA00 = AbstractC76793hO.A00(429);
            String stringExtra = intent.getStringExtra(strA00);
            String strA1B = null;
            String strA1B2 = null;
            if (component != null && (className = component.getClassName()) != null) {
                String strA002 = ((C41654JlD) C272118f.A01(115455)).A00(className);
                if (strA002 != null) {
                    className = strA002;
                }
                strA1B = AbstractC066707j.A1B(className);
            }
            if (intExtra >= 0) {
                C272118f.A01(114729);
                if (intExtra == 71) {
                    str = "com.facebook.quickpromotion.ui.QuickPromotionTabFragmentFactory";
                } else if (intExtra == 133) {
                    str = "com.facebook.maps.GenericMapsFragment";
                } else if (intExtra == 406) {
                    str = "com.facebook.inspiration.settings.InspirationSettingsFragment";
                } else if (intExtra == 1101) {
                    str = "com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.ui.fragments.ReportedOutcomesPermissionsFragment";
                } else if (intExtra == 1200) {
                    str = "com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment";
                }
                strA1B2 = AbstractC066707j.A1B(str);
            }
            String strA1B3 = stringExtra != null ? AbstractC066707j.A1B(stringExtra) : null;
            if (strA1B == null && strA1B2 == null && strA1B3 == null) {
                return intent;
            }
            HashSet hashSet = new HashSet(3);
            A01(strA1B, hashSet);
            A01(strA1B2, hashSet);
            A01(strA1B3, hashSet);
            if (!hashSet.isEmpty()) {
                intent.putExtra("app_module_download_redirect", true);
                String[] strArr = (String[]) hashSet.toArray(new String[0]);
                C24750yX.A0G(strArr, 0);
                Intent intentPutExtra = C18N.A0E(abstractC41578Jju.A00, AppModuleDownloadActivity2.class).putExtra(AbstractC76793hO.A00(136), strArr).putExtra(AbstractC93724aA.A00(197), intent);
                C24750yX.A0C(intentPutExtra);
                if (component != null) {
                    intentPutExtra.putExtra(AbstractC76793hO.A00(630), component.flattenToShortString());
                }
                if (intExtra >= 0) {
                    intentPutExtra.putExtra(AbstractC76793hO.A00(631), intExtra);
                }
                if (strA1B3 != null) {
                    intentPutExtra.putExtra(strA00, stringExtra);
                }
                return intentPutExtra;
            }
        }
        return intent;
    }

    public static final void A01(String str, Set set) {
        if (str == null || C02A.A03.A00().A07(str)) {
            return;
        }
        set.add(str);
    }
}
