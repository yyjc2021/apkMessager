package p000X;

import android.content.Context;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.CzR */
/* loaded from: classes6.dex */
public final class C27656CzR {
    public static final void A00(Context context, String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0J(str2, str3);
        AbstractC272018e.A05(83286);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        linkedHashMapA10.put("collection_id", str3);
        bitSetA1D.set(0);
        linkedHashMapA10.put("quest_id", str2);
        bitSetA1D.set(1);
        linkedHashMapA10.put("collection_page_key", str4);
        linkedHashMapA10.put("item_key", str5);
        linkedHashMapA10.put("referral_source", str);
        if (bitSetA1D.nextClearBit(0) < 2) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DH7.A00);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.avatar_bridges_viewer_unlockables.quest_description", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
        C24750yX.A0G(context, 0);
        c48944Ndo.A01(context, L7U.A01(LG4.A0Y, LG4.A0a, LFq.A05, EnumC44982LFw.A03, C0RG.A0C), AbstractC22362AkN.A0u(context));
    }
}
