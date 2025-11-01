package p000X;

import android.content.Context;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.9uq */
/* loaded from: classes5.dex */
public final class C208349uq {
    public void A00(Context context, Long l, String str) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        linkedHashMapA10.put("thread_id", str);
        bitSetA1D.set(0);
        if (l != null) {
            linkedHashMapA10.put("type", AbstractC93744aC.A0Y(l));
        }
        if (bitSetA1D.nextClearBit(0) < 1) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21106A8n.A00);
        }
        new C48944Ndo(true, "com.bloks.www.marketplace.BloksMarketplaceSuggestedMeetingPlanScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 60L, true).A01(context, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
    }
}
