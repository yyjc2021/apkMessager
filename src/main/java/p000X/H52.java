package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H52 implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC32539FOp actionType;
    public Long actorFbId;
    public String amendedMessageId;
    public Long amendedMessageSenderId;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public FEn mutation;
    public Integer randomNonce;
    public Map requestContext;
    public C35827H3r threadKey;
    public Long timestamp;
    public Long tqSeqId;
    public static final C58942lE A0A = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("amendedMessageId", (byte) 11, 2);
    public static final C58942lE A0B = ECF.A0z("timestamp", (byte) 10, 3);
    public static final C58942lE A01 = ECH.A0X("actorFbId", (byte) 10);
    public static final C58942lE A07 = ECH.A0Y("mutation", (byte) 12);
    public static final C58942lE A03 = ECH.A0Z("amendedMessageSenderId", (byte) 10);
    public static final C58942lE A04 = ECK.A0q();
    public static final C58942lE A0C = ECK.A0m();
    public static final C58942lE A09 = ECK.A0r();
    public static final C58942lE A08 = ECF.A0z("randomNonce", (byte) 8, 1013);
    public static final C58942lE A05 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A06 = ECK.A0p();
    public static final C58942lE A00 = ECF.A0z("actionType", (byte) 8, 1018);

    public static void A00(H52 h52) {
        if (h52.threadKey == null) {
            throw FEj.A00(h52);
        }
        if (h52.amendedMessageId == null) {
            throw FEj.A02(h52, "Required field 'amendedMessageId' was not present! Struct: ");
        }
        if (h52.timestamp == null) {
            throw FEj.A02(h52, "Required field 'timestamp' was not present! Struct: ");
        }
        if (h52.actorFbId == null) {
            throw FEj.A02(h52, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (h52.mutation == null) {
            throw FEj.A02(h52, "Required field 'mutation' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A0A);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.amendedMessageId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.amendedMessageId);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.mutation != null) {
            abstractC30253EFc.A0y(A07);
            this.mutation.DM3(abstractC30253EFc);
        }
        if (this.amendedMessageSenderId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.amendedMessageSenderId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        if (this.actionType != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32539FOp enumC32539FOp = this.actionType;
            abstractC30253EFc.A0w(enumC32539FOp == null ? 0 : enumC32539FOp.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H52) {
                    H52 h52 = (H52) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h52.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.amendedMessageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h52.amendedMessageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h52.timestamp;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.actorFbId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h52.actorFbId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    FEn fEn = this.mutation;
                                    boolean zA1S5 = AnonymousClass001.A1S(fEn);
                                    FEn fEn2 = h52.mutation;
                                    if (GTE.A05(fEn, fEn2, zA1S5, AnonymousClass001.A1S(fEn2))) {
                                        Long l5 = this.amendedMessageSenderId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h52.amendedMessageSenderId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.irisSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = h52.irisSeqId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                Long l9 = this.tqSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l9);
                                                Long l10 = h52.tqSeqId;
                                                if (GTE.A0B(l9, l10, zA1S8, AnonymousClass001.A1S(l10))) {
                                                    Map map = this.requestContext;
                                                    boolean zA1S9 = AnonymousClass001.A1S(map);
                                                    Map map2 = h52.requestContext;
                                                    if (GTE.A0G(map, map2, zA1S9, AnonymousClass001.A1S(map2))) {
                                                        Integer num = this.randomNonce;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = h52.randomNonce;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            List list = this.irisTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list);
                                                            List list2 = h52.irisTags;
                                                            if (GTE.A0E(list, list2, zA1S11, AnonymousClass001.A1S(list2))) {
                                                                List list3 = this.metaTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list3);
                                                                List list4 = h52.metaTags;
                                                                if (GTE.A0E(list3, list4, zA1S12, AnonymousClass001.A1S(list4))) {
                                                                    EnumC32539FOp enumC32539FOp = this.actionType;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(enumC32539FOp);
                                                                    EnumC32539FOp enumC32539FOp2 = h52.actionType;
                                                                    if (!GTE.A06(enumC32539FOp, enumC32539FOp2, zA1S13, AnonymousClass001.A1S(enumC32539FOp2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.amendedMessageId, this.timestamp, this.actorFbId, this.mutation, this.amendedMessageSenderId, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags, this.actionType});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
