package p000X;

import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.Cx7 */
/* loaded from: classes6.dex */
public final class C27545Cx7 {
    public String A00;
    public Map A01;
    public Map A02;
    public Map A03;
    public ConcurrentLinkedQueue A04;

    public static final void A00(C27545Cx7 c27545Cx7, String str) {
        Iterator it = c27545Cx7.A04.iterator();
        while (it.hasNext()) {
            MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = ((C27077CoU) it.next()).A00;
            if (str.equals(mDCoreThreadMetadataSubscriptionImpl.A09)) {
                C24750yX.A0I("MDCoreThreadMetadataSubscriptionImpl", "on didUpdateThreadFromDeltaCallback job scheduled");
                C22550AnU.A0D(mDCoreThreadMetadataSubscriptionImpl, str, mDCoreThreadMetadataSubscriptionImpl.A0A, 47);
            }
        }
    }

    public final synchronized Object A01(String str) {
        Map mapA0E;
        C24750yX.A0G(str, 0);
        String str2 = this.A00;
        C24750yX.A0G(str2, 0);
        Map map = (Map) this.A01.get(str2);
        if (map != null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (((C46115Lqi) entryA13.getValue()).A00 >= 0) {
                    linkedHashMapA10.put(entryA13.getKey(), entryA13.getValue());
                }
            }
            mapA0E = AbstractC22352AkD.A0s(C03S.A00(linkedHashMapA10.size()));
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entry = (Map.Entry) itA10.next();
                mapA0E.put(entry.getKey(), ((C46115Lqi) entry.getValue()).A01);
            }
        } else {
            mapA0E = C05A.A0E();
        }
        return mapA0E.get(str);
    }
}
