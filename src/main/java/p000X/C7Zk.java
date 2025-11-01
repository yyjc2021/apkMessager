package p000X;

import android.content.Intent;
import android.os.Bundle;

/* renamed from: X.7Zk */
/* loaded from: classes4.dex */
public abstract class C7Zk {
    public static final String A00(Intent intent) {
        String string;
        Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
        if (bundleExtra != null && (string = bundleExtra.getString("qpl_join_id")) != null && !AbstractC18130li.A0Q(string)) {
            return string;
        }
        String strA0i = C18P.A0i();
        A01(intent, strA0i);
        return strA0i;
    }

    public static final void A01(Intent intent, String str) {
        if (intent.getStringExtra("qpl_join_id") == null) {
            intent.putExtra("qpl_join_id", str);
        }
        Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
        if (bundleExtra == null) {
            bundleExtra = C18N.A0G();
        }
        bundleExtra.putString("qpl_join_id", str);
        intent.putExtra("al_applink_data", bundleExtra);
    }
}
