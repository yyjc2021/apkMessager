package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZL {
    public final C52581Ppo A00;

    public QZL(Bundle bundle) {
        C24750yX.A0G(bundle, 1);
        bundle.setClassLoader(C18O.A0Q(this));
        C52581Ppo c52581Ppo = new C52581Ppo();
        String str = "nav-entry-state:id";
        String string = bundle.getString("nav-entry-state:id");
        if (string != null) {
            c52581Ppo.A03 = string;
            c52581Ppo.A00 = AbstractC33741cf.A00(bundle, "nav-entry-state:destination-id");
            str = "nav-entry-state:args";
            Bundle bundle2 = bundle.getBundle("nav-entry-state:args");
            if (bundle2 != null) {
                c52581Ppo.A01 = bundle2;
                str = "nav-entry-state:saved-state";
                Bundle bundle3 = bundle.getBundle("nav-entry-state:saved-state");
                if (bundle3 != null) {
                    c52581Ppo.A02 = bundle3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c52581Ppo;
                    return;
                }
            }
        }
        AbstractC52910PvY.A00(str);
        throw C0RU.createAndThrow();
    }

    public final Bundle A00() {
        C52581Ppo c52581Ppo = this.A00;
        Bundle bundleA0O = AbstractC50865Og0.A0O(0);
        String str = c52581Ppo.A03;
        C24750yX.A0G(str, 2);
        bundleA0O.putString("nav-entry-state:id", str);
        bundleA0O.putInt("nav-entry-state:destination-id", c52581Ppo.A00);
        Bundle bundleA0O2 = c52581Ppo.A01;
        if (bundleA0O2 == null) {
            bundleA0O2 = AbstractC50865Og0.A0O(0);
        }
        bundleA0O.putBundle("nav-entry-state:args", bundleA0O2);
        Bundle bundle = c52581Ppo.A02;
        C24750yX.A0G(bundle, 2);
        bundleA0O.putBundle("nav-entry-state:saved-state", bundle);
        return bundleA0O;
    }

    public final C54193Qy1 A01(Lifecycle.State state, C51414Osq c51414Osq, AbstractC53780Qb1 abstractC53780Qb1, C52360Ply c52360Ply) {
        AbstractC93754aD.A1K(c52360Ply, state);
        C52581Ppo c52581Ppo = this.A00;
        Bundle bundle = c52581Ppo.A01;
        if (bundle != null) {
            Context context = c52360Ply.A00;
            bundle.setClassLoader(context != null ? context.getClassLoader() : null);
        } else {
            bundle = null;
        }
        String str = c52581Ppo.A03;
        Bundle bundle2 = c52581Ppo.A02;
        C18O.A1N(abstractC53780Qb1, 1, str);
        return new C54193Qy1(bundle, bundle2, state, abstractC53780Qb1, c51414Osq, c52360Ply, str);
    }

    public QZL(C54193Qy1 c54193Qy1) {
        C24750yX.A0G(c54193Qy1, 1);
        int i = c54193Qy1.A01.A03.A00;
        C52581Ppo c52581Ppo = new C52581Ppo();
        c52581Ppo.A03 = c54193Qy1.A07;
        c52581Ppo.A00 = i;
        C52877Pux c52877Pux = c54193Qy1.A05;
        c52581Ppo.A01 = c52877Pux.A00();
        Bundle bundleA0O = AbstractC50865Og0.A0O(0);
        c52581Ppo.A02 = bundleA0O;
        c52877Pux.A0A.A02(bundleA0O);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c52581Ppo;
    }
}
