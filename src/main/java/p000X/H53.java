package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H53 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String composerPreviewImageUrl;
    public Long creationTime;
    public String fullscreenImageUrl;
    public Long lastTimeUsed;
    public String listPreviewImageUrl;
    public String message;
    public FPQ savedRepliesAction;
    public String savedRepliesFbAttachmentId;
    public String savedRepliesFbattachmentUrl;
    public Long savedRepliesTimestamp;
    public Long savedReplyId;
    public String title;
    public Long usageCount;
    public static final C58942lE A0A = ECF.A0z("savedReplyId", (byte) 10, 1);
    public static final C58942lE A06 = ECF.A0z("savedRepliesAction", (byte) 8, 2);
    public static final C58942lE A0B = ECF.A0z("title", (byte) 11, 3);
    public static final C58942lE A05 = ECH.A0X("message", (byte) 11);
    public static final C58942lE A03 = ECH.A0Y("lastTimeUsed", (byte) 10);
    public static final C58942lE A0C = ECH.A0Z("usageCount", (byte) 10);
    public static final C58942lE A01 = ECH.A0a("creationTime", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("fullscreenImageUrl", (byte) 11, 8);
    public static final C58942lE A04 = ECH.A0b("listPreviewImageUrl", (byte) 11);
    public static final C58942lE A00 = ECF.A0z("composerPreviewImageUrl", (byte) 11, 10);
    public static final C58942lE A09 = ECF.A0z("savedRepliesTimestamp", (byte) 10, 11);
    public static final C58942lE A07 = ECF.A0z("savedRepliesFbattachmentUrl", (byte) 11, 12);
    public static final C58942lE A08 = ECH.A0c("savedRepliesFbAttachmentId", (byte) 11);

    public static void A00(H53 h53) {
        if (h53.savedReplyId == null) {
            throw FEj.A02(h53, "Required field 'savedReplyId' was not present! Struct: ");
        }
        if (h53.savedRepliesAction == null) {
            throw FEj.A02(h53, "Required field 'savedRepliesAction' was not present! Struct: ");
        }
        if (h53.message == null) {
            throw FEj.A02(h53, "Required field 'message' was not present! Struct: ");
        }
        if (h53.savedRepliesTimestamp == null) {
            throw FEj.A02(h53, "Required field 'savedRepliesTimestamp' was not present! Struct: ");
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
        if (this.savedReplyId != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.savedReplyId);
        }
        if (this.savedRepliesAction != null) {
            abstractC30253EFc.A0y(A06);
            FPQ fpq = this.savedRepliesAction;
            abstractC30253EFc.A0w(fpq == null ? 0 : fpq.value);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.title);
        }
        if (this.message != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.message);
        }
        if (this.lastTimeUsed != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.lastTimeUsed);
        }
        if (this.usageCount != null) {
            abstractC30253EFc.A0y(A0C);
            C18Q.A0T(abstractC30253EFc, this.usageCount);
        }
        if (this.creationTime != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.creationTime);
        }
        if (this.fullscreenImageUrl != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.fullscreenImageUrl);
        }
        if (this.listPreviewImageUrl != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.listPreviewImageUrl);
        }
        if (this.composerPreviewImageUrl != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.composerPreviewImageUrl);
        }
        if (this.savedRepliesTimestamp != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.savedRepliesTimestamp);
        }
        if (this.savedRepliesFbattachmentUrl != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.savedRepliesFbattachmentUrl);
        }
        if (this.savedRepliesFbAttachmentId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.savedRepliesFbAttachmentId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H53) {
                    H53 h53 = (H53) obj;
                    Long l = this.savedReplyId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h53.savedReplyId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        FPQ fpq = this.savedRepliesAction;
                        boolean zA1S2 = AnonymousClass001.A1S(fpq);
                        FPQ fpq2 = h53.savedRepliesAction;
                        if (GTE.A06(fpq, fpq2, zA1S2, AnonymousClass001.A1S(fpq2))) {
                            String str = this.title;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h53.title;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.message;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = h53.message;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    Long l3 = this.lastTimeUsed;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = h53.lastTimeUsed;
                                    if (GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
                                        Long l5 = this.usageCount;
                                        boolean zA1S6 = AnonymousClass001.A1S(l5);
                                        Long l6 = h53.usageCount;
                                        if (GTE.A0B(l5, l6, zA1S6, AnonymousClass001.A1S(l6))) {
                                            Long l7 = this.creationTime;
                                            boolean zA1S7 = AnonymousClass001.A1S(l7);
                                            Long l8 = h53.creationTime;
                                            if (GTE.A0B(l7, l8, zA1S7, AnonymousClass001.A1S(l8))) {
                                                String str5 = this.fullscreenImageUrl;
                                                boolean zA1S8 = AnonymousClass001.A1S(str5);
                                                String str6 = h53.fullscreenImageUrl;
                                                if (GTE.A0D(str5, str6, zA1S8, AnonymousClass001.A1S(str6))) {
                                                    String str7 = this.listPreviewImageUrl;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str7);
                                                    String str8 = h53.listPreviewImageUrl;
                                                    if (GTE.A0D(str7, str8, zA1S9, AnonymousClass001.A1S(str8))) {
                                                        String str9 = this.composerPreviewImageUrl;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str9);
                                                        String str10 = h53.composerPreviewImageUrl;
                                                        if (GTE.A0D(str9, str10, zA1S10, AnonymousClass001.A1S(str10))) {
                                                            Long l9 = this.savedRepliesTimestamp;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l9);
                                                            Long l10 = h53.savedRepliesTimestamp;
                                                            if (GTE.A0B(l9, l10, zA1S11, AnonymousClass001.A1S(l10))) {
                                                                String str11 = this.savedRepliesFbattachmentUrl;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str11);
                                                                String str12 = h53.savedRepliesFbattachmentUrl;
                                                                if (GTE.A0D(str11, str12, zA1S12, AnonymousClass001.A1S(str12))) {
                                                                    String str13 = this.savedRepliesFbAttachmentId;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str13);
                                                                    String str14 = h53.savedRepliesFbAttachmentId;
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
        return Arrays.deepHashCode(new Object[]{this.savedReplyId, this.savedRepliesAction, this.title, this.message, this.lastTimeUsed, this.usageCount, this.creationTime, this.fullscreenImageUrl, this.listPreviewImageUrl, this.composerPreviewImageUrl, this.savedRepliesTimestamp, this.savedRepliesFbattachmentUrl, this.savedRepliesFbAttachmentId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
