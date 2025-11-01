package com.facebook.dialtone.whitelist;

import android.os.SystemClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1F6;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28471Ev;
import p000X.C39303Ilo;
import p000X.C47P;
import p000X.EnumC39934IxH;
import p000X.InterfaceC90164Io;

/* loaded from: classes8.dex */
public final class DialtoneWhitelistRegexes {
    public static final List A04;
    public static final List A05;
    public static final List A06;
    public static final List A07;
    public C47P A01;
    public final C0M4 A02;
    public final Map A03 = AnonymousClass001.A0w();
    public long A00 = 0;

    static {
        String[] strArr = new String[48];
        boolean zA1X = C18O.A1X(new String[]{"thumbnail", "map", "about", "privacy", "small_photo", "stories_background", "search", "search_typeahead", "bookmarks", "event_dashboard", "event_suggestions", "event_subscriptions", "page_events_list", "event_profile_pic", "composer", "inline_composer", "InlineComposerProfileComponentSpec", "notifications_view", "dbl", "reaction_dialog", "attachment_icon", "iorg_common", "qr_code", "feed_awesomizer", "creative_editing_in_composer", "bookmark_item_icon", "app_icon_image"}, strArr);
        System.arraycopy(new String[]{"notification_image", "NotificationsComponentSpec", "life_event_icon", "preview", "iorg_image_view", "attachment_profile_image", ".*megaphone_.*", "fbui_content_view_thumbnail", "map_url_image", "new_place_creation", "group_admin_cog_icon", "landing", "add_member", "GroupsTargetedTabGroupListItemThumbnail", "messenger_image", "qp_image", "fresco_impl", "zero_optin_interstitial", "dialtone_optin_interstitial", "lightswitch_optin_interstitial", "effects_bottom_tray_in_stories"}, zA1X ? 1 : 0, strArr, 27, 21);
        A06 = Arrays.asList(strArr);
        A04 = Arrays.asList("video_cover_image", "inline_video_cover_image", "page_identity_video", "reaction_dialog_videos");
        String[] strArr2 = new String[31];
        System.arraycopy(new String[]{"^/follow/feedsources.*", "^/ads/preference.*", "^/settings.*", "^/help/android-app.*", "^/\\d.*/allactivity.*", "^(https?|ftp|file)://(.*).facebook.com(.*)privacy/.*", "^/about/privacy.*", "^(https?|ftp|file)://(.*).facebook.com(.*)policies/.*", "^/about/basics/.*", "https://m.facebook.com/help/contact/.*", "^/report.*", "^(https?|ftp|file)://(.*).facebook.com(.*)terms/.*", "^/trust.*", "^/policy.*", "^(https?|ftp|file)://(.*).facebook.com(.*)communitystandards/.*", "^/ad_guidelines.*", "^/page_guidelines.*", "^/payments_terms.*", "^/help.*", "^/pages/create.*", "https://m.facebook.com/groups/create/.*", "^/invite/history.*", "https://(www|m).facebook.com/safetycheck.*", "^(https://m.facebook.com)?/zero/toggle/settings($|\\?.*$|/.*$)", "https://(www|m).facebook.com/events/birthdays.*", "https://m.facebook.com/.*/about.*", "https://m.facebook.com/timeline/app_section/.*"}, zA1X ? 1 : 0, strArr2, zA1X ? 1 : 0, 27);
        System.arraycopy(new String[]{"^/allactivity/options\\?id=.*", "^https://m.facebook.com/a/approval_queue/.*", "^/survey.*", "^/legal/thirdpartynotices"}, zA1X ? 1 : 0, strArr2, 27, 4);
        A05 = Arrays.asList(strArr2);
        A07 = Arrays.asList("^(https?)://(m-|z-m-|z-1-|z-n-|)static\\.(ak|xx)\\.fbcdn\\.net/rsrc\\.php($|\\?.*$|/.*$)", "^file:/.*", "^res:/.*", "^(https?)://z-m.*t[^/-]+\\.2200-6.*", "^https://www.facebook.com/images/assets_DO_NOT_HARDCODE/facebook_operator_services_zero_rating_education_ui/.*", "^(https?)://www.facebook.com/profile/pic.php.*", ".*143086968_2856368904622192_1959732218791162458_n.png.*");
    }

    public DialtoneWhitelistRegexes() {
        C271818c c271818cA0G = AbstractC93744aC.A0G();
        C47P c47p = (C47P) C272118f.A01(98421);
        this.A02 = c271818cA0G;
        this.A01 = c47p;
    }

    public static ArrayList A00(Collection collection) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayListA0u.add(Pattern.compile(AnonymousClass001.A0h(it), 2));
        }
        return arrayListA0u;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[Catch: all -> 0x00b9, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000d, B:28:0x00af, B:7:0x0015, B:9:0x0020, B:11:0x0034, B:19:0x0073, B:21:0x0077, B:23:0x007d, B:25:0x0083, B:26:0x00a0, B:16:0x005f, B:18:0x0069, B:15:0x0050, B:27:0x00a9), top: B:36:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ImmutableSet A01(EnumC39934IxH enumC39934IxH) {
        Iterable iterableA08;
        String strBGF;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.A00;
        if (j == 0 || jUptimeMillis - j > 7200000) {
            C1BN.A0B();
            for (EnumC39934IxH enumC39934IxH2 : EnumC39934IxH.values()) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                String strBGG = interfaceC90164IoA08.BGG(enumC39934IxH2.mMobileConfigSpecifier, "XCONFIG_FETCH_DID_NOT_RETURN_RESULTS");
                if ("XCONFIG_FETCH_DID_NOT_RETURN_RESULTS".equals(strBGG)) {
                    iterableA08 = (ImmutableCollection) this.A03.get(enumC39934IxH2);
                    if (iterableA08 == null) {
                    }
                } else {
                    try {
                        List list = (List) this.A01.A0N(new C39303Ilo(this), strBGG);
                        Preconditions.checkNotNull(list);
                        iterableA08 = ImmutableSet.A08(A00(list));
                    } catch (Exception e) {
                        C18N.A0I(this.A02).softReport("getWhitelistedTagRegexes", e.getMessage(), e);
                    }
                    if (iterableA08 == null) {
                        iterableA08 = (ImmutableCollection) this.A03.get(enumC39934IxH2);
                        if (iterableA08 == null) {
                            iterableA08 = ImmutableSet.A08(A00(enumC39934IxH2.mWhitePatternList));
                        }
                    }
                }
                C28471Ev c28471Ev = enumC39934IxH2.mMobileConfigExperimentalSpecifier;
                if (c28471Ev != null && (strBGF = interfaceC90164IoA08.BGF(c28471Ev)) != null && !strBGF.isEmpty()) {
                    ArrayList arrayListA00 = A00(Arrays.asList(strBGF.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)));
                    C1F6 c1f6 = new C1F6();
                    c1f6.A07(iterableA08);
                    c1f6.A07(arrayListA00);
                    iterableA08 = c1f6.build();
                }
                this.A03.put(enumC39934IxH2, iterableA08);
            }
            this.A00 = SystemClock.uptimeMillis();
        }
        return (ImmutableSet) this.A03.get(enumC39934IxH);
    }
}
