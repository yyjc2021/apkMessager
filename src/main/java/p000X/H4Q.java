package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4Q implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("participantFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("subscribeActorFbid", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("subscribeSource", (byte) 8, 3);
    public static final C58942lE A03 = ECH.A0X("subscribeTime", (byte) 10);
    public Long participantFbId;
    public Long subscribeActorFbid;
    public FP6 subscribeSource;
    public Long subscribeTime;

    public static void A00(H4Q h4q) {
        if (h4q.participantFbId == null) {
            throw FEj.A02(h4q, "Required field 'participantFbId' was not present! Struct: ");
        }
        if (h4q.subscribeActorFbid == null) {
            throw FEj.A02(h4q, "Required field 'subscribeActorFbid' was not present! Struct: ");
        }
        if (h4q.subscribeSource == null) {
            throw FEj.A02(h4q, "Required field 'subscribeSource' was not present! Struct: ");
        }
        if (h4q.subscribeTime == null) {
            throw FEj.A02(h4q, "Required field 'subscribeTime' was not present! Struct: ");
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
        if (this.participantFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.participantFbId);
        }
        if (this.subscribeActorFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.subscribeActorFbid);
        }
        if (this.subscribeSource != null) {
            abstractC30253EFc.A0y(A02);
            FP6 fp6 = this.subscribeSource;
            abstractC30253EFc.A0w(fp6 == null ? 0 : fp6.value);
        }
        if (this.subscribeTime != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.subscribeTime);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4Q) {
                    H4Q h4q = (H4Q) obj;
                    Long l = this.participantFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4q.participantFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.subscribeActorFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h4q.subscribeActorFbid;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            FP6 fp6 = this.subscribeSource;
                            boolean zA1S3 = AnonymousClass001.A1S(fp6);
                            FP6 fp62 = h4q.subscribeSource;
                            if (GTE.A06(fp6, fp62, zA1S3, AnonymousClass001.A1S(fp62))) {
                                Long l5 = this.subscribeTime;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = h4q.subscribeTime;
                                if (!GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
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
        return ECK.A07(this.participantFbId, this.subscribeActorFbid, this.subscribeSource, this.subscribeTime);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
