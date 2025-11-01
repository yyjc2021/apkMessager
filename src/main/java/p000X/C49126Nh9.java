package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.Nh9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49126Nh9 implements OZW {
    @Override // p000X.OZW
    public Bundle AJe(String str, String str2, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        if (str != null) {
            bundleA0G.putString("url_param", str);
        }
        return bundleA0G;
    }

    @Override // p000X.OZW
    public boolean DG4(Context context, Bundle bundle) {
        return false;
    }

    @Override // p000X.OZW
    public boolean DG5(Context context, Bundle bundle) {
        C0FN c0fn;
        String string = bundle.getString("url_param");
        if (string != null) {
            try {
                Uri uriA04 = C0C4.A04(string);
                if (uriA04 != null) {
                    Intent intentA0D = AbstractC93734aB.A0D(uriA04);
                    Iterator it = AbstractC08370Ex.A03(context, intentA0D, 0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ResolveInfo resolveInfo = (ResolveInfo) it.next();
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo != null && ((PackageItemInfo) activityInfo).packageName.contentEquals("com.oculus.twilight")) {
                            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                            AbstractC44811L6q.A0u(intentA0D, ((PackageItemInfo) activityInfo2).packageName, ((PackageItemInfo) activityInfo2).name);
                            C09a c09aA00 = C09a.A00();
                            synchronized (c09aA00) {
                                c0fn = c09aA00.A00;
                                if (c0fn == null) {
                                    C0FJ c0fj = c09aA00.A08;
                                    if (c0fj == null) {
                                        c0fj = new C0FJ(C23940wd.A0A, C23940wd.A09, C0RG.A01);
                                        c09aA00.A08 = c0fj;
                                    }
                                    c0fn = new C0FN(c0fj, null, ((C23940wd) c09aA00).A05, ((C23940wd) c09aA00).A06);
                                    c09aA00.A00 = c0fn;
                                }
                            }
                            boolean zA0B = c0fn.A0B(context, intentA0D);
                            C18960nH.A0N("TwilightAppUriHandler", "Launch status of Twilight App : %s", zA0B ? "Success" : "Failed");
                            if (bundle.getBoolean("skip_twilight_url_loading", false)) {
                                return zA0B;
                            }
                        }
                    }
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return false;
    }
}
