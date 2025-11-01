package p000X;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3t */
/* loaded from: classes7.dex */
public final class C35829H3t implements InterfaceC36431HSl, Serializable, Cloneable {
    public Set canonicalParticipantFbids;
    public Long conversationFbid;
    public static final C58942lE A01 = ECF.A0z("conversationFbid", (byte) 10, 1);
    public static final C58942lE A00 = ECF.A0z("canonicalParticipantFbids", (byte) 14, 2);

    public static C35829H3t A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        HashSet hashSet = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35829H3t c35829H3t = new C35829H3t();
                c35829H3t.conversationFbid = lA0C;
                c35829H3t.canonicalParticipantFbids = hashSet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35829H3t;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 14) {
                    int i = abstractC30253EFc.A0k().A01;
                    hashSet = new HashSet(Math.max(0, i * 2));
                    if (i < 0) {
                        AbstractC30253EFc.A0F();
                        throw C0RU.createAndThrow();
                    }
                    for (int i2 = 0; i2 < i; i2++) {
                        AbstractC30253EFc.A0K(abstractC30253EFc, hashSet);
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 10) {
                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.conversationFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.conversationFbid);
        }
        if (this.canonicalParticipantFbids != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A11(new C8NL(this.canonicalParticipantFbids.size(), (byte) 10));
            Iterator it = this.canonicalParticipantFbids.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35829H3t) {
                    C35829H3t c35829H3t = (C35829H3t) obj;
                    Long l = this.conversationFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35829H3t.conversationFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Set set = this.canonicalParticipantFbids;
                        boolean zA1S2 = AnonymousClass001.A1S(set);
                        Set set2 = c35829H3t.canonicalParticipantFbids;
                        if (!GTE.A0H(set, set2, zA1S2, AnonymousClass001.A1S(set2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.conversationFbid, this.canonicalParticipantFbids);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
