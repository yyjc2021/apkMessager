package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.location.platform.api.Location;

/* renamed from: X.6Zy */
/* loaded from: classes4.dex */
public final class C136176Zy {
    public final Context A00;
    public final C1Ae A01;

    public C136176Zy(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
    }

    public static final Intent A00(String str, String str2, String str3) {
        Intent intentA05 = AbstractC93764aE.A05(str);
        Bundle bundleA0G = C18N.A0G();
        intentA05.putExtra("al_applink_data", bundleA0G);
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G.putBundle(Location.EXTRAS, bundleA0G2);
        if (str2 != null && str2.length() != 0) {
            bundleA0G2.putString("com.facebook.orca.extra.METADATA", str2);
        }
        if (str3.length() != 0) {
            bundleA0G2.putString("com.facebook.orca.extra.PARTICIPANTS", str3);
        }
        return intentA05;
    }
}
