package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ServiceInfo;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FK, reason: invalid class name */
/* loaded from: classes.dex */
public class C0FK extends C0V8 {
    public static int A00() {
        return 16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if ((r4 & r2) != r2) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02(Context context, Intent intent, ComponentInfo componentInfo, String str) throws PackageManager.NameNotFoundException {
        PackageManager.NameNotFoundException e;
        String message;
        C08800Hc c08800HcA00;
        AnonymousClass119 anonymousClass119;
        Object[] objArr;
        String str2;
        if (componentInfo.exported) {
            if (str != null) {
                try {
                    C24750yX.A0G(context, 0);
                    PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo(str, 0);
                    C24750yX.A0C(permissionInfo);
                    int i = permissionInfo.protectionLevel;
                    int iA00 = A00();
                    if ((i & 2) != 2) {
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e = e2;
                    if (A0J()) {
                        anonymousClass119 = this.A01;
                        objArr = new Object[]{((PackageItemInfo) componentInfo).packageName, ((PackageItemInfo) componentInfo).name, Boolean.valueOf(componentInfo.exported), str};
                        str2 = "Error checking permission for %s/%s but fail-open: exported=%s, permission=%s.";
                    }
                }
            }
            return true;
        }
        if (A0I()) {
            e = null;
            try {
                c08800HcA00 = C0HZ.A00(intent, null, null);
                message = null;
            } catch (JSONException e3) {
                message = e3.getMessage();
                c08800HcA00 = null;
            }
            anonymousClass119 = this.A01;
            objArr = new Object[6];
            objArr[0] = ((PackageItemInfo) componentInfo).packageName;
            objArr[1] = ((PackageItemInfo) componentInfo).name;
            objArr[2] = Boolean.valueOf(componentInfo.exported);
            objArr[3] = str;
            objArr[4] = context.getPackageName();
            if (c08800HcA00 == null) {
                objArr[5] = message;
                str2 = "Fail-open: allowing non-public component %s/%s: exported=%s, permission=%s for context package %s with error in intent parser %s";
            } else {
                JSONObject jSONObject = c08800HcA00.A01;
                objArr[5] = jSONObject == null ? "" : jSONObject.toString();
                str2 = "Fail-open: allowing non-public component %s/%s: exported=%s, permission=%s for context package %s from intent %s";
            }
            anonymousClass119.CqP("AccessibleByAnyAppIntentScope", String.format(str2, objArr), e);
            return true;
        }
        return false;
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.ACCESSIBLE_BY_ANY_APP;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return false;
    }

    private Intent A01(Intent intent, List list, boolean z) {
        if (list.isEmpty()) {
            this.A01.CqP("AccessibleByAnyAppIntentScope", "No matching public components.", null);
            return null;
        }
        intent.putExtra("CI_SKIP_CALLER_FROM_ACTIVITY", true);
        if (z) {
            if (list.size() > 1) {
                C0UH.A00(intent, this.A01, A0I());
                return C0V8.A03(C0V8.A05(intent, list));
            }
            C0V8.A08(intent, (PackageItemInfo) list.get(0));
        }
        C0UH.A00(intent, this.A01, A0I());
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        List listA06 = C0V8.A06(context, intent, 65600);
        if (listA06.isEmpty() && intent.hasExtra("expect_activity_not_found")) {
            C0UH.A00(intent, this.A01, A0I());
            return intent;
        }
        Iterator it = listA06.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ActivityInfo activityInfo = (ActivityInfo) it.next();
            if (!A02(context, intent, activityInfo, activityInfo.permission)) {
                it.remove();
                z = true;
            }
        }
        return A01(intent, listA06, z);
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        List listA07 = C0V8.A07(context, intent, 65600);
        Iterator it = listA07.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ServiceInfo serviceInfo = (ServiceInfo) it.next();
            if (!A02(context, intent, serviceInfo, serviceInfo.permission)) {
                it.remove();
                z = true;
            }
        }
        return A01(intent, listA07, z);
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        throw AnonymousClass001.A0p();
    }
}
