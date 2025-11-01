package com.facebook.zero.protocol.results;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class FetchZeroInterstitialContentResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FetchZeroInterstitialContentResultDeserializer() {
        this.A00 = FetchZeroInterstitialContentResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:97:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FetchZeroInterstitialContentResultDeserializer.class) {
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
                    case -2060497896:
                        if (str.equals("subtitle")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSubTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2050068389:
                        if (str.equals("detail_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mDetailText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2010541977:
                        if (str.equals("clickable_link_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mClickableLinkUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -877823861:
                        if (str.equals("image_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mImageUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -804235987:
                        if (str.equals("campaign_token_to_refresh_type")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mCampaignTokenToRefreshType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -66388370:
                        if (str.equals("secondary_button_intent_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSecondaryButtonIntentUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 27465611:
                        if (str.equals("facepile_profile_picture_urls")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(FetchZeroInterstitialContentResult.class.getDeclaredField("mProfilePictureUrls"), String.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mTitle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 507156368:
                        if (str.equals("description_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mDescriptionText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 673895027:
                        if (str.equals("secondary_button_override_back_only")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSecondaryButtonOverrideBackOnly");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 883189145:
                        if (str.equals("should_use_default_image")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mShouldUseDefaultImage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 933194854:
                        if (str.equals("primary_button_action")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mPrimaryButtonAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1597169752:
                        if (str.equals("secondary_button_action")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSecondaryButtonAction");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1680240221:
                        if (str.equals("facepile_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mFacepileText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1687128430:
                        if (str.equals("secondary_button_step")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSecondaryButtonStep");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1687144399:
                        if (str.equals("secondary_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mSecondaryButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1932247292:
                        if (str.equals("primary_button_step")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mPrimaryButtonStep");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1932263261:
                        if (str.equals("primary_button_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mPrimaryButtonText");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1947652988:
                        if (str.equals("primary_button_intent_url")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mPrimaryButtonIntentUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2097666357:
                        if (str.equals("clickable_link_text")) {
                            fbJsonFieldA0B = C18Q.A0A(FetchZeroInterstitialContentResult.class, "mClickableLinkText");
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
