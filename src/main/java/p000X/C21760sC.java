package p000X;

import android.app.Activity;
import android.content.Intent;

/* renamed from: X.0sC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21760sC {
    public final void A00(Activity activity, Intent intent, int i) throws C0FX {
        if (activity != null) {
            String callingPackage = activity.getCallingPackage();
            if (callingPackage != null && !callingPackage.equals(activity.getPackageName())) {
                C061604x c061604x = new C061604x();
                c061604x.A01();
                c061604x.A01 = AbstractC061404v.A00();
                C061704y c061704yA00 = c061604x.A00();
                C0H5 c0h5A02 = C0H5.A02(activity, callingPackage, true);
                C24750yX.A0C(c0h5A02);
                try {
                    C061704y.A01(activity, null, c0h5A02, c061704yA00);
                } catch (SecurityException unused) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273318u.A04(66216)).ACl("packageName is not trusted", 10035358);
                    interfaceC09250JqACl.CxF(new SecurityException());
                    interfaceC09250JqACl.report();
                    return;
                }
            }
            activity.setResult(i, intent);
        }
    }
}
