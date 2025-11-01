package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2vo */
/* loaded from: classes2.dex */
public final class C64352vo extends C84783ws {

    /* renamed from: $t */
    public final int f271$t;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlin.jvm.functions.Function1] */
    public C64352vo(int i) {
        Class cls;
        Class cls2;
        int i2;
        long j;
        int i3;
        String str;
        String str2;
        Class<C58462jc> cls3;
        Class cls4;
        int i4;
        long j2;
        boolean z;
        int i5;
        String str3;
        String str4;
        Class cls5;
        Class cls6;
        int i6;
        long j3;
        boolean z2;
        int i7;
        String str5;
        String str6;
        Class cls7;
        Class cls8;
        int i8;
        long j4;
        int i9;
        boolean z3;
        String str7;
        String strA00;
        this.f271$t = i;
        switch (i) {
            case 0:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -865856695;
                j = 2271677755L;
                i3 = 0;
                str = "ViewerConfigurationQuery";
                str2 = "viewer";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 1:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1968494963;
                j4 = 1968494963;
                i9 = 0;
                z3 = true;
                str7 = "AddressTypeAheadQuery";
                strA00 = "city_street_search";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 2:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1259472338;
                j4 = 1259472338;
                i9 = 0;
                z3 = true;
                str7 = "FetchFacebookEmployeeStatusQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 3:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 562066770;
                j4 = 562066770;
                i9 = 0;
                z3 = true;
                str7 = "GetLoggedInUserQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 4:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1199408042;
                j4 = 1199408042;
                i9 = 0;
                z3 = true;
                str7 = "FbBloksActionRootQuery";
                strA00 = "fb_bloks_action";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 5:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 105373461;
                j4 = 105373461;
                i9 = 0;
                z3 = true;
                str7 = "FbBloksAppRootQuery";
                strA00 = "fb_bloks_app";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 6:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1869717315;
                j4 = 1869717315;
                i9 = 0;
                z3 = true;
                str7 = "FBExtensionValidateAppRootCall";
                strA00 = "fb_extension_validate_app";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 7:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1718757372;
                j4 = 1718757372;
                i9 = 0;
                z3 = true;
                str7 = "BusinessIntegrityGDPRConsentFlowQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 8:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = 1916665887;
                j3 = 1916665887;
                z2 = true;
                i7 = 0;
                str5 = "FetchContactsByIdsQuery";
                str6 = "nodes";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 9:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = 1659519751;
                j3 = 1659519751;
                z2 = true;
                i7 = 0;
                str5 = "FetchContactsByProfileIdsQuery";
                str6 = "nodes";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 10:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1582000961;
                j4 = 2712966335L;
                i9 = 0;
                z3 = true;
                str7 = "FetchContactsCoefficientQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 11:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1743032562;
                j = 2551934734L;
                i3 = 0;
                str = "FetchContactsDeltaQuery";
                str2 = "viewer";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 12:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 891913341;
                j4 = 891913341;
                i9 = 0;
                z3 = true;
                str7 = "FetchContactsFullQueryUnordered";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 13:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 460581498;
                j4 = 460581498;
                i9 = 0;
                z3 = true;
                str7 = "FetchContactsFullWithAfterQueryUnordered";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 14:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 768318285;
                j4 = 768318285;
                i9 = 0;
                z3 = true;
                str7 = "FetchPaymentEligibleContactsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 15:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1736720965;
                j4 = 1736720965;
                i9 = 0;
                z3 = true;
                str7 = "FetchPaymentEligibleContactsSearchQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 16:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -2144664334;
                j4 = 2150302962L;
                i9 = 0;
                z3 = true;
                str7 = "FetchTopContactsByCFPHatCoefficientQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 17:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1348367403;
                j = 3711637528L;
                i3 = 0;
                str = "FetchVideoBroadcastPollerShortQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 18:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 205078204;
                j4 = 205078204;
                i9 = 0;
                z3 = true;
                str7 = "FbAvatarStickerQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 19:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = -1720196058;
                j3 = 2574771238L;
                z2 = true;
                i7 = 0;
                str5 = "ContactpointConsentsQuery";
                str6 = "contactpoint_consents";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 20:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 959606570;
                j4 = 959606570;
                i9 = 0;
                z3 = true;
                str7 = "FetchInterstitials";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 21:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 148674122;
                j4 = 148674122;
                i9 = 0;
                z3 = true;
                str7 = "InternalBotNameSearchQuery";
                strA00 = "entities_named";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 22:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 373625576;
                j4 = 373625576;
                i9 = 0;
                z3 = true;
                str7 = "CommerceOrderReceiptQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 23:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 87353603;
                j4 = 87353603;
                i9 = 0;
                z3 = true;
                str7 = "CommerceReceiptListQuery";
                strA00 = "me";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 24:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -25927196;
                j4 = 4269040100L;
                i9 = 0;
                z3 = true;
                str7 = "CommerceShipmentQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 25:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1878538789;
                j4 = 1878538789;
                i9 = 0;
                z3 = true;
                str7 = "BusinessContextProfileHeaderSectionQuery";
                strA00 = "page";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 26:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 231238938;
                j4 = 231238938;
                i9 = 0;
                z3 = true;
                str7 = "BusinessContextProfileInformationSectionQuery";
                strA00 = "page";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 27:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1006936691;
                j4 = 3288030605L;
                i9 = 0;
                z3 = true;
                str7 = "PIIBusinessProfileQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 28:
                cls7 = C99H.class;
                cls8 = null;
                i8 = -348170645;
                j4 = 3946796651L;
                i9 = 0;
                z3 = true;
                str7 = "MessengerPlatformLandingPageQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 29:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 604635754;
                j4 = 604635754;
                i9 = 0;
                z3 = true;
                str7 = "PlatformAskPermissionsQuery";
                strA00 = "messenger_platform_permission";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 30:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 735388076;
                j4 = 735388076;
                i9 = 0;
                z3 = true;
                str7 = "PlatformGetGrantedPermissionsQuery";
                strA00 = "messenger_platform_permission";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 31:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 2041658831;
                j4 = 2041658831;
                i9 = 0;
                z3 = true;
                str7 = "MessengerPlatformMediaAttachmentPreviewQuery";
                strA00 = "messenger_platform_media_attachment_preview_info";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 32:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 454429480;
                j4 = 454429480;
                i9 = 0;
                z3 = true;
                str7 = "MontageAdsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1989075968;
                j4 = 2305891328L;
                i9 = 0;
                z3 = true;
                str7 = "PlatformQuickReplyUserFuzzyLocationQuery";
                strA00 = "in_thread_user_fuzzy_location_search";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 34:
                cls5 = B83.class;
                cls6 = null;
                i6 = 314570322;
                j3 = 249757395;
                z2 = true;
                i7 = 0;
                str5 = "ThreadThemes";
                str6 = "messenger_thread_themes";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1716050404;
                j4 = 1716050404;
                i9 = 0;
                z3 = true;
                str7 = "MsgrPeopleYouMayKnowQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 36:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 131417058;
                j = 966639449;
                i3 = 0;
                str = "AppAttributionQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1906773156;
                j4 = 2388194140L;
                i9 = 0;
                z3 = true;
                str7 = "BusinessNameSearchQuery";
                strA00 = "entities_named";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1720896223;
                j4 = 1720896223;
                i9 = 0;
                z3 = true;
                str7 = "FileAttachmentUrlQuery";
                strA00 = "message";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1393255946;
                j4 = 2901711350L;
                i9 = 0;
                z3 = true;
                str7 = "MessageContextQuery";
                strA00 = "messenger_message_context";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = -1030923629;
                j3 = 1153606236;
                z2 = true;
                i7 = 0;
                str5 = "MessagesQuery";
                str6 = "messages";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1660956749;
                j4 = 2634010547L;
                i9 = 0;
                z3 = true;
                str7 = "MoreMessagesQuery";
                strA00 = "message_thread";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1013712840;
                j4 = 1013712840;
                i9 = 0;
                z3 = true;
                str7 = "MoreThreadsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -46063448;
                j4 = 4248903848L;
                i9 = 0;
                z3 = true;
                str7 = "ThreadListQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 44:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = 1517090099;
                j3 = 2614284828L;
                z2 = true;
                i7 = 0;
                str5 = "ThreadQuery";
                str6 = "message_threads";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 45:
                cls5 = EL3.class;
                cls6 = null;
                i6 = 567424580;
                j3 = 1288917464;
                z2 = true;
                i7 = 0;
                str5 = "UsersQuery";
                str6 = "messaging_actors";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 46:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = -1486366920;
                j3 = 2808600376L;
                z2 = true;
                i7 = 0;
                str5 = "GroupApprovalQuery";
                str6 = "messaging_actors";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 47:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1958351858;
                j4 = 2336615438L;
                i9 = 0;
                z3 = true;
                str7 = "GroupAudienceSearchQuery";
                strA00 = "group_address";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -182867242;
                j4 = 4112100054L;
                i9 = 0;
                z3 = true;
                str7 = "ThreadWhitelistAudienceSearchQuery";
                strA00 = "message_thread";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 49:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1649765866;
                j4 = 1649765866;
                i9 = 0;
                z3 = true;
                str7 = "InboxV2Query";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                cls3 = C58462jc.class;
                cls4 = null;
                i4 = 2144899266;
                j2 = 2144899266;
                z = true;
                i5 = 0;
                str3 = "FRXEvidenceProfileSearch";
                str4 = "cix_frx_evidence_profile_search";
                super(cls3, cls4, str3, str4, "fbandroid", cls4, i4, i5, j2, j2, z, z);
                break;
            case 51:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1277892520;
                j4 = 1277892520;
                i9 = 0;
                z3 = true;
                str7 = "FetchUserNameQuery";
                strA00 = "username";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 52:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1891176223;
                j4 = 1891176223;
                i9 = 0;
                z3 = true;
                str7 = "NearbyPlacesQuery";
                strA00 = "checkin_search_query";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 53:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 814015129;
                j = 394067999;
                i3 = 0;
                str = "MarketplaceBannerMessageThreadQuery";
                str2 = "message_thread";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 54:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 1698119993;
                j = 1080272224;
                i3 = 0;
                str = "MarketplaceBannerMessageableItemQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 55:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -2068813157;
                j4 = 2226154139L;
                i9 = 0;
                z3 = true;
                str7 = "DownloadImageFragment";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1954232593;
                j4 = 2340734703L;
                i9 = 0;
                z3 = true;
                str7 = "MessengerSettingsKidsSectionQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 57:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 1068851160;
                j = 1068851160;
                i3 = 0;
                str = "FetchMontageArchiveQuery";
                str2 = "viewer";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 58:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -266937800;
                j = 3062649732L;
                i3 = 0;
                str = "FetchMontageArtItemsQuery";
                str2 = "montage_art_items";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 59:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1178837006;
                j4 = 1178837006;
                i9 = 0;
                z3 = true;
                str7 = "FetchMontageArtPickerCompositionQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 60:
                cls = C31689Eqq.class;
                cls2 = null;
                i2 = 576960610;
                j = 3595988340L;
                i3 = 0;
                str = "FetchMontageArtPickerMontageStickerQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 61:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1535174612;
                j4 = 1535174612;
                i9 = 0;
                z3 = true;
                str7 = "FetchMontageArtPickerQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 62:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1479939821;
                j = 3817946669L;
                i3 = 0;
                str = "FetchMontageArtPickerSectionPageQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1945760258;
                j4 = 2349207038L;
                i9 = 0;
                z3 = true;
                str7 = "FetchMontageFeaturedArtSectionQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 64:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1884963464;
                j4 = 2410003832L;
                i9 = 0;
                z3 = true;
                str7 = "FetchMontageFontQuery";
                strA00 = "montage_text_style_group";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 65:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1702451298;
                j4 = 2592515998L;
                i9 = 0;
                z3 = true;
                str7 = "FetchUnifiedStoriesBlockedParticipants";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 66:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -765974348;
                j4 = 3528992948L;
                i9 = 0;
                z3 = true;
                str7 = "FetchUnifiedStoriesCustomParticipants";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 67:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 2084267323;
                j4 = 2084267323;
                i9 = 0;
                z3 = true;
                str7 = "RequestOmniMontageSmartRepliesQuery";
                strA00 = "__typename";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 68:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1577221587;
                j4 = 2717745709L;
                i9 = 0;
                z3 = true;
                str7 = "BusinessInboxContactsQuery";
                strA00 = "page";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 69:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1788286037;
                j4 = 2506681259L;
                i9 = 0;
                z3 = true;
                str7 = "AdminedPages";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 70:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1863968103;
                j = 319955507;
                i3 = 0;
                str = "PollDetailQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 71:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 675392713;
                j = 3355913113L;
                i3 = 0;
                str = "FetchAppointmentExportDetail";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 72:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1762384702;
                j4 = 1762384702;
                i9 = 0;
                z3 = true;
                str7 = "FetchCalendarExportUpsell";
                strA00 = "page";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 73:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -2034717830;
                j4 = 2260249466L;
                i9 = 0;
                z3 = true;
                str7 = "ImmersiveProfileCommonCommunitiesGraphQuery";
                strA00 = "xfb_common_communities_and_chats_query";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 74:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1755515128;
                j4 = 1755515128;
                i9 = 0;
                z3 = true;
                str7 = "ImmersiveProfileCommonGroupChatsGraphQuery";
                strA00 = "xfb_common_communities_and_chats_query";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 75:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 459126911;
                j4 = 459126911;
                i9 = 0;
                z3 = true;
                str7 = "ImmersiveProfileSectionsQuery";
                strA00 = "user";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 76:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -747506849;
                j4 = 3547460447L;
                i9 = 0;
                z3 = true;
                str7 = "ProfileSectionsQuery";
                strA00 = "user";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 77:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 520379448;
                j4 = 520379448;
                i9 = 0;
                z3 = true;
                str7 = "ProfileHeaderSectionQuery";
                strA00 = "user";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 78:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -730694521;
                j4 = 3564272775L;
                i9 = 0;
                z3 = true;
                str7 = "GetLoggedInUserProfilePicQuery";
                strA00 = "me";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 79:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1452901983;
                j4 = 2842065313L;
                i9 = 0;
                z3 = true;
                str7 = "VideoChatLinkUpdateQuery";
                strA00 = "url";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 80:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 467740140;
                j4 = 467740140;
                i9 = 0;
                z3 = true;
                str7 = "MessageSearchMessageList";
                strA00 = "messenger_messages_search";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 81:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -172324435;
                j4 = 4122642861L;
                i9 = 0;
                z3 = true;
                str7 = "SearchEntitiesNamedQuery";
                strA00 = "entities_named";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 82:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 298565344;
                j4 = 298565344;
                i9 = 0;
                z3 = true;
                str7 = "FbIdToCursorQuery";
                strA00 = "message_thread";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 83:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -143948797;
                j = 4201835265L;
                i3 = 0;
                str = "SubsequentMediaQuery";
                str2 = "message_thread";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 84:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1003936475;
                j = 243561513;
                i3 = 0;
                str = "DisplayNamePreviewQuery";
                str2 = "name_change_preview";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 85:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -805817769;
                j4 = 3489149527L;
                i9 = 0;
                z3 = true;
                str7 = "MessageRequestsSnippet";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 86:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 115030648;
                j4 = 115030648;
                i9 = 0;
                z3 = true;
                str7 = "NativeMLModelFBLegacyQuery";
                strA00 = "aim_model_manifest";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 87:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 483533861;
                j4 = 483533861;
                i9 = 0;
                z3 = true;
                str7 = "FBMusicPickerMusicQuery";
                strA00 = "audio_asset";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 88:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1717019652;
                j4 = 1717019652;
                i9 = 0;
                z3 = true;
                str7 = "FBMusicPickerQuery";
                strA00 = "music_picker_container";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 89:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1220013304;
                j = 3074953992L;
                i3 = 0;
                str = "NativeTemplateAsyncQuery";
                str2 = "native_templates_async";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1616784377;
                j4 = 2678182919L;
                i9 = 0;
                z3 = true;
                str7 = "NativeTemplateQuery";
                strA00 = "native_templates_vc";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 91:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1760228678;
                j4 = 1760228678;
                i9 = 0;
                z3 = true;
                str7 = "NativeTemplateSearchQuery";
                strA00 = "nt_search";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 92:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 649161996;
                j4 = 649161996;
                i9 = 0;
                z3 = true;
                str7 = "AppointmentDetailQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 93:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 23166038;
                j4 = 23166038;
                i9 = 0;
                z3 = true;
                str7 = "AdAccountStatusQuery";
                strA00 = "ad_account";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 94:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 604414819;
                j4 = 604414819;
                i9 = 0;
                z3 = true;
                str7 = "P2pContextQuery";
                strA00 = "peer_to_peer_context";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 95:
                cls5 = C58462jc.class;
                cls6 = null;
                i6 = -2006491242;
                j3 = 2288476054L;
                z2 = true;
                i7 = 0;
                str5 = "FetchSenderEligibilitiesQuery";
                str6 = "nodes";
                super(cls5, cls6, str5, str6, "fbandroid", cls6, i6, i7, j3, j3, z2, i7);
                break;
            case 96:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1605018042;
                j4 = 2689949254L;
                i9 = 0;
                z3 = true;
                str7 = "FetchP2pPaypalFundingOptionsQuery";
                strA00 = "get_paypal_funding_options";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 97:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1320892934;
                j4 = 2974074362L;
                i9 = 0;
                z3 = true;
                str7 = "FetchP2PPaymentPhasesQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 98:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1828717680;
                j4 = 2466249616L;
                i9 = 0;
                z3 = true;
                str7 = "FetchPaymentAccountEnabledStatusQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 99:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1497235978;
                j4 = 2797731318L;
                i9 = 0;
                z3 = true;
                str7 = "FetchIncomingPaymentRequestsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 100:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 176323425;
                j4 = 176323425;
                i9 = 0;
                z3 = true;
                str7 = "FetchOutgoingPaymentRequestsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 101:
                cls = C45918LmQ.class;
                cls2 = null;
                i2 = -928754971;
                j = 822338404;
                i3 = 0;
                str = "FetchPaymentRequestQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 102:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1855475435;
                j4 = 1855475435;
                i9 = 0;
                z3 = true;
                str7 = "FetchAllThemesQuery";
                strA00 = "messenger_pay_theme_list";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 103:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1945516083;
                j4 = 2349451213L;
                i9 = 0;
                z3 = true;
                str7 = "FetchAllMoreTransactionsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 869450134;
                j4 = 869450134;
                i9 = 0;
                z3 = true;
                str7 = "FetchAllTransactionListQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 105:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1747102002;
                j4 = 1747102002;
                i9 = 0;
                z3 = true;
                str7 = "FetchIncomingMoreTransactionsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 106:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 748686106;
                j4 = 748686106;
                i9 = 0;
                z3 = true;
                str7 = "FetchIncomingTransactionListQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 107:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1796679498;
                j4 = 1796679498;
                i9 = 0;
                z3 = true;
                str7 = "FetchOutgoingMoreTransactionsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1498779562;
                j4 = 2796187734L;
                i9 = 0;
                z3 = true;
                str7 = "FetchOutgoingTransactionListQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 109:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 1899957318;
                j = 3487373018L;
                i3 = 0;
                str = "FetchPaymentTransactionQuery";
                str2 = "node";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 110:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 329547056;
                j = 2146136981;
                i3 = 0;
                str = "FBPaymentsReceiptView";
                str2 = "payment_activity_view";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 111:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 329547056;
                j = 48281055;
                i3 = 0;
                str = "FBPaymentsSubscriptionReceiptView";
                str2 = "payment_subscription_activity_view";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 112:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -2105168077;
                j = 2189799219L;
                i3 = 0;
                str = "PaymentInvoiceBannerQuery";
                str2 = "payment_invoice_banner_list";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 113:
                cls = C58462jc.class;
                cls2 = null;
                i2 = -1297280673;
                j = 2997686623L;
                i3 = 0;
                str = "FRXPrompt";
                str2 = "frx_nt_prompt_call";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 114:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 1553408221;
                j4 = 1553408221;
                i9 = 0;
                z3 = true;
                str7 = "NTFRXDismissSurveyQuery";
                strA00 = "nt_frx_dismiss_survey";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 115:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -2014555103;
                j4 = 2280412193L;
                i9 = 0;
                z3 = true;
                str7 = "RapidReportingTagsQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 116:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 84850206;
                j4 = 84850206;
                i9 = 0;
                z3 = true;
                str7 = "FetchDownloadedStickerPackIdsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 117:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -386812106;
                j4 = 3908155190L;
                i9 = 0;
                z3 = true;
                str7 = "FetchDownloadedStickerPacksQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 118:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -298955196;
                j4 = 3996012100L;
                i9 = 0;
                z3 = true;
                str7 = "FetchOwnedStickerPackIdsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 119:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1858281759;
                j4 = 2436685537L;
                i9 = 0;
                z3 = true;
                str7 = "FetchOwnedStickerPacksQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                cls3 = C58462jc.class;
                cls4 = null;
                i4 = 1984323408;
                j2 = 1984323408;
                z = true;
                i5 = 0;
                str3 = "FetchStickerPacksQuery";
                str4 = "nodes";
                super(cls3, cls4, str3, str4, "fbandroid", cls4, i4, i5, j2, j2, z, z);
                break;
            case 121:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1049432287;
                j4 = 3245535009L;
                i9 = 0;
                z3 = true;
                str7 = "FetchStickerSuggestionCategoryStickerListQuery";
                strA00 = AbstractC93724aA.A00(472);
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 122:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -366759018;
                j4 = 3928208278L;
                i9 = 0;
                z3 = true;
                str7 = "FetchStickerSuggestionRuleModelQuery";
                strA00 = "sticker_suggestion_rules";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 123:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -820727847;
                j4 = 3474239449L;
                i9 = 0;
                z3 = true;
                str7 = "FetchStickerTagsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 124:
                cls3 = C58462jc.class;
                cls4 = null;
                i4 = -274971145;
                j2 = 4019996151L;
                z = true;
                i5 = 0;
                str3 = "FetchStickersWithPreviewsQuery";
                str4 = "nodes";
                super(cls3, cls4, str3, str4, "fbandroid", cls4, i4, i5, j2, j2, z, z);
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -104119735;
                j4 = 4190847561L;
                i9 = 0;
                z3 = true;
                str7 = "FetchStoreStickerPackIdsQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 126:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1952596979;
                j4 = 2342370317L;
                i9 = 0;
                z3 = true;
                str7 = "FetchStoreStickerPacksQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -64942661;
                j4 = 4230024635L;
                i9 = 0;
                z3 = true;
                str7 = "SearchTaggedStickersQuery";
                strA00 = "sticker_search";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 128:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 482777907;
                j4 = 482777907;
                i9 = 0;
                z3 = true;
                str7 = "SurveyIntegrationPointQuery";
                strA00 = "node";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 129:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -319197063;
                j4 = 3975770233L;
                i9 = 0;
                z3 = true;
                str7 = "ExternalMediaQueryFragment";
                strA00 = "messenger_external_media";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 130:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 187163019;
                j = 187163019;
                i3 = 0;
                str = "FBVideoLicenseQuery";
                str2 = "video_license";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 131:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 768218800;
                j = 768218800;
                i3 = 0;
                str = "VideoLicenseProvisioningQuery";
                str2 = "video_license";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 132:
                cls = C58462jc.class;
                cls2 = null;
                i2 = 243307669;
                j = 905979783;
                i3 = 0;
                str = "VideoDetailFromVideoIdQuery";
                str2 = "video";
                super(cls, cls2, str, str2, "fbandroid", cls2, i2, i3, j, j, i3, i3);
                break;
            case 133:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 450972308;
                j4 = 450972308;
                i9 = 0;
                z3 = true;
                str7 = "ViewerQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 134:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -706182557;
                j4 = 3588784739L;
                i9 = 0;
                z3 = true;
                str7 = "MessengerExternalMediaQuery";
                strA00 = "messenger_external_media";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            case 135:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = 2109024050;
                j4 = 2109024050;
                i9 = 0;
                z3 = true;
                str7 = "FetchZeroOptinQuery";
                strA00 = "viewer";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
            default:
                cls7 = C58462jc.class;
                cls8 = null;
                i8 = -1277844970;
                j4 = 3017122326L;
                i9 = 0;
                z3 = true;
                str7 = "ZeroCarrierPageIntentQuery";
                strA00 = "zero_carrier_page_intent";
                super(cls7, cls8, str7, strA00, "fbandroid", cls8, i8, i9, j4, j4, i9, z3);
                break;
        }
    }

    public static C64352vo A00(int i) {
        return new C64352vo(i);
    }

    @NeverInline
    public void A09(String str, int i) {
        A07(str, Integer.valueOf(i));
    }

    @NeverInline
    public final void A0A(String str, String str2) {
        C24750yX.A0G(str, 0);
        A08(str2, str);
    }

    public void A0B(String str, boolean z) {
        A06(str, Boolean.valueOf(z));
    }
}
