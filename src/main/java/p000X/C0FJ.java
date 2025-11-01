package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FJ extends C0V8 {
    public static int A00() {
        return 16;
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.FAMILY_ACCESSIBLE_BY_ANY_APP;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return false;
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        ApplicationInfo applicationInfo = c07740Cb.A00;
        if (applicationInfo == null) {
            return false;
        }
        try {
            return C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), AbstractC061404v.A00());
        } catch (C16850jD unused) {
            return false;
        }
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        throw AnonymousClass001.A0p();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    @Override // p000X.C0V8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A0B(Context context, Intent intent, String str) throws PackageManager.NameNotFoundException {
        boolean z;
        boolean z2;
        List listA06 = C0V8.A06(context, intent, 65600);
        Iterator it = listA06.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = (ActivityInfo) it.next();
            String str2 = activityInfo.permission;
            boolean zA01 = false;
            if (((ComponentInfo) activityInfo).exported) {
                if (str2 != null) {
                    try {
                        C24750yX.A0G(context, 0);
                        PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo(str2, 0);
                        C24750yX.A0C(permissionInfo);
                        int i = permissionInfo.protectionLevel;
                        int iA00 = A00();
                        if ((i & 2) == 2 || (i & iA00) == iA00) {
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                ApplicationInfo applicationInfo = ((ComponentInfo) activityInfo).applicationInfo;
                C061504w c061504wA00 = AbstractC061404v.A00();
                if (applicationInfo != null) {
                    try {
                        zA01 = C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), c061504wA00);
                    } catch (C16850jD unused2) {
                    }
                }
                if (!zA01) {
                }
            }
            it.remove();
        }
        if (listA06.isEmpty()) {
            this.A01.CqP("FamilyAccessibleByAnyAppIntentScope", "No matching family, public components.", null);
            if (A0I()) {
                return intent;
            }
            return null;
        }
        intent.putExtra("CI_SKIP_CALLER_FROM_ACTIVITY", true);
        Integer num = this.A02;
        if (num == C0RG.A0C && listA06.size() > 1) {
            return C0V8.A03(C0V8.A05(intent, listA06));
        }
        Collections.sort(listA06, new C10300Pb());
        PackageItemInfo packageItemInfo = (PackageItemInfo) listA06.get(0);
        if (listA06.size() > 1) {
            Iterator it2 = listA06.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                PackageItemInfo packageItemInfo2 = (PackageItemInfo) it2.next();
                try {
                    z = !C0DR.A05(context, packageItemInfo2.packageName);
                } catch (SecurityException e) {
                    this.A01.CqP("FamilyAccessibleByAnyAppIntentScope", AbstractC10760Rg.A0Z("Error verifying the signature for ", packageItemInfo2.packageName), e);
                    z = false;
                }
                if (num == (z ? C0RG.A01 : C0RG.A00)) {
                    packageItemInfo = packageItemInfo2;
                    break;
                }
            }
        }
        C0V8.A08(intent, packageItemInfo);
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        throw AnonymousClass001.A0p();
    }
}
