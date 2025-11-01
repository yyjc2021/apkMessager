package com.facebook.ipc.composer.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC50866Og1;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class ComposerShareParamsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ComposerShareParamsSerializer(), ComposerShareParams.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ComposerShareParams composerShareParams = (ComposerShareParams) obj;
        if (composerShareParams == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerShareParams.attachmentPreview, "share_attachment_preview");
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerShareParams.shareable, "shareable");
        AbstractC39481nm.A0E(c4mk, "link_for_share", composerShareParams.linkForShare);
        AbstractC39481nm.A0E(c4mk, "accessibility_label", composerShareParams.accessibilityLabel);
        AbstractC39481nm.A0E(c4mk, "share_tracking", composerShareParams.shareTracking);
        AbstractC39481nm.A0E(c4mk, "share_tracking_type", composerShareParams.shareTrackingType);
        AbstractC39481nm.A0E(c4mk, "quote_text", composerShareParams.quoteText);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerShareParams.reshareContext, "reshare_context");
        boolean z = composerShareParams.isReshare;
        c4mk.A16("is_reshare");
        c4mk.A1D(z);
        boolean z2 = composerShareParams.isTicketingShare;
        c4mk.A16("is_ticketing_share");
        c4mk.A1D(z2);
        boolean z3 = composerShareParams.isGifPickerShare;
        c4mk.A16("is_gif_picker_share");
        c4mk.A1D(z3);
        AbstractC39481nm.A0E(c4mk, "gif_source", composerShareParams.gifSource);
        AbstractC39481nm.A0E(c4mk, "gif_id", composerShareParams.gifId);
        AbstractC39481nm.A0E(c4mk, "internal_linkable_id", composerShareParams.internalLinkableId);
        AbstractC39481nm.A0E(c4mk, "share_scrape_data", composerShareParams.shareScrapeData);
        AbstractC39481nm.A0E(c4mk, "shared_from_post_id", composerShareParams.sharedFromPostId);
        AbstractC39481nm.A0E(c4mk, "shared_story_title", composerShareParams.sharedStoryTitle);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerShareParams.backgroundGradientColor, "background_color_gradient");
        AbstractC39481nm.A0E(c4mk, "music_platform_share_entity_uri", composerShareParams.musicPlatformShareEntityUri);
        AbstractC50866Og1.A1I(c4mk, "allow_music_attachment", composerShareParams.allowMusicAttachment);
    }
}
