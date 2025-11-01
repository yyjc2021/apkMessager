package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35827H3r implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("otherUserFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("threadFbId", (byte) 10);
    public Long otherUserFbId;
    public Long threadFbId;

    public static C35827H3r A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        Long lA0C2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35827H3r c35827H3r = new C35827H3r();
                c35827H3r.otherUserFbId = lA0C;
                c35827H3r.threadFbId = lA0C2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35827H3r;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 10) {
                    lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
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
        if (this.otherUserFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.otherUserFbId);
        }
        if (this.threadFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.threadFbId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35827H3r) {
                    C35827H3r c35827H3r = (C35827H3r) obj;
                    Long l = this.otherUserFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35827H3r.otherUserFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.threadFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35827H3r.threadFbId;
                        if (!GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.otherUserFbId, this.threadFbId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
