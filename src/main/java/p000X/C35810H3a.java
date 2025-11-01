package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35810H3a implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public Long appId;
    public Long deliveredWatermarkTimestampMs;
    public String deviceId;
    public Long irisSeqId;
    public List irisTags;
    public List messageIds;
    public List metaTags;
    public Integer randomNonce;
    public Map requestContext;
    public String source;
    public C35827H3r threadKey;
    public Long timestampMs;
    public Long tqSeqId;
    public static final C58942lE A0B = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 2);
    public static final C58942lE A03 = ECF.A0z("deviceId", (byte) 11, 3);
    public static final C58942lE A01 = ECH.A0X("appId", (byte) 10);
    public static final C58942lE A0C = ECH.A0Y("timestampMs", (byte) 10);
    public static final C58942lE A06 = ECF.A0z("messageIds", (byte) 15, 6);
    public static final C58942lE A02 = ECH.A0a("deliveredWatermarkTimestampMs", (byte) 10);
    public static final C58942lE A0A = ECF.A0z(Property.SYMBOL_Z_ORDER_SOURCE, (byte) 11, 8);
    public static final C58942lE A04 = ECK.A0q();
    public static final C58942lE A0D = ECK.A0m();
    public static final C58942lE A09 = ECK.A0r();
    public static final C58942lE A08 = ECK.A0s();
    public static final C58942lE A05 = ECK.A0o();
    public static final C58942lE A07 = ECK.A0p();

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0B);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.deviceId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.deviceId);
        }
        if (this.appId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.appId);
        }
        if (this.timestampMs != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.timestampMs);
        }
        if (this.messageIds != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.messageIds, (byte) 11);
            Iterator it = this.messageIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.deliveredWatermarkTimestampMs != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.deliveredWatermarkTimestampMs);
        }
        if (this.source != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.source);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35810H3a) {
                    C35810H3a c35810H3a = (C35810H3a) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35810H3a.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.actorFbId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35810H3a.actorFbId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.deviceId;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35810H3a.deviceId;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                Long l3 = this.appId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35810H3a.appId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.timestampMs;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c35810H3a.timestampMs;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        List list = this.messageIds;
                                        boolean zA1S6 = AnonymousClass001.A1S(list);
                                        List list2 = c35810H3a.messageIds;
                                        if (GTE.A0E(list, list2, zA1S6, AnonymousClass001.A1S(list2))) {
                                            Long l7 = this.deliveredWatermarkTimestampMs;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = c35810H3a.deliveredWatermarkTimestampMs;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                String str3 = this.source;
                                                boolean zA1S8 = AnonymousClass001.A1S(str3);
                                                String str4 = c35810H3a.source;
                                                if (GTE.A0D(str3, str4, zA1S8, AnonymousClass001.A1S(str4))) {
                                                    Long l9 = this.irisSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l9);
                                                    Long l10 = c35810H3a.irisSeqId;
                                                    if (GTE.A0B(l9, l10, zA1S9, AnonymousClass001.A1S(l10))) {
                                                        Long l11 = this.tqSeqId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l11);
                                                        Long l12 = c35810H3a.tqSeqId;
                                                        if (GTE.A0B(l11, l12, zA1S10, AnonymousClass001.A1S(l12))) {
                                                            Map map = this.requestContext;
                                                            boolean zA1S11 = AnonymousClass001.A1S(map);
                                                            Map map2 = c35810H3a.requestContext;
                                                            if (GTE.A0G(map, map2, zA1S11, AnonymousClass001.A1S(map2))) {
                                                                Integer num = this.randomNonce;
                                                                boolean zA1S12 = AnonymousClass001.A1S(num);
                                                                Integer num2 = c35810H3a.randomNonce;
                                                                if (GTE.A0A(num, num2, zA1S12, AnonymousClass001.A1S(num2))) {
                                                                    List list3 = this.irisTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list3);
                                                                    List list4 = c35810H3a.irisTags;
                                                                    if (GTE.A0E(list3, list4, zA1S13, AnonymousClass001.A1S(list4))) {
                                                                        List list5 = this.metaTags;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list5);
                                                                        List list6 = c35810H3a.metaTags;
                                                                        if (!GTE.A0E(list5, list6, zA1S14, AnonymousClass001.A1S(list6))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.actorFbId, this.deviceId, this.appId, this.timestampMs, this.messageIds, this.deliveredWatermarkTimestampMs, this.source, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
