package p000X;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class G8W {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    public void A00(String str, Boolean bool) {
        AnonymousClass061 anonymousClass061 = this.A00;
        try {
            Iterator it = anonymousClass061.A00().iterator();
            while (it.hasNext()) {
                HNS hns = (HNS) ((WeakReference) it.next()).get();
                if (hns != null) {
                    try {
                        hns.CSA(str, bool);
                    } catch (RuntimeException e) {
                        C18960nH.A0Q("SearchCacheDbChangeBroadcaster", e, "Exception encountered in listener");
                    }
                }
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
