package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59220TkO implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public SYL newReceiverStatus;
    public SYN newSenderStatus;
    public SYK newStatus;
    public Long timestampMs;
    public Long transferFbId;
    public static final C58942lE A06 = ECF.A0z("transferFbId", (byte) 10, 1);
    public static final C58942lE A05 = ECK.A0v("timestampMs", (byte) 10);
    public static final C58942lE A04 = ECF.A0z("newStatus", (byte) 8, 3);
    public static final C58942lE A03 = ECH.A0X("newSenderStatus", (byte) 8);
    public static final C58942lE A02 = ECH.A0Y("newReceiverStatus", (byte) 8);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A01 = AbstractC56226RyZ.A0a();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.transferFbId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.transferFbId);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.newStatus != null) {
            abstractC30253EFc.A0y(A04);
            SYK syk = this.newStatus;
            abstractC30253EFc.A0w(syk == null ? 0 : syk.value);
        }
        if (this.newSenderStatus != null) {
            abstractC30253EFc.A0y(A03);
            SYN syn = this.newSenderStatus;
            abstractC30253EFc.A0w(syn == null ? 0 : syn.value);
        }
        if (this.newReceiverStatus != null) {
            abstractC30253EFc.A0y(A02);
            SYL syl = this.newReceiverStatus;
            abstractC30253EFc.A0w(syl != null ? syl.value : 0);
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
                if (obj instanceof C59220TkO) {
                    C59220TkO c59220TkO = (C59220TkO) obj;
                    Long l = this.transferFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59220TkO.transferFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.timestampMs;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c59220TkO.timestampMs;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            SYK syk = this.newStatus;
                            boolean zA1S3 = AnonymousClass001.A1S(syk);
                            SYK syk2 = c59220TkO.newStatus;
                            if (GTE.A06(syk, syk2, zA1S3, AnonymousClass001.A1S(syk2))) {
                                SYN syn = this.newSenderStatus;
                                boolean zA1S4 = AnonymousClass001.A1S(syn);
                                SYN syn2 = c59220TkO.newSenderStatus;
                                if (GTE.A06(syn, syn2, zA1S4, AnonymousClass001.A1S(syn2))) {
                                    SYL syl = this.newReceiverStatus;
                                    boolean zA1S5 = AnonymousClass001.A1S(syl);
                                    SYL syl2 = c59220TkO.newReceiverStatus;
                                    if (GTE.A06(syl, syl2, zA1S5, AnonymousClass001.A1S(syl2))) {
                                        Long l5 = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c59220TkO.irisSeqId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            List list = this.irisTags;
                                            boolean zA1S7 = AnonymousClass001.A1S(list);
                                            List list2 = c59220TkO.irisTags;
                                            if (!GTE.A0E(list, list2, zA1S7, AnonymousClass001.A1S(list2))) {
                                            }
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
        return Arrays.deepHashCode(new Object[]{this.transferFbId, this.timestampMs, this.newStatus, this.newSenderStatus, this.newReceiverStatus, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
