package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H56 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String actionMap;
    public Long adminId;
    public String body;
    public String messageId;
    public Long messageTimestamp;
    public String notificationDeliveryID;
    public Long pageId;
    public String pageName;
    public String pageProfPicUrl;
    public Long pushTimestamp;
    public Long senderId;
    public String senderName;
    public String senderProfPicUrl;
    public String title;
    public static final C58942lE A06 = ECF.A0z("pageId", (byte) 10, 1);
    public static final C58942lE A03 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A0D = ECK.A0w("title", (byte) 11);
    public static final C58942lE A02 = ECH.A0X("body", (byte) 11);
    public static final C58942lE A0A = ECH.A0Y("senderId", (byte) 10);
    public static final C58942lE A07 = ECH.A0Z("pageName", (byte) 11);
    public static final C58942lE A0C = ECH.A0a("senderProfPicUrl", (byte) 11);
    public static final C58942lE A08 = ECK.A0x("pageProfPicUrl", (byte) 11);
    public static final C58942lE A09 = ECH.A0b("pushTimestamp", (byte) 10);
    public static final C58942lE A01 = new C58942lE("adminId", (byte) 10, 10);
    public static final C58942lE A00 = new C58942lE("actionMap", (byte) 11, 11);
    public static final C58942lE A04 = ECF.A0z("messageTimestamp", (byte) 10, 12);
    public static final C58942lE A05 = ECH.A0c("notificationDeliveryID", (byte) 11);
    public static final C58942lE A0B = ECK.A0y("senderName", (byte) 11);

    public static void A00(H56 h56) {
        if (h56.pageId == null) {
            throw FEj.A02(h56, "Required field 'pageId' was not present! Struct: ");
        }
        if (h56.messageId == null) {
            throw FEj.A02(h56, "Required field 'messageId' was not present! Struct: ");
        }
        if (h56.title == null) {
            throw FEj.A02(h56, "Required field 'title' was not present! Struct: ");
        }
        if (h56.body == null) {
            throw FEj.A02(h56, "Required field 'body' was not present! Struct: ");
        }
        if (h56.senderId == null) {
            throw FEj.A02(h56, "Required field 'senderId' was not present! Struct: ");
        }
        if (h56.adminId == null) {
            throw FEj.A02(h56, "Required field 'adminId' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.pageId);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.title);
        }
        if (this.body != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.body);
        }
        if (this.senderId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.senderId);
        }
        if (this.pageName != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.pageName);
        }
        if (this.senderProfPicUrl != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.senderProfPicUrl);
        }
        if (this.pageProfPicUrl != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.pageProfPicUrl);
        }
        if (this.pushTimestamp != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.pushTimestamp);
        }
        if (this.adminId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.adminId);
        }
        if (this.actionMap != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.actionMap);
        }
        if (this.messageTimestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.messageTimestamp);
        }
        if (this.notificationDeliveryID != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.notificationDeliveryID);
        }
        if (this.senderName != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.senderName);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H56) {
                    H56 h56 = (H56) obj;
                    Long l = this.pageId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h56.pageId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h56.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.title;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h56.title;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.body;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h56.body;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    Long l3 = this.senderId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h56.senderId;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        String str7 = this.pageName;
                                        boolean zA1S6 = AnonymousClass001.A1S(str7);
                                        String str8 = h56.pageName;
                                        if (GTE.A0D(str7, str8, zA1S6, AnonymousClass001.A1S(str8))) {
                                            String str9 = this.senderProfPicUrl;
                                            boolean zA1S7 = AnonymousClass001.A1S(str9);
                                            String str10 = h56.senderProfPicUrl;
                                            if (GTE.A0D(str9, str10, zA1S7, AnonymousClass001.A1S(str10))) {
                                                String str11 = this.pageProfPicUrl;
                                                boolean zA1S8 = AnonymousClass001.A1S(str11);
                                                String str12 = h56.pageProfPicUrl;
                                                if (GTE.A0D(str11, str12, zA1S8, AnonymousClass001.A1S(str12))) {
                                                    Long l5 = this.pushTimestamp;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l5);
                                                    Long l6 = h56.pushTimestamp;
                                                    if (GTE.A0B(l5, l6, zA1S9, AnonymousClass001.A1S(l6))) {
                                                        Long l7 = this.adminId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l7);
                                                        Long l8 = h56.adminId;
                                                        if (GTE.A0B(l7, l8, zA1S10, AnonymousClass001.A1S(l8))) {
                                                            String str13 = this.actionMap;
                                                            boolean zA1S11 = AnonymousClass001.A1S(str13);
                                                            String str14 = h56.actionMap;
                                                            if (GTE.A0D(str13, str14, zA1S11, AnonymousClass001.A1S(str14))) {
                                                                Long l9 = this.messageTimestamp;
                                                                boolean zA1S12 = AnonymousClass001.A1S(l9);
                                                                Long l10 = h56.messageTimestamp;
                                                                if (GTE.A0B(l9, l10, zA1S12, AnonymousClass001.A1S(l10))) {
                                                                    String str15 = this.notificationDeliveryID;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str15);
                                                                    String str16 = h56.notificationDeliveryID;
                                                                    if (GTE.A0D(str15, str16, zA1S13, AnonymousClass001.A1S(str16))) {
                                                                        String str17 = this.senderName;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str17);
                                                                        String str18 = h56.senderName;
                                                                        if (!GTE.A0D(str17, str18, zA1S14, AnonymousClass001.A1S(str18))) {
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
        return Arrays.deepHashCode(new Object[]{this.pageId, this.messageId, this.title, this.body, this.senderId, this.pageName, this.senderProfPicUrl, this.pageProfPicUrl, this.pushTimestamp, this.adminId, this.actionMap, this.messageTimestamp, this.notificationDeliveryID, this.senderName});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
