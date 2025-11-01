package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59213TkH implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean fetchPaymentMethods;
    public Long fetchTransferFbId;
    public Long irisSeqId;
    public List irisTags;
    public static final C58942lE A01 = ECF.A0z("fetchTransferFbId", (byte) 10, 1);
    public static final C58942lE A00 = new C58942lE("fetchPaymentMethods", (byte) 2, 2);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A03 = AbstractC56226RyZ.A0a();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.fetchTransferFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.fetchTransferFbId);
        }
        if (this.fetchPaymentMethods != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.fetchPaymentMethods);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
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
                if (obj instanceof C59213TkH) {
                    C59213TkH c59213TkH = (C59213TkH) obj;
                    Long l = this.fetchTransferFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59213TkH.fetchTransferFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.fetchPaymentMethods;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c59213TkH.fetchPaymentMethods;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l3 = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c59213TkH.irisSeqId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                List list = this.irisTags;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = c59213TkH.irisTags;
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
        return ECK.A07(this.fetchTransferFbId, this.fetchPaymentMethods, this.irisSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
