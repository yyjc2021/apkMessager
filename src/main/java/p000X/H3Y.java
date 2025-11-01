package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H3Y implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer deltaBatchSize;
    public String deviceId;
    public String deviceParams;
    public String encoding;
    public Long entityFbid;
    public Long lastSeqId;
    public Integer maxDeltasAbleToProcess;
    public String queueParams;
    public String queueType;
    public Integer syncApiVersion;
    public String syncToken;
    public Long syncTokenLong;
    public String traceId;
    public static final C58942lE A0A = ECF.A0z("syncToken", (byte) 11, 1);
    public static final C58942lE A05 = ECF.A0z("lastSeqId", (byte) 10, 2);
    public static final C58942lE A06 = ECF.A0z("maxDeltasAbleToProcess", (byte) 8, 3);
    public static final C58942lE A00 = ECH.A0X("deltaBatchSize", (byte) 8);
    public static final C58942lE A03 = ECH.A0Y("encoding", (byte) 11);
    public static final C58942lE A08 = ECH.A0Z("queueType", (byte) 11);
    public static final C58942lE A09 = ECH.A0a("syncApiVersion", (byte) 8);
    public static final C58942lE A01 = ECF.A0z("deviceId", (byte) 11, 8);
    public static final C58942lE A02 = ECH.A0b("deviceParams", (byte) 11);
    public static final C58942lE A07 = ECF.A0z("queueParams", (byte) 11, 10);
    public static final C58942lE A04 = ECF.A0z("entityFbid", (byte) 10, 11);
    public static final C58942lE A0B = ECF.A0z("syncTokenLong", (byte) 10, 12);
    public static final C58942lE A0C = ECH.A0c("traceId", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.lastSeqId == null) {
            throw FEj.A01(this, "Required field 'lastSeqId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.syncToken != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.syncToken);
        }
        if (this.lastSeqId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.lastSeqId);
        }
        if (this.maxDeltasAbleToProcess != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.maxDeltasAbleToProcess);
        }
        if (this.deltaBatchSize != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.deltaBatchSize);
        }
        if (this.encoding != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.encoding);
        }
        if (this.queueType != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.queueType);
        }
        if (this.syncApiVersion != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.syncApiVersion);
        }
        if (this.deviceId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.deviceId);
        }
        if (this.deviceParams != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.deviceParams);
        }
        if (this.queueParams != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.queueParams);
        }
        if (this.entityFbid != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.entityFbid);
        }
        if (this.syncTokenLong != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.syncTokenLong);
        }
        if (this.traceId != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.traceId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3Y) {
                    H3Y h3y = (H3Y) obj;
                    String str = this.syncToken;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h3y.syncToken;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Long l = this.lastSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h3y.lastSeqId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Integer num = this.maxDeltasAbleToProcess;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = h3y.maxDeltasAbleToProcess;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                Integer num3 = this.deltaBatchSize;
                                boolean zA1S4 = AnonymousClass001.A1S(num3);
                                Integer num4 = h3y.deltaBatchSize;
                                if (GTE.A0A(num3, num4, zA1S4, AnonymousClass001.A1S(num4))) {
                                    String str3 = this.encoding;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = h3y.encoding;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        String str5 = this.queueType;
                                        boolean zA1S6 = AnonymousClass001.A1S(str5);
                                        String str6 = h3y.queueType;
                                        if (GTE.A0D(str5, str6, zA1S6, AnonymousClass001.A1S(str6))) {
                                            Integer num5 = this.syncApiVersion;
                                            boolean zA1S7 = AnonymousClass001.A1S(num5);
                                            Integer num6 = h3y.syncApiVersion;
                                            if (GTE.A0A(num5, num6, zA1S7, AnonymousClass001.A1S(num6))) {
                                                String str7 = this.deviceId;
                                                boolean zA1S8 = AnonymousClass001.A1S(str7);
                                                String str8 = h3y.deviceId;
                                                if (GTE.A0D(str7, str8, zA1S8, AnonymousClass001.A1S(str8))) {
                                                    String str9 = this.deviceParams;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str9);
                                                    String str10 = h3y.deviceParams;
                                                    if (GTE.A0D(str9, str10, zA1S9, AnonymousClass001.A1S(str10))) {
                                                        String str11 = this.queueParams;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str11);
                                                        String str12 = h3y.queueParams;
                                                        if (GTE.A0D(str11, str12, zA1S10, AnonymousClass001.A1S(str12))) {
                                                            Long l3 = this.entityFbid;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l3);
                                                            Long l4 = h3y.entityFbid;
                                                            if (GTE.A0B(l3, l4, zA1S11, AnonymousClass001.A1S(l4))) {
                                                                Long l5 = this.syncTokenLong;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l5);
                                                                Long l6 = h3y.syncTokenLong;
                                                                if (GTE.A0B(l5, l6, zA1S12, AnonymousClass001.A1S(l6))) {
                                                                    String str13 = this.traceId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str13);
                                                                    String str14 = h3y.traceId;
                                                                    if (!GTE.A0D(str13, str14, zA1S13, AnonymousClass001.A1S(str14))) {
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
        return Arrays.deepHashCode(new Object[]{this.syncToken, this.lastSeqId, this.maxDeltasAbleToProcess, this.deltaBatchSize, this.encoding, this.queueType, this.syncApiVersion, this.deviceId, this.deviceParams, this.queueParams, this.entityFbid, this.syncTokenLong, this.traceId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
