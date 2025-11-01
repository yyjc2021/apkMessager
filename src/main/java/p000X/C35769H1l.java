package p000X;

import java.io.Serializable;

/* renamed from: X.H1l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35769H1l implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("count", (byte) 8, 1);
    public static final C58942lE A01 = ECK.A0u("hasMore");
    public Integer count;
    public Boolean hasMore;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.count == null) {
            throw FEj.A01(this, "Required field 'count' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.count != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.count);
        }
        if (this.hasMore != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasMore);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35769H1l) {
                    C35769H1l c35769H1l = (C35769H1l) obj;
                    Integer num = this.count;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = c35769H1l.count;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Boolean bool = this.hasMore;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35769H1l.hasMore;
                        if (!GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.count, this.hasMore);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
