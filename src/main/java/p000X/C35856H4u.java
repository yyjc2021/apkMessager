package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35856H4u implements InterfaceC36431HSl, Serializable, Cloneable {
    public String body;
    public String messageId;
    public Long pageId;
    public String pageName;
    public String pageProfPicUrl;
    public Long pushTimestamp;
    public Long senderId;
    public String senderName;
    public String senderProfPicUrl;
    public String title;
    public static final C58942lE A02 = ECF.A0z("pageId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A09 = ECK.A0w("title", (byte) 11);
    public static final C58942lE A00 = ECH.A0X("body", (byte) 11);
    public static final C58942lE A06 = ECH.A0Y("senderId", (byte) 10);
    public static final C58942lE A03 = ECH.A0Z("pageName", (byte) 11);
    public static final C58942lE A08 = ECH.A0a("senderProfPicUrl", (byte) 11);
    public static final C58942lE A04 = ECK.A0x("pageProfPicUrl", (byte) 11);
    public static final C58942lE A05 = ECH.A0b("pushTimestamp", (byte) 10);
    public static final C58942lE A07 = ECF.A0z("senderName", (byte) 11, 10);

    public static void A00(C35856H4u c35856H4u) {
        if (c35856H4u.pageId == null) {
            throw FEj.A02(c35856H4u, "Required field 'pageId' was not present! Struct: ");
        }
        if (c35856H4u.messageId == null) {
            throw FEj.A02(c35856H4u, "Required field 'messageId' was not present! Struct: ");
        }
        if (c35856H4u.title == null) {
            throw FEj.A02(c35856H4u, "Required field 'title' was not present! Struct: ");
        }
        if (c35856H4u.body == null) {
            throw FEj.A02(c35856H4u, "Required field 'body' was not present! Struct: ");
        }
        if (c35856H4u.senderId == null) {
            throw FEj.A02(c35856H4u, "Required field 'senderId' was not present! Struct: ");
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
        if (this.pageId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.pageId);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.title);
        }
        if (this.body != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.body);
        }
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.pageName != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.pageName);
        }
        if (this.senderProfPicUrl != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.senderProfPicUrl);
        }
        if (this.pageProfPicUrl != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.pageProfPicUrl);
        }
        if (this.pushTimestamp != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.pushTimestamp);
        }
        if (this.senderName != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.senderName);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35856H4u) {
                    C35856H4u c35856H4u = (C35856H4u) obj;
                    Long l = this.pageId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35856H4u.pageId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35856H4u.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.title;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35856H4u.title;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.body;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35856H4u.body;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    Long l3 = this.senderId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35856H4u.senderId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        String str7 = this.pageName;
                                        boolean zA1S6 = AnonymousClass001.A1S(str7);
                                        String str8 = c35856H4u.pageName;
                                        if (GTE.A0D(str7, str8, zA1S6, AnonymousClass001.A1S(str8))) {
                                            String str9 = this.senderProfPicUrl;
                                            boolean zA1S7 = AnonymousClass001.A1S(str9);
                                            String str10 = c35856H4u.senderProfPicUrl;
                                            if (GTE.A0D(str9, str10, zA1S7, AnonymousClass001.A1S(str10))) {
                                                String str11 = this.pageProfPicUrl;
                                                boolean zA1S8 = AnonymousClass001.A1S(str11);
                                                String str12 = c35856H4u.pageProfPicUrl;
                                                if (GTE.A0D(str11, str12, zA1S8, AnonymousClass001.A1S(str12))) {
                                                    Long l5 = this.pushTimestamp;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l5);
                                                    Long l6 = c35856H4u.pushTimestamp;
                                                    if (GTE.A0B(l5, l6, zA1S9, AnonymousClass001.A1S(l6))) {
                                                        String str13 = this.senderName;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str13);
                                                        String str14 = c35856H4u.senderName;
                                                        if (!GTE.A0D(str13, str14, zA1S10, AnonymousClass001.A1S(str14))) {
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
        return Arrays.deepHashCode(new Object[]{this.pageId, this.messageId, this.title, this.body, this.senderId, this.pageName, this.senderProfPicUrl, this.pageProfPicUrl, this.pushTimestamp, this.senderName});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
