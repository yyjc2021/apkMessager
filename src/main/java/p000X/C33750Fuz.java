package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fuz */
/* loaded from: classes7.dex */
public final class C33750Fuz {
    public Context A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(C33750Fuz c33750Fuz, ThreadKey threadKey, User user, Function1 function1, boolean z) {
        String str;
        HYA hyaA00;
        C44971LEw c44971LEw;
        Object objA11 = AbstractC93734aB.A11();
        Context context = c33750Fuz.A00;
        HXU.A00(context);
        if (objA11 == C02P.A0D) {
            str = null;
            JPS jps = new JPS();
            jps.A01 = null;
            jps.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            K3S k3s = new K3S();
            k3s.A00 = jps;
            k3s.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            hyaA00 = AbstractC40359JBc.A00(context);
            c44971LEw = k3s;
        } else {
            str = null;
            C44971LEw c44971LEw2 = new C44971LEw(null, false, null, null, 50);
            hyaA00 = AbstractC40364JBh.A00(context, null, false);
            c44971LEw = c44971LEw2;
        }
        boolean zA1W = threadKey.A1W();
        long jA0A = AbstractC93754aD.A0A(AbstractC22357AkI.A0i(user));
        String str2 = user.A0a.firstName;
        C29677DwW c29677DwW = new C29677DwW(13, user, function1);
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(zA1W);
        Long lValueOf = Long.valueOf(jA0A);
        Map mapA0D = C05A.A0D(C18N.A17(AbstractC76793hO.A00(499), new C36871Heg(new C36153HGr(c29677DwW, 3))), C18N.A17(AbstractC76793hO.A00(532), boolValueOf), C18N.A17(AbstractC76793hO.A00(533), boolValueOf2), C18N.A17("user_fbid", lValueOf), C18N.A17("user_name", str2));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34579Gbq.A00);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, AbstractC76793hO.A00(403), str, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 600L, true);
        C24750yX.A0G(context, 0);
        c48944Ndo.A01(context, c44971LEw, hyaA00);
    }
}
