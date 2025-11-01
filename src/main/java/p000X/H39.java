package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H39 implements InterfaceC36431HSl, Serializable, Cloneable {
    public List folderIds;
    public List folders;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public Long timestamp;
    public Long tqSeqId;
    public static final C58942lE A00 = ECF.A0z("folders", (byte) 15, 1);
    public static final C58942lE A07 = ECF.A0z("timestamp", (byte) 10, 2);
    public static final C58942lE A01 = ECK.A0w("folderIds", (byte) 15);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A08 = ECK.A0m();
    public static final C58942lE A06 = ECK.A0r();
    public static final C58942lE A05 = ECK.A0n();
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A04 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.folders != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.folders);
            for (EnumC32573FPx enumC32573FPx : this.folders) {
                abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
            }
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.folderIds != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.folderIds);
            Iterator it = this.folderIds.iterator();
            while (it.hasNext()) {
                H08.A06(abstractC30253EFc, it);
            }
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
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H39) {
                    H39 h39 = (H39) obj;
                    List list = this.folders;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = h39.folders;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Long l = this.timestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h39.timestamp;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            List list3 = this.folderIds;
                            boolean zA1S3 = AnonymousClass001.A1S(list3);
                            List list4 = h39.folderIds;
                            if (GTE.A0E(list3, list4, zA1S3, AnonymousClass001.A1S(list4))) {
                                Long l3 = this.irisSeqId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h39.irisSeqId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.tqSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = h39.tqSeqId;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        Map map = this.requestContext;
                                        boolean zA1S6 = AnonymousClass001.A1S(map);
                                        Map map2 = h39.requestContext;
                                        if (GTE.A0G(map, map2, zA1S6, AnonymousClass001.A1S(map2))) {
                                            Integer num = this.randomNonce;
                                            boolean zA1S7 = AnonymousClass001.A1S(num);
                                            Integer num2 = h39.randomNonce;
                                            if (GTE.A0A(num, num2, zA1S7, AnonymousClass001.A1S(num2))) {
                                                List list5 = this.irisTags;
                                                boolean zA1S8 = AnonymousClass001.A1S(list5);
                                                List list6 = h39.irisTags;
                                                if (GTE.A0E(list5, list6, zA1S8, AnonymousClass001.A1S(list6))) {
                                                    List list7 = this.metaTags;
                                                    boolean zA1S9 = AnonymousClass001.A1S(list7);
                                                    List list8 = h39.metaTags;
                                                    if (!GTE.A0E(list7, list8, zA1S9, AnonymousClass001.A1S(list8))) {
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
        return Arrays.deepHashCode(new Object[]{this.folders, this.timestamp, this.folderIds, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
