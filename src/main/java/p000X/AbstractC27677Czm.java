package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Czm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27677Czm {
    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    public static final void A00(Context context, FbUserSession fbUserSession, String str) {
        ?? A0Q = C24750yX.A0Q(0, context, fbUserSession);
        AbstractC22356AkH.A1T(str, 2);
        if (C18N.A1X(C1CO.A03(), 72340211486757414L)) {
            AbstractC272018e.A05(115457);
            LAo lAo = new LAo(context, fbUserSession, AbstractC93754aD.A0Y(context), null);
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(A0Q == true ? 1 : 0);
            mapA0w.put("hidden_persona_id", str);
            bitSetA1D.set(0);
            C49943O5c c49943O5c = new C49943O5c(2);
            if (bitSetA1D.nextClearBit(0) < A0Q) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.gen_ai.ai_studio.BloksGenAIStudioImmersiveHomeScreenHideAIAsyncController", mapA0w, mapA0w2).A00(context, lAo);
        }
    }

    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.45m, X.BT6, com.facebook.mig.scheme.interfaces.MigColorScheme] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Boolean, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Boolean, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Integer, java.util.List] */
    public static final void A01(FbUserSession fbUserSession, Context context) {
        ?? r11;
        EAQ dhl;
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        if (C18N.A1X(C1CO.A03(), 72340211486822951L)) {
            if (c34781eiA0U.A13(fbUserSession) || AbstractC22359AkK.A1V(fbUserSession, c34781eiA0U)) {
                r11 = 0;
                Map mapA0D = C05A.A0D(C18N.A17("ig_ai_home_entry_point", null), C18N.A17("ig_show_nux_callback", null), C18N.A17("is_prefetch", null), C18N.A17("is_tab_experience", null), C18N.A17("msg_ai_agent_entry_point", null), C18N.A17("msg_left_nav_callback", null), C18N.A17("on_appear_callback", null));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Boolean boolValueOf = Boolean.valueOf(zA0Q);
                if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHL.A03);
                }
                dhl = new DHL(boolValueOf, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 0L);
            } else {
                r11 = 0;
                C23224AzI c23224AzIA00 = CZY.A00(null, null, null, null);
                ((AbstractC27207Cqc) c23224AzIA00).A00 = 0L;
                dhl = c23224AzIA00.A00();
            }
            ?? r12 = r11;
            ?? r13 = r11;
            ?? r14 = r11;
            dhl.BUZ(new LFO(new BTE((BT6) r11, (String) r12, (String) r13, (List) r14, false), r11, r12, r13, r14, false), AbstractC40364JBh.A00(context, r11, zA0Q));
        }
    }
}
