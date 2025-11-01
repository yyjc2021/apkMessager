package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H54 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestamp;
    public Long actorFbid;
    public Long irisSeqId;
    public List irisTags;
    public String messageID;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public Boolean requiresFanout;
    public List tagsToAdd;
    public List tagsToDelete;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public static final C58942lE A08 = ECF.A0z("requiresFanout", (byte) 2, 1);
    public static final C58942lE A0B = ECF.A0z("threadKey", (byte) 12, 2);
    public static final C58942lE A04 = ECF.A0z("messageID", (byte) 11, 3);
    public static final C58942lE A01 = ECF.A0z("actorFbid", (byte) 10, 4);
    public static final C58942lE A00 = ECH.A0Y("actionTimestamp", (byte) 10);
    public static final C58942lE A09 = ECF.A0z("tagsToAdd", (byte) 15, 6);
    public static final C58942lE A0A = ECH.A0a("tagsToDelete", (byte) 15);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0C = ECK.A0m();
    public static final C58942lE A07 = ECK.A0r();
    public static final C58942lE A06 = ECK.A0n();
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A05 = ECK.A0p();

    public static void A00(H54 h54) {
        if (h54.requiresFanout == null) {
            throw FEj.A02(h54, "Required field 'requiresFanout' was not present! Struct: ");
        }
        if (h54.threadKey == null) {
            throw FEj.A00(h54);
        }
        if (h54.messageID == null) {
            throw FEj.A02(h54, "Required field 'messageID' was not present! Struct: ");
        }
        if (h54.actorFbid == null) {
            throw FEj.A02(h54, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (h54.actionTimestamp == null) {
            throw FEj.A02(h54, "Required field 'actionTimestamp' was not present! Struct: ");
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
        if (this.requiresFanout != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.requiresFanout);
        }
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0B);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageID != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.messageID);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.actionTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionTimestamp);
        }
        if (this.tagsToAdd != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.tagsToAdd, (byte) 11);
            Iterator it = this.tagsToAdd.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.tagsToDelete != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.tagsToDelete, (byte) 11);
            Iterator it2 = this.tagsToDelete.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A07);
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
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H54) {
                    H54 h54 = (H54) obj;
                    Boolean bool = this.requiresFanout;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = h54.requiresFanout;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        C35827H3r c35827H3r = this.threadKey;
                        boolean zA1S2 = AnonymousClass001.A1S(c35827H3r);
                        C35827H3r c35827H3r2 = h54.threadKey;
                        if (GTE.A05(c35827H3r, c35827H3r2, zA1S2, AnonymousClass001.A1S(c35827H3r2))) {
                            String str = this.messageID;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h54.messageID;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                Long l = this.actorFbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h54.actorFbid;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.actionTimestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h54.actionTimestamp;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        List list = this.tagsToAdd;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = h54.tagsToAdd;
                                        if (GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                            List list3 = this.tagsToDelete;
                                            boolean zA1S7 = AnonymousClass001.A1S(list3);
                                            List list4 = h54.tagsToDelete;
                                            if (GTE.A0E(list3, list4, zA1S7, AnonymousClass001.A1S(list4))) {
                                                Long l5 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = h54.irisSeqId;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Long l7 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l7);
                                                    Long l8 = h54.tqSeqId;
                                                    if (GTE.A0B(l7, l8, zA1S9, AnonymousClass001.A1S(l8))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = h54.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = h54.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list5 = this.irisTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list5);
                                                                List list6 = h54.irisTags;
                                                                if (GTE.A0E(list5, list6, zA1S12, AnonymousClass001.A1S(list6))) {
                                                                    List list7 = this.metaTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list7);
                                                                    List list8 = h54.metaTags;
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
        return Arrays.deepHashCode(new Object[]{this.requiresFanout, this.threadKey, this.messageID, this.actorFbid, this.actionTimestamp, this.tagsToAdd, this.tagsToDelete, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
