package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3O implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer count;
    public Map counts;
    public C56612SLn folderId;
    public Boolean hasMore;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public EnumC32573FPx threadFolder;
    public Long tqSeqId;
    public static final C58942lE A09 = ECF.A0z("threadFolder", (byte) 8, 1);
    public static final C58942lE A01 = ECF.A0z("count", (byte) 8, 2);
    public static final C58942lE A03 = ECK.A0w("hasMore", (byte) 2);
    public static final C58942lE A00 = ECF.A0z("counts", DalvikInternals.IOPRIO_CLASS_SHIFT, 4);
    public static final C58942lE A02 = ECF.A0z("folderId", (byte) 12, 5);
    public static final C58942lE A04 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A08 = ECF.A0z("requestContext", DalvikInternals.IOPRIO_CLASS_SHIFT, 1012);
    public static final C58942lE A07 = ECK.A0s();
    public static final C58942lE A05 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A06 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadFolder == null) {
            throw FEj.A01(this, "Required field 'threadFolder' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadFolder != null) {
            abstractC30253EFc.A0y(A09);
            EnumC32573FPx enumC32573FPx = this.threadFolder;
            abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
        }
        if (this.count != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.count);
        }
        if (this.hasMore != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasMore);
        }
        if (this.counts != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0G(abstractC30253EFc, (byte) 8, (byte) 12, this.counts.size());
            Iterator itA12 = AnonymousClass001.A12(this.counts);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                abstractC30253EFc.A0w(entryA13.getKey() == null ? 0 : ((FPT) entryA13.getKey()).value);
                ((C35769H1l) entryA13.getValue()).DM3(abstractC30253EFc);
            }
        }
        if (this.folderId != null) {
            abstractC30253EFc.A0y(A02);
            this.folderId.DM3(abstractC30253EFc);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA122 = AnonymousClass001.A12(this.requestContext);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA122);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A06);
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
                if (obj instanceof H3O) {
                    H3O h3o = (H3O) obj;
                    EnumC32573FPx enumC32573FPx = this.threadFolder;
                    boolean zA1S = AnonymousClass001.A1S(enumC32573FPx);
                    EnumC32573FPx enumC32573FPx2 = h3o.threadFolder;
                    if (GTE.A06(enumC32573FPx, enumC32573FPx2, zA1S, AnonymousClass001.A1S(enumC32573FPx2))) {
                        Integer num = this.count;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = h3o.count;
                        if (GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                            Boolean bool = this.hasMore;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h3o.hasMore;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Map map = this.counts;
                                boolean zA1S4 = AnonymousClass001.A1S(map);
                                Map map2 = h3o.counts;
                                if (GTE.A0F(map, map2, zA1S4, AnonymousClass001.A1S(map2))) {
                                    C56612SLn c56612SLn = this.folderId;
                                    boolean zA1S5 = AnonymousClass001.A1S(c56612SLn);
                                    C56612SLn c56612SLn2 = h3o.folderId;
                                    if (GTE.A05(c56612SLn, c56612SLn2, zA1S5, AnonymousClass001.A1S(c56612SLn2))) {
                                        Long l = this.irisSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = h3o.irisSeqId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.tqSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h3o.tqSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Map map3 = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map3);
                                                Map map4 = h3o.requestContext;
                                                if (GTE.A0G(map3, map4, zA1S8, AnonymousClass001.A1S(map4))) {
                                                    Integer num3 = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num3);
                                                    Integer num4 = h3o.randomNonce;
                                                    if (GTE.A0A(num3, num4, zA1S9, AnonymousClass001.A1S(num4))) {
                                                        List list = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list);
                                                        List list2 = h3o.irisTags;
                                                        if (GTE.A0E(list, list2, zA1S10, AnonymousClass001.A1S(list2))) {
                                                            List list3 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h3o.metaTags;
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
        return Arrays.deepHashCode(new Object[]{this.threadFolder, this.count, this.hasMore, this.counts, this.folderId, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
