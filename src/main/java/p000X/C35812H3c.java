package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35812H3c implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionTimestamp;
    public List folders;
    public Long irisSeqId;
    public List irisTags;
    public C35828H3s lastSeenItemIdBlob;
    public C35828H3s lastShhSeenItemIdBlob;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public Integer randomNonce;
    public Map requestContext;
    public List threadKeys;
    public Long tqSeqId;
    public Long watermarkTimestamp;
    public static final C58942lE A0B = ECF.A0z("threadKeys", (byte) 15, 1);
    public static final C58942lE A01 = ECK.A0v("folders", (byte) 15);
    public static final C58942lE A0D = ECF.A0z("watermarkTimestamp", (byte) 10, 3);
    public static final C58942lE A00 = ECH.A0X("actionTimestamp", (byte) 10);
    public static final C58942lE A04 = ECF.A0z("lastSeenItemIdBlob", (byte) 12, 5);
    public static final C58942lE A08 = ECF.A0z("offlineThreadingId", (byte) 11, 6);
    public static final C58942lE A05 = ECF.A0z("lastShhSeenItemIdBlob", (byte) 12, 8);
    public static final C58942lE A02 = ECK.A0q();
    public static final C58942lE A0C = ECK.A0m();
    public static final C58942lE A0A = ECK.A0r();
    public static final C58942lE A09 = ECK.A0s();
    public static final C58942lE A03 = ECK.A0o();
    public static final C58942lE A06 = ECK.A0p();
    public static final C58942lE A07 = ECF.A0z("nonPersistedData", (byte) 12, 1018);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKeys != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.threadKeys);
            Iterator it = this.threadKeys.iterator();
            while (it.hasNext()) {
                ((C35827H3r) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.folders != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.folders);
            for (EnumC32573FPx enumC32573FPx : this.folders) {
                abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
            }
        }
        if (this.watermarkTimestamp != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.watermarkTimestamp);
        }
        if (this.actionTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionTimestamp);
        }
        if (this.lastSeenItemIdBlob != null) {
            abstractC30253EFc.A0y(A04);
            this.lastSeenItemIdBlob.DM3(abstractC30253EFc);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.lastShhSeenItemIdBlob != null) {
            abstractC30253EFc.A0y(A05);
            this.lastShhSeenItemIdBlob.DM3(abstractC30253EFc);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A09);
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
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A07);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35812H3c) {
                    C35812H3c c35812H3c = (C35812H3c) obj;
                    List list = this.threadKeys;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c35812H3c.threadKeys;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.folders;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c35812H3c.folders;
                        if (GTE.A0E(list3, list4, zA1S2, AnonymousClass001.A1S(list4))) {
                            Long l = this.watermarkTimestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35812H3c.watermarkTimestamp;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.actionTimestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35812H3c.actionTimestamp;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    C35828H3s c35828H3s = this.lastSeenItemIdBlob;
                                    boolean zA1S5 = AnonymousClass001.A1S(c35828H3s);
                                    C35828H3s c35828H3s2 = c35812H3c.lastSeenItemIdBlob;
                                    if (GTE.A05(c35828H3s, c35828H3s2, zA1S5, AnonymousClass001.A1S(c35828H3s2))) {
                                        String str = this.offlineThreadingId;
                                        boolean zA1S6 = AnonymousClass001.A1S(str);
                                        String str2 = c35812H3c.offlineThreadingId;
                                        if (GTE.A0D(str, str2, zA1S6, AnonymousClass001.A1S(str2))) {
                                            C35828H3s c35828H3s3 = this.lastShhSeenItemIdBlob;
                                            boolean zA1S7 = AnonymousClass001.A1S(c35828H3s3);
                                            C35828H3s c35828H3s4 = c35812H3c.lastShhSeenItemIdBlob;
                                            if (GTE.A05(c35828H3s3, c35828H3s4, zA1S7, AnonymousClass001.A1S(c35828H3s4))) {
                                                Long l5 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = c35812H3c.irisSeqId;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Long l7 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l7);
                                                    Long l8 = c35812H3c.tqSeqId;
                                                    if (GTE.A0B(l7, l8, zA1S9, AnonymousClass001.A1S(l8))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = c35812H3c.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = c35812H3c.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list5 = this.irisTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list5);
                                                                List list6 = c35812H3c.irisTags;
                                                                if (GTE.A0E(list5, list6, zA1S12, AnonymousClass001.A1S(list6))) {
                                                                    List list7 = this.metaTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list7);
                                                                    List list8 = c35812H3c.metaTags;
                                                                    if (GTE.A0E(list7, list8, zA1S13, AnonymousClass001.A1S(list8))) {
                                                                        C35823H3n c35823H3n = this.nonPersistedData;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(c35823H3n);
                                                                        C35823H3n c35823H3n2 = c35812H3c.nonPersistedData;
                                                                        if (!GTE.A05(c35823H3n, c35823H3n2, zA1S14, AnonymousClass001.A1S(c35823H3n2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKeys, this.folders, this.watermarkTimestamp, this.actionTimestamp, this.lastSeenItemIdBlob, this.offlineThreadingId, this.lastShhSeenItemIdBlob, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags, this.nonPersistedData});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
