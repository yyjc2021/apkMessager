package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class APO implements Runnable {
    public static final String __redex_internal_original_name = "VideoExpressionLoader$notifyListenersOnLoadSuccess$1";
    public final /* synthetic */ C175488Hc A00;

    public APO(C175488Hc c175488Hc) {
        this.A00 = c175488Hc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0Es c0Es;
        C175488Hc c175488Hc = this.A00;
        List list = C175488Hc.A0a;
        Set<InterfaceC22094Afc> set = c175488Hc.A0X;
        C24750yX.A0C(set);
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        for (InterfaceC22094Afc interfaceC22094Afc : set) {
            if (interfaceC22094Afc != null) {
                interfaceC22094Afc.CC5();
                c0Es = C0Es.A00;
            } else {
                c0Es = null;
            }
            arrayListA1R.add(c0Es);
        }
    }
}
