package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59208TkC implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public Integer numNoOps;
    public static final C58942lE A02 = ECF.A0z("numNoOps", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A01 = AbstractC56226RyZ.A0a();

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
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59208TkC) {
                    C59208TkC c59208TkC = (C59208TkC) obj;
                    Integer num = this.numNoOps;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = c59208TkC.numNoOps;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        Long l = this.irisSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c59208TkC.irisSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            List list = this.irisTags;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = c59208TkC.irisTags;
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
        return ECK.A06(this.numNoOps, this.irisSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
