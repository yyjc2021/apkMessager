package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H2P implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public Integer numNoOps;
    public Long tqSeqId;
    public static final C58942lE A02 = ECF.A0z("numNoOps", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A03 = ECK.A0m();
    public static final C58942lE A01 = ECF.A0z("irisTags", (byte) 15, 1015);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.numNoOps != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.numNoOps);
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
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2P) {
                    H2P h2p = (H2P) obj;
                    Integer num = this.numNoOps;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = h2p.numNoOps;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Long l = this.irisSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h2p.irisSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.tqSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = h2p.tqSeqId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                List list = this.irisTags;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h2p.irisTags;
                                if (!GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                }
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
        return ECK.A07(this.numNoOps, this.irisSeqId, this.tqSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
