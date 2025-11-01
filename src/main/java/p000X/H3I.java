package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3I implements InterfaceC36431HSl, Serializable, Cloneable {
    public H4S botThreadInfo;
    public Long checkpointSeqId;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public C35827H3r threadKey;
    public byte[] threadMetadataBlob;
    public Long tqSeqId;
    public static final C58942lE A07 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("checkpointSeqId", (byte) 10, 2);
    public static final C58942lE A08 = ECF.A0z("threadMetadataBlob", (byte) 11, 3);
    public static final C58942lE A00 = ECH.A0X("botThreadInfo", (byte) 12);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A09 = ECK.A0m();
    public static final C58942lE A06 = ECK.A0r();
    public static final C58942lE A05 = ECK.A0n();
    public static final C58942lE A03 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A04 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A07);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.checkpointSeqId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.checkpointSeqId);
        }
        if (this.threadMetadataBlob != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A15(this.threadMetadataBlob);
        }
        if (this.botThreadInfo != null) {
            abstractC30253EFc.A0y(A00);
            this.botThreadInfo.DM3(abstractC30253EFc);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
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
            abstractC30253EFc.A0y(A05);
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
            abstractC30253EFc.A0y(A04);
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
                if (obj instanceof H3I) {
                    H3I h3i = (H3I) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h3i.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.checkpointSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h3i.checkpointSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            byte[] bArr = this.threadMetadataBlob;
                            boolean zA1S3 = AnonymousClass001.A1S(bArr);
                            byte[] bArr2 = h3i.threadMetadataBlob;
                            if (!(AnonymousClass001.A1S(bArr2) ^ zA1S3) && (!zA1S3 || Arrays.equals(bArr, bArr2))) {
                                H4S h4s = this.botThreadInfo;
                                boolean zA1S4 = AnonymousClass001.A1S(h4s);
                                H4S h4s2 = h3i.botThreadInfo;
                                if (GTE.A05(h4s, h4s2, zA1S4, AnonymousClass001.A1S(h4s2))) {
                                    Long l3 = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h3i.irisSeqId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.tqSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h3i.tqSeqId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Map map = this.requestContext;
                                            boolean zA1S7 = AnonymousClass001.A1S(map);
                                            Map map2 = h3i.requestContext;
                                            if (GTE.A0G(map, map2, zA1S7, AnonymousClass001.A1S(map2))) {
                                                Integer num = this.randomNonce;
                                                boolean zA1S8 = AnonymousClass001.A1S(num);
                                                Integer num2 = h3i.randomNonce;
                                                if (GTE.A0A(num, num2, zA1S8, AnonymousClass001.A1S(num2))) {
                                                    List list = this.irisTags;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list);
                                                    List list2 = h3i.irisTags;
                                                    if (GTE.A0E(list, list2, zA1S9, AnonymousClass001.A1S(list2))) {
                                                        List list3 = this.metaTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list3);
                                                        List list4 = h3i.metaTags;
                                                        if (!GTE.A0E(list3, list4, zA1S10, AnonymousClass001.A1S(list4))) {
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
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.checkpointSeqId, this.threadMetadataBlob, this.botThreadInfo, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
