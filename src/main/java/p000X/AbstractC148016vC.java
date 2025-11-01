package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC148016vC {
    public static final void A00(ContextChain contextChain, Map map) {
        if (contextChain != null) {
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                if (!C24750yX.areEqual(strA0h, "") && !C7WL.A00.contains(strA0h)) {
                    contextChain.A01(strA0h, map.get(strA0h));
                }
            }
        }
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (!mobileConfigUnsafeContext.Ac4(36321254227723680L)) {
            if (!mobileConfigUnsafeContext.Ac4(threadKey.A15() ? 36321254227854754L : 36321254227789217L)) {
                return false;
            }
        }
        return true;
    }
}
