package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3J implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public List metaTags;
    public String name;
    public List participants;
    public Integer randomNonce;
    public List recipientFbIds;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A02 = ECK.A0t();
    public static final C58942lE A04 = ECF.A0z("name", (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A07 = ECF.A0z("recipientFbIds", (byte) 15, 1001);
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A06 = ECK.A0n();
    public static final C58942lE A05 = ECK.A0i();
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageMetadata == null) {
            throw FEj.A01(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A02);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.name);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.recipientFbIds != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.recipientFbIds, (byte) 10);
            Iterator it = this.recipientFbIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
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
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A05);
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
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3J) {
                    H3J h3j = (H3J) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h3j.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        String str = this.name;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h3j.name;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h3j.irisSeqId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.tqSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h3j.tqSeqId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    List list = this.recipientFbIds;
                                    boolean zA1S5 = AnonymousClass001.A1S(list);
                                    List list2 = h3j.recipientFbIds;
                                    if (GTE.A0E(list, list2, zA1S5, AnonymousClass001.A1S(list2))) {
                                        Map map = this.requestContext;
                                        boolean zA1S6 = AnonymousClass001.A1S(map);
                                        Map map2 = h3j.requestContext;
                                        if (GTE.A0G(map, map2, zA1S6, AnonymousClass001.A1S(map2))) {
                                            Integer num = this.randomNonce;
                                            boolean zA1S7 = AnonymousClass001.A1S(num);
                                            Integer num2 = h3j.randomNonce;
                                            if (GTE.A0A(num, num2, zA1S7, AnonymousClass001.A1S(num2))) {
                                                List list3 = this.participants;
                                                boolean zA1S8 = AnonymousClass001.A1S(list3);
                                                List list4 = h3j.participants;
                                                if (GTE.A0E(list3, list4, zA1S8, AnonymousClass001.A1S(list4))) {
                                                    List list5 = this.irisTags;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list5);
                                                    List list6 = h3j.irisTags;
                                                    if (GTE.A0E(list5, list6, zA1S9, AnonymousClass001.A1S(list6))) {
                                                        List list7 = this.metaTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list7);
                                                        List list8 = h3j.metaTags;
                                                        if (!GTE.A0E(list7, list8, zA1S10, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.name, this.irisSeqId, this.tqSeqId, this.recipientFbIds, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
