package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H3R implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public Long irisSeqId;
    public List irisTags;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public Integer randomNonce;
    public Map requestContext;
    public FPD source;
    public List threadKeys;
    public Long tqSeqId;
    public static final C58942lE A09 = ECF.A0z("threadKeys", (byte) 15, 1);
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 2);
    public static final C58942lE A05 = ECF.A0z("offlineThreadingId", (byte) 11, 3);
    public static final C58942lE A08 = ECF.A0z(Property.SYMBOL_Z_ORDER_SOURCE, (byte) 8, 4);
    public static final C58942lE A01 = ECK.A0q();
    public static final C58942lE A0A = ECK.A0m();
    public static final C58942lE A04 = ECF.A0z("nonPersistedData", (byte) 12, 1001);
    public static final C58942lE A07 = ECK.A0r();
    public static final C58942lE A06 = ECK.A0s();
    public static final C58942lE A02 = ECK.A0o();
    public static final C58942lE A03 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKeys != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.threadKeys);
            Iterator it = this.threadKeys.iterator();
            while (it.hasNext()) {
                ((C35827H3r) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.source != null) {
            abstractC30253EFc.A0y(A08);
            FPD fpd = this.source;
            abstractC30253EFc.A0w(fpd == null ? 0 : fpd.value);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A04);
            this.nonPersistedData.DM3(abstractC30253EFc);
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
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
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
                if (obj instanceof H3R) {
                    H3R h3r = (H3R) obj;
                    List list = this.threadKeys;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = h3r.threadKeys;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        Long l = this.actorFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h3r.actorFbId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.offlineThreadingId;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h3r.offlineThreadingId;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                FPD fpd = this.source;
                                boolean zA1S4 = AnonymousClass001.A1S(fpd);
                                FPD fpd2 = h3r.source;
                                if (GTE.A06(fpd, fpd2, zA1S4, AnonymousClass001.A1S(fpd2))) {
                                    Long l3 = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h3r.irisSeqId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.tqSeqId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h3r.tqSeqId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            C35823H3n c35823H3n = this.nonPersistedData;
                                            boolean zA1S7 = AnonymousClass001.A1S(c35823H3n);
                                            C35823H3n c35823H3n2 = h3r.nonPersistedData;
                                            if (GTE.A05(c35823H3n, c35823H3n2, zA1S7, AnonymousClass001.A1S(c35823H3n2))) {
                                                Map map = this.requestContext;
                                                boolean zA1S8 = AnonymousClass001.A1S(map);
                                                Map map2 = h3r.requestContext;
                                                if (GTE.A0G(map, map2, zA1S8, AnonymousClass001.A1S(map2))) {
                                                    Integer num = this.randomNonce;
                                                    boolean zA1S9 = AnonymousClass001.A1S(num);
                                                    Integer num2 = h3r.randomNonce;
                                                    if (GTE.A0A(num, num2, zA1S9, AnonymousClass001.A1S(num2))) {
                                                        List list3 = this.irisTags;
                                                        boolean zA1S10 = AnonymousClass001.A1S(list3);
                                                        List list4 = h3r.irisTags;
                                                        if (GTE.A0E(list3, list4, zA1S10, AnonymousClass001.A1S(list4))) {
                                                            List list5 = this.metaTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list5);
                                                            List list6 = h3r.metaTags;
                                                            if (!GTE.A0E(list5, list6, zA1S11, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKeys, this.actorFbId, this.offlineThreadingId, this.source, this.irisSeqId, this.tqSeqId, this.nonPersistedData, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
