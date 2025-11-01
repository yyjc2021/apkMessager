package p000X;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class G8V {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    public void A00() {
        AnonymousClass061 anonymousClass061 = this.A00;
        try {
            Iterator it = anonymousClass061.A00().iterator();
            while (it.hasNext()) {
                C33901Fxq c33901Fxq = (C33901Fxq) ((WeakReference) it.next()).get();
                if (c33901Fxq != null) {
                    try {
                        C30241EEo c30241EEo = c33901Fxq.A00;
                        C34222GDf c34222GDf = c30241EEo.A0C;
                        c30241EEo.A09.BzG(C30241EEo.A00(null, c30241EEo, c34222GDf, true), c30241EEo, null, c34222GDf);
                    } catch (RuntimeException e) {
                        C18960nH.A0Q("RecentSearchDbChangeBroadcaster", e, "Exception encountered in listener");
                    }
                }
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
