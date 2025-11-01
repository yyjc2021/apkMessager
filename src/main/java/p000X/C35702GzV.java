package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GzV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35702GzV implements InterfaceC09450Kv {
    public final LX3 A00 = (LX3) C272118f.A01(131981);

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        FbUserSession fbUserSessionA04;
        int iA00 = C0D8.A00(-262095464);
        if (intent != null && AnonymousClass001.A1W("com.facebook.push.registration.ACTION_ALARM", intent) && intent.hasExtra("serviceType")) {
            String stringExtra = intent.getStringExtra("serviceType");
            if (stringExtra == null) {
                i = -121870522;
            } else {
                C3DC.A00(context);
                Bundle bundleExtra = intent.getBundleExtra(AbstractC93724aA.A00(1698));
                if (bundleExtra != null && (fbUserSessionA04 = C18O.A0C().A04(bundleExtra)) != null) {
                    this.A00.A05(fbUserSessionA04, stringExtra);
                }
                i = 1745899462;
            }
        } else {
            C18960nH.A0O(AbstractC93724aA.A00(20), "Incorrect intent %s", intent);
            i = 1342112795;
        }
        C0D8.A01(i, iA00);
    }
}
