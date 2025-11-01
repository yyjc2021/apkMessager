package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.35B */
/* loaded from: classes2.dex */
public final class C35B extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        ImmutableMap immutableMapCopyOf;
        User userA00;
        C24750yX.A0G(contextualFilter, 1);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(null, interfaceC76673fl, 65552));
        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA08, 67979);
        if (contextualFilter._value != null) {
            C0M4 c0m4 = c273418wA01.A00;
            if (((C58322jN) c0m4.get()).A01()) {
                int i = Integer.parseInt(contextualFilter._value);
                if (i > 0) {
                    if (((C58322jN) c0m4.get()).A00() > 0) {
                        C48332Ba c48332Ba = (C48332Ba) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA08, 65744);
                        C58322jN c58322jN = (C58322jN) c0m4.get();
                        synchronized (c58322jN) {
                            immutableMapCopyOf = ImmutableMap.copyOf(c58322jN.A01);
                            C24750yX.A0C(immutableMapCopyOf);
                        }
                        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMapCopyOf.values());
                        int i2 = 0;
                        while (c4ggA0e.hasNext()) {
                            C118615iE c118615iE = (C118615iE) c4ggA0e.next();
                            Object obj = c118615iE.A01;
                            if (c118615iE.A00 > 0 && (obj instanceof ThreadKey)) {
                                ThreadKey threadKey = (ThreadKey) obj;
                                if (ThreadKey.A0q(threadKey) && (userA00 = c48332Ba.A00(C18N.A0a(String.valueOf(threadKey.A02)))) != null && userA00.A26) {
                                    i2++;
                                }
                            }
                        }
                        if (i2 >= i) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}
