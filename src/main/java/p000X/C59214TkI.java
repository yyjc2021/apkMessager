package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59214TkI implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public Boolean paymentsProtected;
    public Long pinFbId;
    public static final C58942lE A03 = ECF.A0z("pinFbId", (byte) 10, 1);
    public static final C58942lE A02 = new C58942lE("paymentsProtected", (byte) 2, 2);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A01 = AbstractC56226RyZ.A0a();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.pinFbId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.pinFbId);
        }
        if (this.paymentsProtected != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.paymentsProtected);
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
                if (obj instanceof C59214TkI) {
                    C59214TkI c59214TkI = (C59214TkI) obj;
                    Long l = this.pinFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59214TkI.pinFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.paymentsProtected;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c59214TkI.paymentsProtected;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l3 = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c59214TkI.irisSeqId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                List list = this.irisTags;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = c59214TkI.irisTags;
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
        return ECK.A07(this.pinFbId, this.paymentsProtected, this.irisSeqId, this.irisTags);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
