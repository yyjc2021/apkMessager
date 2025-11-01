package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.JrK */
/* loaded from: classes8.dex */
public final class C41899JrK {
    public static final LG4 A00(boolean z) {
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        Integer num = C0RG.A0C;
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A09;
        LFq lFq = LFq.A05;
        if (z) {
            enumC39955Ixc = EnumC39955Ixc.A03;
        }
        return L7U.A00(mja, mj6, lFq, enumC44982LFw, null, enumC39955Ixc, num, false, false, false);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "messenger_ai_creation_backdrop";
            case 1:
                return "messenger_ai_creation_restyle";
            default:
                return "messenger_ai_creation_thread_theme";
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, Integer num, String str, String str2) {
        C18Q.A0J(0, fbUserSession, num, str, str2);
        LEO leo = new LEO("com.bloks.www.messenger.aicreation.good_feedback_submit_controller", AbstractC165637oT.A0z("feedback_surface", A01(num), C18N.A17("gen_ai_request_id", str), C18N.A17("gen_ai_response_id", str2)));
        LEM.A00(context, fbUserSession, new C37793Hxa(context, this), (LEM) C272118f.A01(131715), leo, C05A.A0E());
    }

    public final void A03(Context context, Integer num, String str, String str2, boolean z) {
        int iA04 = AbstractC93754aD.A04(num, str, 1);
        C24750yX.A0G(str2, 3);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        linkedHashMapA10.put("feedback_surface", A01(num));
        bitSetA1D.set(0);
        linkedHashMapA10.put("gen_ai_request_id", str);
        linkedHashMapA10.put("gen_ai_response_id", str2);
        bitSetA1D.set(1);
        linkedHashMapA10.put("on_complete", new C36871Heg(new C43229KbG(new C187438rn(39, context, this), 0)));
        bitSetA1D.set(iA04);
        if (bitSetA1D.nextClearBit(0) < 3) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, K3G.A00);
        }
        new C48944Ndo(true, "com.bloks.www.messenger.aicreation.feedback_submit_screen", "AiCreationFeedbackBottomSheet", C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 86400L, true).A01(context, A00(z), AbstractC40364JBh.A00(context, null, true));
    }

    public final void A04(Context context, Integer num, String str, String str2, boolean z) {
        int iA04 = AbstractC93754aD.A04(num, str, 1);
        C24750yX.A0G(str2, 3);
        HXU.A00(context);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        linkedHashMapA10.put("feedback_surface", A01(num));
        bitSetA1D.set(0);
        linkedHashMapA10.put("gen_ai_request_id", str);
        linkedHashMapA10.put("gen_ai_response_id", str2);
        bitSetA1D.set(1);
        linkedHashMapA10.put("on_complete", new C36871Heg(new C43229KbG(new C187438rn(39, context, this), 0)));
        bitSetA1D.set(iA04);
        if (bitSetA1D.nextClearBit(0) < 3) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, K3G.A00);
        }
        new C48944Ndo(true, "com.bloks.www.messenger.aicreation.feedback_submit_screen", "AiCreationFeedbackBottomSheet", C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 86400L, true).A02(A00(z), AbstractC40364JBh.A00(context, null, true), null, true);
    }
}
