package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.09v */
/* loaded from: classes.dex */
public final class C072109v implements C0N9 {
    public final Context A00;
    public final C071709r A01;

    public C072109v(Context context, C0NH c0nh, C11L c11l, C071709r c071709r) {
        this.A00 = context;
        c071709r = c071709r == null ? c0nh == null ? C071709r.A02 : new C071709r(c0nh) : c071709r;
        this.A01 = c071709r;
        if (c11l.A04()) {
            c071709r.A00 = new C071809s(c11l.A03());
        }
    }

    public static String A00(Intent intent) {
        String str;
        Bundle bundleExtra = intent.getBundleExtra("auth_bundle");
        if (bundleExtra == null) {
            str = "Invalid auth bundle";
        } else {
            PendingIntent pendingIntent = (PendingIntent) bundleExtra.getParcelable("auth_pending_intent");
            if (pendingIntent != null) {
                return pendingIntent.getCreatorPackage();
            }
            str = "Invalid auth intent";
        }
        C18960nH.A0E("FbnsSecurityContextHelper", str);
        return null;
    }

    @Deprecated
    public void A02(Intent intent) {
        PendingIntent pendingIntentA01;
        try {
            C072409y c072409y = new C072409y();
            c072409y.A0D = true;
            pendingIntentA01 = c072409y.A01(this.A00, 0, 134217728);
        } catch (SecurityException | RuntimeException unused) {
            pendingIntentA01 = null;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("auth_pending_intent", pendingIntentA01);
        intent.putExtra("auth_bundle", bundle);
    }

    public C0Cy A01(String str) throws PackageManager.NameNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return C0Cy.PACKAGE_INVALID;
        }
        Context context = this.A00;
        if (!str.equals(context.getPackageName())) {
            C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
            if (!c07890Cs.A09.contains(str) && !c07890Cs.A06.equals(str) && !c07890Cs.A05.equals(str)) {
                return C0Cy.PACKAGE_INCOMPATIBLE;
            }
            C0DN c0dnA01 = this.A01.A01(context, str, 64);
            AbstractC072309x.A00(context, c0dnA01);
            switch (c0dnA01.A02.intValue()) {
                case 1:
                    return C0Cy.PACKAGE_NOT_INSTALLED;
                case 2:
                    return C0Cy.PACKAGE_DISABLED;
                case 3:
                    return C0Cy.PACKAGE_UNSUPPORTED;
                case 4:
                case 5:
                default:
                    return C0Cy.PACKAGE_FAILED;
                case 6:
                    return C0Cy.PACKAGE_NOT_TRUSTED;
                case 7:
                    break;
            }
        }
        return C0Cy.PACKAGE_TRUSTED;
    }
}
