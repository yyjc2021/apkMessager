package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.rti.push.service.FbnsServiceDelegate;

/* renamed from: X.0P6 */
/* loaded from: classes.dex */
public final class C0P6 {
    public final Context A00;
    public final C0P5 A01;

    public void A00() throws PackageManager.NameNotFoundException {
        String strA00 = this.A01.A00();
        if (strA00 != null) {
            Context context = this.A00;
            String strA05 = FbnsServiceDelegate.A05(strA00);
            if (strA05 == null) {
                strA05 = FbnsServiceDelegate.A05(strA00);
            }
            Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.fbns.intent.UNREGISTER");
            intentA08.setComponent(new ComponentName(strA00, strA05));
            intentA08.putExtra("pkg_name", context.getPackageName());
            AbstractC072209w.A00(intentA08, new C072109v(context, null, C072009u.A00, null));
        }
    }

    public C0P6(Context context, C0P5 c0p5) {
        this.A00 = context;
        this.A01 = c0p5;
    }
}
