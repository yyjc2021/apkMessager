package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35847H4l implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long deletionTimestamp;
    public String messageID;
    public Long messageTimestamp;
    public Long senderID;
    public Boolean shouldHideTombstone;
    public Boolean shouldRetainThreadIfEmpty;
    public C35827H3r threadKey;
    public String tombstoneText;
    public static final C58942lE A06 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("messageID", (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("deletionTimestamp", (byte) 10, 3);
    public static final C58942lE A03 = ECH.A0X("senderID", (byte) 10);
    public static final C58942lE A02 = ECH.A0Y("messageTimestamp", (byte) 10);
    public static final C58942lE A07 = ECH.A0Z("tombstoneText", (byte) 11);
    public static final C58942lE A04 = ECH.A0a("shouldHideTombstone", (byte) 2);
    public static final C58942lE A05 = ECK.A0x("shouldRetainThreadIfEmpty", (byte) 2);

    public static void A00(C35847H4l c35847H4l) {
        if (c35847H4l.threadKey == null) {
            throw FEj.A00(c35847H4l);
        }
        if (c35847H4l.messageID == null) {
            throw FEj.A02(c35847H4l, "Required field 'messageID' was not present! Struct: ");
        }
        if (c35847H4l.deletionTimestamp == null) {
            throw FEj.A02(c35847H4l, "Required field 'deletionTimestamp' was not present! Struct: ");
        }
        if (c35847H4l.senderID == null) {
            throw FEj.A02(c35847H4l, "Required field 'senderID' was not present! Struct: ");
        }
        if (c35847H4l.messageTimestamp == null) {
            throw FEj.A02(c35847H4l, "Required field 'messageTimestamp' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A06);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageID != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageID);
        }
        if (this.deletionTimestamp != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.deletionTimestamp);
        }
        if (this.senderID != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.senderID);
        }
        if (this.messageTimestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.messageTimestamp);
        }
        if (this.tombstoneText != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.tombstoneText);
        }
        if (this.shouldHideTombstone != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldHideTombstone);
        }
        if (this.shouldRetainThreadIfEmpty != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldRetainThreadIfEmpty);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35847H4l) {
                    C35847H4l c35847H4l = (C35847H4l) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35847H4l.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageID;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35847H4l.messageID;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.deletionTimestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35847H4l.deletionTimestamp;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.senderID;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35847H4l.senderID;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.messageTimestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c35847H4l.messageTimestamp;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        String str3 = this.tombstoneText;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = c35847H4l.tombstoneText;
                                        if (GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
                                            Boolean bool = this.shouldHideTombstone;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool);
                                            Boolean bool2 = c35847H4l.shouldHideTombstone;
                                            if (GTE.A07(bool, bool2, zA1S7, AnonymousClass001.A1S(bool2))) {
                                                Boolean bool3 = this.shouldRetainThreadIfEmpty;
                                                boolean zA1S8 = AnonymousClass001.A1S(bool3);
                                                Boolean bool4 = c35847H4l.shouldRetainThreadIfEmpty;
                                                if (!GTE.A07(bool3, bool4, zA1S8, AnonymousClass001.A1S(bool4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageID, this.deletionTimestamp, this.senderID, this.messageTimestamp, this.tombstoneText, this.shouldHideTombstone, this.shouldRetainThreadIfEmpty});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
