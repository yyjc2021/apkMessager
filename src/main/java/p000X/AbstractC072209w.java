package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* renamed from: X.09w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC072209w {
    public static ComponentName A00(Intent intent, C072109v c072109v) {
        C0NH c0nh;
        String str;
        ComponentName component = intent.getComponent();
        ComponentName componentNameStartService = null;
        if (component != null) {
            String packageName = component.getPackageName();
            Context context = c072109v.A00;
            C071709r c071709r = c072109v.A01;
            if (AbstractC072309x.A01(context, c071709r, packageName)) {
                c072109v.A02(intent);
                try {
                    componentNameStartService = context.startService(intent);
                    return componentNameStartService;
                } catch (IllegalStateException e) {
                    AbstractC19000nL.A05("RtiGracefulSystemMethodHelper", e, "Failed to start service due to IllegalStateException on Android O");
                    return componentNameStartService;
                } catch (SecurityException e2) {
                    e = e2;
                    C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to startService");
                    c0nh = c071709r.A01;
                    if (c0nh != null) {
                        str = "startService SecurityException";
                        c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
                        return componentNameStartService;
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                    if (!AnonymousClass001.A1X(e)) {
                        throw e;
                    }
                    c0nh = c071709r.A01;
                    if (c0nh != null) {
                        str = "startService DeadObjectException";
                        c0nh.softReport("RtiGracefulSystemMethodHelper", str, e);
                        return componentNameStartService;
                    }
                }
            }
        }
        return componentNameStartService;
    }

    public static C0Cy A01(Intent intent, C072109v c072109v, String str) {
        C0NH c0nh;
        String str2;
        intent.setPackage(str);
        if (!((C07890Cs) AbstractC07800Ch.A00).A01(intent, c072109v).BcX()) {
            return C0Cy.PACKAGE_INVALID;
        }
        C071709r c071709r = c072109v.A01;
        try {
            c072109v.A00.sendBroadcast(intent);
            return C0Cy.BROADCAST_SENT;
        } catch (SecurityException e) {
            e = e;
            C18960nH.A0Q("RtiGracefulSystemMethodHelper", e, "Failed to sendBroadcast");
            c0nh = c071709r.A01;
            if (c0nh != null) {
                str2 = "sendBroadcast";
                c0nh.softReport("RtiGracefulSystemMethodHelper", str2, e);
            }
            return C0Cy.BROADCAST_FAILED;
        } catch (RuntimeException e2) {
            e = e2;
            if (!AnonymousClass001.A1X(e)) {
                throw e;
            }
            c0nh = c071709r.A01;
            if (c0nh != null) {
                str2 = "sendBroadcast DeadObjectException";
                c0nh.softReport("RtiGracefulSystemMethodHelper", str2, e);
            }
            return C0Cy.BROADCAST_FAILED;
        }
    }
}
