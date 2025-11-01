package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H58 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public String previousReactionLogMessageId;
    public Integer randomNonce;
    public String reactedToMessageId;
    public Long reactedToMessageSenderId;
    public String reaction;
    public Long reactionTimestampMs;
    public Map requestContext;
    public Boolean shouldLogReaction;
    public Long superReactType;
    public Long tqSeqId;
    public static final C58942lE A07 = ECF.A0z("reactedToMessageId", (byte) 11, 1);
    public static final C58942lE A09 = ECF.A0z("reaction", (byte) 11, 2);
    public static final C58942lE A05 = ECK.A0w("previousReactionLogMessageId", (byte) 11);
    public static final C58942lE A0C = ECH.A0X("shouldLogReaction", (byte) 2);
    public static final C58942lE A02 = ECF.A0z("messageMetadata", (byte) 12, 5);
    public static final C58942lE A08 = ECF.A0z("reactedToMessageSenderId", (byte) 10, 6);
    public static final C58942lE A0D = ECH.A0a("superReactType", (byte) 10);
    public static final C58942lE A0A = ECF.A0z("reactionTimestampMs", (byte) 10, 8);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A0E = ECK.A0m();
    public static final C58942lE A0B = ECK.A0r();
    public static final C58942lE A06 = ECK.A0s();
    public static final C58942lE A04 = ECF.A0z("participants", (byte) 15, 1014);
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    public static void A00(H58 h58) {
        if (h58.reactedToMessageId == null) {
            throw FEj.A02(h58, "Required field 'reactedToMessageId' was not present! Struct: ");
        }
        if (h58.reaction == null) {
            throw FEj.A02(h58, "Required field 'reaction' was not present! Struct: ");
        }
        if (h58.shouldLogReaction == null) {
            throw FEj.A02(h58, "Required field 'shouldLogReaction' was not present! Struct: ");
        }
        if (h58.messageMetadata == null) {
            throw FEj.A02(h58, "Required field 'messageMetadata' was not present! Struct: ");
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
        if (this.reactedToMessageId != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.reactedToMessageId);
        }
        if (this.reaction != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.reaction);
        }
        if (this.previousReactionLogMessageId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.previousReactionLogMessageId);
        }
        if (this.shouldLogReaction != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldLogReaction);
        }
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.reactedToMessageSenderId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.reactedToMessageSenderId);
        }
        if (this.superReactType != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.superReactType);
        }
        if (this.reactionTimestampMs != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.reactionTimestampMs);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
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
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H58) {
                    H58 h58 = (H58) obj;
                    String str = this.reactedToMessageId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h58.reactedToMessageId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.reaction;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h58.reaction;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.previousReactionLogMessageId;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h58.previousReactionLogMessageId;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                Boolean bool = this.shouldLogReaction;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = h58.shouldLogReaction;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    H5E h5e = this.messageMetadata;
                                    boolean zA1S5 = AnonymousClass001.A1S(h5e);
                                    H5E h5e2 = h58.messageMetadata;
                                    if (GTE.A05(h5e, h5e2, zA1S5, AnonymousClass001.A1S(h5e2))) {
                                        Long l = this.reactedToMessageSenderId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h58.reactedToMessageSenderId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.superReactType;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h58.superReactType;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Long l5 = this.reactionTimestampMs;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = h58.reactionTimestampMs;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Long l7 = this.irisSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l7);
                                                    Long l8 = h58.irisSeqId;
                                                    if (GTE.A0B(l7, l8, zA1S9, AnonymousClass001.A1S(l8))) {
                                                        Long l9 = this.tqSeqId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l9);
                                                        Long l10 = h58.tqSeqId;
                                                        if (GTE.A0B(l9, l10, zA1S10, AnonymousClass001.A1S(l10))) {
                                                            Map map = this.requestContext;
                                                            boolean zA1S11 = AnonymousClass001.A1S(map);
                                                            Map map2 = h58.requestContext;
                                                            if (GTE.A0G(map, map2, zA1S11, AnonymousClass001.A1S(map2))) {
                                                                Integer num = this.randomNonce;
                                                                boolean zA1S12 = AnonymousClass001.A1S(num);
                                                                Integer num2 = h58.randomNonce;
                                                                if (GTE.A0A(num, num2, zA1S12, AnonymousClass001.A1S(num2))) {
                                                                    List list = this.participants;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list);
                                                                    List list2 = h58.participants;
                                                                    if (GTE.A0E(list, list2, zA1S13, AnonymousClass001.A1S(list2))) {
                                                                        List list3 = this.irisTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list3);
                                                                        List list4 = h58.irisTags;
                                                                        if (GTE.A0E(list3, list4, zA1S14, AnonymousClass001.A1S(list4))) {
                                                                            List list5 = this.metaTags;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(list5);
                                                                            List list6 = h58.metaTags;
                                                                            if (!GTE.A0E(list5, list6, zA1S15, AnonymousClass001.A1S(list6))) {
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
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.reactedToMessageId, this.reaction, this.previousReactionLogMessageId, this.shouldLogReaction, this.messageMetadata, this.reactedToMessageSenderId, this.superReactType, this.reactionTimestampMs, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
