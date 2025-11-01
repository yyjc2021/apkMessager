package p000X;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FH */
/* loaded from: classes.dex */
public final class C0FH extends C0V8 {
    private boolean A01(Context context, ApplicationInfo applicationInfo, ApplicationInfo applicationInfo2) {
        try {
            return C0DR.A04(context, applicationInfo.uid, applicationInfo2.uid);
        } catch (SecurityException e) {
            this.A01.CqP("SameKeyIntentScope", AbstractC10760Rg.A0Z("Unexpected exception in verifying signature for: ", ((PackageItemInfo) applicationInfo2).packageName), e);
            return A0I();
        }
    }

    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        AbstractC07730Ca.A02(context, intent, this.A01, str);
        if (intent == null) {
            return null;
        }
        return C0V8.A09(context, intent) ? intent : A00(context, intent, C0V8.A06(context, intent, 65600));
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        AbstractC07730Ca.A02(context, intent, this.A01, str);
        return C0V8.A09(context, intent) ? intent : A00(context, intent, C0V8.A07(context, intent, 65600));
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.SAME_KEY;
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        AnonymousClass119 anonymousClass119 = this.A01;
        AbstractC07730Ca.A02(context, intent, anonymousClass119, str);
        ArrayList arrayListA0E = A0E(context, intent);
        if (arrayListA0E.isEmpty()) {
            anonymousClass119.CqP("SameKeyIntentScope", "No matching same-key packages", null);
            if (A0I()) {
                return Collections.singletonList(intent);
            }
        }
        return arrayListA0E;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return true;
    }

    private Intent A00(Context context, Intent intent, List list) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            this.A01.CqP("SameKeyIntentScope", "Current app info is null.", null);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ComponentInfo componentInfo = (ComponentInfo) it.next();
                ApplicationInfo applicationInfo2 = componentInfo.applicationInfo;
                if (applicationInfo2 == null) {
                    this.A01.CqP("SameKeyIntentScope", "Target app info is null.", null);
                } else if (A01(context, applicationInfo, applicationInfo2)) {
                    arrayListA0u.add(componentInfo);
                } else {
                    boolean zA0I = A0I();
                    AnonymousClass119 anonymousClass119 = this.A01;
                    if (zA0I) {
                        anonymousClass119.CqP("SameKeyIntentScope", AbstractC10760Rg.A12("Different signature of the component but fail-open: current app=", ((PackageItemInfo) applicationInfo).packageName, ", target app=", ((PackageItemInfo) applicationInfo2).packageName, "."), null);
                        arrayListA0u.add(componentInfo);
                    } else {
                        anonymousClass119.CqP("SameKeyIntentScope", AbstractC10760Rg.A12("Different signature component blocked: current app=", ((PackageItemInfo) applicationInfo).packageName, ", target app=", ((PackageItemInfo) applicationInfo2).packageName, "."), null);
                    }
                }
            }
        }
        if (arrayListA0u.isEmpty()) {
            this.A01.CqP("SameKeyIntentScope", "No matching same-key components.", null);
            if (!A0I()) {
                return null;
            }
        } else {
            Integer num = this.A02;
            if (num == C0RG.A0C && arrayListA0u.size() > 1) {
                return C0V8.A03(C0V8.A05(intent, arrayListA0u));
            }
            Collections.sort(arrayListA0u, new C10300Pb());
            PackageItemInfo packageItemInfo = (PackageItemInfo) arrayListA0u.get(0);
            if (arrayListA0u.size() > 1) {
                Iterator it2 = arrayListA0u.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    PackageItemInfo packageItemInfo2 = (PackageItemInfo) it2.next();
                    if (num == (!context.getPackageName().equals(packageItemInfo2.packageName) ? C0RG.A01 : C0RG.A00)) {
                        packageItemInfo = packageItemInfo2;
                        break;
                    }
                }
            }
            ComponentName componentName = new ComponentName(packageItemInfo.packageName, packageItemInfo.name);
            intent.setComponent(componentName);
            if (arrayListA0u.size() > 1 && componentName.getPackageName() != context.getPackageName()) {
                AnonymousClass119 anonymousClass1192 = this.A01;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("multiple same-key components and use different package: action ");
                sbA0k.append(intent.getAction());
                sbA0k.append(", uri ");
                sbA0k.append(intent.getData() == null ? null : C0Ha.A00(intent.getData(), AnonymousClass089.A04));
                sbA0k.append(", categories ");
                sbA0k.append(intent.getCategories());
                sbA0k.append(", component ");
                AnonymousClass001.A1H(sbA0k, componentName);
                sbA0k.append(", context package ");
                anonymousClass1192.CqP("SameKeyIntentScope", AnonymousClass001.A0e(context.getPackageName(), sbA0k), null);
                return intent;
            }
        }
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        boolean zA0I;
        int i = context.getApplicationInfo().uid;
        C0H5 c0h5A00 = AbstractC07730Ca.A00(context, intent);
        int i2 = (c0h5A00 == null && (c0h5A00 = C0H4.A00(broadcastReceiver, context)) == null) ? -1 : c0h5A00.A00;
        try {
            zA0I = C0DR.A04(context, i, i2);
        } catch (SecurityException e) {
            this.A01.CqP("SameKeyIntentScope", AbstractC10760Rg.A0V("Unexpected exception in verifying signature for: ", i2), e);
            zA0I = A0I();
        }
        if (zA0I) {
            return intent;
        }
        String strA0C = AbstractC10760Rg.A0C(i, i2, "Access denied. Process ", " cannot receive broadcasts from ");
        this.A01.CqP("SameKeyIntentScope", strA0C, null);
        throw AnonymousClass001.A0V(strA0C);
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        return A01(context, context.getApplicationInfo(), c07740Cb.A00);
    }
}
