package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class H3K implements InterfaceC36431HSl, Serializable, Cloneable {
    public List adPageMessageTypes;
    public String edgeId;
    public Boolean isGroupThread;
    public List messageIds;
    public Long messageRecipientFbid;
    public Long messageSenderFbid;
    public String requestId;
    public Long threadFbid;
    public String traceId;
    public Long watermarkTimestamp;
    public static final C58942lE A05 = ECF.A0z("messageSenderFbid", (byte) 10, 1);
    public static final C58942lE A09 = ECF.A0z("watermarkTimestamp", (byte) 10, 2);
    public static final C58942lE A07 = ECK.A0w("threadFbid", (byte) 10);
    public static final C58942lE A03 = ECF.A0z("messageIds", (byte) 15, 4);
    public static final C58942lE A04 = ECH.A0Y("messageRecipientFbid", (byte) 10);
    public static final C58942lE A02 = ECH.A0Z("isGroupThread", (byte) 2);
    public static final C58942lE A00 = ECH.A0a("adPageMessageTypes", (byte) 15);
    public static final C58942lE A08 = ECF.A0z("traceId", (byte) 11, 8);
    public static final C58942lE A01 = ECH.A0b("edgeId", (byte) 11);
    public static final C58942lE A06 = ECF.A0z("requestId", (byte) 11, 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.messageSenderFbid != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.messageSenderFbid);
        }
        if (this.watermarkTimestamp != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.watermarkTimestamp);
        }
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.messageIds != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.messageIds, (byte) 11);
            Iterator it = this.messageIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.messageRecipientFbid != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.messageRecipientFbid);
        }
        if (this.isGroupThread != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isGroupThread);
        }
        if (this.adPageMessageTypes != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.adPageMessageTypes, (byte) 11);
            Iterator it2 = this.adPageMessageTypes.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.traceId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.traceId);
        }
        if (this.edgeId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.edgeId);
        }
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.requestId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3K) {
                    H3K h3k = (H3K) obj;
                    Long l = this.messageSenderFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h3k.messageSenderFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.watermarkTimestamp;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h3k.watermarkTimestamp;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.threadFbid;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = h3k.threadFbid;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                List list = this.messageIds;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h3k.messageIds;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    Long l7 = this.messageRecipientFbid;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = h3k.messageRecipientFbid;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        Boolean bool = this.isGroupThread;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = h3k.isGroupThread;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            List list3 = this.adPageMessageTypes;
                                            boolean zA1S7 = AnonymousClass001.A1S(list3);
                                            List list4 = h3k.adPageMessageTypes;
                                            if (GTE.A0E(list3, list4, zA1S7, AnonymousClass001.A1S(list4))) {
                                                String str = this.traceId;
                                                boolean zA1S8 = AnonymousClass001.A1S(str);
                                                String str2 = h3k.traceId;
                                                if (GTE.A0D(str, str2, zA1S8, AnonymousClass001.A1S(str2))) {
                                                    String str3 = this.edgeId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str3);
                                                    String str4 = h3k.edgeId;
                                                    if (GTE.A0D(str3, str4, zA1S9, AnonymousClass001.A1S(str4))) {
                                                        String str5 = this.requestId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str5);
                                                        String str6 = h3k.requestId;
                                                        if (!GTE.A0D(str5, str6, zA1S10, AnonymousClass001.A1S(str6))) {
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
        return Arrays.deepHashCode(new Object[]{this.messageSenderFbid, this.watermarkTimestamp, this.threadFbid, this.messageIds, this.messageRecipientFbid, this.isGroupThread, this.adPageMessageTypes, this.traceId, this.edgeId, this.requestId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
