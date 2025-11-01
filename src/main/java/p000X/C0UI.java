package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0UI */
/* loaded from: classes.dex */
public abstract class C0UI extends C0V8 {
    public abstract boolean A0M(Context context, ComponentInfo componentInfo);

    private Intent A00(Context context, Intent intent, List list) {
        AnonymousClass119 anonymousClass119;
        StringBuilder sbA0k;
        String str;
        ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentInfo componentInfo = (ComponentInfo) it.next();
            if (A0M(context, componentInfo)) {
                ApplicationInfo applicationInfo = componentInfo.applicationInfo;
                if (applicationInfo == null || !"com.android.internal.app.ResolverActivity".equals(applicationInfo.className)) {
                    arrayListA0u.add(componentInfo);
                } else if (A0J()) {
                    arrayListA0u.add(componentInfo);
                    sbA0k = AnonymousClass001.A0k();
                    str = "Found potentially dangerous resolver but not removing: ";
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    str = "Removed potentially dangerous resolver: ";
                }
            } else if (A0I()) {
                arrayListA0u.add(componentInfo);
                sbA0k = AnonymousClass001.A0k();
                str = "Non-external/third-party component detected, but allowing because of fail-open: ";
            } else {
                sbA0k = AnonymousClass001.A0k();
                str = "Removed non-external/third-party component: ";
            }
            sbA0k.append(str);
            this.A01.CqP("DifferentKeyIntentScope", AnonymousClass001.A0e(C0V8.A04(intent), sbA0k), null);
        }
        if (!arrayListA0u.isEmpty()) {
            if (arrayListA0u.size() != list.size()) {
                if (arrayListA0u.size() > 1) {
                    intent = C0V8.A03(C0V8.A05(intent, arrayListA0u));
                } else {
                    C0V8.A08(intent, (PackageItemInfo) arrayListA0u.get(0));
                }
            }
            anonymousClass119 = this.A01;
        } else {
            if (context.getApplicationInfo().targetSdkVersion < 30 || !list.isEmpty()) {
                this.A01.CqP("DifferentKeyIntentScope", AbstractC10760Rg.A0Z("No matching different-signature components for: ", C0V8.A04(intent)), null);
                return null;
            }
            anonymousClass119 = this.A01;
            anonymousClass119.CqP("DifferentKeyIntentScope", AbstractC10760Rg.A0k("No matching different-signature components for: ", C0V8.A04(intent), " on API 30+ device. Intent target is not in any PackageFinder aware app, so it's probably a non-FB app. Attempting to proceed."), null);
        }
        C0UH.A00(intent, anonymousClass119, A0I());
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        if (C0V8.A09(context, intent) && !A0I()) {
            return null;
        }
        List listA06 = C0V8.A06(context, intent, 65600);
        if (listA06.isEmpty()) {
            listA06 = C0V8.A06(context, intent, 0);
        }
        return A00(context, intent, listA06);
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        if (C0V8.A09(context, intent) && !A0I()) {
            return null;
        }
        List listA07 = C0V8.A07(context, intent, 65600);
        if (listA07.isEmpty()) {
            listA07 = A0F(context, intent);
        }
        return A00(context, intent, listA07);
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
