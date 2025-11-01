package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Jrs */
/* loaded from: classes8.dex */
public final class C41927Jrs {
    public static void A00(C37773HxD c37773HxD, HT4 ht4) {
        A01(ht4.A0t(2034962521), C063805w.A00(c37773HxD.getActivity()), (System.nanoTime() - c37773HxD.A00) / 1000000);
    }

    public static void A01(String str, int i, long j) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "bi_pex_gdpr_consent_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", "impression");
            c62112rgA0A.A7f(AbstractC44809L6o.A00(53), str);
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "business_integrity");
            if (j != -1) {
                c62112rgA0A.A6X("loading_time_ms", Long.valueOf(j));
            }
            if (i != -1) {
                c62112rgA0A.A69(AnonymousClass000.A00(MapboxConstants.ANIMATION_DURATION_SHORT), Integer.valueOf(i));
            }
            c62112rgA0A.Beo();
        }
    }

    public static void A02(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "bi_pex_gdpr_consent_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", str2);
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "business_integrity");
            if (str != null) {
                c62112rgA0A.A7f(AbstractC44809L6o.A00(53), str);
            }
            c62112rgA0A.Beo();
        }
    }
}
