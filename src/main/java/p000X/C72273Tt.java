package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.3Tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72273Tt implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actionId;
    public Long actorFbId;
    public String adPageMessageType;
    public Long attemptId;
    public String mark;
    public Long otherUserFbId;
    public Boolean shouldSendReadReceipt;
    public Boolean state;
    public Long syncSeqId;
    public Long threadFbId;
    public String threadId;
    public String titanOriginatedThreadId;
    public Long watermarkTimestamp;
    public static final C58942lE A04 = new C58942lE("mark", (byte) 11, 1);
    public static final C58942lE A07 = new C58942lE("state", (byte) 2, 2);
    public static final C58942lE A0A = new C58942lE("threadId", (byte) 11, 3);
    public static final C58942lE A00 = new C58942lE("actionId", (byte) 10, 4);
    public static final C58942lE A08 = new C58942lE("syncSeqId", (byte) 10, 5);
    public static final C58942lE A09 = new C58942lE("threadFbId", (byte) 10, 6);
    public static final C58942lE A05 = new C58942lE("otherUserFbId", (byte) 10, 7);
    public static final C58942lE A01 = new C58942lE("actorFbId", (byte) 10, 8);
    public static final C58942lE A0C = new C58942lE("watermarkTimestamp", (byte) 10, 9);
    public static final C58942lE A0B = new C58942lE("titanOriginatedThreadId", (byte) 11, 10);
    public static final C58942lE A06 = new C58942lE("shouldSendReadReceipt", (byte) 2, 11);
    public static final C58942lE A02 = new C58942lE("adPageMessageType", (byte) 11, 12);
    public static final C58942lE A03 = new C58942lE("attemptId", (byte) 10, 13);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.mark != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.mark);
        }
        if (this.state != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A14(this.state.booleanValue());
        }
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.threadId);
        }
        if (this.actionId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actionId);
        }
        if (this.syncSeqId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.syncSeqId);
        }
        if (this.threadFbId != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.threadFbId);
        }
        if (this.otherUserFbId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.otherUserFbId);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.watermarkTimestamp != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.watermarkTimestamp);
        }
        if (this.titanOriginatedThreadId != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.titanOriginatedThreadId);
        }
        if (this.shouldSendReadReceipt != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A14(this.shouldSendReadReceipt.booleanValue());
        }
        if (this.adPageMessageType != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.adPageMessageType);
        }
        if (this.attemptId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.attemptId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C72273Tt) {
                    C72273Tt c72273Tt = (C72273Tt) obj;
                    String str = this.mark;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c72273Tt.mark;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Boolean bool = this.state;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c72273Tt.state;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            String str3 = this.threadId;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c72273Tt.threadId;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Long l = this.actionId;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c72273Tt.actionId;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    Long l3 = this.syncSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c72273Tt.syncSeqId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.threadFbId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = c72273Tt.threadFbId;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.otherUserFbId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = c72273Tt.otherUserFbId;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                Long l9 = this.actorFbId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l9);
                                                Long l10 = c72273Tt.actorFbId;
                                                if (GTE.A0B(l9, l10, zA1S8, AnonymousClass001.A1S(l10))) {
                                                    Long l11 = this.watermarkTimestamp;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l11);
                                                    Long l12 = c72273Tt.watermarkTimestamp;
                                                    if (GTE.A0B(l11, l12, zA1S9, AnonymousClass001.A1S(l12))) {
                                                        String str5 = this.titanOriginatedThreadId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str5);
                                                        String str6 = c72273Tt.titanOriginatedThreadId;
                                                        if (GTE.A0D(str5, str6, zA1S10, AnonymousClass001.A1S(str6))) {
                                                            Boolean bool3 = this.shouldSendReadReceipt;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bool3);
                                                            Boolean bool4 = c72273Tt.shouldSendReadReceipt;
                                                            if (GTE.A07(bool3, bool4, zA1S11, AnonymousClass001.A1S(bool4))) {
                                                                String str7 = this.adPageMessageType;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str7);
                                                                String str8 = c72273Tt.adPageMessageType;
                                                                if (GTE.A0D(str7, str8, zA1S12, AnonymousClass001.A1S(str8))) {
                                                                    Long l13 = this.attemptId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(l13);
                                                                    Long l14 = c72273Tt.attemptId;
                                                                    if (!GTE.A0B(l13, l14, zA1S13, AnonymousClass001.A1S(l14))) {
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
        return Arrays.deepHashCode(new Object[]{this.mark, this.state, this.threadId, this.actionId, this.syncSeqId, this.threadFbId, this.otherUserFbId, this.actorFbId, this.watermarkTimestamp, this.titanOriginatedThreadId, this.shouldSendReadReceipt, this.adPageMessageType, this.attemptId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
