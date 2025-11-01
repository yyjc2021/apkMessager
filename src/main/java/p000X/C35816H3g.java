package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H3g */
/* loaded from: classes7.dex */
public final class C35816H3g implements InterfaceC36431HSl, Serializable, Cloneable {
    public C35824H3o backgroundColorInfo;
    public Boolean canShowStoryInThread;
    public C35826H3q defaultBackground;
    public String frameStyle;
    public Boolean hasLongTextMetadata;
    public Boolean hasMediaText;
    public Boolean isProfilePictureStory;
    public List mentions;
    public C35759H1b montageAttribution;
    public C35789H2f montageBusinessPlatformMetadata;
    public List montageStoryOverlays;
    public List shareAttachmentIds;
    public List shareAttachments;
    public Long textFormatPresetId;
    public static final C58942lE A03 = ECF.A0z("frameStyle", (byte) 11, 1);
    public static final C58942lE A07 = ECF.A0z("mentions", (byte) 15, 2);
    public static final C58942lE A0A = ECK.A0w("montageStoryOverlays", (byte) 15);
    public static final C58942lE A09 = ECF.A0z("montageBusinessPlatformMetadata", (byte) 12, 4);
    public static final C58942lE A08 = ECH.A0Y("montageAttribution", (byte) 12);
    public static final C58942lE A0D = ECF.A0z("textFormatPresetId", (byte) 10, 6);
    public static final C58942lE A0C = ECH.A0a("shareAttachmentIds", (byte) 15);
    public static final C58942lE A0B = ECK.A0x("shareAttachments", (byte) 15);
    public static final C58942lE A02 = ECH.A0b("defaultBackground", (byte) 12);
    public static final C58942lE A00 = ECF.A0z("backgroundColorInfo", (byte) 12, 10);
    public static final C58942lE A01 = ECF.A0z("canShowStoryInThread", (byte) 2, 11);
    public static final C58942lE A04 = ECF.A0z("hasLongTextMetadata", (byte) 2, 12);
    public static final C58942lE A05 = ECH.A0c("hasMediaText", (byte) 2);
    public static final C58942lE A06 = ECK.A0y("isProfilePictureStory", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.frameStyle != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.frameStyle);
        }
        if (this.mentions != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.mentions, (byte) 10);
            Iterator it = this.mentions.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.montageStoryOverlays != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.montageStoryOverlays, (byte) 12);
            Iterator it2 = this.montageStoryOverlays.iterator();
            while (it2.hasNext()) {
                H08.A06(abstractC30253EFc, it2);
            }
        }
        if (this.montageBusinessPlatformMetadata != null) {
            abstractC30253EFc.A0y(A09);
            this.montageBusinessPlatformMetadata.DM3(abstractC30253EFc);
        }
        if (this.montageAttribution != null) {
            abstractC30253EFc.A0y(A08);
            this.montageAttribution.DM3(abstractC30253EFc);
        }
        if (this.textFormatPresetId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.textFormatPresetId);
        }
        if (this.shareAttachmentIds != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.shareAttachmentIds, (byte) 10);
            Iterator it3 = this.shareAttachmentIds.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it3);
            }
        }
        if (this.shareAttachments != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.shareAttachments, (byte) 12);
            Iterator it4 = this.shareAttachments.iterator();
            while (it4.hasNext()) {
                H08.A06(abstractC30253EFc, it4);
            }
        }
        if (this.defaultBackground != null) {
            abstractC30253EFc.A0y(A02);
            this.defaultBackground.DM3(abstractC30253EFc);
        }
        if (this.backgroundColorInfo != null) {
            abstractC30253EFc.A0y(A00);
            this.backgroundColorInfo.DM3(abstractC30253EFc);
        }
        if (this.canShowStoryInThread != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.canShowStoryInThread);
        }
        if (this.hasLongTextMetadata != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasLongTextMetadata);
        }
        if (this.hasMediaText != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hasMediaText);
        }
        if (this.isProfilePictureStory != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isProfilePictureStory);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35816H3g) {
                    C35816H3g c35816H3g = (C35816H3g) obj;
                    String str = this.frameStyle;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35816H3g.frameStyle;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        List list = this.mentions;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35816H3g.mentions;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            List list3 = this.montageStoryOverlays;
                            boolean zA1S3 = AnonymousClass001.A1S(list3);
                            List list4 = c35816H3g.montageStoryOverlays;
                            if (GTE.A0E(list3, list4, zA1S3, AnonymousClass001.A1S(list4))) {
                                C35789H2f c35789H2f = this.montageBusinessPlatformMetadata;
                                boolean zA1S4 = AnonymousClass001.A1S(c35789H2f);
                                C35789H2f c35789H2f2 = c35816H3g.montageBusinessPlatformMetadata;
                                if (GTE.A05(c35789H2f, c35789H2f2, zA1S4, AnonymousClass001.A1S(c35789H2f2))) {
                                    C35759H1b c35759H1b = this.montageAttribution;
                                    boolean zA1S5 = AnonymousClass001.A1S(c35759H1b);
                                    C35759H1b c35759H1b2 = c35816H3g.montageAttribution;
                                    if (GTE.A05(c35759H1b, c35759H1b2, zA1S5, AnonymousClass001.A1S(c35759H1b2))) {
                                        Long l = this.textFormatPresetId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = c35816H3g.textFormatPresetId;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            List list5 = this.shareAttachmentIds;
                                            boolean zA1S7 = AnonymousClass001.A1S(list5);
                                            List list6 = c35816H3g.shareAttachmentIds;
                                            if (GTE.A0E(list5, list6, zA1S7, AnonymousClass001.A1S(list6))) {
                                                List list7 = this.shareAttachments;
                                                boolean zA1S8 = AnonymousClass001.A1S(list7);
                                                List list8 = c35816H3g.shareAttachments;
                                                if (GTE.A0E(list7, list8, zA1S8, AnonymousClass001.A1S(list8))) {
                                                    C35826H3q c35826H3q = this.defaultBackground;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35826H3q);
                                                    C35826H3q c35826H3q2 = c35816H3g.defaultBackground;
                                                    if (GTE.A05(c35826H3q, c35826H3q2, zA1S9, AnonymousClass001.A1S(c35826H3q2))) {
                                                        C35824H3o c35824H3o = this.backgroundColorInfo;
                                                        boolean zA1S10 = AnonymousClass001.A1S(c35824H3o);
                                                        C35824H3o c35824H3o2 = c35816H3g.backgroundColorInfo;
                                                        if (GTE.A05(c35824H3o, c35824H3o2, zA1S10, AnonymousClass001.A1S(c35824H3o2))) {
                                                            Boolean bool = this.canShowStoryInThread;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bool);
                                                            Boolean bool2 = c35816H3g.canShowStoryInThread;
                                                            if (GTE.A07(bool, bool2, zA1S11, AnonymousClass001.A1S(bool2))) {
                                                                Boolean bool3 = this.hasLongTextMetadata;
                                                                boolean zA1S12 = AnonymousClass001.A1S(bool3);
                                                                Boolean bool4 = c35816H3g.hasLongTextMetadata;
                                                                if (GTE.A07(bool3, bool4, zA1S12, AnonymousClass001.A1S(bool4))) {
                                                                    Boolean bool5 = this.hasMediaText;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(bool5);
                                                                    Boolean bool6 = c35816H3g.hasMediaText;
                                                                    if (GTE.A07(bool5, bool6, zA1S13, AnonymousClass001.A1S(bool6))) {
                                                                        Boolean bool7 = this.isProfilePictureStory;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(bool7);
                                                                        Boolean bool8 = c35816H3g.isProfilePictureStory;
                                                                        if (!GTE.A07(bool7, bool8, zA1S14, AnonymousClass001.A1S(bool8))) {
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
        return Arrays.deepHashCode(new Object[]{this.frameStyle, this.mentions, this.montageStoryOverlays, this.montageBusinessPlatformMetadata, this.montageAttribution, this.textFormatPresetId, this.shareAttachmentIds, this.shareAttachments, this.defaultBackground, this.backgroundColorInfo, this.canShowStoryInThread, this.hasLongTextMetadata, this.hasMediaText, this.isProfilePictureStory});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
