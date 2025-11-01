package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H4x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35859H4x implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestamp;
    public Long actorFbId;
    public Long irisSeqId;
    public List irisTags;
    public String messageId;
    public List metaTags;
    public FEn mutation;
    public Integer randomNonce;
    public Map requestContext;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public static final C58942lE A09 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A04 = ECK.A0k();
    public static final C58942lE A06 = ECK.A0w("mutation", (byte) 12);
    public static final C58942lE A01 = ECF.A0z("actorFbId", (byte) 10, 4);
    public static final C58942lE A00 = ECH.A0Y("actionTimestamp", (byte) 10);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A03 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A05 = ECK.A0p();

    public static void A00(C35859H4x c35859H4x) {
        if (c35859H4x.threadKey == null) {
            throw FEj.A00(c35859H4x);
        }
        if (c35859H4x.messageId == null) {
            throw FEj.A02(c35859H4x, "Required field 'messageId' was not present! Struct: ");
        }
        if (c35859H4x.mutation == null) {
            throw FEj.A02(c35859H4x, "Required field 'mutation' was not present! Struct: ");
        }
        if (c35859H4x.actorFbId == null) {
            throw FEj.A02(c35859H4x, "Required field 'actorFbId' was not present! Struct: ");
        }
        if (c35859H4x.actionTimestamp == null) {
            throw FEj.A02(c35859H4x, "Required field 'actionTimestamp' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A09);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.mutation != null) {
            abstractC30253EFc.A0y(A06);
            this.mutation.DM3(abstractC30253EFc);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.actionTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionTimestamp);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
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
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35859H4x) {
                    C35859H4x c35859H4x = (C35859H4x) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35859H4x.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35859H4x.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            FEn fEn = this.mutation;
                            boolean zA1S3 = AnonymousClass001.A1S(fEn);
                            FEn fEn2 = c35859H4x.mutation;
                            if (GTE.A05(fEn, fEn2, zA1S3, AnonymousClass001.A1S(fEn2))) {
                                Long l = this.actorFbId;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c35859H4x.actorFbId;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.actionTimestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35859H4x.actionTimestamp;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c35859H4x.irisSeqId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = c35859H4x.tqSeqId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = c35859H4x.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num);
                                                    Integer num2 = c35859H4x.randomNonce;
                                                    if (GTE.A0A(num, num2, zA1S9, AnonymousClass001.A1S(num2))) {
                                                        List list = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = c35859H4x.irisTags;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = c35859H4x.metaTags;
                                                            if (!GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageId, this.mutation, this.actorFbId, this.actionTimestamp, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
