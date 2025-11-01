package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3P implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public byte[] payload;
    public FPY priority;
    public Integer randomNonce;
    public Map requestContext;
    public Long timestamp;
    public Long tqSeqId;
    public Integer type;
    public static final C58942lE A04 = ECF.A0z("payload", (byte) 11, 1);
    public static final C58942lE A08 = ECF.A0z("timestamp", (byte) 10, 2);
    public static final C58942lE A0A = ECF.A0z("type", (byte) 8, 3);
    public static final C58942lE A05 = ECH.A0X("priority", (byte) 8);
    public static final C58942lE A00 = ECH.A0Y("actorFbid", (byte) 10);
    public static final C58942lE A01 = ECK.A0q();
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A07 = ECK.A0r();
    public static final C58942lE A06 = ECK.A0s();
    public static final C58942lE A02 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A03 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.payload == null) {
            throw FEj.A02(this, "Required field 'payload' was not present! Struct: ");
        }
        if (this.type == null) {
            throw FEj.A02(this, "Required field 'type' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.payload != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A15(this.payload);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.type);
        }
        if (this.priority != null) {
            abstractC30253EFc.A0y(A05);
            FPY fpy = this.priority;
            abstractC30253EFc.A0w(fpy == null ? 0 : fpy.value);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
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
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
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
                if (obj instanceof H3P) {
                    H3P h3p = (H3P) obj;
                    byte[] bArr = this.payload;
                    boolean zA1S = AnonymousClass001.A1S(bArr);
                    byte[] bArr2 = h3p.payload;
                    if (!(AnonymousClass001.A1S(bArr2) ^ zA1S) && (!zA1S || Arrays.equals(bArr, bArr2))) {
                        Long l = this.timestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h3p.timestamp;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Integer num = this.type;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = h3p.type;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                FPY fpy = this.priority;
                                boolean zA1S4 = AnonymousClass001.A1S(fpy);
                                FPY fpy2 = h3p.priority;
                                if (GTE.A06(fpy, fpy2, zA1S4, AnonymousClass001.A1S(fpy2))) {
                                    Long l3 = this.actorFbid;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h3p.actorFbid;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h3p.irisSeqId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = h3p.tqSeqId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = h3p.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num3 = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num3);
                                                    Integer num4 = h3p.randomNonce;
                                                    if (GTE.A0A(num3, num4, zA1S9, AnonymousClass001.A1S(num4))) {
                                                        List list = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = h3p.irisTags;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h3p.metaTags;
                                                            if (!GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
                                                                return false;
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
        return Arrays.deepHashCode(new Object[]{this.payload, this.timestamp, this.type, this.priority, this.actorFbid, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
