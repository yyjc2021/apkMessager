package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H2y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35808H2y implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean hardDelete;
    public Long irisSeqId;
    public List irisTags;
    public Boolean isDelete;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public Long tqSeqId;
    public static final C58942lE A03 = ECF.A0z("isDelete", (byte) 2, 1);
    public static final C58942lE A00 = new C58942lE("hardDelete", (byte) 2, 2);
    public static final C58942lE A01 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A07 = ECK.A0m();
    public static final C58942lE A06 = ECK.A0r();
    public static final C58942lE A05 = ECK.A0n();
    public static final C58942lE A02 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A04 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.isDelete == null) {
            throw FEj.A01(this, "Required field 'isDelete' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.isDelete != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isDelete);
        }
        if (this.hardDelete != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hardDelete);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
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
            abstractC30253EFc.A0y(A02);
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
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35808H2y) {
                    C35808H2y c35808H2y = (C35808H2y) obj;
                    Boolean bool = this.isDelete;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c35808H2y.isDelete;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Boolean bool3 = this.hardDelete;
                        boolean zA1S2 = AnonymousClass001.A1S(bool3);
                        Boolean bool4 = c35808H2y.hardDelete;
                        if (GTE.A07(bool3, bool4, zA1S2, AnonymousClass001.A1S(bool4))) {
                            Long l = this.irisSeqId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35808H2y.irisSeqId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.tqSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35808H2y.tqSeqId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Map map = this.requestContext;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35808H2y.requestContext;
                                    if (GTE.A0G(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        Integer num = this.randomNonce;
                                        boolean zA1S6 = AnonymousClass001.A1S(num);
                                        Integer num2 = c35808H2y.randomNonce;
                                        if (GTE.A0A(num, num2, zA1S6, AnonymousClass001.A1S(num2))) {
                                            List list = this.irisTags;
                                            boolean zA1S7 = AnonymousClass001.A1S(list);
                                            List list2 = c35808H2y.irisTags;
                                            if (GTE.A0E(list, list2, zA1S7, AnonymousClass001.A1S(list2))) {
                                                List list3 = this.metaTags;
                                                boolean zA1S8 = AnonymousClass001.A1S(list3);
                                                List list4 = c35808H2y.metaTags;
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
        return Arrays.deepHashCode(new Object[]{this.isDelete, this.hardDelete, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
