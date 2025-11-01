package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class D1A {
    public static final String A00(Integer num) {
        EnumC56727STk enumC56727STk;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC56727STk = EnumC56727STk.A02;
        } else if (iIntValue == 2) {
            enumC56727STk = EnumC56727STk.A01;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            enumC56727STk = EnumC56727STk.A00;
        }
        return C24750yX.A03(enumC56727STk);
    }

    public static final void A01(Context context, BQK bqk, Integer num) {
        C24750yX.A0H(num, 1, bqk);
        String str = bqk.A00;
        String str2 = bqk.A02;
        String str3 = bqk.A03;
        String str4 = bqk.A01;
        String strA00 = A00(num);
        C18O.A1L(str, 0, str2);
        Map mapA0D = C05A.A0D(C18N.A17("collection_id", str), C18N.A17("collection_page_key", str4), C18N.A17("item_key", str3), C18N.A17("quest_id", str2), C18N.A17("referral_source", strA00));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHF.A00);
        }
        new C48944Ndo(true, "com.bloks.www.avatar_bridges_viewer_unlockables.quest_description", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, L7U.A01(LG4.A0Y, LG4.A0a, LFq.A05, EnumC44982LFw.A03, C0RG.A0C), AbstractC22362AkN.A0u(context));
    }
}
