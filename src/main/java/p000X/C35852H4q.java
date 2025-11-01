package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35852H4q implements InterfaceC36431HSl, Serializable, Cloneable {
    public FP4 action;
    public String messageId;
    public String offlineThreadingId;
    public String reaction;
    public Long reactionStyle;
    public Long reactionTimestamp;
    public Long senderId;
    public C35827H3r threadKey;
    public Long userId;
    public static final C58942lE A07 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("action", (byte) 8, 3);
    public static final C58942lE A08 = ECF.A0z("userId", (byte) 10, 4);
    public static final C58942lE A03 = new C58942lE("reaction", HIL.A00(1), (byte) 11, 5);
    public static final C58942lE A06 = ECH.A0Z("senderId", (byte) 10);
    public static final C58942lE A02 = ECH.A0a("offlineThreadingId", (byte) 11);
    public static final C58942lE A05 = ECF.A0z("reactionTimestamp", (byte) 10, 8);
    public static final C58942lE A04 = ECH.A0b("reactionStyle", (byte) 10);

    public static void A00(C35852H4q c35852H4q) {
        if (c35852H4q.threadKey == null) {
            throw FEj.A00(c35852H4q);
        }
        if (c35852H4q.messageId == null) {
            throw FEj.A02(c35852H4q, "Required field 'messageId' was not present! Struct: ");
        }
        if (c35852H4q.action == null) {
            throw FEj.A02(c35852H4q, "Required field 'action' was not present! Struct: ");
        }
        if (c35852H4q.userId == null) {
            throw FEj.A02(c35852H4q, "Required field 'userId' was not present! Struct: ");
        }
        if (c35852H4q.senderId == null) {
            throw FEj.A02(c35852H4q, "Required field 'senderId' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A07);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.action != null) {
            abstractC30253EFc.A0y(A00);
            FP4 fp4 = this.action;
            abstractC30253EFc.A0w(fp4 == null ? 0 : fp4.value);
        }
        if (this.userId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        if (this.reaction != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.reaction);
        }
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.reactionTimestamp != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.reactionTimestamp);
        }
        if (this.reactionStyle != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.reactionStyle);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35852H4q) {
                    C35852H4q c35852H4q = (C35852H4q) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35852H4q.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35852H4q.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            FP4 fp4 = this.action;
                            boolean zA1S3 = AnonymousClass001.A1S(fp4);
                            FP4 fp42 = c35852H4q.action;
                            if (GTE.A06(fp4, fp42, zA1S3, AnonymousClass001.A1S(fp42))) {
                                Long l = this.userId;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c35852H4q.userId;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    String str3 = this.reaction;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c35852H4q.reaction;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        Long l3 = this.senderId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l3);
                                        Long l4 = c35852H4q.senderId;
                                        if (GTE.A0B(l3, l4, zA1S6, AnonymousClass001.A1S(l4))) {
                                            String str5 = this.offlineThreadingId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str5);
                                            String str6 = c35852H4q.offlineThreadingId;
                                            if (GTE.A0D(str5, str6, zA1S7, AnonymousClass001.A1S(str6))) {
                                                Long l5 = this.reactionTimestamp;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = c35852H4q.reactionTimestamp;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    Long l7 = this.reactionStyle;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l7);
                                                    Long l8 = c35852H4q.reactionStyle;
                                                    if (!GTE.A0B(l7, l8, zA1S9, AnonymousClass001.A1S(l8))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageId, this.action, this.userId, this.reaction, this.senderId, this.offlineThreadingId, this.reactionTimestamp, this.reactionStyle});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
