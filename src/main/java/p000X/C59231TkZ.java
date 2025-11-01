package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59231TkZ implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public MLI newStatus;
    public Long requestFbId;
    public Long timestampMs;
    public Long transferFbId;
    public static final C58942lE A03 = ECF.A0z("requestFbId", (byte) 10, 1);
    public static final C58942lE A04 = ECK.A0v("timestampMs", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("newStatus", (byte) 8, 3);
    public static final C58942lE A05 = ECH.A0X("transferFbId", (byte) 10);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A01 = AbstractC56226RyZ.A0a();

    public static void A00(C59231TkZ c59231TkZ) {
        if (c59231TkZ.requestFbId == null) {
            throw FEj.A02(c59231TkZ, "Required field 'requestFbId' was not present! Struct: ");
        }
        if (c59231TkZ.timestampMs == null) {
            throw FEj.A02(c59231TkZ, "Required field 'timestampMs' was not present! Struct: ");
        }
        if (c59231TkZ.newStatus == null) {
            throw FEj.A02(c59231TkZ, "Required field 'newStatus' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.requestFbId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.requestFbId);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.newStatus != null) {
            abstractC30253EFc.A0y(A02);
            MLI mli = this.newStatus;
            abstractC30253EFc.A0w(mli == null ? 0 : mli.value);
        }
        if (this.transferFbId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.transferFbId);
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
                if (obj instanceof C59231TkZ) {
                    C59231TkZ c59231TkZ = (C59231TkZ) obj;
                    Long l = this.requestFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59231TkZ.requestFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.timestampMs;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59231TkZ.timestampMs;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            MLI mli = this.newStatus;
                            boolean zA1S3 = AnonymousClass001.A1S(mli);
                            MLI mli2 = c59231TkZ.newStatus;
                            if (GTE.A06(mli, mli2, zA1S3, AnonymousClass001.A1S(mli2))) {
                                Long l5 = this.transferFbId;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c59231TkZ.transferFbId;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Long l7 = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = c59231TkZ.irisSeqId;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        List list = this.irisTags;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c59231TkZ.irisTags;
                                        if (!GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                        }
                                    }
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
        return Arrays.deepHashCode(new Object[]{this.requestFbId, this.timestampMs, this.newStatus, this.transferFbId, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
