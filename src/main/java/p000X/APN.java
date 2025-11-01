package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class APN implements Runnable {
    public static final String __redex_internal_original_name = "VideoExpressionLoader$notifyListenersOnLoadFailed$1";
    public final /* synthetic */ C175488Hc A00;

    public APN(C175488Hc c175488Hc) {
        this.A00 = c175488Hc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C175488Hc c175488Hc = this.A00;
        List list = C175488Hc.A0a;
        Set set = c175488Hc.A0X;
        C24750yX.A0C(set);
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC22094Afc) it.next()).CCQ();
            arrayListA1R.add(C0Es.A00);
        }
    }
}
