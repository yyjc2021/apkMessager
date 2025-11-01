package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0S9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0S9 extends C0V8 {
    public final String A00;
    public final C061504w A01;

    public C0S9(C070309c c070309c, AnonymousClass119 anonymousClass119, C061504w c061504w, String str, boolean z) {
        super(c070309c, anonymousClass119, z ? C0RG.A0C : C0RG.A01);
        this.A00 = str;
        this.A01 = c061504w;
    }

    private Intent A01(Context context, Intent intent, String str, List list) {
        boolean z;
        AnonymousClass119 anonymousClass119 = super.A01;
        AbstractC07730Ca.A02(context, intent, anonymousClass119, str);
        ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentInfo componentInfo = (ComponentInfo) it.next();
            ApplicationInfo applicationInfo = componentInfo.applicationInfo;
            if (applicationInfo != null && A02(context, applicationInfo)) {
                arrayListA0u.add(componentInfo);
            }
        }
        if (arrayListA0u.isEmpty()) {
            anonymousClass119.CqP(this.A00, "No matching packages available.", null);
            if (A0I()) {
                return intent;
            }
            return null;
        }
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
                try {
                    z = !C0DR.A05(context, packageItemInfo2.packageName);
                } catch (SecurityException e) {
                    anonymousClass119.CqP(this.A00, AbstractC10760Rg.A0Z("Error verifying the signature for ", packageItemInfo2.packageName), e);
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

    private boolean A02(Context context, ApplicationInfo applicationInfo) {
        String str = ((PackageItemInfo) applicationInfo).packageName;
        try {
            if (C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), this.A01)) {
                return true;
            }
            if (!A0I()) {
                return false;
            }
            super.A01.CqP(this.A00, AbstractC10760Rg.A0Z(str, " is not an app matching the targeted app filter, but fail-open."), null);
            return true;
        } catch (SecurityException e) {
            super.A01.CqP(this.A00, AbstractC10760Rg.A0Z("Unexpected exception in checking trusted app for ", str), e);
            return !A0H();
        }
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        AnonymousClass119 anonymousClass119 = super.A01;
        AbstractC07730Ca.A02(context, intent, anonymousClass119, str);
        ArrayList arrayListA0E = A0E(context, intent);
        if (arrayListA0E.isEmpty()) {
            anonymousClass119.CqP(this.A00, "No matching packages available.", null);
        }
        return arrayListA0E;
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        ApplicationInfo applicationInfo = c07740Cb.A00;
        if (applicationInfo == null) {
            return false;
        }
        return A02(context, applicationInfo);
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        String nameForUid;
        String nameForUid2;
        int i = context.getApplicationInfo().uid;
        C0H5 c0h5A00 = AbstractC07730Ca.A00(context, intent);
        int i2 = (c0h5A00 == null && (c0h5A00 = C0H4.A00(broadcastReceiver, context)) == null) ? -1 : c0h5A00.A00;
        if (C061504w.A01(context, c0h5A00, this.A01)) {
            return intent;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            nameForUid = packageManager.getNameForUid(i);
            nameForUid2 = packageManager.getNameForUid(i2);
        } else {
            nameForUid = "no_name_available";
            nameForUid2 = "no_name_available";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Access denied. Process ");
        sbA0k.append(i);
        sbA0k.append("(");
        sbA0k.append(nameForUid);
        sbA0k.append(") cannot receive broadcasts from ");
        sbA0k.append(i2);
        sbA0k.append("(");
        sbA0k.append(nameForUid2);
        sbA0k.append(")the event is: ");
        String strA0e = AnonymousClass001.A0e(intent.getAction(), sbA0k);
        super.A01.CqP(this.A00, strA0e, AnonymousClass001.A0V(strA0e));
        if (A0I()) {
            return intent;
        }
        return null;
    }

    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        return A01(context, intent, str, C0V8.A06(context, intent, 65600));
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        return A01(context, intent, str, C0V8.A07(context, intent, 65600));
    }

    public C0S9(C070309c c070309c, AnonymousClass119 anonymousClass119, C061504w c061504w, Integer num) {
        super(c070309c, anonymousClass119, num);
        this.A00 = "FamilyIntentScope";
        this.A01 = c061504w;
    }
}
