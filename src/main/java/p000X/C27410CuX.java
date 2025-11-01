package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CuX */
/* loaded from: classes6.dex */
public final class C27410CuX {
    public void A00(Context context, FbUserSession fbUserSession, Integer num, Function2 function2) {
        C24750yX.A0G(fbUserSession, 1);
        C44971LEw c44971LEw = new C44971LEw(num != null ? new C44970LEv(null, context.getString(num.intValue()), true, false) : null, true, null, null, 80);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(0);
        linkedHashMapA10.put("message_send_callback", new C36871Heg(new C28925Dj0(C22595AoE.A00(function2, 4), 0)));
        linkedHashMapA10.put("should_use_client_dismiss", false);
        linkedHashMapA10.put("thread_id", null);
        if (bitSetA1D.nextClearBit(0) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DH8.A00);
        }
        new C48944Ndo(true, "com.bloks.www.genai.metaai.experiences.discovery.screen_query.BloksGenAIMetaAIDiscoveryScreenQuery", "AiBotDiscoverBottomSheet", C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, c44971LEw, AbstractC40364JBh.A00(context, null, true));
    }
}
