package p000X;

import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.location.platform.api.Location;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.papaya.client.engine.lightweight.FederatedAnalyticsWorker;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.L6o, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44809L6o {
    public static String A00(int i) {
        switch (i) {
            case 0:
                return "null cannot be cast to non-null type kotlin.Long";
            case 1:
                return "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>";
            case 2:
                return "media_source";
            case 3:
                return "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>";
            case 4:
                return "android.settings.APPLICATION_DETAILS_SETTINGS";
            case 5:
                return "auth_messenger_soap_account_switch";
            case 6:
                return "auth_messenger_page_to_admin_account_switch";
            case 7:
                return "exception_code";
            case 8:
                return "messaging.groups.core.threadsettingsrow.showgroupmembers.ThreadSettingsSeeGroupMembersGroupRow";
            case 9:
                return "about:blank";
            case 10:
                return "auth_messenger_page_account_switch";
            case 11:
                return "target_name";
            case 12:
                return "tracking_token";
            case 13:
                return "<init>(Lcom/facebook/graphql/modelutil/GraphQLData;)V";
            case 14:
                return "Cancelled";
            case 15:
                return "Exception: ";
            case 16:
                return "FlatBuffers: object serialization must not be nested.";
            case 17:
                return "auth_switch_accounts";
            case 18:
                return "auth_switch_accounts_dbl";
            case 19:
                return "com.google";
            case 20:
                return "country_code";
            case 21:
                return "fb_iab_click_source_intent_key";
            case 22:
                return "iab_click_source";
            case 23:
                return "last_activity_timestamp_ms";
            case 24:
                return "msgr_account_login_flow";
            case 25:
                return "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.host.MSGBloksFragmentHost";
            case 26:
                return "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>";
            case 27:
                return "open_id_auth_switch_accounts";
            case 28:
                return "photo_upload_parallel";
            case 29:
                return "requester_id";
            case 30:
                return "trigger_event_type";
            case 31:
                return "%s (%s) must not be negative";
            case 32:
                return ", endIndex=";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "AES/GCM/NoPadding";
            case 34:
                return "PeerToPeerPaymentRequest";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "SERVICE_DISABLED";
            case 36:
                return "Service disconnected";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "[[learn_more_link]]";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "__infra__container_config_id";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "account_recovery_search_account";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "account_recovery_validate_code";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "alacorn_session_id";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "android.permission.READ_PHONE_NUMBERS";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "authComplete";
            case 44:
                return "background_account_notification_nux_flow";
            case 45:
                return "beforeLogout";
            case 46:
                return "browse_session_id";
            case 47:
                return "confirm_button_text";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "credit_card_number";
            case 49:
                return "device_emails";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "enrollment_id";
            case 51:
                return "error_stacktrace";
            case 52:
                return "event_request_id";
            case 53:
                return "extra_logging_data";
            case 54:
                return "http://m.facebook.com";
            case 55:
                return "initial_url";
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return "kFTSResultSenderNameKey";
            case 57:
                return "log_data";
            case 58:
                return "media_index";
            case 59:
                return "negative size: ";
            case 60:
                return "notifications_permission_nux_flow";
            case 61:
                return "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar";
            case 62:
                return "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>";
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return "open_id_auth_switch_accounts_auto_login";
            case 64:
                return "payflows_click";
            case 65:
                return "payflows_success";
            case 66:
                return "product_ids";
            case 67:
                return "qp_definition";
            case 68:
                return "receiver_id";
            case 69:
                return "search_type";
            case 70:
                return "target_user_ids";
            case 71:
                return "tracking_codes";
            case 72:
                return "uncategorized";
            case 73:
                return " but found ";
            case 74:
                return " is null";
            case 75:
                return " threw ";
            case 76:
                return "%s (%s) must be less than size (%s)";
            case 77:
                return ", confidence=";
            case 78:
                return ", obfuscatedId=";
            case 79:
                return ", scale=";
            case 80:
                return "BrowserLiteIntent.EXTRA_IS_LOGGING_ENABLED";
            case 81:
                return "BrowserLiteIntent.EXTRA_TRACKING";
            case 82:
                return "CACHE_READ";
            case 83:
                return "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
            case 84:
                return "Cannot dismiss without an existing bottom sheet.";
            case 85:
                return "Empty result";
            case 86:
                return "Failed to bind to the service.";
            case 87:
                return "FbVoltronAndNmlModulesDownloader";
            case 88:
                return "Job with no build ID, cancelling job";
            case 89:
                return "LOW_POWER";
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return "LogoutComplete";
            case 91:
                return "MCAMailboxReactionV2";
            case 92:
                return "NetworkError";
            case 93:
                return "PeerToPeerTransfer";
            case 94:
                return "Should not be called";
            case 95:
                return "action_confirm_picture";
            case 96:
                return "activity_null";
            case 97:
                return "allHighlightTimesInMs";
            case 98:
                return "asset_type";
            case 99:
                return "avatarStickerTemplateId";
            case 100:
                return "background_job_scheduled";
            case 101:
                return "bk.action.toast.ShowToastV2";
            case 102:
                return "business_rtc_flow";
            case 103:
                return "chat_entity_click";
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return "checkout";
            case 105:
                return "client_doc_id";
            case 106:
                return "client_server_join_key";
            case 107:
                return "com.facebook.crypto.module.LoggedInUserCrypto";
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return "com.facebook.fragment.PUSH_BACK_STACK";
            case 109:
                return "com.google.android.gms.auth.api.phone.SMS_RETRIEVED";
            case 110:
                return "container_module";
            case 111:
                return "data_trace_id";
            case 112:
                return "debug_test_data";
            case 113:
                return "deeplink_destination";
            case 114:
                return "delete_conversation_row";
            case 115:
                return "dialog_type";
            case 116:
                return "directinstall_data";
            case 117:
                return "encrypted_backups_nux_flow";
            case 118:
                return "event_target";
            case 119:
                return "external_transaction_ids";
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return "feedback_and_report_row";
            case 121:
                return "final_video_thumbnail_uri";
            case 122:
                return "granted";
            case 123:
                return "group_thread_id";
            case 124:
                return "highlight_time_in_ms";
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return "https://play.google.com/store/apps/details?id=";
            case 126:
                return "initial_audio_source_type";
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return "is_cutover";
            case 128:
                return "is_expired";
            case 129:
                return "is_initial_ueg_image";
            case 130:
                return "is_volume_manually_adjusted";
            case 131:
                return "key_screen_container_props_bundle";
            case 132:
                return "logoutComplete";
            case 133:
                return "low_disk_space_warning_flow";
            case 134:
                return "messenger_android_pna";
            case 135:
                return "messenger_android_pna_device_prefill";
            case 136:
                return "music_video_end_time_ms";
            case 137:
                return "music_video_start_time_ms";
            case 138:
                return "node_id";
            case 139:
                return "null cannot be cast to non-null type android.app.KeyguardManager";
            case 140:
                return "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView";
            case 141:
                return "null cannot be cast to non-null type kotlin.collections.Map<*, *>";
            case 142:
                return "openid_tokens";
            case 143:
                return "original_video_dest_bounds";
            case 144:
                return "original_video_media_data";
            case 145:
                return "original_video_src_bounds";
            case 146:
                return "payflows_back_click";
            case 147:
                return "platform_trust_token";
            case 148:
                return "postSaveShareOption";
            case 149:
                return "privacy_flow_mobile_web_uri";
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return "processed_contact_count";
            case 151:
                return "professional_mode_business_tools_nux_flow";
            case 152:
                return "purchase";
            case 153:
                return "recorded_video_dest_bounds";
            case 154:
                return "recorded_video_src_bounds";
            case 155:
                return "should_hide_title_bar";
            case 156:
                return "skip_button";
            case 157:
                return "song_id";
            case 158:
                return "startDownload";
            case 159:
                return "street_address";
            case 160:
                return "terminal_url";
            case 161:
                return "unknown operation type: ";
            case 162:
                return "video_volume_adjustment_in_d_b";
            case 163:
                return "whatsapp.com";
            case 164:
                return "\n\nYou are running parseEmbedded without the parent Bloks Context needed to process the data manifests. If you are implementing a new feature, check to makesure you're not calling evaluateWithoutTreeDANGEROUSLY on your signature. Otherwise, this is an infra error that you should post in the Bloks Q&A group about.";
            case 165:
                return " doesn't exist";
            case 166:
                return " is not supported!";
            case 167:
                return "%s (%s) must not be greater than size (%s)";
            case 168:
                return "%s : Binder has died.";
            case 169:
                return ", accessToken=";
            case 170:
                return ", artistName=";
            case 171:
                return ", errorMessage=";
            case 172:
                return ", fingerprint=";
            case 173:
                return ", isVolumeManuallyAdjusted=";
            case 174:
                return ", keyboardMode=";
            case 175:
                return ", moduleName=";
            case 176:
                return ", positionY=";
            case 177:
                return ", solidBackgroundColor=";
            case 178:
                return ", videoVolumeAdjustmentInDB=";
            case 179:
                return "-xy4jNvugy4apqcgwCA99ToihJO";
            case 180:
                return ".shop-external.amazon";
            case 181:
                return SignInWithGoogleFetchHelper.FB4A_CLIENT_ID;
            case 182:
                return "ACTION_REPORT";
            case 183:
                return "AES/GCM-SIV/NoPadding";
            case 184:
                return "ALPHA_NUMERIC_UPPERCASE";
            case 185:
                return "AccountLoginActivity";
            case 186:
                return "Already connected to the service.";
            case 187:
                return "AuthenticityUploader";
            case 188:
                return "BALANCED_POWER_AND_ACCURACY";
            case 189:
                return "BEGIN EXCLUSIVE TRANSACTION";
            case 190:
                return "BROWSER_LITE_TABS_DB_HELPER";
            case 191:
                return "BillingClient";
            case 192:
                return "BillingLogger";
            case 193:
                return "BloksTreeManager";
            case 194:
                return "BrowserLiteIntent.EXTRA_ACTION_BUTTON";
            case 195:
                return "BrowserLiteIntent.EXTRA_ANIMATION";
            case 196:
                return "BrowserLiteIntent.EXTRA_BROWSER_THEME";
            case 197:
                return "BrowserLiteIntent.EXTRA_IS_ADVANCED_SAFE_BROWSING_ENABLED";
            case 198:
                return "BrowserLiteIntent.EXTRA_IS_FROM_E2EE_THREAD";
            case 199:
                return "BrowserLiteIntent.EXTRA_IS_FROM_OPEN_THREAD";
            case 200:
                return "BrowserLiteIntent.EXTRA_IS_SAFE_BROWSING_ENABLED";
            case 201:
                return "BrowserLiteIntent.EXTRA_MENU_ITEMS";
            case 202:
                return "BrowserLiteIntent.EXTRA_SHOULD_LOG_OPEN_SWB_EVENTS_AS_E2EE";
            case 203:
                return "BrowserLiteIntent.EXTRA_STATIC_TITLE_TEXT";
            case 204:
                return "BrowserLiteIntent.IAB_EXTERNAL_INTERSTITIAL_ENABLED";
            case 205:
                return "BrowserLiteIntent.MessengerExtras.EXTRA_SOURCE_TYPE";
            case 206:
                return "BrowserLiteIntent.SESSION_ID";
            case 207:
                return "BugReportWriter";
            case 208:
                return "CONTINUOUS_SYNC";
            case 209:
                return "Can not use AES-CMAC in FIPS-mode.";
            case 210:
                return "Cannot call get on this connection more than once";
            case 211:
                return "Cannot push a new Screen without an existing bottom sheet.";
            case 212:
                return "CarrierSignalController";
            case 213:
                return "CloakingDetectionFbnetQatBulkPredictor";
            case 214:
                return "ConditionalWorkerManager";
            case 215:
                return "ConfirmActionController";
            case 216:
                return "Corrupt bundle, cancelling job";
            case 217:
                return "CryptoObjectUtils";
            case 218:
                return "DISK_AND_MEMORY_CACHE";
            case 219:
                return "DefaultAuthTicketManager";
            case 220:
                return "Don't know how to handle message: ";
            case 221:
                return "END TRANSACTION";
            case 222:
                return "ERROR_DESCRIPTION";
            case 223:
                return "EXACT_LENGTH";
            case 224:
                return "EXTRA_IAB_CONTEXT";
            case 225:
                return "EXTRA_PENDING_INTENT";
            case 226:
                return "Empty collection can't be reduced.";
            case 227:
                return "Error code: ";
            case 228:
                return "Exception during lenientFormat for ";
            case 229:
                return "Failed to create temp file";
            case 230:
                return "FoaGenericContainer";
            case 231:
                return "FxAccessLibraryUnifiedBloksImpl";
            case 232:
                return "GCD-Thread #";
            case 233:
                return "GraphQL result is null";
            case 234:
                return "HIGH_ACCURACY";
            case 235:
                return "IABDropPixelsEvent{";
            case 236:
                return "IG_REDIRECTION";
            case 237:
                return "INVALID_PARAM";
            case 238:
                return "Initiate binding to the service.";
            case 239:
                return "Invalid configuration key: ";
            case 240:
                return "JSON Exception";
            case 241:
                return "Launcher failure: ";
            case 242:
                return "Leaving the connection open for other ongoing calls.";
            case 243:
                return "MCAMailboxInThreadAdContextBanner";
            case 244:
                return "MCAMailboxStickerPicker";
            case 245:
                return "MEMORY_ONLY_CACHE";
            case 246:
                return "MENU_OPEN_WITH";
            case 247:
                return "MFS_OPEN_NUX";
            case 248:
                return "MSGBloksScreenFragment_default_screen_id";
            case 249:
                return "MessengerBugReporterMenuBottomSheetDialogFragment";
            case 250:
                return "MessengerMinosPushDataHandlerImpl";
            case 251:
                return "Misunderstood job service extras: %s";
            case 252:
                return "Multiple entries with same key: ";
            case 253:
                return "OAUTH_REDIRECT_SCHEME";
            case 254:
                return "Ordering.natural().reverse()";
            case 255:
                return "OxygenScheduledInstallerJobService";
            case 256:
                return "PRAGMA foreign_keys = ON";
            case 257:
                return "Parcel data not fully consumed, unread size: ";
            case 258:
                return "PhenotypeFlag";
            case 259:
                return "PhishingDetectionFbnetBulkPredictor";
            case 260:
                return "Phonesky package is not signed -- possibly self-built package. Could not verify.";
            case 261:
                return "Prediction is not enabled";
            case 262:
                return "ROLLBACK TRANSACTION";
            case 263:
                return "RSA/ECB/PKCS1Padding";
            case 264:
                return "Request failed";
            case 265:
                return "RtcGroupCallLauncherImpl";
            case 266:
                return "SSO_auto_login_bottom_sheet";
            case 267:
                return "STRING_UPPERCASE";
            case 268:
                return "ServiceConnectionImpl.onServiceConnected(%s)";
            case 269:
                return "ServiceConnectionImpl.onServiceDisconnected(%s)";
            case 270:
                return "SessionCookieAuthComponent";
            case 271:
                return "ShouldCacheThreadsDB";
            case 272:
                return "Something went wrong";
            case 273:
                return "Subscription";
            case 274:
                return "Suppliers.ofInstance(";
            case 275:
                return "The player dismissed the dialog";
            case 276:
                return "There should be info on the account!";
            case 277:
                return "TzMt8KFk-UazWNRdEnFygT0Iy2u";
            case 278:
                return "UIQR_SEMI_AUTOMATION_TEST_CASE_RUN_ID";
            case 279:
                return "UIQR_SEMI_AUTOMATION_UNIXNAME";
            case 280:
                return "Unable to bind to service";
            case 281:
                return "Unbind from service.";
            case 282:
                return "Unexpected attachment type";
            case 283:
                return "Unhandled operation type: ";
            case 284:
                return "Unknown change type ";
            case 285:
                return "Unknown message id: ";
            case 286:
                return "Unknown operation: ";
            case 287:
                return "Unknown type";
            case 288:
                return "Waiting to bind to the service.";
            case 289:
                return "We should not receive intermediate states";
            case 290:
                return "WorkSourceUtil";
            case 291:
                return "__infra__app_id";
            case 292:
                return "__infra__cache_ttl";
            case 293:
                return "__infra__screen_id";
            case 294:
                return "__infra__ttrc_marker_id";
            case 295:
                return "access_token_expiry_time";
            case 296:
                return "access_token_indexes";
            case 297:
                return "accessibility_enabled";
            case 298:
                return "account_info";
            case 299:
                return "account_password";
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return "account_source";
            case 301:
                return "account_switch_flow";
            case 302:
                return "account_user_id";
            case 303:
                return "accuracy_limit_meters";
            case 304:
                return "action_take_picture";
            case 305:
                return "advanced_crypto_group_keys_row";
            case 306:
                return "age_limit_ms";
            case 307:
                return "ai_bot_ai_studio_row";
            case 308:
                return "ai_bot_data_usage_row";
            case 309:
                return "ai_bot_disclaimer_row";
            case 310:
                return "ai_bot_initiated_messaging_row";
            case 311:
                return "ai_bot_meta_ai_app_row";
            case 312:
                return "ai_bot_meta_ai_glasses_row";
            case 313:
                return "ai_bot_updates_row";
            case 314:
                return "ai_character_insights_row";
            case 315:
                return "ai_character_remix_row";
            case 316:
                return Location.ALTITUDE_ACCURACY;
            case 317:
                return "amount_in_hundredths";
            case 318:
                return "android.app.ActivityThread";
            case 319:
                return "android.settings.LOCATION_SOURCE_SETTINGS";
            case 320:
                return "android.settings.action.MANAGE_OVERLAY_PERMISSION";
            case 321:
                return "android.support.customtabs.action.CustomTabsService";
            case 322:
                return "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
            case 323:
                return "android_sound_player_event";
            case 324:
                return "androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION";
            case 325:
                return "animatedImageUri";
            case 326:
                return "app_data_config";
            case 327:
                return "appsite_data";
            case 328:
                return "attempts_remaining";
            case 329:
                return "auth_type_native_sso";
            case 330:
                return "auth_type_nonce";
            case 331:
                return "autofill_type";
            case 332:
                return "average_rating";
            case 333:
                return "back_authenticity_upload_medium";
            case 334:
                return "back_file_path";
            case 335:
                return "back_pressed";
            case 336:
                return "back_to_learn_more_entrypoint";
            case 337:
                return "bloks_unknown";
            case 338:
                return "browser_settings";
            case 339:
                return "bug_report_id";
            case 340:
                return "business_rtc_call_summary_flow";
            case 341:
                return "calling_package_key";
            case 342:
                return "can_viewer_send_money";
            case 343:
                return "cds_platform";
            case 344:
                return "checkpoint_id";
            case 345:
                return "client_create_platformtrusttoken_fail";
            case 346:
                return "client_create_platformtrusttoken_init";
            case 347:
                return "client_create_platformtrusttoken_success";
            case 348:
                return "client_load_fbpayhubhome_init";
            case 349:
                return "client_load_fbpayhubhome_success";
            case 350:
                return "client_load_gamingteamiap_fail";
            case 351:
                return "client_load_gamingteamiap_init";
            case 352:
                return "client_load_gamingteamiap_success";
            case 353:
                return "client_load_paysec_init";
            case 354:
                return "client_load_paysec_success";
            case 355:
                return "client_load_receipt_success";
            case 356:
                return "client_state_json";
            case 357:
                return "cloud_binary_id";
            case 358:
                return "cm_channel_list_muted_member_banner";
            case 359:
                return "cm_channel_list_on_demand_banner";
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return "cm_channel_list_server_banner";
            case 361:
                return "collection too large";
            case 362:
                return "com.bloks.www.bloks.biim.order_creation";
            case 363:
                return "com.digitalturbine.ignite.cl.IgniteRemoteService";
            case 364:
                return "com.facebook.fixie.action.FOA_BACKGROUND_EVENT";
            case 365:
                return "com.facebook.fixie.action.FOA_FOREGROUND_EVENT";
            case 366:
                return "com.facebook.fragment.CLEAR_BACK_STACK";
            case 367:
                return "com.facebook.messaging.accountswitch.TWO_FAC_AUTH_REQUIRED";
            case 368:
                return "com.facebook.messaging.business.notificationmessages.plugins.threadsettingrow.BusinessNotificationmessagesThreadsettingrowKillSwitch";
            case 369:
                return "com.facebook.quicksilver.shortcut.QuicksilverShortcutExternalActivity";
            case 370:
                return "com.facebook.testing.uitest.accessibility.AccessibilityTest";
            case 371:
                return "com.google.common.base.Strings";
            case 372:
                return "com.sec.android.app.samsungapps";
            case 373:
                return "com.xiaomi.discover";
            case 374:
                return "com.xiaomi.mipicks";
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return "completed_time";
            case 376:
                return "compression_quality";
            case 377:
                return "confidence_score";
            case 378:
                return "confirmation";
            case 379:
                return "contact_import_flow";
            case 380:
                return "contact_import_qp_flow";
            case 381:
                return "contact_import_setting_flow";
            case 382:
                return "contacts_to_upload";
            case 383:
                return "container_id";
            case 384:
                return "contextTokenID";
            case 385:
                return "context_source_id";
            case 386:
                return "created_timestamp";
            case 387:
                return "credential_manager";
            case 388:
                return "dblCredentials";
            case 389:
                return "deactivations_flow";
            case 390:
                return "defer_tos_version";
            case 391:
                return "digital_turbine_store";
            case 392:
                return "disable_gaming_redirect";
            case 393:
                return "download_id_detector_binary";
            case 394:
                return "dummy_import_id";
            case 395:
                return "dummy_inspiration_capture_id";
            case 396:
                return "enable_meta_ai_proactive_response_row";
            case 397:
                return "enabledActions";
            case 398:
                return "end index (%s) must not be less than start index (%s)";
            case 399:
                return "enhanced_regex_new_fields_metadata";
            case 400:
                return "enrollmentId";
            case 401:
                return "entry_point_switch_account";
            case 402:
                return "entrypoint_video_id";
            case 403:
                return "environment_type";
            case 404:
                return "error_user_title";
            case 405:
                return "event_timestamps";
            case 406:
                return "exception_name";
            case 407:
                return "expected fromKey <= toKey but %s > %s";
            case 408:
                return "extra_auth_complete_auth_result";
            case 409:
                return "extra_from_switch_account";
            case 410:
                return "extra_p2m_deeplink";
            case 411:
                return "extra_payment_error_model";
            case 412:
                return "extra_payment_logging_session_data";
            case 413:
                return "facebook_active_session";
            case 414:
                return "fail_description";
            case 415:
                return "failing_client_id";
            case 416:
                return "fb_dma_gaming";
            case 417:
                return "feature_value";
            case 418:
                return FederatedAnalyticsWorker.WORK_NAME;
            case 419:
                return com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker.WORK_NAME;
            case 420:
                return "fetchZeroTokenForDialtone";
            case 421:
                return "fetch_failed";
            case 422:
                return "filter_group";
            case 423:
                return "foa_bottom_sheet_config";
            case 424:
                return "follow_up_action_url";
            case 425:
                return "footer_title";
            case 426:
                return "form_session_id";
            case 427:
                return "fragment_tag";
            case 428:
                return "front_authenticity_upload_medium";
            case 429:
                return "front_file_path";
            case 430:
                return "full_nux_flow";
            case 431:
                return "gql_error_detail";
            case 432:
                return "group_block_member_row";
            case 433:
                return "html_source_uri";
            case 434:
                return "https://m.facebook.com/payer_protection";
            case 435:
                return "https://www.paypal.com";
            case 436:
                return "iab_copy_link";
            case 437:
                return "iab_landing_page_finished";
            case 438:
                return "iab_landing_page_interactive";
            case 439:
                return "iab_landing_page_started";
            case 440:
                return "iab_landing_page_view_ended";
            case 441:
                return "iab_open_external";
            case 442:
                return "iab_open_menu";
            case 443:
                return "iab_webview_end";
            case 444:
                return "ineligible_reason";
            case 445:
                return "initial_keyboard_mode";
            case 446:
                return "intentional_pathing";
            case 447:
                return "invalid token";
            case 448:
                return "isOutOfSpace";
            case 449:
                return "is_3p_auth_library_enabled";
            case 450:
                return "is_account_switch";
            case 451:
                return "is_call_muted";
            case 452:
                return "is_preloaded";
            case 453:
                return "is_sessionless";
            case 454:
                return "key %s is missing but required";
            case 455:
                return "leave_group_row";
            case 456:
                return "local_bug_report_id";
            case 457:
                return "local_contact_id=?";
            case 458:
                return "location_permission_state";
            case 459:
                return "logging_prefix";
            case 460:
                return "mHeaderTextSizePx";
            case 461:
                return "max_recipients";
            case 462:
                return "memory_check_end";
            case 463:
                return "memory_check_start";
            case 464:
                return "messaging.bubbles.bubblesstatelistener.threadlifecycle.ThreadLifecycleBubblesStateListener";
            case 465:
                return "messenger_android_pnu";
            case 466:
                return "messenger_onboarding_event";
            case 467:
                return "meta_inf_fbmeta";
            case 468:
                return "mk_client_event";
            case 469:
                return "msplit_zippy_id";
            case 470:
                return "mswitch_accounts_dbl";
            case 471:
                return "music_picker_product";
            case 472:
                return "mutual_friends";
            case 473:
                return "mwa_mobile_login";
            case 474:
                return "mwb_safe_browsing_event";
            case 475:
                return "neighborhood";
            case 476:
                return "neon_android_store";
            case 477:
                return "new_full_screen_activity";
            case 478:
                return "new_password";
            case 479:
                return "not_enough_memory";
            case 480:
                return "not_in_experiment";
            case 481:
                return "notify_manager";
            case 482:
                return "null cannot be cast to non-null type com.facebook.base.activity.FbFragmentActivity";
            case 483:
                return "null cannot be cast to non-null type com.instagram.common.bloks.BloksContext";
            case 484:
                return "null key in entry: null=";
            case 485:
                return "oauth_integration_id";
            case 486:
                return "obfuscatedProfileId";
            case 487:
                return "offer_item_id";
            case 488:
                return "offline_experiment_group";
            case 489:
                return "onPageInteractive";
            case 490:
                return "open_play_pivot_tab_on_close";
            case 491:
                return "open_tab_on_close";
            case 492:
                return "operation_identify_user";
            case 493:
                return "order.buywithprime.amazon.com";
            case 494:
                return "org.conscrypt.Conscrypt";
            case 495:
                return "other_exception";
            case 496:
                return "oxygen_app_manager_id";
            case 497:
                return "p2p_cancel_settings";
            case 498:
                return "p2p_initiate_edit_card";
            case 499:
                return "p2p_payment_config";
            case 500:
                return "p2p_payment_data";
            case 501:
                return "p2p_sync_delta";
            case 502:
                return "paid_response_codes";
            case 503:
                return "partial_account_flow";
            case 504:
                return "participant_ids";
            case 505:
                return "payflows_cancel";
            case 506:
                return "payflows_done_click";
            case 507:
                return "payflows_fail";
            case 508:
                return "payflows_field_focus";
            case 509:
                return "payflows_init";
            case 510:
                return "paymentModulesClient";
            case 511:
                return "payment_awareness_mode";
            case 512:
                return "payment_sections_params_key";
            case 513:
                return "payment_status";
            case 514:
                return "payment_type";
            case 515:
                return "paymentsCheckout";
            case 516:
                return "payments_logging_session_data";
            case 517:
                return "paymod_extra_data";
            case 518:
                return "phone_address_book_snapshot";
            case 519:
                return "photoQuality";
            case 520:
                return "platform_surface";
            case 521:
                return "play_pass_subs";
            case 522:
                return "post_phone_reconfirmation_nux_flow";
            case 523:
                return "process_time";
            case 524:
                return "profile_photo_flow";
            case 525:
                return "profile_picture_urls";
            case 526:
                return "prompt_autofill_type";
            case 527:
                return "protocol_version";
            case 528:
                return "qp_controller_id";
            case 529:
                return "qt_server_checksum";
            case 530:
                return "quicksilver_intent";
            case 531:
                return "receiptStyle";
            case 532:
                return "recovery_select_account_";
            case 533:
                return "render_start";
            case 534:
                return "reportBinderDeath";
            case 535:
                return "report_bug_row";
            case 536:
                return "request == null";
            case 537:
                return "responsible_user_id";
            case 538:
                return "responsible_user_type";
            case 539:
                return "result_photo_path";
            case 540:
                return "result_video_path";
            case 541:
                return "screenshot_uri";
            case 542:
                return "secondary_cta";
            case 543:
                return "section_tag_id";
            case 544:
                return "session_info_list";
            case 545:
                return "session_parameters";
            case 546:
                return "share_to_feed";
            case 547:
                return "shippingAddress";
            case 548:
                return "shouldOpenThemePicker";
            case 549:
                return "should_end_funnel";
            case 550:
                return "show_exit_button";
            case 551:
                return "singleton_http_client";
            case 552:
                return "social_plugin";
            case 553:
                return "source_param";
            case 554:
                return "start_initial_loading_state";
            case 555:
                return "start_time_in_ms";
            case 556:
                return "status_error";
            case 557:
                return "switch_to_new_partial_acc_flow";
            case 558:
                return "switcher_first_impression";
            case 559:
                return "switcher_second_impression";
            case 560:
                return "tab_redirection";
            case 561:
                return "tap_surface_type";
            case 562:
                return "target_account_id";
            case 563:
                return "transcode_attempts";
            case 564:
                return "trigger_session_id";
            case 565:
                return "ufix_ixt_trigger";
            case 566:
                return "upgrade_interstitial_on_demand";
            case 567:
                return "upl_session_id";
            case 568:
                return "upload_contacts";
            case 569:
                return "user_add_credential_enter";
            case 570:
                return "user_click_auth_atomic";
            case 571:
                return "user_click_p2mxma_atomic";
            case 572:
                return "user_click_receipt_atomic";
            case 573:
                return "user_setting";
            case 574:
                return "utm_impression_id";
            case 575:
                return "value for required key %s is null";
            case 576:
                return "vnd.android.cursor.item/name";
            case 577:
                return "warning_settings_toggle_off";
            case 578:
                return "warning_settings_toggle_on";
            case 579:
                return "webview_service_start_fail";
            case 580:
                return "zeroBuyPromoParams";
            case 581:
                return "zero_carrier_signal_state_changed";
            default:
                return "zero_rated_checkout_session_logging";
        }
    }
}
