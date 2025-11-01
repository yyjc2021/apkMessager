package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Ma2 {
    public static final L8D A00(ConnectivityManager connectivityManager, NetworkRequest networkRequest, Function1 function1) {
        LHT lht = new LHT();
        lht.A00 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0BN c0bn = new C0BN();
        try {
            C101804pE.A01();
            connectivityManager.registerNetworkCallback(networkRequest, lht);
            c0bn.element = true;
        } catch (RuntimeException e) {
            String strA0Y = AnonymousClass001.A0Y(e);
            C24750yX.A0C(strA0Y);
            if (!AbstractC44810L6p.A1a(AbstractC165597oP.A00(390), strA0Y)) {
                throw e;
            }
            C101804pE.A01();
            function1.invoke(new C45054LMv(7));
        }
        return new L8D(1, c0bn, connectivityManager, lht);
    }
}
