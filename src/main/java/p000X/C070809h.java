package p000X;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.09h */
/* loaded from: classes.dex */
public final class C070809h extends C0V8 {
    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        C0H5 c0h5A00 = AbstractC07730Ca.A00(context, intent);
        if (c0h5A00 == null) {
            c0h5A00 = C0H4.A00(broadcastReceiver, context);
        }
        String strA05 = c0h5A00 != null ? c0h5A00.A05() : null;
        String packageName = context.getPackageName();
        if (!packageName.equals(strA05)) {
            String strA0x = AbstractC10760Rg.A0x("Access denied. ", packageName, " cannot receive broadcasts from ", c0h5A00 != null ? c0h5A00.toString() : StrictModeDI.empty);
            boolean zA0I = A0I();
            AnonymousClass119 anonymousClass119 = this.A01;
            if (!zA0I) {
                anonymousClass119.CqP("InternalIntentScope", strA0x, new SecurityException(strA0x));
                return null;
            }
            anonymousClass119.CqP("InternalIntentScope", AbstractC10760Rg.A0Z("Fail-open: ", strA0x), null);
        }
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        AbstractC07730Ca.A02(context, intent, this.A01, str);
        return C0V8.A09(context, intent) ? intent : A00(context, intent, C0V8.A06(context, intent, 65600));
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        AbstractC07730Ca.A02(context, intent, this.A01, str);
        return C0V8.A09(context, intent) ? intent : A00(context, intent, C0V8.A07(context, intent, 65600));
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.INTERNAL;
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        AbstractC07730Ca.A02(context, intent, this.A01, str);
        if (!C0V8.A09(context, intent)) {
            intent.setPackage(context.getPackageName());
        }
        return Collections.singletonList(intent);
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return true;
    }

    private Intent A00(Context context, Intent intent, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentInfo componentInfo = (ComponentInfo) it.next();
            ApplicationInfo applicationInfo = componentInfo.applicationInfo;
            if (applicationInfo != null) {
                String str = ((PackageItemInfo) applicationInfo).packageName;
                if (!str.equals(context.getPackageName())) {
                    if (A0I()) {
                        this.A01.CqP("InternalIntentScope", AbstractC10760Rg.A0Z("Detected different package name component but fail open: ", str), null);
                    }
                }
                arrayList.add(componentInfo);
            }
        }
        if (arrayList.isEmpty()) {
            this.A01.CqP("InternalIntentScope", "No matching internal components", null);
            if (!A0I()) {
                return null;
            }
        } else {
            Collections.sort(arrayList, new C10300Pb());
            PackageItemInfo packageItemInfo = (PackageItemInfo) arrayList.get(0);
            intent.setComponent(new ComponentName(packageItemInfo.packageName, packageItemInfo.name));
        }
        return intent;
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        throw AnonymousClass001.A0p();
    }
}
