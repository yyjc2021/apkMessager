package com.facebook.ipc.composer.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class ComposerShareParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ComposerShareParamsDeserializer() {
        this.A00 = ComposerShareParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:103:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ComposerShareParamsDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1697508489:
                        if (str.equals("is_reshare")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "isReshare");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1581654599:
                        if (str.equals("shareable")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "shareable");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1551221020:
                        if (str.equals("link_for_share")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "linkForShare");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1451327053:
                        if (str.equals("allow_music_attachment")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "allowMusicAttachment");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1246061706:
                        if (str.equals("gif_id")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "gifId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1059655747:
                        if (str.equals("background_color_gradient")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "backgroundGradientColor");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -928628738:
                        if (str.equals("is_gif_picker_share")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "isGifPickerShare");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -854073457:
                        if (str.equals("confirmation_dialog_config")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "confirmationDialogConfig");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -801610484:
                        if (str.equals("share_attachment_preview")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "attachmentPreview");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -644275166:
                        if (str.equals("music_platform_share_entity_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "musicPlatformShareEntityUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -589317636:
                        if (str.equals("reshare_context")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "reshareContext");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -557123643:
                        if (str.equals("nt_attachment_preview")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "nativeTemplatePreview");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -380219146:
                        if (str.equals("gif_source")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "gifSource");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -291556510:
                        if (str.equals("share_tracking_type")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "shareTrackingType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 159473141:
                        if (str.equals("share_scrape_data")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "shareScrapeData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 875391649:
                        if (str.equals("is_ticketing_share")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "isTicketingShare");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1072159332:
                        if (str.equals("internal_linkable_id")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "internalLinkableId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1176267543:
                        if (str.equals("share_tracking")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "shareTracking");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1282501904:
                        if (str.equals("quote_text")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "quoteText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1405866783:
                        if (str.equals("shared_from_post_id")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "sharedFromPostId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1746464963:
                        if (str.equals("accessibility_label")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "accessibilityLabel");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2056834484:
                        if (str.equals("shared_story_title")) {
                            fbJsonFieldA0B = C18Q.A0A(ComposerShareParams.class, "sharedStoryTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
