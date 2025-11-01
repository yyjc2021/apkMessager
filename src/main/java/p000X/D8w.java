package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D8w {
    public static final D8w A00 = new D8w();

    public static final C0MK A00(Context context, String str, String str2, String str3, String str4) throws NumberFormatException {
        Map mapA0D = C05A.A0D(C18N.A17("logging_parameters", AbstractC165637oT.A10("mechanism", str4, C18N.A17("session_id", str), C18N.A17("viewer_type", "self"), C18N.A17("surface", str3))), C18N.A17("on_dismiss", null), C18N.A17("screen_type", null), C18N.A17("server_logging_parameters", AbstractC165637oT.A0z("mechanism", str4, C18N.A17("viewer_type", "self"), C18N.A17("surface", str3))), C18N.A17("user_id", Long.valueOf(Long.parseLong(str2))));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHJ.A03);
        }
        Map mapA0A = C05A.A0A(linkedHashMapA10);
        DHJ dhj = new DHJ();
        dhj.A02 = new C48944Ndo(true, "com.bloks.www.screen_query.avatar_bridges_viewer", null, mapA0A, linkedHashMapA102, 719983200, 60L, true);
        dhj.A00 = mapA0A;
        dhj.A01 = linkedHashMapA102;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C0MK(dhj, AbstractC22362AkN.A0u(context), L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A06, null, EnumC39955Ixc.A02, C0RG.A0C, true, false, false));
    }

    public final void A01(Context context, String str, String str2, String str3) {
        String strA0i = C18P.A0i();
        C0MK c0mkA00 = A00(context, strA0i, str, str2, str3);
        DHJ dhj = (DHJ) c0mkA00.first;
        HYA hya = (HYA) c0mkA00.second;
        LG4 lg4 = (LG4) c0mkA00.third;
        AbstractC93754aD.A13(context);
        AbstractC26286Cav.A00(context, str2, str3);
        ((C42028Ju8) C28231Dh.A01(context, 115562)).A0D("self", str2, str3, strA0i);
        C24750yX.A0H(hya, 1, lg4);
        dhj.A02.A01(context, lg4, hya);
    }

    public final void A02(Context context, String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        C0MK c0mkA00 = A00(context, C18P.A0i(), str, str2, str3);
        DHJ dhj = (DHJ) c0mkA00.first;
        HYA hya = (HYA) c0mkA00.second;
        LG4 lg4 = (LG4) c0mkA00.third;
        C24750yX.A0H(lg4, 0, hya);
        dhj.A02.A02(lg4, hya, null, false);
    }
}
