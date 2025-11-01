package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

/* renamed from: X.N6f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48465N6f {
    public static final void A00(Intent intent, MZX mzx, MU6 mu6) {
        NH1 nh1 = mu6.A00;
        C48627NDb c48627NDb = mu6.A02;
        Bundle bundleA0G = C18N.A0G();
        A01(bundleA0G, mzx, mu6);
        intent.putExtras(bundleA0G);
        intent.putExtra("shared_element_enabled", AnonymousClass001.A1S(c48627NDb));
        intent.putExtra(AnonymousClass000.A00(21), true);
        if (nh1.A0T) {
            intent.addFlags(67108864);
        }
        if (c48627NDb != null) {
            intent.putExtra("shared_element_transition", AbstractC42008Jth.A00(c48627NDb));
            C82663sU[] c82663sUArr = c48627NDb.A04;
            for (C82663sU c82663sU : c82663sUArr) {
                View view = (View) c82663sU.A00;
                ViewTreeObserverOnPreDrawListenerC11420Ug.A00(view, new O9O(view));
            }
        }
    }

    public static final void A01(Bundle bundle, MZX mzx, MU6 mu6) {
        NH1 nh1 = mu6.A00;
        bundle.putBundle("foa_bottom_sheet_config", nh1.A00());
        N4H.A00(bundle, mzx, "containerArguments");
        bundle.putString("dark_mode_config", nh1.A0H.name());
        bundle.putString("cds_platform", "Native");
        String str = mu6.A03;
        C24750yX.A0G(str, 1);
        bundle.putString("containerType", str);
    }
}
