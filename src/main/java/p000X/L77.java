package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.provider.Settings;
import com.facebook.endtoend.EndToEnd;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public class L77 {
    public Set A00;
    public final C28051Cd A03;
    public final C28051Cd A05;
    public final Context A01 = C18P.A0H();
    public final C0M4 A04 = AbstractC36439HSu.A0Q();
    public final C0M4 A02 = AbstractC93744aC.A0F();

    public L77() {
        String str;
        String str2;
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A04, "runtime_permissions/");
        this.A05 = c28051CdA0S;
        this.A03 = C18N.A0S(c28051CdA0S, "permission_requested");
        HashSet hashSetA0x = AnonymousClass001.A0x();
        try {
            PackageManager packageManager = this.A01.getPackageManager();
            List<PermissionGroupInfo> allPermissionGroups = packageManager.getAllPermissionGroups(0);
            if (allPermissionGroups != null) {
                Iterator<PermissionGroupInfo> it = allPermissionGroups.iterator();
                while (it.hasNext()) {
                    Iterator<PermissionInfo> it2 = packageManager.queryPermissionsByGroup(((PackageItemInfo) it.next()).name, 0).iterator();
                    while (it2.hasNext()) {
                        hashSetA0x.add(((PackageItemInfo) it2.next()).name);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            str = "RuntimePermissionsUtil";
            str2 = "Error getting all permissions: ";
            C18960nH.A0I(str, str2, e);
            hashSetA0x = AnonymousClass001.A0x();
            this.A00 = hashSetA0x;
        } catch (RuntimeException e2) {
            e = e2;
            str = "RuntimePermissionsUtil";
            str2 = "getAllPermissions caught Exception";
            C18960nH.A0I(str, str2, e);
            hashSetA0x = AnonymousClass001.A0x();
            this.A00 = hashSetA0x;
        }
        this.A00 = hashSetA0x;
    }

    public Intent A01(boolean z) {
        Intent intentA08 = AnonymousClass001.A08("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        AbstractC36436HSr.A12(intentA08, AbstractC10760Rg.A0Z("package:", this.A01.getPackageName()));
        if (z) {
            intentA08.addFlags(268435456);
        }
        return intentA08;
    }

    public void A02() {
        Intent intentA08 = AnonymousClass001.A08("android.settings.APPLICATION_DETAILS_SETTINGS");
        Context context = this.A01;
        AbstractC36436HSr.A12(intentA08, AbstractC10760Rg.A0Z("package:", context.getPackageName()));
        intentA08.addFlags(268435456);
        AbstractC44812L6r.A0n(this.A04).A0B(context, intentA08);
    }

    public void A03() {
        AbstractC44812L6r.A0n(this.A04).A0B(this.A01, A01(true));
    }

    public void A04(Activity activity) {
        Intent intentA08 = AnonymousClass001.A08("android.settings.APPLICATION_DETAILS_SETTINGS");
        AbstractC36436HSr.A12(intentA08, AbstractC10760Rg.A0Z("package:", this.A01.getPackageName()));
        AbstractC44812L6r.A0n(this.A04).A0A(activity, intentA08, 111);
    }

    public boolean A05(Activity activity, String str) {
        return A06(activity, str) && !A07(str);
    }

    public boolean A06(Activity activity, String str) {
        Set set = this.A00;
        return (!(set.isEmpty() ? true : set.contains(str)) || EndToEnd.isRunningEndToEndTest() || A08(str) || activity.shouldShowRequestPermissionRationale(str)) ? false : true;
    }

    public boolean A07(String str) {
        return !C18N.A1W(C18N.A0Q(this.A02), C18N.A0S(this.A03, str));
    }

    public boolean A08(String str) {
        return str.equalsIgnoreCase("android.permission.SYSTEM_ALERT_WINDOW") ? A0B() : this.A01.checkCallingOrSelfPermission(str) == 0;
    }

    public boolean A09(String[] strArr) {
        for (String str : strArr) {
            if (!A08(str)) {
                return false;
            }
        }
        return true;
    }

    public String[] A0A(Activity activity, String[] strArr) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (String str : strArr) {
            Set set = this.A00;
            if ((!set.isEmpty() && !set.contains(str)) || (!A08(str) && activity.shouldShowRequestPermissionRationale(str))) {
                arrayListA0t.add(str);
            }
        }
        return AnonymousClass001.A1b(arrayListA0t);
    }

    public boolean A0B() {
        return Settings.canDrawOverlays(this.A01);
    }
}
