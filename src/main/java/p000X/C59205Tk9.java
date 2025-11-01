package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tk9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59205Tk9 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public Long paymentMethodId;
    public static final C58942lE A02 = ECF.A0z("paymentMethodId", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A01 = AbstractC56226RyZ.A0a();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.paymentMethodId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.paymentMethodId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.irisTags);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59205Tk9) {
                    C59205Tk9 c59205Tk9 = (C59205Tk9) obj;
                    Long l = this.paymentMethodId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59205Tk9.paymentMethodId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.irisSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59205Tk9.irisSeqId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            List list = this.irisTags;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = c59205Tk9.irisTags;
                            if (!GTE.A0E(list, list2, zA1S3, AnonymousClass001.A1S(list2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.paymentMethodId, this.irisSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
