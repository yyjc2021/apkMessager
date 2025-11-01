package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.Maq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47023Maq {
    public static NLh A00(Context context, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, String str, String str2, int i) {
        NLh lut;
        Intent intentA00;
        ActivityInfo activityInfo;
        if (str == null) {
            if (!str2.equals("MENU_OPEN_WITH") || (intentA00 = LUY.A00(context, interfaceC50561OYr, interfaceC50550OYb)) == null) {
                return null;
            }
            List list = AbstractC48714NMp.A00;
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentA00, 65536);
            if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || !((ComponentInfo) activityInfo).exported) {
                return null;
            }
            String string = ((PackageItemInfo) activityInfo).packageName.equalsIgnoreCase("android") ? context.getString(R.string._name_removed__res_0x7f1400b6) : context.getString(R.string._name_removed__res_0x7f1400b8, Arrays.copyOf(new Object[]{resolveInfoResolveActivity.loadLabel(context.getPackageManager())}, 1));
            C24750yX.A0C(string);
            lut = new LUY();
            lut.A03 = string;
            if (i < 0) {
                lut.A00 = C01892.browser_open_with_x;
            }
            return lut;
        }
        lut = "ACTION_LAUNCH_APP".equals(str) ? new LUT() : "CLEAR_DEBUG_OVERLAY".equals(str) ? new LUR() : "ACTION_REPORT".equals(str) ? new LUU() : "ACTION_BWP_MORE_INFO".equals(str) ? new LUQ() : new NLh(str);
        lut.A03 = str2;
        if (i > 0) {
            lut.A00 = i;
            return lut;
        }
        return lut;
    }
}
