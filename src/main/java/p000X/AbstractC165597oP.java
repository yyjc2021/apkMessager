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
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.7oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC165597oP {
    public static String A00(int i) {
        switch (i) {
            case 0:
                return "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
            case 1:
                return "com.facebook.messaging.communitymessaging.plugins.channelinvite.CommunitymessagingChannelinviteKillSwitch";
            case 2:
                return "com.facebook.messaging.communitymessaging.plugins.pausechat.CommunitymessagingPausechatKillSwitch";
            case 3:
                return "com.facebook.messaging.publicchats.plugins.threaddetails.PublicchatsThreaddetailsKillSwitch";
            case 4:
                return "com.facebook.messaging.groups.plugins.leavegroup.GroupsLeavegroupKillSwitch";
            case 5:
                return "com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.WellbeingSelfremediationIgnoreCoreKillSwitch";
            case 6:
                return "com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch";
            case 7:
                return "com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.WellbeingSelfremediationRestrictKillSwitch";
            case 8:
                return "com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch";
            case 9:
                return "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
            case 10:
                return "com.facebook.messaging.bugreporter.plugins.threadsettings.BugreporterThreadsettingsKillSwitch";
            case 11:
                return "com.facebook.messaging.graph.plugins.sharecontact.entrypoints.GraphSharecontactEntrypointsKillSwitch";
            case 12:
                return "referrer_ui_component";
            case 13:
                return "com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.CommunitymessagingThreadsettingsrowKillSwitch";
            case 14:
                return "com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch";
            case 15:
                return "com.facebook.messaging.suggestedkeyboard.plugins.core.SuggestedkeyboardCoreKillSwitch";
            case 16:
                return "action_name";
            case 17:
                return "com.facebook.messaging.communitymessaging.plugins.memberrequest.CommunitymessagingMemberrequestKillSwitch";
            case 18:
                return "com.facebook.messaging.navigation.plugins.communities.NavigationCommunitiesKillSwitch";
            case 19:
                return "thread_key_for_settings";
            case 20:
                return "com.facebook.messaging.magicwords.plugins.production.MagicWordsProductionKillSwitch";
            case 21:
                return "com.facebook.messaging.wellbeing.selfremediation.plugins.block.WellbeingSelfremediationBlockKillSwitch";
            case 22:
                return "feedback_id";
            case 23:
                return "message_ids";
            case 24:
                return "msg_click_send_sticker";
            case 25:
                return "null cannot be cast to non-null type android.view.WindowManager";
            case 26:
                return "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView";
            case 27:
                return "public_channels_is_user_subscribed";
            case 28:
                return "story_location";
            case 29:
                return ", orientation=";
            case 30:
                return ", threadKey=";
            case 31:
                return "com.facebook.messaging.archivedchats.plugins.archive.ArchiveKillSwitch";
            case 32:
                return "com.facebook.messaging.communitymessaging.plugins.requesttojoin.CommunitymessagingRequesttojoinKillSwitch";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "com.facebook.messaging.marketplace.plugins.marketplacefolder.MarketplaceDrawerFolderKillSwitch";
            case 34:
                return "com.facebook.messaging.marketplace.plugins.threadsettings.MarketplaceThreadsettingsKillSwitch";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch";
            case 36:
                return "com.facebook.messaging.sharedalbum.plugins.SharedalbumKillSwitch";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "com.facebook.presence.note.plugins.notesnotif.NoteNotesnotifKillSwitch";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "fb-messenger-sametask://threadsettings";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "message_content";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "query_type";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "trigger_type";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "ui_component";
            case 44:
                return "Incorrect class passed to reducer.  Relying on RpStore to maintain class<>instance map - check this c ode";
            case 45:
                return "RETRY";
            case 46:
                return "[creator_name]";
            case 47:
                return "android.hardware.camera.any";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "app_settings";
            case 49:
                return "com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.CommunitymessagingThreadedrepliesThreadsettingsKillSwitch";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "com.facebook.messaging.cutover.plugins.CutoverKillSwitch";
            case 51:
                return "com.facebook.messaging.replies.plugins.replies.RepliesRepliesKillSwitch";
            case 52:
                return "default_id";
            case 53:
                return "device_capabilities";
            case 54:
                return "null cannot be cast to non-null type android.view.ViewGroup";
            case 55:
                return "prompt_text";
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return "rtc_call_start_failure";
            case 57:
                return "saved_reply_v2";
            case 58:
                return ", displayName=";
            case 59:
                return ", firstName=";
            case 60:
                return ", threadName=";
            case 61:
                return "Attempting to create without offline threading id";
            case 62:
                return "Event: %s., Link: %s";
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return "GlobalPrefetch";
            case 64:
                return "JSON forbids NaN and infinities: ";
            case 65:
                return "Missing required params";
            case 66:
                return "NOT_FOLLOWING";
            case 67:
                return "OverlayImageParamsKey";
            case 68:
                return "Public_Chat";
            case 69:
                return "RED_DOT_SMALL";
            case 70:
                return "SoLoader pytorch library exception:";
            case 71:
                return "USER_ACTION";
            case 72:
                return "VideoChatLinksAnalyticsLogger";
            case 73:
                return "WriteWithAiDialogFragment.arg_entry_point";
            case 74:
                return "YOUTUBE_SHORTS";
            case 75:
                return "android.intent.category.OPENABLE";
            case 76:
                return "bluetooth";
            case 77:
                return "call_surface";
            case 78:
                return "catalog";
            case 79:
                return "com.facebook.messaging.bubbles.plugins.core.BubblesCoreKillSwitch";
            case 80:
                return "com.facebook.messaging.business.ads.orderhistory.plugins.threadorderhistory.BusinessAdsOrderhistoryThreadorderhistoryKillSwitch";
            case 81:
                return "com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch";
            case 82:
                return "com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch";
            case 83:
                return "com.facebook.messaging.communitymessaging.plugins.insights.CommunitymessagingInsightsKillSwitch";
            case 84:
                return "com.facebook.messaging.communitymessaging.plugins.notify.communityrequesttojoin.CommunitymessagingNotifyCommunityrequesttojoinKillSwitch";
            case 85:
                return "com.facebook.messaging.communitymessaging.plugins.threadsettings.CommunitymessagingThreadsettingsKillSwitch";
            case 86:
                return "com.facebook.messaging.messengerkids.plugins.core.MessengerkidsCoreKillSwitch";
            case 87:
                return "com.facebook.messaging.montage.plugins.core.MontageCoreKillSwitch";
            case 88:
                return "com.facebook.messaging.nativepagereply.plugins.savedreplies.NativepagereplySavedrepliesKillSwitch";
            case 89:
                return "com.facebook.messaging.navigation.plugins.travel.NavigationTravelKillSwitch";
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return "com.facebook.messaging.publicchats.plugins.suggestedpublicchannels.PublicchatsSuggestedpublicchannelsKillSwitch";
            case 91:
                return "com.facebook.messaging.rtc.plugins.missedcall.RtcMissedcallKillSwitch";
            case 92:
                return "com.facebook.messaging.support.plugins.supportfolder.SupportFolderKillSwitch";
            case 93:
                return "com.facebook.messaging.tincan.plugins.core.TincanCoreKillSwitch";
            case 94:
                return "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.homedrawer.WellbeingUnknowncontactMessagerequestsHomedrawerKillSwitch";
            case 95:
                return "com.facebook.mqtt.service.ipc.IMqttPublishExtListener";
            case 96:
                return "image_url";
            case 97:
                return "is_view_once_selected";
            case 98:
                return "item_ids";
            case 99:
                return "jewel_notif";
            case 100:
                return "links_link_url";
            case 101:
                return "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner";
            case 102:
                return "null cannot be cast to non-null type com.facebook.resources.ui.FbButton";
            case 103:
                return "nux_type";
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return "reactionUnicode";
            case 105:
                return "recording_rendered_first_frame_to_surface";
            case 106:
                return "referral_source";
            case 107:
                return "result_size";
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return "subattachments";
            case 109:
                return "threadImageUrl";
            case 110:
                return "threadKey=";
            case 111:
                return "thread_subtype";
            case 112:
                return "xma_shared_album_viewer";
            case 113:
                return " of type ";
            case 114:
                return ", icon=";
            case 115:
                return ", isVisible=";
            case 116:
                return ", itemType=";
            case 117:
                return ", linkUrl=";
            case 118:
                return ", messageText=";
            case 119:
                return ", priority=";
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return ", profilePictureUri=";
            case 121:
                return ", width=";
            case 122:
                return ",actorId=";
            case 123:
                return ",callTrigger=";
            case 124:
                return ",messageId=";
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return ",serverInfoData=";
            case 126:
                return "AddParticipantsPresenter";
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return "An operation is not implemented: ";
            case 128:
                return "CREATION";
            case 129:
                return "CoplayContainerPresenter";
            case 130:
                return "GraphQLContinuousContactUploadSettingStatusEnum";
            case 131:
                return "Invalid value ";
            case 132:
                return "MarketplaceCallingMessageThreadQuery";
            case 133:
                return "Message Type";
            case 134:
                return "NoMqttConnection";
            case 135:
                return "Null MediaCaptureSink when trying to start camera.";
            case 136:
                return "Profile";
            case 137:
                return "SendButtonStateEnvironment";
            case 138:
                return "Unknown error code: ";
            case 139:
                return "WATCH_FEED";
            case 140:
                return "afterCallbacks already set.  Overriding afterCallbacks is not supported and will lead to unpredictable behavior.";
            case 141:
                return "ai_feedback_negative";
            case 142:
                return "ai_feedback_positive";
            case 143:
                return "ai_group_activity";
            case 144:
                return "already_joined_as_member";
            case 145:
                return "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED";
            case 146:
                return "android.net.wifi.p2p.STATE_CHANGED";
            case 147:
                return "android_video_playback_fatal_error";
            case 148:
                return "attachment_id";
            case 149:
                return "bing.com";
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return "business_id";
            case 151:
                return "camera_update_finished";
            case 152:
                return "client_time_zone";
            case 153:
                return "clip_cancel";
            case 154:
                return "com.bloks.www.p2m.order.details";
            case 155:
                return "com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.AibotBotpickerUgcbotCreationKillSwitch";
            case 156:
                return "com.facebook.messaging.aibot.plugins.feedback.AiBotFeedbackKillSwitch";
            case 157:
                return "com.facebook.messaging.archivedchats.plugins.archivedchats.ArchivedChatsKillSwitch";
            case 158:
                return "com.facebook.messaging.business.plugins.feedback.BusinessFeedbackKillSwitch";
            case 159:
                return "com.facebook.messaging.communitymessaging.plugins.adminactions.CommunitymessagingAdminactionsKillSwitch";
            case 160:
                return "com.facebook.messaging.communitymessaging.plugins.adminonboarding.CommunitymessagingAdminonboardingKillSwitch";
            case 161:
                return "com.facebook.messaging.communitymessaging.plugins.communityhighlights.CommunitymessagingCommunityhighlightsKillSwitch";
            case 162:
                return "com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch";
            case 163:
                return "com.facebook.messaging.communitymessaging.plugins.directadd.CommunitymessagingDirectaddKillSwitch";
            case 164:
                return "com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.CommunitymessagingGroupchatupgradesKillSwitch";
            case 165:
                return "com.facebook.messaging.communitymessaging.plugins.polls.CommunitymessagingPollsKillSwitch";
            case 166:
                return "com.facebook.messaging.customthreads.plugins.threadsettings.CustomthreadsThreadsettingsKillSwitch";
            case 167:
                return "com.facebook.messaging.editmessage.plugins.editmessage.EditmessageEditmessageKillSwitch";
            case 168:
                return "com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch";
            case 169:
                return "com.facebook.messaging.inbox.jewel.plugins.securityalert.InboxJewelSecurityalertKillSwitch";
            case 170:
                return "com.facebook.messaging.messagepermissions.plugins.MessagepermissionsKillSwitch";
            case 171:
                return "com.facebook.messaging.msys.thread.admin.plugins.icdc.MsysThreadAdminIcdcKillSwitch";
            case 172:
                return "com.facebook.messaging.msys.thread.plugins.banner.actionhandler.MsysThreadBannerActionhandlerKillSwitch";
            case 173:
                return "com.facebook.messaging.msys.thread.wellbeing.plugins.unsend.MsysThreadWellbeingUnsendKillSwitch";
            case 174:
                return "com.facebook.messaging.navigation.home.tabs.plugins.core.NavigationHomeTabsCoreKillSwitch";
            case 175:
                return "com.facebook.messaging.rtc.plugins.threadsettings.RtcThreadsettingsKillSwitch";
            case 176:
                return "com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.WellbeingSafetyecosystemCommunitymessagingPostsendfrictionKillSwitch";
            case 177:
                return "content_type_with_count";
            case 178:
                return "context_item";
            case 179:
                return "cta_type";
            case 180:
                return "deny_if_thread_contains_pau";
            case 181:
                return "disable_avatar_mode_did_tap";
            case 182:
                return "displayed_quick_reply";
            case 183:
                return "emoji_color_pref";
            case 184:
                return "form_id";
            case 185:
                return "generated_sticker_pack";
            case 186:
                return "google.com";
            case 187:
                return "hot_like_growing";
            case 188:
                return "hot_like_large";
            case 189:
                return "hot_like_medium";
            case 190:
                return "https://www.bing.com/favicon.ico";
            case 191:
                return "https://www.google.com/favicon.ico";
            case 192:
                return "incoming_hot_like_large_message";
            case 193:
                return "incoming_hot_like_medium_message";
            case 194:
                return "incoming_hot_like_small_message";
            case 195:
                return "incoming_like_message";
            case 196:
                return "incoming_sticker_message";
            case 197:
                return "inprogress_recording_audio_failure";
            case 198:
                return "invoice_action";
            case 199:
                return "is_successful";
            case 200:
                return "is_viewer_admin";
            case 201:
                return "keyguard";
            case 202:
                return "lightweight_status_reply";
            case 203:
                return "logCallConfirmClickEvent failed with exception! pageId:%s userId:%s Exception:%s";
            case 204:
                return "ls_message_click";
            case 205:
                return "media_params";
            case 206:
                return "media_viewer_chaining_depth";
            case 207:
                return "messenger_game";
            case 208:
                return "navigation_chain";
            case 209:
                return "no_data";
            case 210:
                return "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable";
            case 211:
                return "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            case 212:
                return "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage";
            case 213:
                return "otherUserId should not be null";
            case 214:
                return "outgoing_sticker_message";
            case 215:
                return "photo_pile";
            case 216:
                return "profile_directory_messaging_event";
            case 217:
                return "reactions_reveal";
            case 218:
                return "referrer_ui_surface";
            case 219:
                return "report_video_id";
            case 220:
                return "request_time_ms";
            case 221:
                return "result_types";
            case 222:
                return "resume_chat_initiated";
            case 223:
                return "services_booking_mobile_client_event";
            case 224:
                return "supportedFeatures";
            case 225:
                return "sync_status";
            case 226:
                return "thread_nav_bar_icon";
            case 227:
                return "tooltipStyle";
            case 228:
                return "total_count";
            case 229:
                return "unknown_type";
            case 230:
                return "user_type";
            case 231:
                return "video_clip_send";
            case 232:
                return "viewerUserId should not be null";
            case 233:
                return "voice_clip_timeout";
            case 234:
                return "\n                ";
            case 235:
                return " (phonetic name: ";
            case 236:
                return " to acquire audio focus";
            case 237:
                return "#version 300 es\n\n#extension GL_OES_EGL_image_external : require\nprecision mediump float; // highp here doesn't seem to matter\n\nuniform samplerExternalOES sTexture;\n\nin vec2 vTextureCoord;\nout vec4 outColor;\n\n// Column-major matrix declarations; pre-multiply by input vectors\nconst mat3 P3_BT709 = mat3(1.22476, -0.0420633, -0.0196438, -0.224866, 1.04206, -0.00786447, 0, 0, 1.09854);\n\nhighp vec3 sRGB_EOTF_Inv(highp vec3 x) {\n    highp vec3 A = 12.92 * x;\n    highp vec3 B = 1.055 * pow(x, vec3(1.0 / 2.4)) - 0.055;\n    return mix(A, B, step(0.0031308, x));\n}\n\nhighp vec3 sRGB_EOTF(highp vec3 x) {\n    highp vec3 A = x / 12.92;\n    highp vec3 B = pow((x + 0.055) / 1.055, vec3(2.4));\n    return mix(A, B, step(0.04045, x));\n}\n\nvoid main() {\n  highp vec3 srcRGB = texture(sTexture, vTextureCoord).xyz;\n\n  // Display P3 RGB non-linear to Display P3 RGB display linear\n  highp vec3 rgb_P3_displayLinear = sRGB_EOTF(srcRGB);\n\n  // Display P3 RGB display linear -> BT.709 display linear\n  highp vec3 rgb_BT709_displayLinear = P3_BT709 * rgb_P3_displayLinear;\n\n  // Color gamut compression\n  rgb_BT709_displayLinear = clamp(rgb_BT709_displayLinear, 0., 1.);\n\n  // BT.709 display linear -> BT.709 non-linear\n  highp vec3 rgb_BT709_sRGB = sRGB_EOTF_Inv(rgb_BT709_displayLinear);\n\n  outColor = vec4(rgb_BT709_sRGB, 1.0);\n}\n";
            case 238:
                return "#version 300 es\nprecision mediump float;\nuniform mat4 uTextureTransformMatrix;\nuniform mat4 uCropTransformMatrix;\nuniform mat4 uInContentTransformMatrix;\nuniform mat4 uContentTransformMatrix;\n\nin vec4 aPosition;\nin vec4 aTextureCoord;\n\nout vec2 vTextureCoord;\n\nvoid main() {\n  gl_Position = uContentTransformMatrix * uInContentTransformMatrix * aPosition;\n  vTextureCoord = (uTextureTransformMatrix * uCropTransformMatrix * aTextureCoord).xy;\n}";
            case 239:
                return "%d:%02d:%02d";
            case 240:
                return "%dkbps, cached:%b";
            case 241:
                return "&replica=\\d+";
            case 242:
                return ") <contactId:";
            case 243:
                return ", aacProfile=";
            case 244:
                return ", animatedImageUri=";
            case 245:
                return ", callScreenLayout=";
            case 246:
                return ", callTrigger=";
            case 247:
                return ", dashManifest=";
            case 248:
                return ", faviconUrl=";
            case 249:
                return ", gridLayoutStrategy=";
            case 250:
                return ", isErrorState=";
            case 251:
                return ", isLinkLocked=";
            case 252:
                return ", isPipMode=";
            case 253:
                return ", isPortrait=";
            case 254:
                return ", participantIds=";
            case 255:
                return ", sampleRate=";
            case 256:
                return ", subReason=";
            case 257:
                return ", tintColor=";
            case 258:
                return ", windowInsetsPadding=";
            case 259:
                return ",callContext=";
            case 260:
                return ",callablePostId=";
            case 261:
                return ",liveBroadcastId=";
            case 262:
                return ",messageType=";
            case 263:
                return ",notificationType=";
            case 264:
                return ",raisedHandsQueue=";
            case 265:
                return ",shouldInformPeer=";
            case 266:
                return ",statusCode=";
            case 267:
                return ",streamInfo=";
            case 268:
                return ",streamState=";
            case 269:
                return "/blockee_warning_was_dismissed";
            case 270:
                return "> <canMessage:";
            case 271:
                return "> <commRank:";
            case 272:
                return "> <isMemorialized:";
            case 273:
                return "> <profileFbid:";
            case 274:
                return "><contactType:";
            case 275:
                return "ACTION_BUBBLE_DELETED";
            case 276:
                return "APPLY_EFFECT_ID";
            case 277:
                return "AP_FBADebugInfo";
            case 278:
                return "AUDIO_OUTPUT";
            case 279:
                return "AVATAR_STICKERS_POS1";
            case 280:
                return "AVATAR_STICKERS_POS2";
            case 281:
                return "AbstractContextMenuFragment.arg_view_height_px";
            case 282:
                return "AbstractRtcCtaHandler";
            case 283:
                return "AiBotComposerOverflowPlusIconComponent";
            case 284:
                return "AiLookupDataSerializer";
            case 285:
                return "Attempted to fill audio buffer with no audio pipeline present";
            case 286:
                return "Audio Channel Layout";
            case 287:
                return "AudioParticipantRsysPresenter";
            case 288:
                return "AudioTrackThread";
            case 289:
                return "BUBBLE_CREATE";
            case 290:
                return "BizRtcCallCTAUtil";
            case 291:
                return "CALL_SETTINGS_IMPRESSION";
            case 292:
                return "CallInProgress";
            case 293:
                return "CallingDisabled";
            case 294:
                return "Camera evicted. Camera service was likely given to another customer. Camera resources will be released.";
            case 295:
                return "Camera not initialised: ";
            case 296:
                return "Camera server died. Camera resources will be released.";
            case 297:
                return "CameraFeatures";
            case 298:
                return "Cancelled delayed group call";
            case 299:
                return "Cannot find original video data source";
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return "Cannot generate callbacks after complete is called";
            case 301:
                return "Channel count not supported";
            case 302:
                return "ConnectionService call not permitted";
            case 303:
                return "Could not load thread tile for user ";
            case 304:
                return "Creating New Funnel Session Id";
            case 305:
                return "Creation Time";
            case 306:
                return "Deserialization is unsupported";
            case 307:
                return "Downloading audio failed!";
            case 308:
                return "EFFECTS_CONTROLS";
            case 309:
                return "EFFECT_CRYPTO_HASH";
            case 310:
                return "EFFECT_TRIGGER";
            case 311:
                return "EMOJI_REACTION_TRAY";
            case 312:
                return "EXTRA_SHOW_AR_EFFECT_PROFILE_CARD";
            case 313:
                return "EXTRA_SHOW_AR_EFFECT_PROFILE_CARD_PARAMS";
            case 314:
                return "EXTRA_THREAD_KEY";
            case 315:
                return "Error occurs while creating player";
            case 316:
                return "Error while getting thread for participants";
            case 317:
                return "Event: %s, url: %s, Surface: %s";
            case 318:
                return "Event: %s. Surface: %s, TargetUserIds: %s";
            case 319:
                return "Event: %s. url: %s, reason: %s";
            case 320:
                return "Event: %s. url: %s.";
            case 321:
                return "Event: %s., Link: %s, FbUserSession: %s";
            case 322:
                return "FBVariantKey";
            case 323:
                return "FB_CAMERA_PLATFORM";
            case 324:
                return "FXAccountItemEligibilityEligible";
            case 325:
                return "Failed to deserialize from JSON";
            case 326:
                return "Failed to fetch thread summary";
            case 327:
                return "Failed to fetch user";
            case 328:
                return "Failed to get camera info";
            case 329:
                return "Failed to get inference from Mantle";
            case 330:
                return "Failed to get updated uri from ImageUriRequestManager";
            case 331:
                return "Failed to get zoom level";
            case 332:
                return "Failed to lock automatics (focus, exposure, white-balance)";
            case 333:
                return "Failed to serialize to JSON";
            case 334:
                return "Failed to take photo.";
            case 335:
                return "Failed to unlock automatics (focus, exposure, white-balance)";
            case 336:
                return "Failure to read input data, bytesRead=%d";
            case 337:
                return "FbHeroPlayerUtil";
            case 338:
                return "GROUPS_UGC_NULL_STATE";
            case 339:
                return "GeneratedStickerMessageClickHandler";
            case 340:
                return "GetB2PCallConsentStatusQuery";
            case 341:
                return "Getting thread key failed";
            case 342:
                return "INTENT_END_TIME_KEY";
            case 343:
                return "INTENT_START_TIME_KEY";
            case 344:
                return "INTENT_TIME_UNTIL_KEY";
            case 345:
                return "INTERSTITIAL_QP";
            case 346:
                return "If contact has not fbid its profile type must be UNMATCHED";
            case 347:
                return C183388k3.__redex_internal_original_name;
            case 348:
                return "InAppNotificationComponent";
            case 349:
                return "Incoming call view declined by user quick replying";
            case 350:
                return "MCAMailboxThreadBusiness";
            case 351:
                return "META_AI_BOOKMARK";
            case 352:
                return "MUSTACHE_NUX";
            case 353:
                return "Media not found";
            case 354:
                return "MessagingActor";
            case 355:
                return "MessengerRtcNotificationConfig";
            case 356:
                return "MetaAiDigestFragment";
            case 357:
                return "MsgrRUPBlockFragment";
            case 358:
                return "MsysThreadViewQuerySubscriber";
            case 359:
                return "No content rendered for ";
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return "No current support for task instance called";
            case 361:
                return "No error message provided.";
            case 362:
                return "No replica number given";
            case 363:
                return "Not yet implemented";
            case 364:
                return "OpenGL Rendering Thread";
            case 365:
                return "Original url does not have 'replica=x' ";
            case 366:
                return "PAGES_COMMERCE";
            case 367:
                return "PagesCommunityMessagingNoParticipationBottomSheetDialogFragment";
            case 368:
                return "Permission check canceled";
            case 369:
                return "PhotoMessageComponent";
            case 370:
                return "PlayerOrigin";
            case 371:
                return "PlayerReuseState";
            case 372:
                return "PostCutoverThreadViewBannerCtaHandlerImplementation";
            case 373:
                return "Protected Content";
            case 374:
                return "QrScannerFragment";
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return "RESTORE_TYPE";
            case 376:
                return "ROOMS_INVITE";
            case 377:
                return "Received an event we did not register for";
            case 378:
                return "RecentStickerUtil";
            case 379:
                return C8G2.__redex_internal_original_name;
            case 380:
                return "RsysRtcEngine";
            case 381:
                return "RtcOmniGridView";
            case 382:
                return "RtcPreInflateHelper";
            case 383:
                return "SUBSCRIPTION";
            case 384:
                return "Start gotoProfile";
            case 385:
                return "StickerDrawable";
            case 386:
                return "StoriesThreadViewData";
            case 387:
                return "StoryBoostingRanker";
            case 388:
                return "TEST_APPLICATION";
            case 389:
                return "TOGGLE_RAISE_HAND";
            case 390:
                return "TooManyRequestsException";
            case 391:
                return "UNCOMPRESSED";
            case 392:
                return "Unable to find a suitable EGLConfig";
            case 393:
                return "Unexpected error: ";
            case 394:
                return "Unknown format override ";
            case 395:
                return "User clicked end call";
            case 396:
                return "Video view type";
            case 397:
                return "VoipButtonImplementation";
            case 398:
                return "WriteWithAiDialogFragment.arg_send_to_user";
            case 399:
                return "aTextureCoord";
            case 400:
                return "action_source";
            case 401:
                return "active_forward_limits_forward_rate_limit_reason_expiration_key";
            case 402:
                return "activity_intent_extras";
            case 403:
                return "activity_stop";
            case 404:
                return "ad_id_associated_with_thread";
            case 405:
                return "admin_message_group_join";
            case 406:
                return "ai_bot_animate_this_mustache_batched_impression_count";
            case 407:
                return "ai_bot_animate_this_mustache_last_impression_time";
            case 408:
                return "ai_bot_edit_with_ai_mustache_batched_impression_count";
            case 409:
                return "ai_bot_edit_with_ai_mustache_last_impression_time";
            case 410:
                return "ai_bot_has_created_with_imagine";
            case 411:
                return "ai_bot_try_imagine_create_mustache_batched_impression_count";
            case 412:
                return "ai_bot_try_imagine_create_mustache_last_impression_time";
            case 413:
                return "ai_bot_try_it_mustache_batched_impression_count";
            case 414:
                return "ai_bot_try_it_mustache_last_impression_time";
            case 415:
                return "ai_bot_try_memu_mustache_batched_impression_count";
            case 416:
                return "ai_bot_try_memu_mustache_last_impression_time";
            case 417:
                return "android.bluetooth.profile.extra.STATE";
            case 418:
                return "android.intent.extra.LOCAL_ONLY";
            case 419:
                return "application/";
            case 420:
                return "arg_locations";
            case 421:
                return "armadillo_group_member_add_mode";
            case 422:
                return "attachment_properties";
            case 423:
                return "attempt_to_join_channel_ended";
            case 424:
                return "avatarAnimationContactOnlineUrl";
            case 425:
                return "avatarPreviewUri";
            case 426:
                return "avatar_config_hash";
            case 427:
                return "block_from_group_button";
            case 428:
                return "bmop_in_thread_funnel";
            case 429:
                return "bot_response_product_type";
            case 430:
                return "c50_imagine_contextual_mustache_impression_count";
            case 431:
                return "callSummaryInfo";
            case 432:
                return "call_duration";
            case 433:
                return "call_start_error";
            case 434:
                return "call_status_view";
            case 435:
                return "cameraFacing";
            case 436:
                return "camera_connect_callback_finished";
            case 437:
                return "camera_connect_callback_started";
            case 438:
                return "camera_connect_failed";
            case 439:
                return "camera_connect_finished";
            case 440:
                return "camera_connect_request_posted";
            case 441:
                return "camera_connect_requested";
            case 442:
                return "camera_connect_started";
            case 443:
                return "camera_disconnect_failed";
            case 444:
                return "camera_disconnect_finished";
            case 445:
                return "camera_disconnect_requested";
            case 446:
                return "camera_evicted";
            case 447:
                return "camera_facing";
            case 448:
                return "camera_features_prepare_finished";
            case 449:
                return "camera_features_prepare_started";
            case 450:
                return "camera_first_frame_rendered";
            case 451:
                return "camera_meta_data_handler_setup_finished";
            case 452:
                return "camera_meta_data_handler_setup_started";
            case 453:
                return "camera_open_finished";
            case 454:
                return "camera_open_started";
            case 455:
                return "camera_update_failed";
            case 456:
                return "camera_update_requested";
            case 457:
                return "camera_update_started";
            case 458:
                return "camera_warmup_started";
            case 459:
                return "canonical_new_presence_push";
            case 460:
                return "cdn_expired_media_url";
            case 461:
                return "collection_id";
            case 462:
                return "com.bloks.www.biim.appointment.booking";
            case 463:
                return "com.bloks.www.biim.lead_forms.settings";
            case 464:
                return "com.bloks.www.fbpay.offer_card";
            case 465:
                return "com.bloks.www.lbo.bo.in_thread_form";
            case 466:
                return "com.bloks.www.marketplace.messenger.smartreply.bottomsheet.sq";
            case 467:
                return "com.bloks.www.p2p.payments.transaction.detail";
            case 468:
                return "com.bloks.www.screen_query.creator_messaging.BloksMessageAccessControlScreenQuery";
            case 469:
                return "com.facebook.messaging.avatar.avatartab.plugins.AvatarAvatartabKillSwitch";
            case 470:
                return "com.facebook.messaging.avatar.plugins.dataload.AvatarDataloadKillSwitch";
            case 471:
                return "com.facebook.messaging.communitymessaging.plugins.announcementchats.CommunitymessagingAnnouncementchatsKillSwitch";
            case 472:
                return "com.facebook.messaging.communitymessaging.plugins.pages.CommunitymessagingPagesKillSwitch";
            case 473:
                return "com.facebook.messaging.communitymessaging.plugins.participation.CommunitymessagingParticipationKillSwitch";
            case 474:
                return "com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch";
            case 475:
                return "com.facebook.messaging.emoji.plugins.expression.EmojiExpressionKillSwitch";
            case 476:
                return "com.facebook.messaging.gif.plugins.composer.GifComposerKillSwitch";
            case 477:
                return "com.facebook.messaging.livelocation.plugins.core.LiveLocationKillSwitch";
            case 478:
                return "com.facebook.messaging.marketplace.banner.plugins.MarketplaceThreadBannerKillSwitch";
            case 479:
                return "com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator";
            case 480:
                return "com.facebook.messaging.nativepagereply.plugins.orders.BiiMOrdersKillSwitch";
            case 481:
                return "com.facebook.messaging.stickers.plugins.core.StickersCoreKillSwitch";
            case 482:
                return "com.facebook.messaging.threadview.plugins.defaults.ThreadviewDefaultsKillSwitch";
            case 483:
                return "com.facebook.messaging.translation.plugins.TranslationKillSwitch";
            case 484:
                return "com.facebook.orca.media.upload.PROCESS_MEDIA_COMPLETE";
            case 485:
                return "com.facebook.rtc.notification.metaai.END_SESSION_ACTION";
            case 486:
                return "com.facebook.rtc.notification.metaai.TOGGLE_MUTE_ACTION";
            case 487:
                return "com.facebook.zero.messenger.plugins.messenger.MessengerMessengerKillSwitch";
            case 488:
                return "community_channel_profile_picture";
            case 489:
                return "composer_audio_button";
            case 490:
                return "composer_video_button";
            case 491:
                return "connect_controllers_finished";
            case 492:
                return "connect_controllers_started";
            case 493:
                return "contact_share_cta_message_failed";
            case 494:
                return "contact_share_message";
            case 495:
                return "contact_sharing_message";
            case 496:
                return "contact_sharing_profile";
            case 497:
                return "content_token=";
            case 498:
                return "copyRenderer::onDrawFrame";
            case 499:
                return "create_session";
            case 500:
                return "creator_side_pill";
            case 501:
                return "data_model_bundle";
            case 502:
                return "deleteContactParams";
            case 503:
                return "directory_slice";
            case 504:
                return "display_edit_history";
            case 505:
                return "double-heart";
            case 506:
                return "downloadPhotosParams";
            case 507:
                return "edit_history_message_bubble_see_less";
            case 508:
                return "edit_history_message_bubble_see_more";
            case 509:
                return "effect::session::id";
            case 510:
                return "eglMakeCurrent failed";
            case 511:
                return "embodiment_dismiss_control_tag";
            case 512:
                return "embodiment_video_component_tag";
            case 513:
                return "enableARCoreDepth";
            case 514:
                return "enableARCoreHorizontalPlanes";
            case 515:
                return "enableARCoreLightEstimation";
            case 516:
                return "enableARCoreVerticalPlanes";
            case 517:
                return "enable_white_label_sources";
            case 518:
                return "end_call_reason";
            case 519:
                return "end_call_subreason";
            case 520:
                return "enter_customize_reaction";
            case 521:
                return "entry_point_type";
            case 522:
                return "entrypoint_click";
            case 523:
                return "error_severity";
            case 524:
                return "etc2_compression";
            case 525:
                return "event_trigger";
            case 526:
                return "eventsSecondaryData";
            case 527:
                return "evicted_during_disconnect";
            case 528:
                return "exit_customize_reaction";
            case 529:
                return "expected a non-null reference";
            case 530:
                return "expiration_ts";
            case 531:
                return "extra_foa_user_session";
            case 532:
                return "extra_other_attachment_data";
            case 533:
                return "extra_polling_details_planning_actions_menu_poll_id";
            case 534:
                return "failed to fetch other user, unable to navigate to e2ee thread ";
            case 535:
                return "fbgroot_player";
            case 536:
                return "fetch_avatar_status";
            case 537:
                return "file_size_kb";
            case 538:
                return "filter_value";
            case 539:
                return "finish_reason";
            case 540:
                return "flex_plus_upgrade_message";
            case 541:
                return "flex_plus_upgrade_title";
            case 542:
                return "friending_receiver_target_user_full_name";
            case 543:
                return "friending_receiver_target_user_id";
            case 544:
                return "friending_sender_target_user_full_name";
            case 545:
                return "friending_sender_target_user_id";
            case 546:
                return "friends_who_likes_page";
            case 547:
                return "getAccessibilityViewId";
            case 548:
                return "getPositionWithoutGaps called for position within the gaps %s";
            case 549:
                return "get_surface_texture_finished";
            case 550:
                return "get_surface_texture_started";
            case 551:
                return "graph_cursors";
            case 552:
                return "graph_thread_header_action";
            case 553:
                return "graphql_ttl_min";
            case 554:
                return "halo_details";
            case 555:
                return "heroPlayerId";
            case 556:
                return "hide_edit_history";
            case 557:
                return "hot_like_timeout";
            case 558:
                return "http://wa.me/";
            case 559:
                return "https://www.facebook.com/help/messenger-app/719578818758231?ref=android";
            case 560:
                return "if contact.canMessage, fbid cannot be null";
            case 561:
                return "in_thread_form_id";
            case 562:
                return "include_animated";
            case 563:
                return "incoming_calls_1";
            case 564:
                return "incoming_missed_admin_message";
            case 565:
                return "init_controllers_finished";
            case 566:
                return "init_controllers_started";
            case 567:
                return "initialise_camera_finished";
            case 568:
                return "initialise_camera_started";
            case 569:
                return "invited_to_be_mod_popup";
            case 570:
                return "isAvatarPublicAndUsableByViewer";
            case 571:
                return "isGroupXacCallingEligible";
            case 572:
                return "isNonAuthoritative";
            case 573:
                return "is_action_chaining_eligible";
            case 574:
                return "is_artifacto";
            case 575:
                return "is_channel_preview";
            case 576:
                return "is_group_call";
            case 577:
                return "is_messaging_context";
            case 578:
                return "is_optimized";
            case 579:
                return "is_overreact";
            case 580:
                return "is_oxygen_operational";
            case 581:
                return "is_using_litho";
            case 582:
                return "is_viewer_a_participant";
            case 583:
                return "joining_channel_started";
            case 584:
                return "keyboard_smartcompose_enabled";
            case 585:
                return "linkUrl is null or empty";
            case 586:
                return "lms_media_id";
            case 587:
                return "local_call_id_ui_binding";
            case 588:
                return "low_on_memory";
            case 589:
                return "ls://circleicon?icon=bell-cross&iconColor=staticwhite";
            case 590:
                return "ls://circleicon?icon=bell-cross&iconColor=staticwhite&circleColor=purple";
            case 591:
                return "ls_bot_composer_quick_reply_displayed";
            case 592:
                return "ls_bot_composer_quick_reply_tapped";
            case 593:
                return "ls_business_icebreaker_tapped";
            case 594:
                return "marketplace_consumer_disclosure_bottom_sheet_nullstate_link";
            case 595:
                return "marketplace_role";
            case 596:
                return "media_pipeline_add_input";
            case 597:
                return "media_pipeline_add_output";
            case 598:
                return "media_pipeline_pause";
            case 599:
                return "media_pipeline_remove_output";
            case 600:
                return "media_pipeline_resume";
            case 601:
                return "media_pipeline_stop";
            case 602:
                return "meetup_creator_end_room_confirmation_chosen";
            case 603:
                return "meetup_creator_end_room_dialog_shown";
            case 604:
                return "member_action_state";
            case 605:
                return "memu_mustache";
            case 606:
                return "memu_retake_photos_mustache_text";
            case 607:
                return "mention_xma_cta_result";
            case 608:
                return "messageCapabilities";
            case 609:
                return "messageCapabilities2";
            case 610:
                return "message_bottom_rail_shortcut";
            case 611:
                return "messaging.communitymessaging.chatcaptain.chatcaptaincomposernux.ChatCaptainComposerNuxImplementation";
            case 612:
                return "messaging.communitymessaging.threadedreplies.titlebaroptionsmenuitem.ThreadedRepliesTitleBarOptionsMenuItemInterfaceSpec";
            case 613:
                return "messaging.publicchats.threadview.threadviewtitleclick.UnjoinedBroadcastChannelThreadViewTitleClickImplementation";
            case 614:
                return "messaging.wellbeing.enforcementfairness.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation";
            case 615:
                return "messenger_camera";
            case 616:
                return "messenger_camera_chathead";
            case 617:
                return "messenger_camera_composer";
            case 618:
                return "messenger_camera_inbox";
            case 619:
                return "messenger_face_detection";
            case 620:
                return "messenger_montage_in_thread_broadcast_flow";
            case 621:
                return "messenger_persistent_navigation";
            case 622:
                return "messenger_thread_contains_e2ee_only_contact";
            case 623:
                return "messenger_thread_with_employee";
            case 624:
                return "messenger_url_click_logging_event";
            case 625:
                return "meta_ai_digest_id";
            case 626:
                return "meta_ai_digest_thread_id";
            case 627:
                return "meta_ai_long_press_to_reply_mustache_impression_count";
            case 628:
                return "meta_ai_long_press_to_reply_mustache_last_impression_time";
            case 629:
                return "meta_ai_lookup_mustache_impression_count";
            case 630:
                return "meta_ai_lookup_mustache_last_impression_time";
            case 631:
                return "missed_call_participant_ids";
            case 632:
                return "mm_ctm_default_opt_in_hint_card_eligiblity";
            case 633:
                return "mm_opt_in_icebreaker_";
            case 634:
                return "msg_double_tap_to_like";
            case 635:
                return "msg_picker_page_data";
            case 636:
                return "msgr_messaging_restrictions_face_recognition_client_events";
            case 637:
                return "msgr_open_multi_reaction_long_press_nux_shown_times";
            case 638:
                return "msgr_smart_reply_events";
            case 639:
                return "mulitway_call_thread_settings_video";
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                return "multi_call_fragment";
            case 641:
                return "multiway_call_thread_settings";
            case 642:
                return "multiway_join_inbox_cta";
            case 643:
                return "multiway_join_inbox_cta_video";
            case 644:
                return "mwb_actor_experience_event";
            case 645:
                return "mwb_cm_inform_treatment_event";
            case 646:
                return "neoUserStatusSetting";
            case 647:
                return "new_video_url";
            case 648:
                return "nicknameForViewer";
            case 649:
                return "non_avatar_sticker_id";
            case 650:
                return "not_applicable";
            case 651:
                return "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable";
            case 652:
                return "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
            case 653:
                return "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>";
            case 654:
                return "null cannot be cast to non-null type com.facebook.locationsharing.core.LiveLocationSharingRepositoryProxy";
            case 655:
                return "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsEntryPoint";
            case 656:
                return "null cannot be cast to non-null type com.facebook.messaging.msys.thread.writewithai.model.WriteWithAiEntryPoint";
            case 657:
                return "null cannot be cast to non-null type com.facebook.widget.FbImageView";
            case 658:
                return "null cannot be cast to non-null type com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult";
            case 659:
                return "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.text.TextMessage";
            case 660:
                return "null cannot be cast to non-null type java.util.concurrent.ScheduledFuture<*>";
            case 661:
                return "num_room_participants";
            case 662:
                return "nux_continue";
            case 663:
                return "odnc_defaulted_on";
            case 664:
                return "offlineThreadingId=";
            case 665:
                return "old_video_url";
            case 666:
                return "onDisconnect";
            case 667:
                return "on_confirm_callback";
            case 668:
                return "ongoing_call_local_call_id";
            case 669:
                return "ongoing_calls";
            case 670:
                return "open_fullscreen_dialog";
            case 671:
                return "open_sticker_search_tab_request";
            case 672:
                return "open_sticker_search_tab_result";
            case 673:
                return "option_user_id";
            case 674:
                return "original_audio";
            case 675:
                return "original_language";
            case 676:
                return "outgoing_missed_admin_message";
            case 677:
                return "page_call_prompt_xma";
            case 678:
                return "perf_frame_count";
            case 679:
                return "performMeasureAndLayout called during measure layout";
            case 680:
                return "performMeasureAndLayout called with unattached root";
            case 681:
                return "performMeasureAndLayout called with unplaced root";
            case 682:
                return "pinned_category";
            case 683:
                return "pinned_messages_v2_long_press_fragment_tag";
            case 684:
                return "platform_share";
            case 685:
                return "prepare must be called before start. Current state: ";
            case 686:
                return "preview_start_finished";
            case 687:
                return "preview_start_started";
            case 688:
                return "product::name";
            case 689:
                return "product_name:";
            case 690:
                return "profile_card_fragment";
            case 691:
                return "profile_in_messenger_dismiss";
            case 692:
                return "pvr_compression";
            case 693:
                return "query_relevant_messages_end";
            case 694:
                return "question_type";
            case 695:
                return "quick_replies_interactions";
            case 696:
                return "raw_effect_id";
            case 697:
                return "reachability_status_type";
            case 698:
                return "reactionEnabled";
            case 699:
                return "reaction_clicked";
            case 700:
                return "reaction_tray";
            case 701:
                return "reactionsList";
            case 702:
                return "recent_emoji";
            case 703:
                return "recording_prepare_with_same_config";
            case 704:
                return "recording_requested";
            case 705:
                return "recording_start_audio_first_received";
            case 706:
                return "recording_stop_requested";
            case 707:
                return "recovery_cause";
            case 708:
                return "recovery_status";
            case 709:
                return "remote_ended";
            case 710:
                return "request_approval";
            case 711:
                return "requires_admin_approval";
            case 712:
                return "roboto-medium";
            case 713:
                return "room_join_tap";
            case 714:
                return "room_reuse_session_id_reason";
            case 715:
                return "rtc_call_surface_event";
            case 716:
                return "rtc_large_log_upload";
            case 717:
                return "screen_capture_video_call";
            case 718:
                return "search_constraint";
            case 719:
                return "search_metadata";
            case 720:
                return "seekTo's mediaTimeMsWithPreview is negative: ";
            case 721:
                return "seekTo's mediaTimeMsWithPreview is negative: %d. Forcing to 0";
            case 722:
                return "send_admin_message";
            case 723:
                return "sentTimestampMs";
            case 724:
                return "server_evaluation_id";
            case 725:
                return "session_start";
            case 726:
                return "set_profile_pic_params";
            case 727:
                return "shouldDisableIndicator";
            case 728:
                return "show_current_call_ui";
            case 729:
                return "show_image_preview_with_eligible_image_uri";
            case 730:
                return "sidechat_video_nux";
            case 731:
                return "smart_reply_batch_id";
            case 732:
                return "sticker_animated_uri";
            case 733:
                return "sticker_static_uri";
            case 734:
                return "stop_foreground_notification";
            case 735:
                return "stream_status";
            case 736:
                return "streamingFormat";
            case 737:
                return "surfaceState";
            case 738:
                return "surface_state";
            case 739:
                return "suspend_member_button";
            case 740:
                return "target_group_name";
            case 741:
                return "target_user_rank";
            case 742:
                return "template_context_messages";
            case 743:
                return "template_mode_id";
            case 744:
                return "threadKey null";
            case 745:
                return "thread_closed";
            case 746:
                return "thread_contains_messenger_blocked_contact";
            case 747:
                return "thread_created_time";
            case 748:
                return "thread_details_click";
            case 749:
                return "thread_is_messaging_as_page";
            case 750:
                return "thread_is_public_chat";
            case 751:
                return "thread_last_message_sent_time";
            case 752:
                return "thread_profile_picture";
            case 753:
                return "thread_sent_message_count";
            case 754:
                return "thread_settings_video";
            case 755:
                return "top-contributor";
            case 756:
                return "tray_session_id";
            case 757:
                return "ucd_msgr_persistent_disclosure_open_click";
            case 758:
                return "uncollapse_chat_heads";
            case 759:
                return "unified_response";
            case 760:
                return "unified_upload_mos_client_side";
            case 761:
                return "unknown_origin";
            case 762:
                return "videoAspectRatio";
            case 763:
                return "video_ui_vertical_offset";
            case 764:
                return "view_attribution_link";
            case 765:
                return "viewer_has_voted";
            case 766:
                return "wifi_p2p_state";
            case 767:
                return "wrapComponent";
            case 768:
                return "write_with_ai";
            case 769:
                return "xma_biz_inbox_form_send";
            case 770:
                return "xma_e2ee_live_location_sharing";
            case 771:
                return "xma_feedback_send";
            case 772:
                return "xma_p2m_async_controller";
            case 773:
                return "xma_p2m_informational_message_bottom_sheet";
            case 774:
                return "xma_poll_details_card";
            case 775:
                return "xma_rtc_missed_group_audio";
            case 776:
                return "xma_rtc_missed_group_video";
            case 777:
                return "xma_shared_album_add_yours";
            case 778:
                return "xma_threadkey_id";
            default:
                return "xma_threadkey_type";
        }
    }
}
