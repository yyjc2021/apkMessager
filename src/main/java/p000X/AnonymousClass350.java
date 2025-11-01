package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.350 */
/* loaded from: classes2.dex */
public final class AnonymousClass350 extends AbstractC882549g {
    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C1KL c1kl = C1KW.A0A;
        if (c1kl != null) {
            ArrayList arrayListA01 = c1kl.A05(quickEventImpl.getMarkerId()).A01();
            String[] strArr = new String[arrayListA01.size()];
            Iterator it = arrayListA01.iterator();
            int i = 0;
            while (it.hasNext()) {
                strArr[i] = C1M8.A00(((C1M8) it.next()).A04);
                i++;
            }
            quickEventImpl.B04().A06("mobileboost_usage", strArr);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "mobileboost_usage";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 24;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return String[].class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A03;
    }
}
