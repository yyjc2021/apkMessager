package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H55 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public List participants;
    public Integer randomNonce;
    public String reactedToMessageId;
    public String reactionLogMessageId;
    public Map requestContext;
    public C35827H3r threadKey;
    public Long timestamp;
    public Long tqSeqId;
    public static final C58942lE A0B = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A08 = ECF.A0z("reactedToMessageId", (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 3);
    public static final C58942lE A09 = ECH.A0X("reactionLogMessageId", (byte) 11);
    public static final C58942lE A04 = ECH.A0Y("nonPersistedData", (byte) 12);
    public static final C58942lE A0C = ECH.A0Z("timestamp", (byte) 10);
    public static final C58942lE A05 = ECH.A0a("offlineThreadingId", (byte) 11);
    public static final C58942lE A01 = ECK.A0q();
    public static final C58942lE A0D = ECK.A0m();
    public static final C58942lE A0A = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A06 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A02 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    public static void A00(H55 h55) {
        if (h55.threadKey == null) {
            throw FEj.A00(h55);
        }
        if (h55.reactedToMessageId == null) {
            throw FEj.A02(h55, "Required field 'reactedToMessageId' was not present! Struct: ");
        }
        if (h55.actorFbId == null) {
            throw FEj.A02(h55, "Required field 'actorFbId' was not present! Struct: ");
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0B);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.reactedToMessageId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.reactedToMessageId);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.reactionLogMessageId != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.reactionLogMessageId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A04);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H55) {
                    H55 h55 = (H55) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h55.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.reactedToMessageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h55.reactedToMessageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.actorFbId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h55.actorFbId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                String str3 = this.reactionLogMessageId;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h55.reactionLogMessageId;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    C35823H3n c35823H3n = this.nonPersistedData;
                                    boolean zA1S5 = AnonymousClass001.A1S(c35823H3n);
                                    C35823H3n c35823H3n2 = h55.nonPersistedData;
                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S5, AnonymousClass001.A1S(c35823H3n2))) {
                                        Long l3 = this.timestamp;
                                        boolean zA1S6 = AnonymousClass001.A1S(l3);
                                        Long l4 = h55.timestamp;
                                        if (GTE.A0B(l3, l4, zA1S6, AnonymousClass001.A1S(l4))) {
                                            String str5 = this.offlineThreadingId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str5);
                                            String str6 = h55.offlineThreadingId;
                                            if (GTE.A0D(str5, str6, zA1S7, AnonymousClass001.A1S(str6))) {
                                                Long l5 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = h55.irisSeqId;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Long l7 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l7);
                                                    Long l8 = h55.tqSeqId;
                                                    if (GTE.A0B(l7, l8, zA1S9, AnonymousClass001.A1S(l8))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = h55.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = h55.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list = this.participants;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list);
                                                                List list2 = h55.participants;
                                                                if (GTE.A0E(list, list2, zA1S12, AnonymousClass001.A1S(list2))) {
                                                                    List list3 = this.irisTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list3);
                                                                    List list4 = h55.irisTags;
                                                                    if (GTE.A0E(list3, list4, zA1S13, AnonymousClass001.A1S(list4))) {
                                                                        List list5 = this.metaTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list5);
                                                                        List list6 = h55.metaTags;
                                                                        if (!GTE.A0E(list5, list6, zA1S14, AnonymousClass001.A1S(list6))) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.reactedToMessageId, this.actorFbId, this.reactionLogMessageId, this.nonPersistedData, this.timestamp, this.offlineThreadingId, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
