package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.9xT */
/* loaded from: classes5.dex */
public final class C209379xT {
    public final C273418w A03 = C273318u.A00(65552);
    public final C273418w A02 = C273318u.A00(147988);
    public final C273418w A00 = C273318u.A00(66934);
    public final C273418w A01 = C273518x.A00(131160);

    public void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, boolean z) {
        C273418w.A0G(this.A02);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67478);
        if (str == null) {
            str = C18P.A0i();
            ((C191158zE) c29931Lm.get()).A07(str, str4, 9, false);
            ((C191158zE) c29931Lm.get()).A06(str, 16, true);
            ((C191158zE) c29931Lm.get()).A05(str, 0, str4);
            ((C191158zE) c29931Lm.get()).A06(str, 18, z);
            ((C191158zE) c29931Lm.get()).A05(str, 19, str);
        }
        C191158zE c191158zE = (C191158zE) c29931Lm.get();
        if (C18P.A1Z(c191158zE.A09)) {
            c191158zE.A08(str, "AbortedCall", str5);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        AbstractC62122ri abstractC62122riA02 = C273418w.A02((C70343Kp) C273418w.A0D(this.A00), C18M.A00(2083));
        if (abstractC62122riA02.A0C()) {
            abstractC62122riA02.A09("pigeon_reserved_keyword_module", "webrtc");
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(C18M.A00(338), null);
            mapA0w.put("call_trigger", str4);
            mapA0w.put("reason", str5);
            mapA0w.put("peer_id", str2);
            mapA0w.put(C18M.A00(450), 0);
            if (boolValueOf != null) {
                mapA0w.put("is_video_call", boolValueOf);
            }
            AbstractC62122ri.A00(abstractC62122riA02, str3, mapA0w);
        }
    }

    public void A01(String str, boolean z, boolean z2) {
        C273418w.A0H(this.A01);
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        AbstractC62122ri abstractC62122riA02 = C273418w.A02((C70343Kp) C273418w.A0D(this.A00), C18M.A00(2084));
        if (abstractC62122riA02.A0C()) {
            abstractC62122riA02.A09("pigeon_reserved_keyword_module", "webrtc");
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(C18M.A00(338), null);
            mapA0w.put("call_trigger", str);
            mapA0w.put("reason", null);
            mapA0w.put("peer_id", null);
            mapA0w.put(C18M.A00(450), 0);
            if (boolValueOf != null) {
                mapA0w.put("is_video_call", boolValueOf);
            }
            if (boolValueOf2 != null) {
                mapA0w.put("is_initiator", boolValueOf2);
            }
            AbstractC62122ri.A00(abstractC62122riA02, "GROUP", mapA0w);
        }
    }
}
