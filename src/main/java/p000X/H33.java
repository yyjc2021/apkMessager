package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H33 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public H5C newMessage;
    public Integer randomNonce;
    public String replacedMessageId;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A03 = ECF.A0z("newMessage", (byte) 12, 1);
    public static final C58942lE A05 = ECF.A0z("replacedMessageId", (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A07 = ECK.A0m();
    public static final C58942lE A06 = ECK.A0r();
    public static final C58942lE A04 = ECK.A0n();
    public static final C58942lE A01 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A02 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.newMessage == null) {
            throw FEj.A02(this, "Required field 'newMessage' was not present! Struct: ");
        }
        if (this.replacedMessageId == null) {
            throw FEj.A02(this, "Required field 'replacedMessageId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.newMessage != null) {
            abstractC30253EFc.A0y(A03);
            this.newMessage.DM3(abstractC30253EFc);
        }
        if (this.replacedMessageId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.replacedMessageId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H33) {
                    H33 h33 = (H33) obj;
                    H5C h5c = this.newMessage;
                    boolean zA1S = AnonymousClass001.A1S(h5c);
                    H5C h5c2 = h33.newMessage;
                    if (GTE.A05(h5c, h5c2, zA1S, AnonymousClass001.A1S(h5c2))) {
                        String str = this.replacedMessageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h33.replacedMessageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h33.irisSeqId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.tqSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h33.tqSeqId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Map map = this.requestContext;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = h33.requestContext;
                                    if (GTE.A0G(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        Integer num = this.randomNonce;
                                        boolean zA1S6 = AnonymousClass001.A1S(num);
                                        Integer num2 = h33.randomNonce;
                                        if (GTE.A0A(num, num2, zA1S6, AnonymousClass001.A1S(num2))) {
                                            List list = this.irisTags;
                                            boolean zA1S7 = AnonymousClass001.A1S(list);
                                            List list2 = h33.irisTags;
                                            if (GTE.A0E(list, list2, zA1S7, AnonymousClass001.A1S(list2))) {
                                                List list3 = this.metaTags;
                                                boolean zA1S8 = AnonymousClass001.A1S(list3);
                                                List list4 = h33.metaTags;
                                                if (!GTE.A0E(list3, list4, zA1S8, AnonymousClass001.A1S(list4))) {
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
        return Arrays.deepHashCode(new Object[]{this.newMessage, this.replacedMessageId, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
