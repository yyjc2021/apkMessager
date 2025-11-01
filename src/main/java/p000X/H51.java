package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H51 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public List participants;
    public String pollMessageId;
    public Long pollMessageSenderId;
    public Integer randomNonce;
    public Map requestContext;
    public Boolean shouldLogPollVote;
    public Boolean shouldNotLogPollVote;
    public Long tqSeqId;
    public List voteOptionIds;
    public static final C58942lE A05 = ECF.A0z("pollMessageId", (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z("messageMetadata", (byte) 12, 2);
    public static final C58942lE A0C = ECF.A0z("voteOptionIds", (byte) 15, 3);
    public static final C58942lE A06 = ECF.A0z("pollMessageSenderId", (byte) 10, 4);
    public static final C58942lE A09 = ECH.A0Y("shouldLogPollVote", (byte) 2);
    public static final C58942lE A0A = ECH.A0Z("shouldNotLogPollVote", (byte) 2);
    public static final C58942lE A00 = ECK.A0q();
    public static final C58942lE A0B = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A04 = ECK.A0i();
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    public static void A00(H51 h51) {
        if (h51.pollMessageId == null) {
            throw FEj.A02(h51, "Required field 'pollMessageId' was not present! Struct: ");
        }
        if (h51.messageMetadata == null) {
            throw FEj.A02(h51, "Required field 'messageMetadata' was not present! Struct: ");
        }
        if (h51.voteOptionIds == null) {
            throw FEj.A02(h51, "Required field 'voteOptionIds' was not present! Struct: ");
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
        if (this.pollMessageId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.pollMessageId);
        }
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.voteOptionIds != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.voteOptionIds, (byte) 10);
            Iterator it = this.voteOptionIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.pollMessageSenderId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.pollMessageSenderId);
        }
        if (this.shouldLogPollVote != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldLogPollVote);
        }
        if (this.shouldNotLogPollVote != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldNotLogPollVote);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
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
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.participants, (byte) 10);
            Iterator it2 = this.participants.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H51) {
                    H51 h51 = (H51) obj;
                    String str = this.pollMessageId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h51.pollMessageId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        H5E h5e = this.messageMetadata;
                        boolean zA1S2 = AnonymousClass001.A1S(h5e);
                        H5E h5e2 = h51.messageMetadata;
                        if (GTE.A05(h5e, h5e2, zA1S2, AnonymousClass001.A1S(h5e2))) {
                            List list = this.voteOptionIds;
                            boolean zA1S3 = AnonymousClass001.A1S(list);
                            List list2 = h51.voteOptionIds;
                            if (GTE.A0E(list, list2, zA1S3, AnonymousClass001.A1S(list2))) {
                                Long l = this.pollMessageSenderId;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h51.pollMessageSenderId;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Boolean bool = this.shouldLogPollVote;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool);
                                    Boolean bool2 = h51.shouldLogPollVote;
                                    if (GTE.A07(bool, bool2, zA1S5, AnonymousClass001.A1S(bool2))) {
                                        Boolean bool3 = this.shouldNotLogPollVote;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool3);
                                        Boolean bool4 = h51.shouldNotLogPollVote;
                                        if (GTE.A07(bool3, bool4, zA1S6, AnonymousClass001.A1S(bool4))) {
                                            Long l3 = this.irisSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h51.irisSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Long l5 = this.tqSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = h51.tqSeqId;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Map map = this.requestContext;
                                                    boolean zA1S9 = AnonymousClass001.A1S(map);
                                                    Map map2 = h51.requestContext;
                                                    if (GTE.A0G(map, map2, zA1S9, AnonymousClass001.A1S(map2))) {
                                                        Integer num = this.randomNonce;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = h51.randomNonce;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            List list3 = this.participants;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h51.participants;
                                                            if (GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
                                                                List list5 = this.irisTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list5);
                                                                List list6 = h51.irisTags;
                                                                if (GTE.A0E(list5, list6, zA1S12, AnonymousClass001.A1S(list6))) {
                                                                    List list7 = this.metaTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list7);
                                                                    List list8 = h51.metaTags;
                                                                    if (!GTE.A0E(list7, list8, zA1S13, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.pollMessageId, this.messageMetadata, this.voteOptionIds, this.pollMessageSenderId, this.shouldLogPollVote, this.shouldNotLogPollVote, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
