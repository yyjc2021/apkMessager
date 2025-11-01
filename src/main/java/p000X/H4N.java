package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class H4N implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public Boolean isLastMissedCallVideo;
    public Set lastMissedCallParticipantIDs;
    public Long lastMissedCallTimestamp;
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0u("isLastMissedCallVideo");
    public static final C58942lE A03 = ECK.A0w("lastMissedCallTimestamp", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("lastMissedCallParticipantIDs", (byte) 14, 4);

    public static void A00(H4N h4n) {
        if (h4n.actorFbId == null) {
            throw FEj.A02(h4n, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (h4n.isLastMissedCallVideo == null) {
            throw FEj.A02(h4n, "Required field 'isLastMissedCallVideo' was not present! Struct: ");
        }
        if (h4n.lastMissedCallTimestamp == null) {
            throw FEj.A02(h4n, "Required field 'lastMissedCallTimestamp' was not present! Struct: ");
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
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.isLastMissedCallVideo != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isLastMissedCallVideo);
        }
        if (this.lastMissedCallTimestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.lastMissedCallTimestamp);
        }
        if (this.lastMissedCallParticipantIDs != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A11(new C8NL(this.lastMissedCallParticipantIDs.size(), (byte) 10));
            Iterator it = this.lastMissedCallParticipantIDs.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4N) {
                    H4N h4n = (H4N) obj;
                    Long l = this.actorFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4n.actorFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.isLastMissedCallVideo;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h4n.isLastMissedCallVideo;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l3 = this.lastMissedCallTimestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = h4n.lastMissedCallTimestamp;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Set set = this.lastMissedCallParticipantIDs;
                                boolean zA1S4 = AnonymousClass001.A1S(set);
                                Set set2 = h4n.lastMissedCallParticipantIDs;
                                if (!GTE.A0H(set, set2, zA1S4, AnonymousClass001.A1S(set2))) {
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
        return ECK.A07(this.actorFbId, this.isLastMissedCallVideo, this.lastMissedCallTimestamp, this.lastMissedCallParticipantIDs);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
