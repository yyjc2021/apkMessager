package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35818H3i implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public Long deletionWatermarkMs;
    public FEn globalMutation;
    public Long groupOriginatingOTID;
    public Integer groupThreadSubType;
    public Long igUserThreadFbid;
    public Long irisSeqId;
    public List irisTags;
    public FEn localMutation;
    public List metaTags;
    public String name;
    public C35823H3n nonPersistedData;
    public List participants;
    public Integer randomNonce;
    public Map requestContext;
    public C35827H3r threadKey;
    public Long timestamp;
    public Long tqSeqId;
    public static final C58942lE A0F = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A0C = ECF.A0z("participants", (byte) 15, 2);
    public static final C58942lE A0G = ECF.A0z("timestamp", (byte) 10, 3);
    public static final C58942lE A04 = ECF.A0z("groupThreadSubType", (byte) 8, 4);
    public static final C58942lE A03 = ECH.A0Y("groupOriginatingOTID", (byte) 10);
    public static final C58942lE A00 = ECH.A0Z("actorFbId", (byte) 10);
    public static final C58942lE A0A = ECF.A0z("name", (byte) 11, 7);
    public static final C58942lE A05 = ECF.A0z("igUserThreadFbid", (byte) 10, 8);
    public static final C58942lE A08 = ECH.A0b("localMutation", (byte) 12);
    public static final C58942lE A02 = ECF.A0z("globalMutation", (byte) 12, 10);
    public static final C58942lE A01 = ECF.A0z("deletionWatermarkMs", (byte) 10, 11);
    public static final C58942lE A06 = ECK.A0q();
    public static final C58942lE A0H = ECK.A0m();
    public static final C58942lE A0E = ECK.A0r();
    public static final C58942lE A0D = ECK.A0s();
    public static final C58942lE A07 = ECK.A0o();
    public static final C58942lE A09 = ECK.A0p();
    public static final C58942lE A0B = ECF.A0z("nonPersistedData", (byte) 12, 1018);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0F);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.participants);
            Iterator it = this.participants.iterator();
            while (it.hasNext()) {
                ((C35855H4t) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A0G);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.groupThreadSubType != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.groupThreadSubType);
        }
        if (this.groupOriginatingOTID != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.groupOriginatingOTID);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.name);
        }
        if (this.igUserThreadFbid != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.igUserThreadFbid);
        }
        if (this.localMutation != null) {
            abstractC30253EFc.A0y(A08);
            this.localMutation.DM3(abstractC30253EFc);
        }
        if (this.globalMutation != null) {
            abstractC30253EFc.A0y(A02);
            this.globalMutation.DM3(abstractC30253EFc);
        }
        if (this.deletionWatermarkMs != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.deletionWatermarkMs);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0E);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A0D);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0H);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A0B);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35818H3i) {
                    C35818H3i c35818H3i = (C35818H3i) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35818H3i.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.participants;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35818H3i.participants;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Long l = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35818H3i.timestamp;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Integer num = this.groupThreadSubType;
                                boolean zA1S4 = AnonymousClass001.A1S(num);
                                Integer num2 = c35818H3i.groupThreadSubType;
                                if (GTE.A0A(num, num2, zA1S4, AnonymousClass001.A1S(num2))) {
                                    Long l3 = this.groupOriginatingOTID;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35818H3i.groupOriginatingOTID;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.actorFbId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c35818H3i.actorFbId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            String str = this.name;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = c35818H3i.name;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                Long l7 = this.igUserThreadFbid;
                                                boolean zA1S8 = AnonymousClass001.A1S(l7);
                                                Long l8 = c35818H3i.igUserThreadFbid;
                                                if (GTE.A0B(l7, l8, zA1S8, AnonymousClass001.A1S(l8))) {
                                                    FEn fEn = this.localMutation;
                                                    boolean zA1S9 = AnonymousClass001.A1S(fEn);
                                                    FEn fEn2 = c35818H3i.localMutation;
                                                    if (GTE.A05(fEn, fEn2, zA1S9, AnonymousClass001.A1S(fEn2))) {
                                                        FEn fEn3 = this.globalMutation;
                                                        boolean zA1S10 = AnonymousClass001.A1S(fEn3);
                                                        FEn fEn4 = c35818H3i.globalMutation;
                                                        if (GTE.A05(fEn3, fEn4, zA1S10, AnonymousClass001.A1S(fEn4))) {
                                                            Long l9 = this.deletionWatermarkMs;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l9);
                                                            Long l10 = c35818H3i.deletionWatermarkMs;
                                                            if (GTE.A0B(l9, l10, zA1S11, AnonymousClass001.A1S(l10))) {
                                                                Long l11 = this.irisSeqId;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l11);
                                                                Long l12 = c35818H3i.irisSeqId;
                                                                if (GTE.A0B(l11, l12, zA1S12, AnonymousClass001.A1S(l12))) {
                                                                    Long l13 = this.tqSeqId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l13);
                                                                    Long l14 = c35818H3i.tqSeqId;
                                                                    if (GTE.A0B(l13, l14, zA1S13, AnonymousClass001.A1S(l14))) {
                                                                        Map map = this.requestContext;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(map);
                                                                        Map map2 = c35818H3i.requestContext;
                                                                        if (GTE.A0G(map, map2, zA1S14, AnonymousClass001.A1S(map2))) {
                                                                            Integer num3 = this.randomNonce;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(num3);
                                                                            Integer num4 = c35818H3i.randomNonce;
                                                                            if (GTE.A0A(num3, num4, zA1S15, AnonymousClass001.A1S(num4))) {
                                                                                List list3 = this.irisTags;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(list3);
                                                                                List list4 = c35818H3i.irisTags;
                                                                                if (GTE.A0E(list3, list4, zA1S16, AnonymousClass001.A1S(list4))) {
                                                                                    List list5 = this.metaTags;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(list5);
                                                                                    List list6 = c35818H3i.metaTags;
                                                                                    if (GTE.A0E(list5, list6, zA1S17, AnonymousClass001.A1S(list6))) {
                                                                                        C35823H3n c35823H3n = this.nonPersistedData;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(c35823H3n);
                                                                                        C35823H3n c35823H3n2 = c35818H3i.nonPersistedData;
                                                                                        if (!GTE.A05(c35823H3n, c35823H3n2, zA1S18, AnonymousClass001.A1S(c35823H3n2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.participants, this.timestamp, this.groupThreadSubType, this.groupOriginatingOTID, this.actorFbId, this.name, this.igUserThreadFbid, this.localMutation, this.globalMutation, this.deletionWatermarkMs, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags, this.nonPersistedData});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
