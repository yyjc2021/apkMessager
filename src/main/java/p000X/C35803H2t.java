package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H2t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35803H2t implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public List threadKeys;
    public Long tqSeqId;
    public static final C58942lE A05 = ECF.A0z("threadKeys", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A06 = ECK.A0m();
    public static final C58942lE A04 = ECK.A0r();
    public static final C58942lE A03 = ECK.A0n();
    public static final C58942lE A01 = ECK.A0o();
    public static final C58942lE A02 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKeys != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.threadKeys);
            Iterator it = this.threadKeys.iterator();
            while (it.hasNext()) {
                ((C35827H3r) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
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
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35803H2t) {
                    C35803H2t c35803H2t = (C35803H2t) obj;
                    List list = this.threadKeys;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35803H2t.threadKeys;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Long l = this.irisSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35803H2t.irisSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.tqSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35803H2t.tqSeqId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Map map = this.requestContext;
                                boolean zA1S4 = AnonymousClass001.A1S(map);
                                Map map2 = c35803H2t.requestContext;
                                if (GTE.A0G(map, map2, zA1S4, AnonymousClass001.A1S(map2))) {
                                    Integer num = this.randomNonce;
                                    boolean zA1S5 = AnonymousClass001.A1S(num);
                                    Integer num2 = c35803H2t.randomNonce;
                                    if (GTE.A0A(num, num2, zA1S5, AnonymousClass001.A1S(num2))) {
                                        List list3 = this.irisTags;
                                        boolean zA1S6 = AnonymousClass001.A1S(list3);
                                        List list4 = c35803H2t.irisTags;
                                        if (GTE.A0E(list3, list4, zA1S6, AnonymousClass001.A1S(list4))) {
                                            List list5 = this.metaTags;
                                            boolean zA1S7 = AnonymousClass001.A1S(list5);
                                            List list6 = c35803H2t.metaTags;
                                            if (!GTE.A0E(list5, list6, zA1S7, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKeys, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
