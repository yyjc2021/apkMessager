package p000X;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.LruCache;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bloks.messenger.internal.BloksScreenIntentHandler;
import com.facebook.bloks.messenger.internal.screenqueries.MsgBloksScreenQueryDeeplink;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerLauncherActivity;
import com.facebook.messaging.aibot.aiplugins.search.activity.AISearchSourceBottomSheetActivity;
import com.facebook.messaging.aibot.launcher.activity.AiStudioCreationFragmentActivity;
import com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler;
import com.facebook.messaging.aibot.quickpromotion.AiBotQPIntentHandler;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler;
import com.facebook.messaging.avatar.socialstickers.p026ui.settings.AvatarUsabilitySettingActivity;
import com.facebook.messaging.bubbles.intent.BubblesAppNotificationSettingsIntentHandler;
import com.facebook.messaging.bubbles.intent.SamsungFloatingNotificationsSettingsIntentHandler;
import com.facebook.messaging.business.ads.destinationads.DestinationAdsAuthorityIntentHandler;
import com.facebook.messaging.business.ads.orderhistory.p029ui.InboxOrderHistorySettingActivity;
import com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.messengerextensions.MessengerExtensionsIntentHandler;
import com.facebook.messaging.commerce.p033qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunityPinnedMessagesIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunitySubThreadIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunityTabIntentHandler;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsQpIntentHandler;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.contacts.settings.mesettings.NeueContactsPreferenceActivity;
import com.facebook.messaging.dma.intenthandler.MsplitContactImportLauncherActivity;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.messaging.dogfooding.p042ui.bottomsheet.DogfoodingAssistantBottomSheetActivity;
import com.facebook.messaging.encryptedbackups.intenthandler.EncryptedBackupDeeplinkIntentHandler;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.FriendRequestHomeIntentHandler;
import com.facebook.messaging.friending.intent.FriendingBannerMoreInfoIntentHandler;
import com.facebook.messaging.friending.intent.MoreOptionsInSmallGroupRequestIntentHandler;
import com.facebook.messaging.fxcal.settings.individual_setting_deeplink.FxSettingsIndividualSettingDeeplinkActivity;
import com.facebook.messaging.fxcal.transferyourinformation.TYIRedirectActivity;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.groups.requests.JoinRequestIntentHandler;
import com.facebook.messaging.history.HistoryActivity;
import com.facebook.messaging.horizonaccountlinkdeeplink.HorizonAccountLinkDeepLinkLauncherActivity;
import com.facebook.messaging.integrity.csom.CSOMIntentHandler;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerBulkReceiveActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerBulkSendActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerHistoryFlowActivity;
import com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler;
import com.facebook.messaging.invites.settingsurface.InviteFriendSettingActivity;
import com.facebook.messaging.locationsharing.p052ui.LocationSharingShareSheetActivity;
import com.facebook.messaging.marketplace.meetingplan.deeplink.MeetingPlanIntentHandler;
import com.facebook.messaging.memories.appsettingsui.MemoriesAppSettingsActivity;
import com.facebook.messaging.memories.consent.MemoriesConsentActivity;
import com.facebook.messaging.memories.intent.MemoriesViewerIntentHandler;
import com.facebook.messaging.memories.viewer.activity.MemoryViewerActivity;
import com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.facebook.messaging.montage.viewer.MontageViewerIntenHandler;
import com.facebook.messaging.mreg.MSiteRegNonceIntentHandler;
import com.facebook.messaging.nativepagereply.accountswitch.appredirect.AppRedirectAccountSwitchIntentHandler;
import com.facebook.messaging.nativepagereply.accountswitch.appredirect.UserThreadWithAccountSwitchIntentHandler;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler;
import com.facebook.messaging.nativepagereply.notification.notificationtoaccountswitch.handler.SilentAccountSwitchIntentHandler;
import com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink.BiiMAutoReplyActivity;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler;
import com.facebook.messaging.neue.threadsettings.ThreadSettingsRtcIntentLoadingActivity;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.phonebookintegration.contactsrowclickhandler.ContactRowMessengerClickIntentHandler;
import com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiiMAutoPinQPActivity;
import com.facebook.messaging.publicchats.quickpromotion.biimmanualpin.BiiMManualPinQPActivity;
import com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler;
import com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler;
import com.facebook.messaging.rtc.crossprofile.handler.CrossProfileIncomingCallNotificationIntentHandler;
import com.facebook.messaging.search.messages.MessageSearchActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.ThirdPartyShareIntentHandler;
import com.facebook.messaging.supporthome.SupportHomeControllerDeeplinkLauncherActivity;
import com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler;
import com.facebook.messaging.threadlist.pin.intent.PinThreadFromIntentActivity;
import com.facebook.messaging.threadlist.pin.nux.PinNuxBottomSheetActivity;
import com.facebook.messaging.threadlist.unread.p068qp.UnreadSortQpTryItIntentHandler;
import com.facebook.messaging.threads.intents.GroupThreadIntentHandler;
import com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler;
import com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler;
import com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsActivity;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.payments.p2m.asynccontroller.AsyncControllerFragmentActivity;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptActivity;
import com.facebook.payments.p2m.attachreceipt.AttachReceiptIntentHandlerActivity;
import com.facebook.payments.p2m.informationalbottomsheet.P2mInformationalBottomSheetActivity;
import com.facebook.payments.p2m.intents.P2mIntentHandler;
import com.facebook.payments.p2m.intents.ThirdPartyPlatformIntentHandler;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.rtc.intent.CustomRingtoneIntentHandler;
import com.facebook.rtc.intent.StartCallIntentHandler;
import com.facebook.rtc.intent.StartGroupCallIntentHandler;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.aibot.discover.activity.AiBotDiscoverActivity;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.zero.internal.ZeroE2ETestActivity;
import com.facebook.zero.internal.ZeroInternSettingsActivity;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import kotlin.enums.EnumEntries;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3v0 */
/* loaded from: classes3.dex */
public final class C3v0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C273418w A0g;
    public final C273418w A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final C273418w A0m;
    public final C273418w A0n;
    public final C273418w A0o;
    public final C273418w A0p;
    public final C273418w A0q;
    public final C273418w A0r;
    public final C273418w A0s;
    public final C273418w A0t;
    public final C273418w A0u;
    public final C273418w A0v;
    public final C273418w A0w;
    public final C273418w A0x;
    public final C273418w A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A11;
    public final C273418w A12;
    public final C273418w A13;
    public final C273418w A14;
    public final C273418w A15;
    public final C273418w A16;
    public final C273418w A17;
    public final C273418w A18;
    public final C273418w A19;
    public final C273418w A1A;
    public final C273418w A1B;
    public final C273418w A1C;
    public final C273418w A1D;
    public final C273418w A1E;
    public final C273418w A1F;
    public final C273418w A1G;
    public final C273418w A1H;
    public final C273418w A1I;
    public final C273418w A1J;
    public final C273418w A1K;
    public final C273418w A1L;
    public final C273418w A1M;
    public final C273418w A1N;
    public final C273418w A1O;
    public final C273418w A1P;
    public final C273418w A1Q;
    public final C273418w A1R;
    public final C273418w A1S;
    public final C273418w A1T;
    public final C273418w A1U;
    public final C273418w A1V;
    public final C273418w A1W;
    public final C273418w A1X;
    public final C273418w A1Y;
    public final C273418w A1Z;
    public final C273418w A1a;
    public final C273418w A1b;
    public final C273418w A1c;
    public final C273418w A1d;
    public final C273418w A1e;
    public final C273418w A1f;
    public final C273418w A1g;
    public final C273418w A1h;
    public final C273418w A1i;
    public final C273418w A1j;
    public final C273418w A1k;
    public final C273418w A1l;
    public final C273418w A1m;
    public final C273418w A1n;
    public final C273418w A1o;
    public final C273418w A1p;
    public final C273418w A1q;
    public final C273418w A1r;
    public final C273418w A1s;
    public final C273418w A1t;
    public final C273418w A1u;
    public final C273418w A1v;
    public final C273418w A1w;
    public final C273418w A1x;
    public final C273418w A1y;
    public final C273418w A1z;
    public final C273418w A20;
    public final C273418w A21;
    public final C273418w A22;
    public final C273418w A23;
    public final C273418w A24;
    public final C273418w A25;
    public final C273418w A26;
    public final C273418w A27;
    public final C273418w A28;
    public final C273418w A29;
    public final C273418w A2A;
    public final C273418w A2B;
    public final C273418w A2C;
    public final C273418w A2D;
    public final C273418w A2E;
    public final C273418w A2F;
    public final C273418w A2G;
    public final C273418w A2H;
    public final C273418w A2I;
    public final C273418w A2J;
    public final C273418w A2K;
    public final C273418w A2L;
    public final C273418w A2M;
    public final C273418w A2N;
    public final C273418w A2O;
    public final C273418w A2P;
    public final C273418w A2Q;
    public final C273418w A2R;
    public final C273418w A2S;
    public final C273418w A2T;
    public final C273418w A2U;
    public final C273418w A2V;
    public final C273418w A2W;
    public final C273418w A2X;
    public final C273418w A2Y;
    public final C273418w A2Z;
    public final C273418w A2a;
    public final C273418w A2b;
    public final C273418w A2c;
    public final C273418w A2d;
    public final C273418w A2e;
    public final C273418w A2f;
    public final C273418w A2g;
    public final C273418w A2h;
    public final C273418w A2i;
    public final C273418w A2j;
    public final C273418w A2k;
    public final C273418w A2l;
    public final C273418w A2m;
    public final C273418w A2n;
    public final C273418w A2o;
    public final C273418w A2p;
    public final C273418w A2q;
    public final C273418w A2r;
    public final C1Ae A2s;

    public C3v0(C1Ae c1Ae) {
        this.A2s = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0K = C273318u.A03(interfaceC76673fl, 147688);
        this.A03 = C273318u.A03(interfaceC76673fl, 147637);
        this.A2m = C273318u.A03(interfaceC76673fl, 132798);
        this.A0h = C273318u.A03(interfaceC76673fl, 98735);
        this.A1w = C273318u.A03(interfaceC76673fl, 147939);
        this.A0e = C273318u.A03(interfaceC76673fl, 83045);
        this.A1a = C273318u.A03(interfaceC76673fl, 147884);
        this.A0b = C273318u.A03(interfaceC76673fl, 83042);
        this.A2r = C273318u.A03(interfaceC76673fl, 148155);
        this.A2q = C273318u.A03(interfaceC76673fl, 164297);
        this.A1k = C273318u.A03(interfaceC76673fl, 164275);
        this.A0p = C273318u.A03(interfaceC76673fl, 164074);
        this.A0q = C273318u.A03(interfaceC76673fl, 164075);
        this.A0D = C273318u.A03(interfaceC76673fl, 67781);
        this.A2l = C273318u.A03(interfaceC76673fl, 131551);
        this.A0z = C273318u.A03(interfaceC76673fl, 115136);
        this.A10 = C273318u.A03(interfaceC76673fl, 115137);
        this.A0u = C273318u.A03(interfaceC76673fl, 115131);
        this.A0w = C273318u.A03(interfaceC76673fl, 115133);
        this.A0Z = C273318u.A03(interfaceC76673fl, 164065);
        this.A0g = C273318u.A03(interfaceC76673fl, 147708);
        this.A0X = C273318u.A03(interfaceC76673fl, 147711);
        this.A0G = C273318u.A03(interfaceC76673fl, 147681);
        this.A17 = C273318u.A03(interfaceC76673fl, 147821);
        this.A1y = C273318u.A03(interfaceC76673fl, 164103);
        this.A1N = C273318u.A03(interfaceC76673fl, 147751);
        this.A0r = C273318u.A03(interfaceC76673fl, 147747);
        this.A0m = C273318u.A03(interfaceC76673fl, 164069);
        this.A0l = C273318u.A03(interfaceC76673fl, 164068);
        this.A1S = C273318u.A03(interfaceC76673fl, 99593);
        this.A13 = C273318u.A03(interfaceC76673fl, 147800);
        this.A26 = C273318u.A03(interfaceC76673fl, 100048);
        this.A1B = C273318u.A03(interfaceC76673fl, 147823);
        this.A2Q = C273318u.A03(interfaceC76673fl, 148212);
        this.A2R = C273318u.A03(interfaceC76673fl, 148213);
        this.A2N = C273318u.A03(interfaceC76673fl, 100537);
        this.A0t = C273318u.A03(interfaceC76673fl, 147789);
        this.A2O = C273318u.A03(interfaceC76673fl, 100538);
        this.A2Z = C273318u.A03(interfaceC76673fl, 148323);
        this.A1u = C273318u.A03(interfaceC76673fl, 147934);
        this.A1r = C273318u.A03(interfaceC76673fl, 147931);
        this.A1R = C273318u.A03(interfaceC76673fl, 82970);
        this.A2C = C273318u.A03(interfaceC76673fl, 148031);
        this.A2D = C273318u.A03(interfaceC76673fl, 148032);
        this.A1x = C273318u.A03(interfaceC76673fl, 147941);
        this.A1h = C273318u.A03(interfaceC76673fl, 147906);
        this.A1Q = C273318u.A03(interfaceC76673fl, 82969);
        this.A1P = C273318u.A03(interfaceC76673fl, 82968);
        this.A1v = C273318u.A03(interfaceC76673fl, 147935);
        this.A1p = C273318u.A03(interfaceC76673fl, 98636);
        this.A0F = C273318u.A03(interfaceC76673fl, 147658);
        this.A0C = C273318u.A03(interfaceC76673fl, 67772);
        this.A18 = C273318u.A03(interfaceC76673fl, 147816);
        this.A19 = C273318u.A03(interfaceC76673fl, 147824);
        this.A1Z = C273318u.A03(interfaceC76673fl, 82776);
        this.A04 = C273318u.A03(interfaceC76673fl, 147635);
        this.A0S = C273318u.A03(interfaceC76673fl, 164066);
        this.A0T = C273318u.A03(interfaceC76673fl, 164067);
        this.A0O = C273318u.A03(interfaceC76673fl, 164138);
        this.A0P = C273318u.A03(interfaceC76673fl, 164139);
        this.A0B = C273318u.A03(interfaceC76673fl, 147668);
        this.A0y = C273318u.A03(interfaceC76673fl, 115135);
        this.A1M = C273318u.A03(interfaceC76673fl, 147786);
        this.A0o = C273318u.A03(interfaceC76673fl, 164071);
        this.A0n = C273318u.A03(interfaceC76673fl, 164070);
        this.A0a = C273318u.A03(interfaceC76673fl, 83041);
        this.A2p = C273318u.A03(interfaceC76673fl, 100529);
        this.A2o = C273318u.A03(interfaceC76673fl, 100528);
        this.A2k = C273318u.A03(interfaceC76673fl, 131713);
        this.A2j = C273318u.A03(interfaceC76673fl, 83227);
        this.A2Y = C273318u.A03(interfaceC76673fl, 148066);
        this.A2h = C273318u.A03(interfaceC76673fl, 99789);
        this.A2g = C273318u.A03(interfaceC76673fl, 100593);
        this.A2f = C273318u.A03(interfaceC76673fl, 100592);
        this.A2e = C273318u.A03(interfaceC76673fl, 68891);
        this.A2c = C273318u.A03(interfaceC76673fl, 164126);
        this.A2b = C273318u.A03(interfaceC76673fl, 164125);
        this.A2W = C273318u.A03(interfaceC76673fl, 148218);
        this.A2V = C273318u.A03(interfaceC76673fl, 148217);
        this.A2U = C273318u.A03(interfaceC76673fl, 148216);
        this.A2T = C273318u.A03(interfaceC76673fl, 148215);
        this.A2S = C273318u.A03(interfaceC76673fl, 148214);
        this.A2P = C273318u.A03(interfaceC76673fl, 100539);
        this.A2M = C273318u.A03(interfaceC76673fl, 100536);
        this.A2L = C273318u.A03(interfaceC76673fl, 100535);
        this.A2K = C273318u.A03(interfaceC76673fl, 100534);
        this.A2J = C273318u.A03(interfaceC76673fl, 100533);
        this.A2I = C273318u.A03(interfaceC76673fl, 100532);
        this.A2H = C273318u.A03(interfaceC76673fl, 100531);
        this.A09 = C273318u.A03(interfaceC76673fl, 100217);
        this.A06 = C273318u.A03(interfaceC76673fl, 164058);
        this.A07 = C273318u.A03(interfaceC76673fl, 164059);
        this.A08 = C273318u.A03(interfaceC76673fl, 147663);
        this.A2G = C273318u.A03(interfaceC76673fl, 100530);
        this.A2F = C273318u.A03(interfaceC76673fl, 148211);
        this.A2E = C273318u.A03(interfaceC76673fl, 98744);
        this.A2B = C273318u.A03(interfaceC76673fl, 148188);
        this.A2A = C273318u.A03(interfaceC76673fl, 148187);
        this.A29 = C273318u.A03(interfaceC76673fl, 148186);
        this.A24 = C273318u.A03(interfaceC76673fl, 98596);
        this.A23 = C273318u.A03(interfaceC76673fl, 69219);
        this.A1z = C273318u.A03(interfaceC76673fl, 164104);
        this.A1o = C273318u.A03(interfaceC76673fl, 164273);
        this.A1n = C273318u.A03(interfaceC76673fl, 99638);
        this.A1m = C273318u.A03(interfaceC76673fl, 147903);
        this.A1l = C273318u.A03(interfaceC76673fl, 66871);
        this.A1f = C273318u.A03(interfaceC76673fl, 148210);
        this.A1e = C273318u.A03(interfaceC76673fl, 101097);
        this.A1d = C273318u.A03(interfaceC76673fl, 147900);
        this.A1c = C273318u.A03(interfaceC76673fl, 67144);
        this.A1b = C273318u.A03(interfaceC76673fl, 67434);
        this.A1Y = C273318u.A03(interfaceC76673fl, 164094);
        this.A1X = C273318u.A03(interfaceC76673fl, 164093);
        this.A1W = C273318u.A03(interfaceC76673fl, 98635);
        this.A1V = C273318u.A03(interfaceC76673fl, 82788);
        this.A1U = C273318u.A03(interfaceC76673fl, 164264);
        this.A21 = C273318u.A03(interfaceC76673fl, 147957);
        this.A1T = C273318u.A03(interfaceC76673fl, 147830);
        this.A1O = C273318u.A03(interfaceC76673fl, 98629);
        this.A1L = C273318u.A03(interfaceC76673fl, 147785);
        this.A1K = C273318u.A03(interfaceC76673fl, 147760);
        this.A1H = C273318u.A03(interfaceC76673fl, 164145);
        this.A1G = C273318u.A03(interfaceC76673fl, 98738);
        this.A1D = C273318u.A03(interfaceC76673fl, 132344);
        this.A1C = C273318u.A03(interfaceC76673fl, 68709);
        this.A16 = C273318u.A03(interfaceC76673fl, 98886);
        this.A15 = C273318u.A03(interfaceC76673fl, 164263);
        this.A14 = C273318u.A03(interfaceC76673fl, 147801);
        this.A11 = C273318u.A03(interfaceC76673fl, 115138);
        this.A0x = C273318u.A03(interfaceC76673fl, 115134);
        this.A0v = C273318u.A03(interfaceC76673fl, 115132);
        this.A12 = C273318u.A03(interfaceC76673fl, 115139);
        this.A0k = C273318u.A03(interfaceC76673fl, 147737);
        this.A0j = C273318u.A03(interfaceC76673fl, 164259);
        this.A0i = C273318u.A03(interfaceC76673fl, 164257);
        this.A0f = C273318u.A03(interfaceC76673fl, 83046);
        this.A0d = C273318u.A03(interfaceC76673fl, 83044);
        this.A0c = C273318u.A03(interfaceC76673fl, 83043);
        this.A0Y = C273318u.A03(interfaceC76673fl, 164064);
        this.A0W = C273318u.A03(interfaceC76673fl, 100594);
        this.A0V = C273318u.A03(interfaceC76673fl, 147725);
        this.A0R = C273318u.A03(interfaceC76673fl, 101237);
        this.A0Q = C273318u.A03(interfaceC76673fl, 164140);
        this.A0N = C273318u.A03(interfaceC76673fl, 101185);
        this.A0M = C273318u.A03(interfaceC76673fl, 147692);
        this.A0L = C273318u.A03(interfaceC76673fl, 147691);
        this.A0J = C273318u.A03(interfaceC76673fl, 66941);
        this.A0I = C273318u.A03(interfaceC76673fl, 82923);
        this.A0H = C273318u.A03(interfaceC76673fl, 82922);
        this.A0E = C273318u.A03(interfaceC76673fl, 148417);
        this.A05 = C273318u.A03(interfaceC76673fl, 147648);
        this.A02 = C273318u.A03(interfaceC76673fl, 147639);
        this.A01 = C273318u.A03(interfaceC76673fl, 148203);
        this.A00 = C273318u.A03(interfaceC76673fl, 148204);
        this.A2d = C273318u.A03(interfaceC76673fl, 82824);
        this.A1I = C273318u.A03(interfaceC76673fl, 164146);
        this.A1J = C273318u.A03(interfaceC76673fl, 164147);
        this.A25 = C273318u.A03(interfaceC76673fl, 147998);
        this.A2X = C273318u.A03(interfaceC76673fl, 148065);
        this.A1s = C273318u.A03(interfaceC76673fl, 147932);
        this.A1t = C273318u.A03(interfaceC76673fl, 147933);
        this.A27 = C273318u.A03(interfaceC76673fl, 147994);
        this.A1j = C273318u.A03(interfaceC76673fl, 164274);
        this.A0s = C273318u.A03(interfaceC76673fl, 82166);
        this.A1i = C273318u.A03(interfaceC76673fl, 147908);
        this.A1g = C273318u.A03(interfaceC76673fl, 147902);
        this.A0U = C273318u.A03(interfaceC76673fl, 147719);
        this.A20 = C273318u.A03(interfaceC76673fl, 147949);
        this.A1q = C273318u.A03(interfaceC76673fl, 147766);
        this.A2n = C273318u.A03(interfaceC76673fl, 100527);
        this.A2a = C273318u.A03(interfaceC76673fl, 148079);
        this.A22 = C273318u.A03(interfaceC76673fl, 114823);
        this.A1F = C273318u.A03(interfaceC76673fl, 164077);
        this.A28 = C273318u.A03(interfaceC76673fl, 147976);
        this.A1E = C273318u.A03(interfaceC76673fl, 164076);
        this.A2i = C273318u.A03(interfaceC76673fl, 148092);
        this.A0A = C273318u.A03(interfaceC76673fl, 100218);
        this.A1A = C273318u.A03(interfaceC76673fl, 147827);
    }

    public static Intent A00(Context context, Intent intent, Uri uri, GroupThreadIntentHandler groupThreadIntentHandler, String str, long j) {
        ThreadKey threadKeyA0A;
        intent.putExtra("extra_thread_view_message_to_show", new MessageDeepLinkInfo(null, null, str, "", AnonymousClass001.A0x(), 1L, -1L, false));
        String stringExtra = intent.getStringExtra("extra_launch_uri");
        if (stringExtra != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(stringExtra);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            String queryParameter = uriA04 != null ? uriA04.getQueryParameter("thread_settings_page_id") : null;
            if (queryParameter != null) {
                intent.putExtra("thread_settings_page_id", Integer.parseInt(queryParameter));
            }
        }
        if (!groupThreadIntentHandler.A00.A04(context, intent, null)) {
            intent.removeExtra("thread_view_cowatch_launcher_params");
            intent.removeExtra("entrypoint");
        }
        if (uri.getAuthority() != null && "social_channel".equals(uri.getAuthority())) {
            threadKeyA0A = ThreadKey.A08(j);
        } else {
            if (uri.getAuthority() == null || !"broadcast_channel".equals(uri.getAuthority())) {
                threadKeyA0A = (uri.getAuthority() == null || !"marketplace".equals(uri.getAuthority())) ? ThreadKey.A0A(j) : ThreadKey.A0D(j);
                Intent intent2 = new Intent();
                intent2.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
                intent2.putExtra("intent_handler_delegate_arg1", threadKeyA0A);
                return intent2;
            }
            threadKeyA0A = ThreadKey.A07(j);
        }
        String queryParameter2 = uri.getQueryParameter("link_hash");
        if (queryParameter2 != null) {
            String strA00 = AbstractC34251GEu.A00(queryParameter2);
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(strA00);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            intent.setData(uriA042);
            intent.putExtra("thread_key", C18O.A0g(threadKeyA0A));
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("intent_handler_delegate_method", "openGroupInviteLink");
            return intentA03;
        }
        Intent intent22 = new Intent();
        intent22.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
        intent22.putExtra("intent_handler_delegate_arg1", threadKeyA0A);
        return intent22;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A01(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        boolean z;
        if (!str.equals("com.facebook.messaging.business.ads.destinationads.DestinationAdsAuthorityIntentHandler")) {
            return null;
        }
        DestinationAdsAuthorityIntentHandler destinationAdsAuthorityIntentHandler = (DestinationAdsAuthorityIntentHandler) C273418w.A0D(c3v0.A0J);
        C41895JrG c41895JrG = (C41895JrG) C28231Dh.A01(context, 99535);
        Uri data = intent.getData();
        Preconditions.checkNotNull(data);
        NavigationTrigger navigationTriggerA01 = NavigationTrigger.A01(null, AbstractC10760Rg.A0Z("instagram_ctm_ad_cta", Boolean.parseBoolean(data.getQueryParameter("show_get_started")) ? "" : "_bypass_landing_page"), AbstractC50862Ofx.A00(75));
        if (navigationTriggerA01 != null) {
            intent.putExtra("extra_entry_point_is_legacy", navigationTriggerA01.A09);
            intent.putExtra("extra_entry_point_base_tag", navigationTriggerA01.A05);
            intent.putExtra("extra_entry_point_section_tag", navigationTriggerA01.A08);
            intent.putExtra("extra_entry_point_custom_tags", navigationTriggerA01.A02);
            intent.putExtra("extra_entry_point_extra_data", navigationTriggerA01.A07);
            intent.putExtra("extra_entry_point_messenger_entry_point_tag", navigationTriggerA01.A0A());
        }
        String queryParameter = data.getQueryParameter("game_uri");
        if (!TextUtils.isEmpty(queryParameter)) {
            z = C0C4.A04(queryParameter) != null;
        }
        if (z) {
            destinationAdsAuthorityIntentHandler.A01.get();
            String queryParameter2 = data.getQueryParameter("game_uri");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    Uri uriA04 = C0C4.A04(queryParameter2);
                    if (uriA04 != null) {
                        ((C84753wp) C28231Dh.A01(context, 101007)).A00(context, uriA04, new GamesStartConfig(null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC47194Me2.A00(C0RG.A0G), null, null, null, null, null, null, true, false));
                        return null;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            return null;
        }
        List<String> pathSegments = data.getPathSegments();
        boolean z2 = false;
        if (!pathSegments.isEmpty() && !TextUtils.isEmpty(pathSegments.get(0))) {
            z2 = true;
        }
        if (!z2) {
            Intent intentA03 = AbstractC76803hP.A03();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("intent_handler_delegate_method", "openThreadList");
            intentA03.putExtras(bundleA0G);
            return intentA03;
        }
        List<String> pathSegments2 = data.getPathSegments();
        boolean z3 = false;
        if (!data.getPathSegments().isEmpty() && C18N.A0w(pathSegments2, 0).toLowerCase(Locale.US).equals("instagram")) {
            z3 = true;
        }
        if (!z3) {
            ((GCX) destinationAdsAuthorityIntentHandler.A02.get()).A02();
            return null;
        }
        Bundle extras = intent.getExtras();
        String queryParameter3 = data.getQueryParameter("page_id");
        String queryParameter4 = data.getQueryParameter("token");
        boolean booleanQueryParameter = data.getBooleanQueryParameter("only_show_admin_text", false);
        boolean booleanQueryParameter2 = data.getBooleanQueryParameter("send_welcome_message", false);
        String queryParameter5 = data.getQueryParameter("prefill_text") != null ? data.getQueryParameter("prefill_text") : "";
        String string = extras != null ? extras.getString("adImpressionClientToken") : null;
        c41895JrG.A00.get();
        C24750yX.A0G(queryParameter3, 1);
        C4SL c4sl = C4SL.PAGE_INSTAGRAM_STREAM;
        C4Ui.A00(c4sl, queryParameter3, queryParameter4, null, string);
        if (!TextUtils.isEmpty(queryParameter3) && !TextUtils.isEmpty(queryParameter4)) {
            C32898FeI c32898FeI = (C32898FeI) c41895JrG.A01.get();
            ((C5LB) c32898FeI.A02.get()).A08(new C30614EWg(c32898FeI), AbstractC10760Rg.A0k(queryParameter3, ".", queryParameter4), new HGP(fbUserSession, c32898FeI, queryParameter3, queryParameter4, queryParameter5, string, booleanQueryParameter, booleanQueryParameter2));
        }
        C41895JrG.A02(c41895JrG.A03(data), false, Long.valueOf(System.currentTimeMillis()), queryParameter4);
        ThreadKey threadKeyA03 = c41895JrG.A03(data);
        if (threadKeyA03 == null) {
            ((GCX) destinationAdsAuthorityIntentHandler.A02.get()).A02();
            return null;
        }
        String queryParameter6 = data.getQueryParameter("page_id");
        String queryParameter7 = data.getQueryParameter("token");
        C0M4 c0m4 = destinationAdsAuthorityIntentHandler.A00;
        c0m4.get();
        C24750yX.A0G(queryParameter6, 1);
        InterfaceC12540aG interfaceC12540aGA01 = AbstractC187008qz.A01();
        String strA00 = C18M.A00(1085);
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA01, c1od, strA00);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A0J("ad_id");
            AbstractC76803hP.A0T(c62112rgA00, queryParameter6, "page_id");
            AbstractC76803hP.A0S(c4sl, c62112rgA00, queryParameter7);
            c62112rgA00.Beo();
        }
        Intent intentA032 = AbstractC76803hP.A03();
        A0w(intentA032, threadKeyA03, "openThreadWithThreadKey");
        c0m4.get();
        C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC187008qz.A01(), c1od, C18M.A00(1086));
        if (!c62112rgA002.isSampled()) {
            return intentA032;
        }
        c62112rgA002.A0J("ad_id");
        AbstractC76803hP.A0T(c62112rgA002, queryParameter6, "page_id");
        AbstractC76803hP.A0S(c4sl, c62112rgA002, queryParameter7);
        c62112rgA002.Beo();
        return intentA032;
    }

    public static Intent A02(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) throws NumberFormatException {
        long j;
        if (!str.equals("com.facebook.messaging.integrity.csom.CSOMIntentHandler")) {
            return null;
        }
        CSOMIntentHandler cSOMIntentHandler = (CSOMIntentHandler) C273418w.A0D(c3v0.A1D);
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        List<String> pathSegments = data.getPathSegments();
        C24750yX.A0F(pathSegments);
        Object objA0V = AbstractC12100Xa.A0V(pathSegments);
        if (objA0V == null) {
            objA0V = XplatRemoteAsset.UNKNOWN;
        }
        Activity activityA00 = C0A0.A00(context);
        if (activityA00 != null) {
            activityA00.overridePendingTransition(R.anim._name_removed__res_0x7f010065, R.anim._name_removed__res_0x7f010064);
        }
        C48255My7 c48255My7 = (C48255My7) C273418w.A0D(cSOMIntentHandler.A00);
        String queryParameter = data.getQueryParameter("session_id");
        if (queryParameter == null) {
            queryParameter = C18P.A0i();
        }
        ImmutableList immutableListM411of = ImmutableList.m411of(objA0V);
        C24750yX.A0C(immutableListM411of);
        Integer num = C0RG.A01;
        String queryParameter2 = data.getQueryParameter("page_id");
        if (queryParameter2 != null) {
            j = Long.parseLong(queryParameter2);
        } else {
            C18960nH.A0E("CSOMIntentHandler", "getPageId called without page_id in the uri");
            j = 0;
        }
        c48255My7.A00(context, fbUserSession, null, immutableListM411of, num, queryParameter, j);
        return null;
    }

    public static Intent A03(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        Uri uriA0p;
        if (str.equals("com.facebook.messaging.leadgen.intents.autoleadsetting.InThreadCallingBannerIntentHandler") && (uriA0p = A0p(intent, c3v0.A1J)) != null) {
            String queryParameter = uriA0p.getQueryParameter("user_id");
            String queryParameter2 = uriA0p.getQueryParameter("thread_id");
            if (queryParameter != null && queryParameter2 != null) {
                ThreadKey threadKeyA0A = AbstractC76803hP.A0A(queryParameter2, queryParameter);
                ((AnonymousClass463) C1C7.A02(null, fbUserSession, 66124)).A0F(context, fbUserSession, new C9UY(threadKeyA0A, null, C18O.A0e(), AbstractC165597oP.A00(677), null, "cta", null, threadKeyA0A.A02, false, true, false, false));
                return null;
            }
        }
        return null;
    }

    public static Intent A04(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        Uri uriA0p;
        if (!str.equals("com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler") || (uriA0p = A0p(intent, c3v0.A1I)) == null) {
            return null;
        }
        String queryParameter = uriA0p.getQueryParameter("page_id");
        String queryParameter2 = uriA0p.getQueryParameter("consumer_id");
        if (queryParameter == null || queryParameter2 == null) {
            return null;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("page_id", queryParameter);
        linkedHashMapA10.put("user_id", queryParameter2);
        LEM.A00(context, fbUserSession, new C4PX(1), (LEM) C272118f.A01(131715), new LEO("com.bloks.www.ctx.gbg.bic_send_call_request_xma", linkedHashMapA10), C05A.A0E());
        return null;
    }

    public static Intent A05(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) throws NumberFormatException {
        if (!str.equals("com.facebook.messaging.montage.viewer.MontageViewerIntenHandler")) {
            return null;
        }
        MontageViewerIntenHandler montageViewerIntenHandler = (MontageViewerIntenHandler) C273418w.A0D(c3v0.A1V);
        Uri data = intent.getData();
        Intent intentA1A = null;
        if (data == null) {
            return null;
        }
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments.size() == 1) {
            String str2 = pathSegments.get(0);
            C24750yX.A0C(str2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(str2);
            return MontageViewerActivity.A1B(context, EnumC143056mU.A0L, arrayListA0t);
        }
        if (pathSegments.size() < 2) {
            return null;
        }
        String str3 = pathSegments.get(0);
        String str4 = pathSegments.get(1);
        String queryParameter = data.getQueryParameter("montage_reactions");
        if (queryParameter == null || queryParameter.length() == 0) {
            C24750yX.A0F(str3);
            C24750yX.A0F(str4);
            return montageViewerIntenHandler.A02(context, fbUserSession, str4);
        }
        List listAlg = ((InterfaceC77103i2) C273418w.A0D(montageViewerIntenHandler.A00)).Alg(queryParameter);
        String strA00 = !listAlg.isEmpty() ? ((Emoji) listAlg.get(listAlg.size() - 1)).A00() : "";
        try {
            C24750yX.A0F(str3);
            C24750yX.A0F(str4);
            long j = Long.parseLong(str3);
            C273418w.A0G(montageViewerIntenHandler.A02);
            ThreadKey threadKeyA00 = C868742j.A00(j);
            C273418w.A0G(montageViewerIntenHandler.A03);
            UserKey userKeyA00 = C30293EGx.A00(fbUserSession, ThreadKey.A0E(j));
            if (userKeyA00 == null) {
                return null;
            }
            C79113lz c79113lz = new C79113lz();
            c79113lz.A0A = userKeyA00;
            c79113lz.A0E = null;
            ParticipantInfo participantInfoA00 = c79113lz.A00();
            C5QF c5qf = new C5QF();
            c5qf.A0D(str4);
            c5qf.A1q = "";
            c5qf.A0V = threadKeyA00;
            c5qf.A0L = participantInfoA00;
            Message message = new Message(c5qf);
            C56582g3 c56582g3 = new C56582g3();
            c56582g3.A0I = str4;
            c56582g3.A07 = EnumC54922cc.A03;
            c56582g3.A0M = "";
            c56582g3.A02 = j;
            C5QF c5qf2 = new C5QF();
            c5qf2.A0D(str4);
            c5qf2.A1q = "";
            c5qf2.A0V = threadKeyA00;
            c5qf2.A0L = participantInfoA00;
            c56582g3.A06 = new Message(c5qf2);
            c56582g3.A08 = new MontageUser(userKeyA00, "", 0L);
            intentA1A = MontageViewerActivity.A1A(context, message, MontageBucketPreview.A0H.A01(c56582g3.A00(), null, 1, true, false), EnumC143056mU.A0L, strA00);
            return intentA1A;
        } catch (NumberFormatException e) {
            C18960nH.A0J("MontageViewerIntentHandler", AnonymousClass001.A0Z(data, "Montage URI with bad montage ID: ", AnonymousClass001.A0k()), e);
            return intentA1A;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1419:0x0d55  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x101e  */
    /* JADX WARN: Removed duplicated region for block: B:1705:0x1676  */
    /* JADX WARN: Removed duplicated region for block: B:1763:0x1866  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A06(final Context context, Intent intent, final FbUserSession fbUserSession, C3v0 c3v0, String str, int i) throws Exception {
        Intent intent2;
        Class cls;
        String str2;
        Uri data;
        Long lA0s;
        long jLongValue;
        String strA01;
        Uri data2;
        Long lA0s2;
        Integer numA0e;
        C273418w c273418wA00;
        C48402Bh c48402BhA0q;
        Runnable runnable;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        LAo lAoA00;
        HashMap mapA0w;
        HashMap mapA0w2;
        HashMap mapA0w3;
        HashMap mapA0w4;
        HashMap mapA0w5;
        C49946O5f c49946O5f;
        BitSet bitSet;
        Uri uriA0p;
        String strA00;
        String queryParameter6;
        ThreadKey threadKeyA02;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        Uri uriA0p2;
        List<String> pathSegments;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        String queryParameter16;
        Uri uriA0p3;
        String queryParameter17;
        Bundle bundleA0G;
        String str3;
        String str4;
        Uri uriA0p4;
        ListenableFuture listenableFutureA00;
        C91154Ni c91154Ni;
        String strA002;
        String strA003;
        Integer numA0e2;
        Long lA0g;
        ThreadKey threadKeyA022;
        Long lA0s3;
        Uri uriA0p5;
        String queryParameter18;
        String queryParameter19;
        Uri uriA0p6;
        C2M9 c2m9;
        Long lA0g2;
        Long lA0g3;
        Long lA0g4;
        String queryParameter20;
        Long lA0g5;
        String queryParameter21;
        boolean z;
        String queryParameter22;
        CharSequence charSequence;
        int i2;
        String path;
        switch (i) {
            case -1937099959:
                if (str.equals("com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler")) {
                    Uri uriA0p7 = A0p(intent, c3v0.A0Y);
                    intent2 = null;
                    if (uriA0p7 == null) {
                        cls = CommunityMessagingTopLevelEventCreationIntentHandler.class;
                        str2 = "Incoming intent has no data";
                    } else {
                        String queryParameter23 = uriA0p7.getQueryParameter("group_id");
                        String queryParameter24 = uriA0p7.getQueryParameter("community_id");
                        if (queryParameter23 != null && queryParameter24 != null) {
                            intent.putExtra("group_id", queryParameter23);
                            intent.putExtra("community_id", queryParameter24);
                            intent.putExtra("extra_open_top_level_event_creation", true);
                            Intent intentA03 = AbstractC76803hP.A03();
                            intentA03.putExtra("intent_handler_delegate_method", "openTopLevelEventCreation");
                            return intentA03;
                        }
                        cls = CommunityMessagingTopLevelEventCreationIntentHandler.class;
                        str2 = "Incoming intent has no groupId or communityId";
                    }
                    C18960nH.A02(cls, str2);
                    return intent2;
                }
                return null;
            case -1203326366:
                if (str.equals("com.facebook.messaging.friending.intent.MoreOptionsInSmallGroupRequestIntentHandler")) {
                    C273418w.A0G(((MoreOptionsInSmallGroupRequestIntentHandler) C273418w.A0D(c3v0.A10)).A00);
                    if (!C18N.A1X(C1CO.A08(), 36323148307714006L) || (data = intent.getData()) == null || (lA0s = A0s(data)) == null) {
                        return null;
                    }
                    jLongValue = lA0s.longValue();
                    C9HG c9hg = AbstractC171517zU.A00;
                    if (c9hg == null || (strA01 = c9hg.A04) == null) {
                        return null;
                    }
                    Long lA0r = A0r(data);
                    long jA01 = AbstractC76803hP.A01(fbUserSession);
                    if (lA0r == null || lA0r.longValue() != jA01) {
                        C18960nH.A0G("MoreInfoOptionsInSmallGroupRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
                        return null;
                    }
                    String queryParameter25 = data.getQueryParameter("how_found");
                    int iIntValue = (queryParameter25 != null || (numA0e2 = AbstractC18180ln.A0e(queryParameter25)) == null) ? 2 : numA0e2.intValue();
                    Intent intentA0E = C18N.A0E(context, MessengerQPMoreDetailsActivity.class);
                    intentA0E.putExtra(ECE.A00(206), strA01);
                    intentA0E.putExtra("target_user_id", jLongValue);
                    intentA0E.putExtra("entry_point", iIntValue);
                    return intentA0E;
                }
                return null;
            case -1134462203:
                if (str.equals("com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler")) {
                    AcceptFriendInSmallGroupRequestIntentHandler acceptFriendInSmallGroupRequestIntentHandler = (AcceptFriendInSmallGroupRequestIntentHandler) C273418w.A0D(c3v0.A0u);
                    C273418w.A0G(acceptFriendInSmallGroupRequestIntentHandler.A00);
                    if (!C18N.A1X(C1CO.A08(), 36323148307714006L) || (data2 = intent.getData()) == null || (lA0s2 = A0s(data2)) == null) {
                        return null;
                    }
                    long jLongValue2 = lA0s2.longValue();
                    Long lA0r2 = A0r(data2);
                    String queryParameter26 = data2.getQueryParameter("how_found");
                    int iIntValue2 = (queryParameter26 == null || (numA0e = AbstractC18180ln.A0e(queryParameter26)) == null) ? 2 : numA0e.intValue();
                    long jA012 = AbstractC76803hP.A01(fbUserSession);
                    if (lA0r2 == null || lA0r2.longValue() != jA012) {
                        C18960nH.A0G("AcceptFriendInSmallGroupRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
                        return null;
                    }
                    AbstractC272018e.A05(82507);
                    DAB.A00(fbUserSession, new HT7(1, context, fbUserSession, acceptFriendInSmallGroupRequestIntentHandler), iIntValue2, jLongValue2);
                    return null;
                }
                return null;
            case -1075011240:
                if (str.equals("com.facebook.rtc.intent.StartCallIntentHandler")) {
                    final StartCallIntentHandler startCallIntentHandler = (StartCallIntentHandler) C273418w.A0D(c3v0.A2o);
                    Uri data3 = intent.getData();
                    if (data3 == null) {
                        return null;
                    }
                    List<String> pathSegments2 = data3.getPathSegments();
                    if (pathSegments2.size() != 2) {
                        return null;
                    }
                    final boolean zEquals = "video".equals(pathSegments2.get(0));
                    C4VF c4vf = (C4VF) AbstractC272018e.A09(startCallIntentHandler.A01.A00.A00, 100526);
                    intent.getBooleanExtra("USE_LONG_TIMEOUT_FOR_PENDING_INTENT", false);
                    Context context2 = c4vf.A00;
                    C24750yX.A0B(context2);
                    C1BN.A0G(AbstractC272018e.A07(context2, 65552));
                    if (!C4VF.A00(intent, c4vf, zEquals)) {
                        ((C125325v6) C273418w.A0D(startCallIntentHandler.A05)).A01(context, context.getString(2132035517), null, true);
                        return null;
                    }
                    String strA0w = C18N.A0w(pathSegments2, 1);
                    final String stringExtra = intent.getStringExtra("rtc_call_trigger");
                    if (stringExtra == null) {
                        stringExtra = intent.getStringExtra("trigger");
                    }
                    ThreadKey threadKeyA023 = (ThreadKey) intent.getParcelableExtra("THREAD_KEY");
                    if (threadKeyA023 == null) {
                        C24750yX.A0F(strA0w);
                        Long lA0g6 = AbstractC18180ln.A0g(strA0w);
                        if (lA0g6 != null) {
                            long jLongValue3 = lA0g6.longValue();
                            if (jLongValue3 != -1) {
                                threadKeyA023 = ((C51S) C273418w.A0D(startCallIntentHandler.A03)).A02(jLongValue3);
                                if (threadKeyA023 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                            }
                        }
                        AbstractC78323kT.A00(EnumC78313kS.A1R, null, null, null, C18O.A0x(C18M.A00(107), strA0w));
                        return null;
                    }
                    String strA004 = AbstractC93724aA.A00(650);
                    if (intent.getBooleanExtra(strA004, false)) {
                        String stringExtra2 = intent.getStringExtra("trigger");
                        ThreadViewMessagesInitParams threadViewMessagesInitParamsA02 = ((C30193ECk) C273418w.A0D(startCallIntentHandler.A04)).A02(context, intent, threadKeyA023);
                        Intent intentA00 = ((C135486Wt) AbstractC272018e.A09(startCallIntentHandler.A01.A00.A00, 65802)).A00(context, threadKeyA023);
                        if (stringExtra2 == null) {
                            stringExtra2 = "messenger_deep_link";
                        }
                        intentA00.putExtra("trigger", stringExtra2);
                        intentA00.putExtra("thread_view_messages_init_params", threadViewMessagesInitParamsA02);
                        intentA00.putExtra(strA004, !threadKeyA023.A1L());
                        return intentA00;
                    }
                    if (threadKeyA023.A12()) {
                        C24750yX.A0F(strA0w);
                        final long j = Long.parseLong(strA0w);
                        c273418wA00 = C273518x.A00(16398);
                        c48402BhA0q = A0q(context);
                        final ThreadKey threadKey = threadKeyA023;
                        runnable = new Runnable() { // from class: X.4Y3
                            public static final String __redex_internal_original_name = "StartCallIntentHandler$startCryptoCall$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C125125um c125125um = (C125125um) C273418w.A0D(startCallIntentHandler.A02);
                                Context context3 = context;
                                FbUserSession fbUserSession2 = fbUserSession;
                                ThreadKey threadKey2 = threadKey;
                                long j2 = j;
                                boolean z2 = zEquals;
                                String str5 = stringExtra;
                                if (str5 == null) {
                                    str5 = "messenger_deep_link";
                                }
                                c125125um.A05(context3, fbUserSession2, threadKey2, str5, j2, z2);
                            }
                        };
                    } else {
                        intent.getStringExtra("co_watch_video_id");
                        intent.getStringExtra("co_watch_promotion_source");
                        C24750yX.A0F(strA0w);
                        final long j2 = Long.parseLong(strA0w);
                        c273418wA00 = C273518x.A00(16398);
                        c48402BhA0q = A0q(context);
                        final C273418w c273418wA01 = AbstractC29061Hl.A01(startCallIntentHandler.A01.A00.A00, fbUserSession, 66124);
                        final ThreadKey threadKey2 = threadKeyA023;
                        runnable = new Runnable() { // from class: X.4Y4
                            public static final String __redex_internal_original_name = "StartCallIntentHandler$startCall$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str5 = stringExtra;
                                boolean z2 = false;
                                List listA1H = AbstractC16250gj.A1H("messaging_inbox_in_blue", "messaging_in_blue", "fb_profile");
                                if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
                                    Iterator it = listA1H.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        String strA0h = AnonymousClass001.A0h(it);
                                        if (str5 != null && AbstractC18130li.A0V(str5, strA0h, false)) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                }
                                AnonymousClass463 anonymousClass463 = (AnonymousClass463) C273418w.A0D(c273418wA01);
                                FbUserSession fbUserSession2 = fbUserSession;
                                Context context3 = context;
                                boolean z3 = zEquals;
                                ThreadKey threadKey3 = threadKey2;
                                long j3 = j2;
                                if (str5 == null) {
                                    str5 = "messenger_deep_link";
                                }
                                anonymousClass463.A0F(context3, fbUserSession2, new C9UY(threadKey3, null, C18O.A0e(), str5, null, "rtc_call_intent", null, j3, z3, true, false, z2));
                            }
                        };
                    }
                    c48402BhA0q.addListener(runnable, C273418w.A0E(c273418wA00));
                    return null;
                }
                return null;
            case -1069098749:
                if (str.equals("com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationQualityFeedbackDeeplinkIntentHandler")) {
                    C273418w.A0G(c3v0.A0Q);
                    Uri data4 = intent.getData();
                    if (data4 == null || (queryParameter = data4.getQueryParameter("page_id")) == null || (queryParameter2 = data4.getQueryParameter("customer_id")) == null || (queryParameter3 = data4.getQueryParameter("feedback_type")) == null || (queryParameter4 = data4.getQueryParameter("feedback")) == null || (queryParameter5 = data4.getQueryParameter("conversation_depth")) == null) {
                        return null;
                    }
                    String queryParameter27 = data4.getQueryParameter("targeting");
                    HXU.A00(context);
                    if (queryParameter3.equals("sentimental")) {
                        if (queryParameter4.equals("not_satisfied")) {
                            mapA0w3 = AnonymousClass001.A0w();
                            mapA0w4 = AnonymousClass001.A0w();
                            mapA0w5 = AnonymousClass001.A0w();
                            BitSet bitSet2 = new BitSet(5);
                            mapA0w3.put("page_id", queryParameter);
                            A0z(queryParameter2, mapA0w3, bitSet2);
                            mapA0w3.put("feedback_type", queryParameter3);
                            bitSet2.set(3);
                            mapA0w3.put("feedback", queryParameter4);
                            bitSet2.set(2);
                            mapA0w3.put("conversation_depth", C18O.A0c(queryParameter5));
                            bitSet2.set(0);
                            c49946O5f = new C49946O5f(new C48198Mvn());
                            if (bitSet2.nextClearBit(0) < 5) {
                                throw AnonymousClass001.A0P("Missing Required Props");
                            }
                            HashMap mapA01 = C3K5.A01(mapA0w3);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            HashMap mapA0w6 = AnonymousClass001.A0w();
                            mapA0w6.putAll(mapA0w5);
                            L7Y.A02(context, c49946O5f, "com.bloks.www.conversation_quality.feedback", arrayListA0t, mapA0w6, mapA0w4, mapA01);
                            return null;
                        }
                        if (!queryParameter4.equals("satisfied")) {
                            return null;
                        }
                        lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                        mapA0w = AnonymousClass001.A0w();
                        mapA0w2 = AnonymousClass001.A0w();
                        bitSet = new BitSet(5);
                        mapA0w.put("page_id", queryParameter);
                        A0z(queryParameter2, mapA0w, bitSet);
                        mapA0w.put("feedback_type", queryParameter3);
                        bitSet.set(3);
                        mapA0w.put("feedback", queryParameter4);
                        bitSet.set(2);
                        mapA0w.put("conversation_depth", C18O.A0c(queryParameter5));
                        bitSet.set(0);
                        if (bitSet.nextClearBit(0) < 5) {
                            throw AnonymousClass001.A0P("Missing Required Props");
                        }
                    } else if (queryParameter3.equals("purchase_verification")) {
                        lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                        mapA0w = AnonymousClass001.A0w();
                        mapA0w2 = AnonymousClass001.A0w();
                        bitSet = new BitSet(5);
                        mapA0w.put("page_id", queryParameter);
                        A0z(queryParameter2, mapA0w, bitSet);
                        mapA0w.put("feedback_type", queryParameter3);
                        bitSet.set(3);
                        mapA0w.put("feedback", queryParameter4);
                        bitSet.set(2);
                        mapA0w.put("conversation_depth", C18O.A0c(queryParameter5));
                        bitSet.set(0);
                        if (bitSet.nextClearBit(0) < 5) {
                        }
                    } else {
                        if (!queryParameter3.equals(AbstractC44809L6o.A00(152))) {
                            return null;
                        }
                        if (queryParameter4.equals("has_purchased")) {
                            if (queryParameter27 == null || !queryParameter27.equalsIgnoreCase("shopee")) {
                                return null;
                            }
                            mapA0w3 = AnonymousClass001.A0w();
                            mapA0w4 = AnonymousClass001.A0w();
                            mapA0w5 = AnonymousClass001.A0w();
                            BitSet bitSet3 = new BitSet(5);
                            mapA0w3.put("page_id", queryParameter);
                            A0z(queryParameter2, mapA0w3, bitSet3);
                            mapA0w3.put("feedback_type", queryParameter3);
                            bitSet3.set(3);
                            mapA0w3.put("feedback", queryParameter4);
                            bitSet3.set(2);
                            mapA0w3.put("conversation_depth", C18O.A0c(queryParameter5));
                            bitSet3.set(0);
                            mapA0w3.put("targeting", "shopee");
                            c49946O5f = new C49946O5f(new C48198Mvn());
                            if (bitSet3.nextClearBit(0) < 5) {
                                throw AnonymousClass001.A0P("Missing Required Props");
                            }
                            HashMap mapA012 = C3K5.A01(mapA0w3);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            HashMap mapA0w62 = AnonymousClass001.A0w();
                            mapA0w62.putAll(mapA0w5);
                            L7Y.A02(context, c49946O5f, "com.bloks.www.conversation_quality.feedback", arrayListA0t2, mapA0w62, mapA0w4, mapA012);
                            return null;
                        }
                        if (!queryParameter4.equals("has_not_purchased") || queryParameter27 == null || !queryParameter27.equalsIgnoreCase("shopee")) {
                            return null;
                        }
                        lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                        mapA0w = AnonymousClass001.A0w();
                        mapA0w2 = AnonymousClass001.A0w();
                        BitSet bitSet4 = new BitSet(5);
                        mapA0w.put("page_id", queryParameter);
                        A0z(queryParameter2, mapA0w, bitSet4);
                        mapA0w.put("feedback_type", queryParameter3);
                        bitSet4.set(3);
                        mapA0w.put("feedback", queryParameter4);
                        bitSet4.set(2);
                        mapA0w.put("conversation_depth", C18O.A0c(queryParameter5));
                        bitSet4.set(0);
                        mapA0w.put("targeting", "shopee");
                        if (bitSet4.nextClearBit(0) < 5) {
                            throw AnonymousClass001.A0P("Missing Required Props");
                        }
                    }
                    C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00("com.bloks.www.conversation.feedback");
                    c46941MXfA00.A03 = C3K5.A01(mapA0w);
                    c46941MXfA00.A02 = mapA0w2;
                    c46941MXfA00.A00 = null;
                    c46941MXfA00.A00(context, lAoA00);
                    return null;
                }
                return null;
            case -944385453:
                if (str.equals("com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler")) {
                    Uri uriA0p8 = A0p(intent, c3v0.A1d);
                    String queryParameter28 = uriA0p8 != null ? uriA0p8.getQueryParameter("entry_point") : null;
                    String strA005 = AbstractC22351AkC.A00(156);
                    if (!C24750yX.areEqual(queryParameter28, strA005)) {
                        return null;
                    }
                    Intent intentPutExtra = C18N.A0E(context, BusinessInboxFAQSettingActivity.class).putExtra(ECE.A00(12), strA005);
                    C24750yX.A0C(intentPutExtra);
                    return intentPutExtra;
                }
                return null;
            case -829573561:
                if (!str.equals("com.facebook.messaging.threads.intents.CustomerInformationTemplateIntentHandler") || (uriA0p = A0p(intent, c3v0.A2G)) == null || (queryParameter6 = uriA0p.getQueryParameter((strA00 = AbstractC165597oP.A00(184)))) == null) {
                    return null;
                }
                A0u(context, AbstractC76803hP.A06(), AbstractC76803hP.A07("com.bloks.www.messenger.customer_information", strA00, queryParameter6));
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(393));
                String queryParameter29 = uriA0p.getQueryParameter("page_id");
                String queryParameter30 = uriA0p.getQueryParameter("consumer_id");
                if (c62112rgA0A.isSampled() && queryParameter29 != null && queryParameter30 != null) {
                    try {
                        AbstractC76803hP.A0T(c62112rgA0A, queryParameter29, "page_id");
                        AbstractC76803hP.A0T(c62112rgA0A, queryParameter30, "consumer_id");
                        c62112rgA0A.A7f("event_type", "deeplink_click");
                        c62112rgA0A.A7f(strA00, queryParameter6);
                        c62112rgA0A.Beo();
                    } catch (NumberFormatException unused) {
                    }
                }
                return null;
            case -820907870:
                if (str.equals("com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler")) {
                    ThreadSettingsIntentHandler threadSettingsIntentHandler = (ThreadSettingsIntentHandler) C273418w.A0D(c3v0.A1l);
                    if (intent.getData() != null) {
                        List<String> pathSegments3 = intent.getData().getPathSegments();
                        if (pathSegments3.isEmpty()) {
                            threadKeyA02 = (ThreadKey) intent.getParcelableExtra(AbstractC165597oP.A00(19));
                        } else {
                            if (C18N.A0w(pathSegments3, 0).equals("toprtc")) {
                                Intent intentA0E2 = C18N.A0E(context, ThreadSettingsRtcIntentLoadingActivity.class);
                                intentA0E2.setFlags(65536);
                                return intentA0E2;
                            }
                            try {
                                threadKeyA02 = ((C51S) threadSettingsIntentHandler.A01.get()).A02(Long.parseLong(C18N.A0w(pathSegments3, 0)));
                            } catch (Exception unused2) {
                                threadKeyA02 = null;
                            }
                            if (threadKeyA02 == null) {
                            }
                        }
                    }
                    int intExtra = intent.getIntExtra(AbstractC93724aA.A00(203), 0);
                    boolean booleanExtra = intent.getBooleanExtra(AbstractC22351AkC.A00(12), false);
                    String stringExtra3 = intent.getStringExtra("thread_view_source_for_settings");
                    String stringExtra4 = intent.getStringExtra(AbstractC22351AkC.A00(30));
                    threadSettingsIntentHandler.A02.get();
                    C24750yX.A0G(threadKeyA02, 1);
                    ParcelableSecondaryData parcelableSecondaryData = ParcelableSecondaryData.A01;
                    C24750yX.A0D(parcelableSecondaryData);
                    Intent intentA002 = AbstractC32223F6c.A00(context, threadKeyA02, parcelableSecondaryData, stringExtra4, stringExtra3, intExtra, true, booleanExtra);
                    Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
                    if (activity != null) {
                        activity.overridePendingTransition(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f010070);
                    }
                    if (!threadKeyA02.A15()) {
                        return intentA002;
                    }
                    C0M4 c0m4 = threadSettingsIntentHandler.A03;
                    C32147Ezn c32147Ezn = (C32147Ezn) c0m4.get();
                    c32147Ezn.A02((UserFlowLogger) C273418w.A0D(c32147Ezn.A00), "act_thread_settings");
                    C32147Ezn c32147Ezn2 = (C32147Ezn) c0m4.get();
                    c32147Ezn2.A07((UserFlowLogger) C273418w.A0D(c32147Ezn2.A00), "act_navigating_to_thread_settings", "");
                    C32147Ezn c32147Ezn3 = (C32147Ezn) c0m4.get();
                    c32147Ezn3.A01((UserFlowLogger) C273418w.A0D(c32147Ezn3.A00));
                    return intentA002;
                }
                return null;
            case -770343274:
                if (str.equals("com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink.BiiMAutoReplyIntentHandler")) {
                    C273418w.A0G(c3v0.A1g);
                    C273418w c273418wA0L = C18N.A0L();
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    String str5 = fbUserSessionImpl.A00;
                    String str6 = fbUserSessionImpl.A01;
                    C28061Ce c28061CeA05 = C23A.A05(str5, str6);
                    C0M4 c0m42 = c273418wA0L.A00;
                    if (((FbSharedPreferences) c0m42.get()).Ac7(c28061CeA05, false)) {
                        Intent intentA032 = AbstractC76803hP.A03();
                        intentA032.putExtra("intent_handler_delegate_method", "handleBusinessToolsTabIntent");
                        return intentA032;
                    }
                    C18N.A1I(C18P.A0U(c0m42), c28061CeA05, true);
                    Intent intentA0E3 = C18N.A0E(context, BiiMAutoReplyActivity.class);
                    C18N.A1I(C18P.A0U(c0m42), C23A.A05(str5, str6), true);
                    return intentA0E3;
                }
                return null;
            case -638230817:
                if (str.equals("com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackBloksControllerDeeplinkHandler")) {
                    C273418w.A0G(c3v0.A0P);
                    Uri data5 = intent.getData();
                    if (data5 == null || (queryParameter7 = data5.getQueryParameter("page_id")) == null || (queryParameter8 = data5.getQueryParameter("customer_id")) == null || (queryParameter9 = data5.getQueryParameter("feedback_type")) == null || (queryParameter10 = data5.getQueryParameter("feedback")) == null || (queryParameter11 = data5.getQueryParameter("conversation_depth")) == null) {
                        return null;
                    }
                    String queryParameter31 = data5.getQueryParameter("extra_params");
                    String strDecode = queryParameter31 != null ? URLDecoder.decode(queryParameter31, "UTF-8") : null;
                    C5I5 c5i5 = C5I4.A03;
                    if (strDecode == null) {
                        strDecode = "{}";
                    }
                    C5IV c5iv = C5IV.A01;
                    Map map = (Map) c5i5.A00(strDecode, new C111075It(c5iv, c5iv));
                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A01(), "conversation_feedback_seller_feedback_event");
                    ImmutableMap.Builder builder = new ImmutableMap.Builder();
                    builder.put("device_os", "android");
                    builder.put("feedback", queryParameter10);
                    builder.put("feedbackType", queryParameter9);
                    builder.putAll(map);
                    if (c62112rgA0A2.isSampled()) {
                        AbstractC76803hP.A0T(c62112rgA0A2, queryParameter7, "page_id");
                        c62112rgA0A2.A6X("consumer_id", C18O.A0c(queryParameter8));
                        c62112rgA0A2.A5q(C4SN.A02, "event");
                        c62112rgA0A2.A5q(FNS.DEEPLINK_HANDLER, "entry_point");
                        c62112rgA0A2.A6Z(C18M.A00(8), builder.build());
                        c62112rgA0A2.Beo();
                    }
                    HXU.A00(context);
                    HashMap mapA0w7 = AnonymousClass001.A0w();
                    HashMap mapA0w8 = AnonymousClass001.A0w();
                    HashMap mapA0w9 = AnonymousClass001.A0w();
                    BitSet bitSet5 = new BitSet(5);
                    mapA0w7.put("page_id", queryParameter7);
                    A0z(queryParameter8, mapA0w7, bitSet5);
                    mapA0w7.put("feedback_type", queryParameter9);
                    bitSet5.set(3);
                    mapA0w7.put("feedback", queryParameter10);
                    bitSet5.set(2);
                    mapA0w7.put("conversation_depth", C18O.A0c(queryParameter11));
                    bitSet5.set(0);
                    ImmutableMap immutableMapBuild = builder.build();
                    if (immutableMapBuild != null && !immutableMapBuild.isEmpty()) {
                        mapA0w7.put("extra_params", immutableMapBuild);
                    }
                    C49946O5f c49946O5f2 = new C49946O5f(new C48198Mvn());
                    if (bitSet5.nextClearBit(0) < 5) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    HashMap mapA013 = C3K5.A01(mapA0w7);
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    HashMap mapA0w10 = AnonymousClass001.A0w();
                    mapA0w10.putAll(mapA0w9);
                    L7Y.A02(context, c49946O5f2, "com.bloks.www.conversation.feedback.app.controller", arrayListA0t3, mapA0w10, mapA0w8, mapA013);
                    return null;
                }
                return null;
            case -411271519:
                if (str.equals("com.facebook.messaging.business.upsell.BizAppInboxUpsellIntentHandler")) {
                    return A0o(c3v0.A0U).putExtra("intent_handler_delegate_method", "handleBiimToBizappInboxUpsell").putExtra("intent_handler_delegate_arg1", AbstractC10760Rg.A0Z("https://play.google.com/store/apps/details?id=com.facebook.pages.app&referrer=utm_source%3Dbiim_to_bizapp_inbox_upsell%26page_id%3D", ((FbUserSessionImpl) fbUserSession).A02));
                }
                return null;
            case -410468233:
                if (!str.equals("com.facebook.messaging.magicmessenger.deeplinks.MetaAiTaskResponseIntentHandler") || (uriA0p2 = A0p(intent, c3v0.A1M)) == null || uriA0p2.getPathSegments().isEmpty() || !C24750yX.areEqual(C18N.A0p(uriA0p2.getPathSegments()), "response")) {
                    return null;
                }
                String queryParameter32 = uriA0p2.getQueryParameter("task_name");
                String queryParameter33 = uriA0p2.getQueryParameter("response_id");
                String queryParameter34 = uriA0p2.getQueryParameter("thread_id");
                String queryParameter35 = uriA0p2.getQueryParameter("thread_type");
                if (queryParameter34 == null || queryParameter35 == null || queryParameter32 == null || queryParameter33 == null) {
                    return null;
                }
                Intent intentA033 = AbstractC76803hP.A03();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putBoolean("EXTRA_OPEN_AI_TASK_RESPONSE", true);
                bundleA0G2.putString("intent_handler_delegate_arg1", queryParameter32);
                bundleA0G2.putString("intent_handler_delegate_arg2", queryParameter34);
                bundleA0G2.putString("intent_handler_delegate_arg3", queryParameter35);
                bundleA0G2.putString("intent_handler_delegate_arg4", queryParameter33);
                A0y(bundleA0G2);
                intentA033.putExtras(bundleA0G2);
                return intentA033;
            case -377390752:
                if (str.equals("com.facebook.messaging.marketplace.meetingplan.deeplink.MeetingPlanIntentHandler")) {
                    MeetingPlanIntentHandler meetingPlanIntentHandler = (MeetingPlanIntentHandler) C273418w.A0D(c3v0.A1O);
                    Uri data6 = intent.getData();
                    if (data6 == null || (pathSegments = data6.getPathSegments()) == null || pathSegments.isEmpty()) {
                        return null;
                    }
                    String str7 = (String) C18N.A0p(pathSegments);
                    String queryParameter36 = data6.getQueryParameter("thread_key");
                    if (TextUtils.isEmpty(queryParameter36)) {
                        return null;
                    }
                    C64352vo c64352vo = new C64352vo(53);
                    c64352vo.A0A(queryParameter36, AbstractC93724aA.A00(172));
                    C1E6.A0E(new H8M(context, fbUserSession, meetingPlanIntentHandler, str7, queryParameter36), ((C1OB) C1C7.A04(fbUserSession, 16586)).A06(C84793wt.A00(c64352vo)), (Executor) meetingPlanIntentHandler.A00.get());
                    return null;
                }
                return null;
            case -251642672:
                if (str.equals("com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackAsyncControllerDeeplinkHandler")) {
                    C273418w.A0G(c3v0.A0O);
                    Uri data7 = intent.getData();
                    if (data7 == null || (queryParameter12 = data7.getQueryParameter("page_id")) == null || (queryParameter13 = data7.getQueryParameter("customer_id")) == null || (queryParameter14 = data7.getQueryParameter("feedback_type")) == null || (queryParameter15 = data7.getQueryParameter("feedback")) == null || (queryParameter16 = data7.getQueryParameter("conversation_depth")) == null) {
                        return null;
                    }
                    String queryParameter37 = data7.getQueryParameter("extra_params");
                    String strDecode2 = queryParameter37 != null ? URLDecoder.decode(queryParameter37, "UTF-8") : null;
                    C5I5 c5i52 = C5I4.A03;
                    if (strDecode2 == null) {
                        strDecode2 = "{}";
                    }
                    C5IV c5iv2 = C5IV.A01;
                    Map map2 = (Map) c5i52.A00(strDecode2, new C111075It(c5iv2, c5iv2));
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A01(), "conversation_feedback_seller_feedback_event");
                    ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
                    builder2.put("device_os", "android");
                    builder2.put("feedback", queryParameter15);
                    builder2.put("feedbackType", queryParameter14);
                    builder2.putAll(map2);
                    if (c62112rgA0A3.isSampled()) {
                        AbstractC76803hP.A0T(c62112rgA0A3, queryParameter12, "page_id");
                        c62112rgA0A3.A6X("consumer_id", C18O.A0c(queryParameter13));
                        c62112rgA0A3.A5q(C4SN.A01, "event");
                        c62112rgA0A3.A5q(FNS.DEEPLINK_HANDLER, "entry_point");
                        c62112rgA0A3.A6Z(C18M.A00(8), builder2.build());
                        c62112rgA0A3.Beo();
                    }
                    HXU.A00(context);
                    LAo lAoA002 = AbstractC44889LAi.A00(context, fbUserSession);
                    HashMap mapA0w11 = AnonymousClass001.A0w();
                    HashMap mapA0w12 = AnonymousClass001.A0w();
                    BitSet bitSet6 = new BitSet(5);
                    mapA0w11.put("page_id", queryParameter12);
                    A0z(queryParameter13, mapA0w11, bitSet6);
                    mapA0w11.put("feedback_type", queryParameter14);
                    bitSet6.set(3);
                    mapA0w11.put("feedback", queryParameter15);
                    bitSet6.set(2);
                    mapA0w11.put("conversation_depth", C18O.A0c(queryParameter16));
                    bitSet6.set(0);
                    ImmutableMap immutableMapBuild2 = builder2.build();
                    if (immutableMapBuild2 != null && !immutableMapBuild2.isEmpty()) {
                        mapA0w11.put("extra_params", immutableMapBuild2);
                    }
                    if (bitSet6.nextClearBit(0) < 5) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    C46941MXf c46941MXfA002 = AbstractC47438Mi8.A00("com.bloks.www.conversation.feedback");
                    c46941MXfA002.A03 = C3K5.A01(mapA0w11);
                    c46941MXfA002.A02 = mapA0w12;
                    c46941MXfA002.A00 = null;
                    c46941MXfA002.A00(context, lAoA002);
                    return null;
                }
                return null;
            case -178839040:
                if (!str.equals("com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler") || (uriA0p3 = A0p(intent, c3v0.A07)) == null || (queryParameter17 = uriA0p3.getQueryParameter("persona_id")) == null) {
                    return null;
                }
                String queryParameter38 = uriA0p3.getQueryParameter("entry_point");
                if (queryParameter38 != null) {
                    for (C2ON c2on : C2ON.values()) {
                        Long lValueOf = Long.valueOf(c2on.mValue);
                        long j3 = Long.parseLong(queryParameter38);
                        if (lValueOf != null && lValueOf.longValue() == j3) {
                            bundleA0G = C18N.A0G();
                            str3 = "intent_handler_delegate_method";
                            str4 = "openAiCharacterDetails";
                        }
                    }
                    c2on = C2ON.A0x;
                    bundleA0G = C18N.A0G();
                    str3 = "intent_handler_delegate_method";
                    str4 = "openAiCharacterDetails";
                } else {
                    c2on = C2ON.A0x;
                    bundleA0G = C18N.A0G();
                    str3 = "intent_handler_delegate_method";
                    str4 = "openAiCharacterDetails";
                }
                bundleA0G.putString(str3, str4);
                bundleA0G.putString("intent_handler_delegate_arg1", queryParameter17);
                bundleA0G.putSerializable("intent_handler_delegate_arg2", c2on);
                Intent intentA034 = AbstractC76803hP.A03();
                intentA034.putExtras(bundleA0G);
                return intentA034;
            case -145535825:
                if (!str.equals("com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AICharacterCreateProfileIntentHandler") || (uriA0p4 = A0p(intent, c3v0.A06)) == null || (queryParameter17 = uriA0p4.getQueryParameter("persona_id")) == null) {
                    return null;
                }
                String queryParameter39 = uriA0p4.getQueryParameter("entry_point");
                if (queryParameter39 != null) {
                    for (C2ON c2on2 : C2ON.values()) {
                        Long lValueOf2 = Long.valueOf(c2on2.mValue);
                        long j4 = Long.parseLong(queryParameter39);
                        if (lValueOf2 != null && lValueOf2.longValue() == j4) {
                            bundleA0G = C18N.A0G();
                            str3 = "intent_handler_delegate_method";
                            str4 = "openAiCharacterProfileCreation";
                        }
                    }
                    c2on2 = C2ON.A0x;
                    bundleA0G = C18N.A0G();
                    str3 = "intent_handler_delegate_method";
                    str4 = "openAiCharacterProfileCreation";
                } else {
                    c2on2 = C2ON.A0x;
                    bundleA0G = C18N.A0G();
                    str3 = "intent_handler_delegate_method";
                    str4 = "openAiCharacterProfileCreation";
                }
                bundleA0G.putString(str3, str4);
                bundleA0G.putString("intent_handler_delegate_arg1", queryParameter17);
                bundleA0G.putSerializable("intent_handler_delegate_arg2", c2on2);
                Intent intentA0342 = AbstractC76803hP.A03();
                intentA0342.putExtras(bundleA0G);
                return intentA0342;
            case 421328897:
                if (str.equals("com.facebook.messaging.horizonaccountlinkdeeplink.HorizonAccountLinkDeepLinkHandler")) {
                    C273418w.A0G(c3v0.A1A);
                    return C18N.A0E(context, HorizonAccountLinkDeepLinkLauncherActivity.class).setData(intent.getData());
                }
                return null;
            case 509610327:
                if (str.equals("com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.deeplink.ReachabilitySettingsIntentHandler")) {
                    C273418w.A0G(c3v0.A2a);
                    return C18N.A0E(context, ReachabilitySettingsActivity.class);
                }
                return null;
            case 653740965:
                if (str.equals("com.facebook.messaging.communitymessaging.intent.CommunityPinnedMessagesIntentHandler")) {
                    Uri uriA0p9 = A0p(intent, c3v0.A0c);
                    intent2 = null;
                    if (uriA0p9 == null) {
                        cls = CommunityPinnedMessagesIntentHandler.class;
                        str2 = "Incoming intent has no uri data";
                    } else {
                        String queryParameter40 = uriA0p9.getQueryParameter("thread_key");
                        if (queryParameter40 != null) {
                            intent.putExtra("thread_key", ThreadKey.A0Q(queryParameter40, true));
                            intent.putExtra("show_pinned_messages_list", true);
                            Intent intentA035 = AbstractC76803hP.A03();
                            intentA035.putExtra("intent_handler_delegate_method", "handleShowPinnedMessagesList");
                            return intentA035;
                        }
                        cls = CommunityPinnedMessagesIntentHandler.class;
                        str2 = "Invalid url parameter";
                    }
                    C18960nH.A02(cls, str2);
                    return intent2;
                }
                return null;
            case 921080158:
                if (str.equals("com.facebook.messaging.groups.requests.JoinRequestIntentHandler")) {
                    JoinRequestIntentHandler joinRequestIntentHandler = (JoinRequestIntentHandler) C273418w.A0D(c3v0.A16);
                    if (!intent.hasExtra("thread_key") || !intent.hasExtra("user_id") || !intent.hasExtra("approve_request")) {
                        return null;
                    }
                    final UserKey userKeyA01 = UserKey.A01(intent.getStringExtra("user_id"));
                    final ThreadKey threadKey3 = (ThreadKey) intent.getParcelableExtra("thread_key");
                    boolean booleanExtra2 = intent.getBooleanExtra("approve_request", false);
                    InterfaceC76673fl interfaceC76673fl = joinRequestIntentHandler.A05;
                    Integer num = C1C7.A00;
                    final C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 100512);
                    ((Executor) joinRequestIntentHandler.A03.get()).execute(new Runnable() { // from class: X.HDh
                        public static final String __redex_internal_original_name = "JoinRequestIntentHandler$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ThreadKey threadKey4 = threadKey3;
                            C0M4 c0m43 = c29931Lm;
                            UserKey userKey = userKeyA01;
                            if (threadKey4 != null) {
                                boolean zA17 = threadKey4.A17();
                                GKW gkw = (GKW) c0m43.get();
                                if (!zA17) {
                                    gkw.A02(threadKey4);
                                    return;
                                }
                                synchronized (gkw) {
                                    C24750yX.A0G(userKey, 1);
                                    ECH.A0P(gkw.A06).A09(threadKey4.A0z(), 10134);
                                    ECH.A0P(gkw.A06).A09(AbstractC10760Rg.A0b(threadKey4.A0z(), userKey.f3830id, ':'), 10134);
                                }
                            }
                        }
                    });
                    if (intent.getExtras() != null && intent.getExtras().get("event_params") != null) {
                        ((C5JQ) C272118f.A01(100514)).A04(fbUserSession, intent.getAction(), "JoinRequestIntentHandler", null, (Map) intent.getExtras().get("event_params"));
                    }
                    Serializable serializableExtra = intent.getSerializableExtra("group_thread_type");
                    Preconditions.checkNotNull(threadKey3);
                    if (!threadKey3.A17()) {
                        C5XY c5xy = C5XY.A03;
                        if (booleanExtra2) {
                            if (c5xy == serializableExtra) {
                                joinRequestIntentHandler.A01.get();
                                long jA0w = threadKey3.A0w();
                                String str8 = userKeyA01.f3830id;
                                C24750yX.A0G(str8, 2);
                                listenableFutureA00 = G0J.A00(fbUserSession, C0RG.A00, str8, "NOTIFICATION", jA0w);
                                c91154Ni = new C91154Ni(joinRequestIntentHandler, 0);
                                C2AA.A00(c91154Ni, listenableFutureA00, (Executor) joinRequestIntentHandler.A04.get());
                            }
                        } else if (c5xy == serializableExtra) {
                            joinRequestIntentHandler.A01.get();
                            long jA0w2 = threadKey3.A0w();
                            String str9 = userKeyA01.f3830id;
                            C24750yX.A0G(str9, 2);
                            listenableFutureA00 = G0J.A00(fbUserSession, C0RG.A01, str9, "NOTIFICATION", jA0w2);
                            c91154Ni = new C91154Ni(joinRequestIntentHandler, 1);
                            C2AA.A00(c91154Ni, listenableFutureA00, (Executor) joinRequestIntentHandler.A04.get());
                        }
                    } else if (intent.hasExtra("group_id") && intent.hasExtra("community_id")) {
                        long j5 = Long.parseLong(userKeyA01.f3830id);
                        String stringExtra5 = intent.getStringExtra("community_id");
                        Preconditions.checkNotNull(stringExtra5);
                        long j6 = Long.parseLong(stringExtra5);
                        String stringExtra6 = intent.getStringExtra("group_id");
                        Preconditions.checkNotNull(stringExtra6);
                        long j7 = Long.parseLong(stringExtra6);
                        C22724AqU c22724AqUA00 = DAX.A00((DAX) joinRequestIntentHandler.A02.get());
                        String strA0g = C18O.A0g(threadKey3);
                        if (booleanExtra2) {
                            strA002 = "accept_button";
                            strA003 = AbstractC22351AkC.A00(450);
                        } else {
                            strA002 = AbstractC22351AkC.A00(22);
                            strA003 = AbstractC22351AkC.A00(514);
                        }
                        c22724AqUA00.A03(new CommunityMessagingLoggerModel(null, null, null, null, strA0g, null, strA002, "notification_cta", strA003, "notification", null, C18O.A0x(AbstractC22351AkC.A00(163), ConstantsKt.CAMERA_ID_BACK)));
                        final SettableFuture settableFuture = new SettableFuture();
                        C27639Cz9 c27639Cz9 = (C27639Cz9) joinRequestIntentHandler.A00.get();
                        E7U e7u = new E7U() { // from class: X.4Wd
                            @Override // p000X.E7U
                            public final void CQT(boolean z2) {
                                settableFuture.set(Boolean.valueOf(z2));
                            }
                        };
                        if (booleanExtra2) {
                            c27639Cz9.A01(fbUserSession, e7u, threadKey3, j7, j6, j5);
                        } else {
                            c27639Cz9.A02(fbUserSession, e7u, threadKey3, j7, j6, j5);
                        }
                    }
                    if (intent.getBooleanExtra("open_thread_join_request_action", false)) {
                        return A0n(threadKey3);
                    }
                    return null;
                }
                return null;
            case 942410519:
                if (str.equals("com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsOnboardingFlowDeepLinkHandler")) {
                    Intent intentA0o = A0o(c3v0.A0o);
                    intentA0o.putExtra("intent_handler_delegate_method", "openDMAInteropOnboardingNux");
                    return intentA0o;
                }
                return null;
            case 964184099:
                if (str.equals("com.facebook.messaging.contacts.settings.mesettings.intent.UploadContactsSettingsIntentHandler")) {
                    C273418w.A0G(c3v0.A0k);
                    return C18N.A0E(context, NeueContactsPreferenceActivity.class);
                }
                return null;
            case 977016382:
                if (str.equals("com.facebook.messaging.friending.intent.FriendingBannerMoreInfoIntentHandler")) {
                    FriendingBannerMoreInfoIntentHandler friendingBannerMoreInfoIntentHandler = (FriendingBannerMoreInfoIntentHandler) C273418w.A0D(c3v0.A0z);
                    if (!C18N.A1X(C1CO.A08(), 36321198392493430L) || (data = intent.getData()) == null) {
                        return null;
                    }
                    C273418w c273418wA002 = C27791Ba.A00((Context) AbstractC272018e.A09(friendingBannerMoreInfoIntentHandler.A00.A00.A00, 66026), 65901);
                    String queryParameter41 = data.getQueryParameter("thread_id");
                    if (queryParameter41 == null || (lA0g = AbstractC18180ln.A0g(queryParameter41)) == null) {
                        return null;
                    }
                    long jLongValue4 = lA0g.longValue();
                    String queryParameter42 = data.getQueryParameter("thread_type");
                    if (queryParameter42 == null) {
                        return null;
                    }
                    for (C2M9 c2m92 : C2M9.values()) {
                        if (C24750yX.areEqual(c2m92.name(), queryParameter42)) {
                            int iOrdinal = c2m92.ordinal();
                            if (iOrdinal == 0) {
                                threadKeyA022 = ((C51S) C273418w.A0D(c273418wA002)).A02(jLongValue4);
                            } else if (iOrdinal == 1) {
                                C273418w.A0G(c273418wA002);
                                threadKeyA022 = ThreadKey.A0A(jLongValue4);
                            } else {
                                if (iOrdinal != 16) {
                                    return null;
                                }
                                C273418w.A0G(c273418wA002);
                                threadKeyA022 = ThreadKey.A05(jLongValue4);
                            }
                            if (threadKeyA022 == null || (lA0s3 = A0s(data)) == null) {
                                return null;
                            }
                            jLongValue = lA0s3.longValue();
                            C1072752b c1072752b = (C1072752b) C1C7.A03(friendingBannerMoreInfoIntentHandler.A00.A00.A00, fbUserSession, 49244);
                            strA01 = c1072752b.A02.A01(c1072752b.A02(threadKeyA022));
                            if (strA01 == null) {
                                return null;
                            }
                            Long lA0r3 = A0r(data);
                            long jA013 = AbstractC76803hP.A01(fbUserSession);
                            if (lA0r3 == null || lA0r3.longValue() != jA013) {
                                C18960nH.A0G("FriendingBannerMoreInfoIntentHandler", "Session viewer is not matched with intent url passed viewer");
                                return null;
                            }
                            String queryParameter252 = data.getQueryParameter("how_found");
                            if (queryParameter252 != null) {
                                break;
                            }
                            Intent intentA0E4 = C18N.A0E(context, MessengerQPMoreDetailsActivity.class);
                            intentA0E4.putExtra(ECE.A00(206), strA01);
                            intentA0E4.putExtra("target_user_id", jLongValue);
                            intentA0E4.putExtra("entry_point", iIntValue);
                            return intentA0E4;
                        }
                    }
                    return null;
                }
                return null;
            case 1001521103:
                if (str.equals("com.facebook.messaging.invites.intent.MessengerContactInviteIntentHandler")) {
                    C273418w.A0G(c3v0.A1E);
                    CJZ cjz = CJZ.A03;
                    Intent intentA0E5 = C18N.A0E(context, InviteFriendSettingActivity.class);
                    intentA0E5.putExtra(AbstractC22351AkC.A00(26), cjz);
                    return intentA0E5;
                }
                return null;
            case 1063728917:
                if (str.equals("com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler")) {
                    C273418w.A0G(c3v0.A2V);
                    C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                    C272118f.A01(65933);
                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                    C28051Cd c28051Cd = AbstractC69503Fz.A01;
                    int iAtr = fbSharedPreferencesA0W.Atr(c28051Cd, 0);
                    C48c c48cEdit = fbSharedPreferencesA0W.edit();
                    c48cEdit.Ck8(c28051Cd, iAtr + 1);
                    c48cEdit.CkB(AbstractC69503Fz.A02, Calendar.getInstance().getTimeInMillis());
                    c48cEdit.commit();
                    A0u(context, c44827L7jA06, new N3I("com.bloks.www.messenger.periodic_deprecation.soft_block"));
                    PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                    AbstractC70273Kf.A00(C3FN.A00, C18M.A00(838), "INTENT_BLOKS_LAUNCHER");
                    return null;
                }
                return null;
            case 1069960922:
                if (str.equals("com.facebook.messaging.nativepagereply.privatereply.intent.PrivateReplyTabIntentHandler")) {
                    Intent intentA0o2 = A0o(c3v0.A1h);
                    intentA0o2.putExtra("intent_handler_delegate_method", "openPrivateReplyTab");
                    return intentA0o2;
                }
                return null;
            case 1138892517:
                if (!str.equals("com.facebook.messaging.leadgen.intents.autoleadsetting.AutomaticMarkAsLeadSettingIntentHandler") || (uriA0p5 = A0p(intent, c3v0.A1H)) == null || (queryParameter18 = uriA0p5.getQueryParameter("page_id")) == null) {
                    return null;
                }
                C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
                N3I n3iA07 = AbstractC76803hP.A07("com.bloks.www.biim.automation.settings", "page_id", queryParameter18);
                n3iA07.A02(AbstractC165597oP.A00(12), "qp_automatic_mark_as_lead");
                A0u(context, c44827L7jA062, n3iA07);
                return null;
            case 1149188163:
                if (str.equals("com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler") && A0p(intent, c3v0.A0i) != null) {
                    Intent intentA036 = AbstractC76803hP.A03();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putBoolean("EXTRA_OPEN_GMAIL_ACQUISITION_DIALOG", true);
                    A0y(bundleA0G3);
                    bundleA0G3.putInt("intent_handler_delegate_arg1", 0);
                    intentA036.putExtras(bundleA0G3);
                    return intentA036;
                }
                return null;
            case 1152413491:
                if (str.equals("com.facebook.messaging.business.shared.deeplink.P2BThreadEventBloksControllerDeeplinkHandler")) {
                    C273418w.A0G(c3v0.A0T);
                    Uri data8 = intent.getData();
                    if (data8 == null || (queryParameter19 = data8.getQueryParameter("event_type")) == null) {
                        return null;
                    }
                    String queryParameter43 = data8.getQueryParameter("extra_params");
                    String strDecode3 = queryParameter43 != null ? URLDecoder.decode(queryParameter43, "UTF-8") : null;
                    C5I5 c5i53 = C5I4.A03;
                    if (strDecode3 == null) {
                        strDecode3 = "{}";
                    }
                    C5IV c5iv3 = C5IV.A01;
                    Map map3 = (Map) c5i53.A00(strDecode3, new C111075It(c5iv3, c5iv3));
                    HXU.A00(context);
                    HashMap mapA0w13 = AnonymousClass001.A0w();
                    HashMap mapA0w14 = AnonymousClass001.A0w();
                    HashMap mapA0w15 = AnonymousClass001.A0w();
                    BitSet bitSet7 = new BitSet(1);
                    mapA0w13.put("event_type", queryParameter19);
                    bitSet7.set(0);
                    if (map3 != null && !map3.isEmpty()) {
                        mapA0w13.put("extra_params", map3);
                    }
                    C49946O5f c49946O5f3 = new C49946O5f(new C48198Mvn());
                    if (bitSet7.nextClearBit(0) < 1) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    HashMap mapA014 = C3K5.A01(mapA0w13);
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    HashMap mapA0w16 = AnonymousClass001.A0w();
                    mapA0w16.putAll(mapA0w15);
                    L7Y.A02(context, c49946O5f3, "com.bloks.www.person.to.business.thread.event.bloks.controller", arrayListA0t4, mapA0w16, mapA0w14, mapA014);
                    return null;
                }
                return null;
            case 1194264311:
                if (str.equals("com.facebook.messaging.dogfooding.ui.intent.DogfoodingAssistantBottomSheetIntentHandler")) {
                    Uri uriA0p10 = A0p(intent, c3v0.A0r);
                    if (uriA0p10 == null) {
                        throw AnonymousClass001.A0P("incoming intent uri cannot be null");
                    }
                    if (!C18N.A1X(C1CO.A03(), 72343046154364362L)) {
                        return null;
                    }
                    Intent intentA0E6 = C18N.A0E(context, DogfoodingAssistantBottomSheetActivity.class);
                    UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer(uriA0p10.toString());
                    Iterator<String> it = uriA0p10.getQueryParameterNames().iterator();
                    String str10 = null;
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        String queryParameter44 = uriA0p10.getQueryParameter(strA0h);
                        if (queryParameter44 == null) {
                            queryParameter44 = urlQuerySanitizer.getValue(strA0h);
                        }
                        if (strA0h.equals("id")) {
                            str10 = queryParameter44;
                        }
                    }
                    if (str10 == null || str10.length() == 0) {
                        return null;
                    }
                    intentA0E6.putExtra("id", str10);
                    return intentA0E6;
                }
                return null;
            case 1236887300:
                if (str.equals("com.facebook.messaging.memories.intent.MemoriesSettingsIntentHandler")) {
                    C273418w.A0G(c3v0.A1Q);
                    return C18N.A0E(context, MemoriesAppSettingsActivity.class);
                }
                return null;
            case 1271707405:
                if (str.equals("com.facebook.messaging.nativepagereply.notification.notificationtoaccountswitch.handler.SilentAccountSwitchIntentHandler")) {
                    SilentAccountSwitchIntentHandler silentAccountSwitchIntentHandler = (SilentAccountSwitchIntentHandler) C273418w.A0D(c3v0.A1f);
                    PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("MessagingNotificationAccountSwitchIntentWrappernotification_pending_intent");
                    String stringExtra7 = intent.getStringExtra("MessagingNotificationAccountSwitchIntentWrapperaccount_switch_target_user_id");
                    String stringExtra8 = intent.getStringExtra("MessagingNotificationAccountSwitchIntentWrappernotification_redirect_source");
                    if (stringExtra7 == null) {
                        return null;
                    }
                    C0M4 c0m43 = silentAccountSwitchIntentHandler.A00.A00;
                    ((GDO) c0m43.get()).A00(pendingIntent);
                    GDO gdo = (GDO) c0m43.get();
                    if (stringExtra8 == null) {
                        stringExtra8 = EEG.A0Y.sourceName;
                    }
                    gdo.A01(context, fbUserSession, (MessengerAccountSwitchUiInfo) intent.getParcelableExtra("MessagingNotificationAccountSwitchIntentWrapperaccount_switch_target_account_ui_info"), stringExtra7, stringExtra8);
                    return null;
                }
                return null;
            case 1329371803:
                if (str.equals("com.facebook.messaging.memories.intent.MemoriesConsentIntentHandler")) {
                    C273418w.A0G(c3v0.A1P);
                    Intent intentA0E7 = C18N.A0E(context, MemoriesConsentActivity.class);
                    intentA0E7.putExtra(AbstractC22351AkC.A00(500), 14L);
                    return intentA0E7;
                }
                return null;
            case 1419013182:
                if (!str.equals("com.facebook.messaging.leadgen.intents.markaslead.LeadIntentDetectionIntentHandler") || (uriA0p6 = A0p(intent, c3v0.A1K)) == null) {
                    return null;
                }
                String queryParameter45 = uriA0p6.getQueryParameter("page_id");
                String queryParameter46 = uriA0p6.getQueryParameter("consumer_id");
                String queryParameter47 = uriA0p6.getQueryParameter("thread_id");
                String queryParameter48 = uriA0p6.getQueryParameter("preselected_label");
                String strA006 = AbstractC165597oP.A00(106);
                String queryParameter49 = uriA0p6.getQueryParameter(strA006);
                if (queryParameter45 == null || queryParameter46 == null || queryParameter47 == null) {
                    return null;
                }
                C44827L7j c44827L7jA063 = AbstractC76803hP.A06();
                N3I n3iA072 = AbstractC76803hP.A07("com.bloks.www.bmc.tas.chat.labels.screen", "page_id", queryParameter45);
                n3iA072.A02("consumer_id", queryParameter46);
                n3iA072.A02("thread_id", queryParameter47);
                n3iA072.A02("preselected_label", queryParameter48);
                n3iA072.A02(strA006, queryParameter49);
                A0u(context, c44827L7jA063, n3iA072);
                return null;
            case 1442492954:
                if (str.equals("com.facebook.messaging.quickpromotion.feta.FxFetaTosSheetIntentHandler")) {
                    C273418w.A0G(c3v0.A20);
                    HXU.A00(context);
                    LG4 lg4A01 = L7U.A01(LG4.A0Y, LG4.A0a, LG4.A0b, EnumC44982LFw.A06, C0RG.A0C);
                    C48198Mvn c48198Mvn = new C48198Mvn();
                    c48198Mvn.A07 = lg4A01;
                    C49946O5f c49946O5f4 = new C49946O5f(c48198Mvn);
                    C08540Fu c08540FuA0E = C05A.A0E();
                    L7Y.A03(context, c49946O5f4, "com.bloks.www.fx.feta.pre.migration.tos.notice", AnonymousClass001.A0t(), AnonymousClass001.A0w(), c08540FuA0E, C3K5.A01(c08540FuA0E));
                    return null;
                }
                return null;
            case 1472183511:
                if (str.equals("com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler")) {
                    C273418w.A0G(c3v0.A1T);
                    return C18N.A0E(context, MontageAudiencePickerActivity.class);
                }
                return null;
            case 1499355537:
                if (str.equals("com.facebook.rtc.intent.CustomRingtoneIntentHandler")) {
                    C273418w.A0G(c3v0.A2n);
                    Uri data9 = intent.getData();
                    if (data9 == null) {
                        return null;
                    }
                    String queryParameter50 = data9.getQueryParameter("thread_type");
                    if (queryParameter50 != null) {
                        C2M9[] c2m9ArrValues = C2M9.values();
                        int length = c2m9ArrValues.length;
                        for (int i3 = 0; i3 < length; i3++) {
                            c2m9 = c2m9ArrValues[i3];
                            if (!C24750yX.areEqual(c2m9.name(), queryParameter50)) {
                            }
                        }
                        c2m9 = null;
                    } else {
                        c2m9 = null;
                    }
                    C273418w c273418wA003 = C27791Ba.A00(context, 65901);
                    if (c2m9 == null) {
                        return null;
                    }
                    int iOrdinal2 = c2m9.ordinal();
                    if (iOrdinal2 == 0) {
                        String queryParameter51 = data9.getQueryParameter("thread_id");
                        if (queryParameter51 == null || (lA0g2 = AbstractC18180ln.A0g(queryParameter51)) == null) {
                            return null;
                        }
                        CustomRingtoneIntentHandler.A00(context, fbUserSession, ((C51S) C273418w.A0D(c273418wA003)).A02(lA0g2.longValue()));
                        return null;
                    }
                    if (iOrdinal2 == 1) {
                        String queryParameter52 = data9.getQueryParameter("thread_id");
                        if (queryParameter52 == null || (lA0g3 = AbstractC18180ln.A0g(queryParameter52)) == null) {
                            return null;
                        }
                        long jLongValue5 = lA0g3.longValue();
                        C273418w.A0G(c273418wA003);
                        CustomRingtoneIntentHandler.A00(context, fbUserSession, ThreadKey.A0A(jLongValue5));
                        return null;
                    }
                    if (iOrdinal2 != 13) {
                        if (iOrdinal2 != 12 || (queryParameter20 = data9.getQueryParameter("thread_pk")) == null || (lA0g5 = AbstractC18180ln.A0g(queryParameter20)) == null) {
                            return null;
                        }
                        CustomRingtoneIntentHandler.A00(context, fbUserSession, ThreadKey.A02(lA0g5.longValue()));
                        return null;
                    }
                    String queryParameter53 = data9.getQueryParameter("thread_pk");
                    if (queryParameter53 == null || (lA0g4 = AbstractC18180ln.A0g(queryParameter53)) == null) {
                        return null;
                    }
                    CustomRingtoneIntentHandler.A00(context, fbUserSession, ThreadKey.A01(lA0g4.longValue()));
                    return null;
                }
                return null;
            case 1539001636:
                if (str.equals("com.facebook.messaging.business.shared.deeplink.P2BThreadEventAsyncControllerDeeplinkHandler")) {
                    C273418w.A0G(c3v0.A0S);
                    Uri data10 = intent.getData();
                    if (data10 == null || (queryParameter21 = data10.getQueryParameter("event_type")) == null) {
                        return null;
                    }
                    String queryParameter54 = data10.getQueryParameter("extra_params");
                    String strDecode4 = queryParameter54 != null ? URLDecoder.decode(queryParameter54, "UTF-8") : null;
                    C5I5 c5i54 = C5I4.A03;
                    if (strDecode4 == null) {
                        strDecode4 = "{}";
                    }
                    C5IV c5iv4 = C5IV.A01;
                    Map map4 = (Map) c5i54.A00(strDecode4, new C111075It(c5iv4, c5iv4));
                    HXU.A00(context);
                    LAo lAoA003 = AbstractC44889LAi.A00(context, fbUserSession);
                    HashMap mapA0w17 = AnonymousClass001.A0w();
                    HashMap mapA0w18 = AnonymousClass001.A0w();
                    BitSet bitSet8 = new BitSet(1);
                    mapA0w17.put("event_type", queryParameter21);
                    bitSet8.set(0);
                    if (map4 != null && !map4.isEmpty()) {
                        mapA0w17.put("extra_params", map4);
                    }
                    if (bitSet8.nextClearBit(0) < 1) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    C46941MXf c46941MXfA003 = AbstractC47438Mi8.A00("com.bloks.www.person.to.business.thread.event.async.controller");
                    c46941MXfA003.A03 = C3K5.A01(mapA0w17);
                    c46941MXfA003.A02 = mapA0w18;
                    c46941MXfA003.A00 = null;
                    c46941MXfA003.A00(context, lAoA003);
                    return null;
                }
                return null;
            case 1572012851:
                if (str.equals("com.facebook.messaging.qrcode.deeplink.QrCodeIntentHandler")) {
                    C273418w.A0G(c3v0.A1x);
                    Bundle bundleA0G4 = C18N.A0G();
                    A0y(bundleA0G4);
                    bundleA0G4.putBoolean("EXTRA_LAUNCHER_PERSONAL_QR_CODE", true);
                    Intent intentA037 = AbstractC76803hP.A03();
                    intentA037.putExtras(bundleA0G4);
                    return intentA037;
                }
                return null;
            case 1624979849:
                if (str.equals("com.facebook.rtc.intent.StartGroupCallIntentHandler")) {
                    final StartGroupCallIntentHandler startGroupCallIntentHandler = (StartGroupCallIntentHandler) C273418w.A0D(c3v0.A2p);
                    Uri data11 = intent.getData();
                    if (data11 == null) {
                        return null;
                    }
                    List<String> pathSegments4 = data11.getPathSegments();
                    if (pathSegments4.size() < 2) {
                        return null;
                    }
                    final boolean zEquals2 = "video".equals(pathSegments4.get(0));
                    Long lA01 = C2L7.A01(C18N.A0w(pathSegments4, 1));
                    C273418w c273418wA004 = C273318u.A00(100526);
                    if (lA01 == null) {
                        return null;
                    }
                    C55322dd c55322dd = new C55322dd(context);
                    long jLongValue6 = lA01.longValue();
                    String strValueOf = String.valueOf(jLongValue6);
                    NotificationManager notificationManager = c55322dd.A00;
                    notificationManager.cancel(strValueOf, 10010);
                    notificationManager.cancel(strValueOf, 10088);
                    C28051Cd c28051Cd2 = C1DM.A0I;
                    C28051Cd c28051CdA09 = C5S3.A09(strValueOf);
                    C48c c48cA0A = C273418w.A0A(startGroupCallIntentHandler.A00);
                    c48cA0A.Co4(c28051CdA09);
                    c48cA0A.commit();
                    final String stringExtra9 = intent.getStringExtra("rtc_call_trigger");
                    if (stringExtra9 == null) {
                        stringExtra9 = "messenger_deep_link";
                    }
                    intent.getBooleanExtra("USE_LONG_TIMEOUT_FOR_PENDING_INTENT", false);
                    if (!C4VF.A00(intent, (C4VF) C273418w.A0D(c273418wA004), zEquals2)) {
                        ((C125325v6) C273418w.A0D(startGroupCallIntentHandler.A03)).A01(context, context.getString(2132035517), null, true);
                        return null;
                    }
                    ThreadKey threadKeyA0A = (ThreadKey) intent.getParcelableExtra("THREAD_KEY");
                    if (threadKeyA0A == null) {
                        threadKeyA0A = ThreadKey.A0A(jLongValue6);
                    }
                    C24750yX.A0F(threadKeyA0A);
                    final ThreadSummary threadSummary = (ThreadSummary) intent.getParcelableExtra("THREAD_SUMMARY");
                    final String stringExtra10 = intent.getStringExtra("SERVER_INFO_DATA");
                    ((GDQ) AbstractC272018e.A07(context, 82473)).A03(context, "").ABM();
                    if (!threadKeyA0A.A11()) {
                        final C34820Gfu c34820GfuA03 = ((GDQ) AbstractC272018e.A07(context, 82473)).A03(context, "");
                        c34820GfuA03.ABM();
                        final ThreadKey threadKey4 = threadKeyA0A;
                        A0q(context).addListener(new Runnable() { // from class: X.4Y6
                            public static final String __redex_internal_original_name = "StartGroupCallIntentHandler$startGroupCall$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                c34820GfuA03.DDQ();
                                C34209GCn c34209GCn = (C34209GCn) C273418w.A0D(startGroupCallIntentHandler.A01);
                                FbUserSession fbUserSession2 = fbUserSession;
                                ThreadKey threadKey5 = threadKey4;
                                ThreadSummary threadSummary2 = threadSummary;
                                String str11 = stringExtra10;
                                boolean z2 = zEquals2;
                                c34209GCn.A01(context, fbUserSession2, threadKey5, threadSummary2, str11, stringExtra9, null, z2);
                            }
                        }, C273418w.A0E(C273518x.A00(16398)));
                        return null;
                    }
                    final ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("ALL_PARTICIPANTS");
                    C273418w c273418wA005 = C273518x.A00(16398);
                    C48402Bh c48402BhA0q2 = A0q(context);
                    final C34820Gfu c34820GfuA032 = ((GDQ) AbstractC272018e.A07(context, 82473)).A03(context, "");
                    c34820GfuA032.ABM();
                    if (!AbstractC31971Xk.A00(context)) {
                        z = AbstractC40721qH.A00(context);
                    }
                    final String strA02 = ((C125125um) C273418w.A0D(startGroupCallIntentHandler.A02)).A02(fbUserSession, threadKeyA0A, null, zEquals2, z);
                    final ThreadKey threadKey5 = threadKeyA0A;
                    c48402BhA0q2.addListener(new Runnable() { // from class: X.4Y5
                        public static final String __redex_internal_original_name = "StartGroupCallIntentHandler$startCryptoCall$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c34820GfuA032.DDQ();
                            C125125um c125125um = (C125125um) C273418w.A0D(startGroupCallIntentHandler.A02);
                            Context context3 = context;
                            FbUserSession fbUserSession2 = fbUserSession;
                            ThreadKey threadKey6 = threadKey5;
                            List list = stringArrayListExtra;
                            ImmutableList immutableListCopyOf = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.m410of();
                            C24750yX.A0F(immutableListCopyOf);
                            c125125um.A04(context3, fbUserSession2, threadKey6, immutableListCopyOf, strA02, false, zEquals2);
                        }
                    }, C273418w.A0E(c273418wA005));
                    return null;
                }
                return null;
            case 1656206949:
                if (str.equals("com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler")) {
                    MessengerKidsIntentHandler messengerKidsIntentHandler = (MessengerKidsIntentHandler) C273418w.A0D(c3v0.A1G);
                    Uri data12 = intent.getData();
                    if (data12 == null) {
                        return null;
                    }
                    List<String> pathSegments5 = data12.getPathSegments();
                    if (pathSegments5.size() != 1 || (queryParameter22 = data12.getQueryParameter("invitee_id")) == null || queryParameter22.length() == 0 || !C24750yX.areEqual(pathSegments5.get(0), "invite")) {
                        return null;
                    }
                    C06T c06tA02 = GraphQlCallInput.A02.A02();
                    C06T.A00(c06tA02, queryParameter22, "invitee_id");
                    C06T.A00(c06tA02, "", "invite_message");
                    String queryParameter55 = data12.getQueryParameter("neo_approved_user_id");
                    if (queryParameter55 != null && queryParameter55.length() != 0) {
                        C06T.A00(c06tA02, queryParameter55, "neo_approved_user_id");
                    }
                    String queryParameter56 = data12.getQueryParameter("referrer");
                    if (queryParameter56 != null && queryParameter56.length() != 0) {
                        C06T.A00(c06tA02, queryParameter56, "referrer");
                    }
                    String queryParameter57 = data12.getQueryParameter("inviter_saw_notice_kid_visible_to_invitee");
                    if (queryParameter57 != null && queryParameter57.length() != 0) {
                        C06T.A00(c06tA02, Boolean.valueOf(queryParameter57), "inviter_saw_notice_kid_visible_to_invitee");
                    }
                    GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                    graphQlQueryParamSet.A00.A03().A0I(c06tA02, "input");
                    C84803wu c84803wu = new C84803wu(C91674Ps.class, "NeoAccountInviteMutation", null, "input", "fbandroid", 2048867228, 192, 1284585917L, 1284585917L, false, true);
                    ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
                    C99824lL c99824lL = new C99824lL(c84803wu);
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    c99824lL.A07 = new C53582a8(588147455138818L);
                    C273418w.A0J(messengerKidsIntentHandler.A02, new C4XC(0), c1obA02.A04(c99824lL));
                    return null;
                }
                return null;
            case 1701965007:
                if (str.equals("com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler")) {
                    PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler = (PageMessageNotificationDirectReplyIntentHandler) C273418w.A0D(c3v0.A1e);
                    String stringExtra11 = intent.getStringExtra("page_id");
                    String stringExtra12 = intent.getStringExtra("sender_id");
                    String stringExtra13 = intent.getStringExtra("action");
                    boolean booleanExtra3 = intent.getBooleanExtra("retry", false);
                    if (stringExtra11 == null || stringExtra12 == null || stringExtra13 == null) {
                        return null;
                    }
                    ThreadKey threadKeyA0A2 = AbstractC76803hP.A0A(stringExtra12, stringExtra11);
                    C5QF c5qf = new C5QF();
                    c5qf.A0V = threadKeyA0A2;
                    if ("com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra13)) {
                        c5qf.A1w = AbstractC93724aA.A00(19);
                    } else {
                        if (!C18M.A00(6).equals(stringExtra13)) {
                            return null;
                        }
                        pageMessageNotificationDirectReplyIntentHandler.A09.get();
                        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                        if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("direct_reply")) == null) {
                            return null;
                        }
                        c5qf.A0A(new SecretString(charSequence.toString()));
                    }
                    Message message = new Message(c5qf);
                    if (!booleanExtra3) {
                        C5JV c5jv = (C5JV) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A04);
                        C62112rg c62112rgA0A4 = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1663));
                        if (C5JV.A04(c5jv) && c62112rgA0A4.isSampled()) {
                            c62112rgA0A4.A7f("event_location", AbstractC93724aA.A00(31));
                            C4OZ c4oz = new C4OZ();
                            String str11 = c5jv.A00;
                            if (str11 == null) {
                                str11 = "";
                            }
                            c4oz.A07(AbstractC93724aA.A00(186), str11);
                            String str12 = c5jv.A03;
                            if (str12 == null) {
                                str12 = "";
                            }
                            c4oz.A07(AbstractC93724aA.A00(424), str12);
                            String str13 = c5jv.A01;
                            c4oz.A07(AbstractC93724aA.A00(423), str13 != null ? str13 : "");
                            c4oz.A07("notification_type", "page_message");
                            c4oz.A07("notification_clicked_quick_action", "com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra13) ? "like" : C18M.A00(6).equals(stringExtra13) ? "reply" : XplatRemoteAsset.UNKNOWN);
                            c62112rgA0A4.A7h(c4oz, "event_data");
                            c62112rgA0A4.A6X("page_id", C5JV.A00(fbUserSession));
                            c62112rgA0A4.Beo();
                        }
                    }
                    MST mst = (MST) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A08);
                    ((AnonymousClass531) C273418w.A0D(mst.A01)).A09(threadKeyA0A2.toString(), 10051);
                    ((AnonymousClass531) C273418w.A0D(mst.A01)).A09(threadKeyA0A2.toString(), 10084);
                    C4VE c4ve = (C4VE) C273418w.A0D(mst.A02);
                    C28051Cd c28051Cd3 = C4VE.A03;
                    C28051Cd c28051CdA00 = AbstractC92484Uj.A00(threadKeyA0A2);
                    C48c c48cA0A2 = C273418w.A0A(c4ve.A00);
                    c48cA0A2.Ck8(c28051CdA00, 0);
                    c48cA0A2.commit();
                    if (!"com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra13)) {
                        i2 = C18M.A00(6).equals(stringExtra13) ? 2132021673 : 2132024686;
                        C273418w.A0E(pageMessageNotificationDirectReplyIntentHandler.A05).execute(new HFL(fbUserSession, message, pageMessageNotificationDirectReplyIntentHandler, stringExtra11, stringExtra12, stringExtra13, !booleanExtra3));
                        return null;
                    }
                    ((C133746Pz) pageMessageNotificationDirectReplyIntentHandler.A01.get()).A01(new C152387Av(i2));
                    C273418w.A0E(pageMessageNotificationDirectReplyIntentHandler.A05).execute(new HFL(fbUserSession, message, pageMessageNotificationDirectReplyIntentHandler, stringExtra11, stringExtra12, stringExtra13, !booleanExtra3));
                    return null;
                }
                return null;
            case 1721012822:
                if (str.equals("com.facebook.quicksilver.InstantGamePlayIntentHandler")) {
                    Uri uriA0p11 = A0p(intent, c3v0.A2m);
                    if (intent.getData() == null || uriA0p11 == null || (path = uriA0p11.getPath()) == null || !AbstractC18130li.A0V(path, "play", false)) {
                        return null;
                    }
                    String queryParameter58 = uriA0p11.getQueryParameter("game_id");
                    String queryParameter59 = uriA0p11.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                    String queryParameter60 = uriA0p11.getQueryParameter("context_type");
                    String queryParameter61 = uriA0p11.getQueryParameter("context_id");
                    String queryParameter62 = uriA0p11.getQueryParameter("payload");
                    String queryParameter63 = uriA0p11.getQueryParameter("custom_update_id");
                    String queryParameter64 = uriA0p11.getQueryParameter("content_identifier");
                    String queryParameter65 = uriA0p11.getQueryParameter("click_identifier");
                    String queryParameter66 = uriA0p11.getQueryParameter("entrypoint_feature");
                    String queryParameter67 = uriA0p11.getQueryParameter("gd_impression_id");
                    String queryParameter68 = uriA0p11.getQueryParameter("play_style");
                    if (queryParameter58 == null) {
                        return null;
                    }
                    Intent intentA0E8 = C18N.A0E(context, QuicksilverActivity.class);
                    intentA0E8.setFlags(268435456);
                    intentA0E8.putExtra("app_id", queryParameter58);
                    intentA0E8.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter59);
                    intentA0E8.putExtra("source_context", queryParameter60);
                    intentA0E8.putExtra("source_id", queryParameter61);
                    intentA0E8.putExtra("entry_point_data", queryParameter62);
                    intentA0E8.putExtra("custom_update_id", queryParameter63);
                    intentA0E8.putExtra("content_identifer", queryParameter64);
                    intentA0E8.putExtra("click_identifer", queryParameter65);
                    intentA0E8.putExtra("entrypoint_feature", queryParameter66);
                    intentA0E8.putExtra("gd_impression_id", queryParameter67);
                    intentA0E8.putExtra("play_style", queryParameter68);
                    return intentA0E8;
                }
                return null;
            case 1869350953:
                if (str.equals("com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler")) {
                    BizRtcIntentHandler bizRtcIntentHandler = (BizRtcIntentHandler) C273418w.A0D(c3v0.A0N);
                    Uri data13 = intent.getData();
                    if (data13 == null) {
                        return null;
                    }
                    if (bizRtcIntentHandler.A04.A01(data13) || bizRtcIntentHandler.A05.A01(data13)) {
                        User user = bizRtcIntentHandler.A06;
                        A2P a2p = (A2P) C273418w.A0D(bizRtcIntentHandler.A01);
                        String str14 = user.A17;
                        String string = data13.toString();
                        if (A2P.A00(a2p)) {
                            HashMap mapA0w19 = AnonymousClass001.A0w();
                            mapA0w19.put("intent_link", string);
                            C62112rg c62112rgA0A5 = C18O.A0A((InterfaceC12540aG) a2p.A00.get(), "page_rtc_call_hours_setting_link_click");
                            if (c62112rgA0A5.isSampled()) {
                                c62112rgA0A5.A7f("page_id", str14);
                                c62112rgA0A5.A6Z("extra_info", mapA0w19);
                                c62112rgA0A5.Beo();
                            }
                        }
                        TimeZone timeZone = Calendar.getInstance().getTimeZone();
                        HXU.A00(context);
                        HashMap mapA0w20 = AnonymousClass001.A0w();
                        HashMap mapA0w21 = AnonymousClass001.A0w();
                        HashMap mapA0w22 = AnonymousClass001.A0w();
                        new BitSet(0);
                        mapA0w20.put(AbstractC165597oP.A00(152), timeZone.getID());
                        C49946O5f c49946O5f5 = new C49946O5f(new C48198Mvn());
                        HashMap mapA015 = C3K5.A01(mapA0w20);
                        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                        HashMap mapA0w23 = AnonymousClass001.A0w();
                        mapA0w23.putAll(mapA0w22);
                        L7Y.A02(context, c49946O5f5, "com.bloks.www.page.call.hours", arrayListA0t5, mapA0w23, mapA0w21, mapA015);
                        return null;
                    }
                    if (!bizRtcIntentHandler.A02.A01(data13) && !bizRtcIntentHandler.A03.A01(data13)) {
                        return null;
                    }
                    String queryParameter69 = data13.getQueryParameter("page_id");
                    String queryParameter70 = data13.getQueryParameter("ad_id");
                    String queryParameter71 = data13.getQueryParameter("user_id");
                    if (queryParameter69 == null || queryParameter69.length() == 0 || queryParameter70 == null || queryParameter70.length() == 0) {
                        return null;
                    }
                    ThreadKey threadKeyA0N = ThreadKey.A0N(Long.parseLong(queryParameter69), (queryParameter71 == null || queryParameter71.length() == 0) ? Long.parseLong(((FbUserSessionImpl) fbUserSession).A01) : Long.parseLong(queryParameter71));
                    InterfaceC76673fl interfaceC76673fl2 = bizRtcIntentHandler.A00.A00.A00;
                    Intent intentA003 = ((C135486Wt) AbstractC272018e.A09(interfaceC76673fl2, 65802)).A00(context, threadKeyA0N);
                    intentA003.putExtra("open_page_pre_call_bottom_sheet", true);
                    intentA003.putExtra("page_pre_call_ad_id", queryParameter70);
                    if (!C18N.A1X(C1CO.A08(), 36321709494650935L) || queryParameter71 == null || queryParameter71.equals(((FbUserSessionImpl) fbUserSession).A01)) {
                        if (C18N.A1X(C1CO.A08(), 36313570535546246L)) {
                            intentA003 = AbstractC76803hP.A03();
                            A0w(intentA003, threadKeyA0N, "openPagePreCallBottomSheet");
                            intentA003.putExtra("intent_handler_delegate_arg2", queryParameter70);
                            String str15 = bizRtcIntentHandler.A06.A17;
                            C24750yX.A0C(str15);
                            C62112rg c62112rgA0A6 = C18O.A0A(AbstractC187008qz.A00(), "camc_app_switch_succeeded");
                            try {
                                if (c62112rgA0A6.isSampled()) {
                                    AbstractC76803hP.A0T(c62112rgA0A6, queryParameter69, "page_id");
                                    AbstractC76803hP.A0T(c62112rgA0A6, queryParameter70, "ad_id");
                                    AbstractC76803hP.A0T(c62112rgA0A6, str15, "user_id");
                                    c62112rgA0A6.A7f("call_trigger", "call_ads_with_messenger_call_lobby");
                                    c62112rgA0A6.Beo();
                                }
                            } catch (NumberFormatException e) {
                                C18960nH.A0N("CamcLogger", "logCamcAppSwitchSucceededEvent failed with exception! pageId:%s adId:%s userId:%s, Exception:%s", queryParameter69, queryParameter70, str15, e.getMessage());
                            }
                            if (((ENS) AbstractC272018e.A09(interfaceC76673fl2, 100713)).A00(queryParameter69)) {
                                return null;
                            }
                        }
                        return intentA003;
                    }
                    C62112rg c62112rgA0A7 = C18O.A0A(AbstractC187008qz.A00(), "camc_android_account_switch_initiated");
                    try {
                        if (c62112rgA0A7.isSampled()) {
                            AbstractC76803hP.A0T(c62112rgA0A7, queryParameter69, "page_id");
                            AbstractC76803hP.A0T(c62112rgA0A7, queryParameter70, "ad_id");
                            AbstractC76803hP.A0T(c62112rgA0A7, queryParameter71, "user_id");
                            c62112rgA0A7.A7f("call_trigger", "call_ads_with_messenger_call_lobby");
                            c62112rgA0A7.Beo();
                        }
                    } catch (NumberFormatException e2) {
                        C18960nH.A0N("CamcLogger", "logCamcAccountSwitchInitiatedEvent failed with exception! pageId:%s adId:%s userId:%s, Exception:%s", queryParameter69, queryParameter70, queryParameter71, e2.getMessage());
                    }
                    C28051Cd c28051Cd4 = SwitchAccountActivity.A0G;
                    Intent intentPutExtra2 = C18N.A0E(context, SwitchAccountActivity.class).putExtra("extra_account_switch_target_uid", queryParameter71).putExtra("silent_switch_account", false);
                    C24750yX.A0C(intentPutExtra2);
                    C072409y c072409y = new C072409y();
                    c072409y.A0D(intentA003, context.getClassLoader());
                    PendingIntent pendingIntentA01 = c072409y.A01(context, 0, 67108864);
                    if (pendingIntentA01 != null) {
                        AbstractC84093vT.A00.add(pendingIntentA01);
                    }
                    AbstractC10200Or.A09(context, intentPutExtra2);
                    return intentPutExtra2;
                }
                return null;
            default:
                return A07(context, intent, fbUserSession, c3v0, str, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1344:0x0c55, code lost:
    
        if (r2 == null) goto L1352;
     */
    /* JADX WARN: Removed duplicated region for block: B:1249:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:1620:0x03ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1660:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1664:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:903:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A07(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str, int i) throws Exception {
        Intent intentA0o;
        Class<CommunityAdminSetupGeneralChatIntentHandler> cls;
        String str2;
        Bundle bundleA0G;
        String string;
        ThreadKey threadKeyA0A;
        Intent intentA03;
        Parcelable parcelableA00;
        String str3;
        String strA00;
        String queryParameter;
        Intent intentA0E;
        String queryParameter2;
        Intent intentA032;
        Uri data;
        Long lA0s;
        Integer numA0e;
        String queryParameter3;
        String queryParameter4;
        String str4;
        String str5;
        Intent intentA033;
        String str6;
        String str7;
        Class<CommunityTabIntentHandler> cls2;
        String strA0Z;
        Intent intentA034;
        String str8;
        String str9;
        String str10;
        Intent intentA035;
        String str11;
        String str12;
        String str13;
        String str14;
        Uri uriA0p;
        String queryParameter5;
        Class cls3;
        Class<CommunityMessagingJoinCommunityIntentHandler> cls4;
        String str15;
        int i2;
        String queryParameter6;
        String queryParameter7;
        C187478rr c187478rr;
        String str16;
        Integer numA0e2;
        Uri uriA0p2;
        boolean z;
        String str17;
        Uri uriA0p3;
        N3I n3iA07;
        String queryParameter8;
        String str18;
        String queryParameter9;
        String str19;
        String queryParameter10;
        String strA002;
        String queryParameter11;
        String str20;
        String queryParameter12;
        Class cls5;
        Intent intent2;
        C10E c10eA0A;
        Intent intentA0E2;
        String str21;
        switch (i) {
            case -1916712579:
                if (str.equals("com.facebook.messaging.nativepagereply.accountswitch.appredirect.AppRedirectAccountSwitchIntentHandler")) {
                    AppRedirectAccountSwitchIntentHandler appRedirectAccountSwitchIntentHandler = (AppRedirectAccountSwitchIntentHandler) C273418w.A0D(c3v0.A1b);
                    String stringExtra = intent.getStringExtra("extra_account_switch_target_uid");
                    Preconditions.checkNotNull(stringExtra);
                    String stringExtra2 = intent.getStringExtra("extra_account_switch_target_thread_id");
                    String stringExtra3 = intent.getStringExtra("extra_account_switch_target_name");
                    String stringExtra4 = intent.getStringExtra("extra_account_switch_redirect_source");
                    boolean booleanExtra = intent.getBooleanExtra("extra_account_switch_target_thread_is_group", false);
                    String stringExtra5 = intent.getStringExtra("thread_type");
                    Integer numA00 = stringExtra5 == null ? null : GEN.A00(stringExtra5);
                    String stringExtra6 = intent.getStringExtra("extra_account_switch_target_account_type");
                    ((GKI) appRedirectAccountSwitchIntentHandler.A00.get()).A01(context, null, fbUserSession, stringExtra6 == null ? null : EnumC32451FKt.valueOf(stringExtra6), numA00, stringExtra, stringExtra2, stringExtra3, stringExtra4, booleanExtra);
                    return null;
                }
                return null;
            case -1698311002:
                if (str.equals("com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler")) {
                    intentA0o = A0o(c3v0.A1y);
                    Uri data2 = intent.getData();
                    if (data2 == null) {
                        cls = CommunityAdminSetupGeneralChatIntentHandler.class;
                        str2 = "Incoming intent has no uri data";
                    } else {
                        String queryParameter13 = data2.getQueryParameter("group_id");
                        String queryParameter14 = data2.getQueryParameter("community_id");
                        String queryParameter15 = data2.getQueryParameter("channel_creation_entry_point");
                        String queryParameter16 = data2.getQueryParameter("parent_surface");
                        if (queryParameter13 != null && queryParameter14 != null) {
                            bundleA0G = C18N.A0G();
                            bundleA0G.putBoolean("community_admin_setup_general_chat", true);
                            bundleA0G.putString("group_id", queryParameter13);
                            bundleA0G.putString("community_id", queryParameter14);
                            bundleA0G.putString("channel_creation_entry_point", queryParameter15);
                            bundleA0G.putString("parent_surface", queryParameter16);
                            bundleA0G.putString("intent_handler_delegate_method", "handleCommunityGeneralChatCreation");
                            intentA0o.putExtras(bundleA0G);
                            return intentA0o;
                        }
                        cls = CommunityAdminSetupGeneralChatIntentHandler.class;
                        str2 = "Invalid url parameter";
                    }
                    C18960nH.A02(cls, str2);
                    return null;
                }
                return null;
            case -1402934842:
                if (str.equals("com.facebook.messaging.avatar.deeplink.AvatarEditorDeeplinkHandler")) {
                    Uri uriA0p4 = A0p(intent, c3v0.A0F);
                    String queryParameter17 = uriA0p4 != null ? uriA0p4.getQueryParameter("surface") : null;
                    Uri data3 = intent.getData();
                    String queryParameter18 = data3 != null ? data3.getQueryParameter("deeplink") : null;
                    C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                    JU8 ju8 = new JU8();
                    ju8.A04 = AbstractC93724aA.A00(336);
                    if (queryParameter17 == null) {
                        queryParameter17 = XplatRemoteAsset.UNKNOWN;
                    }
                    ju8.A07 = queryParameter17;
                    ju8.A03 = "editor";
                    ju8.A02 = queryParameter18;
                    ImmutableList immutableList = ju8.A01;
                    C2N6.A07(immutableList, AbstractC36434HSp.A00(359));
                    String str22 = ju8.A05;
                    C2N6.A07(str22, AbstractC44809L6o.A00(148));
                    String str23 = ju8.A06;
                    C2N6.A07(str23, ECE.A00(660));
                    String str24 = ju8.A07;
                    C2N6.A07(str24, "surface");
                    return C41961JsW.A00(context, c41961JsW, immutableList, queryParameter18, str22, str23, str24);
                }
                return null;
            case -1254526885:
                if (str.equals("com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler")) {
                    return ((NotificationSoundPreferenceIntentHandler) C273418w.A0D(c3v0.A1S)).A00(context, intent);
                }
                return null;
            case -1251146946:
                if (str.equals("com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler")) {
                    AutoComposeAuthorityIntentHandler autoComposeAuthorityIntentHandler = (AutoComposeAuthorityIntentHandler) C273418w.A0D(c3v0.A0E);
                    Uri data4 = intent.getData();
                    if (data4 == null) {
                        return null;
                    }
                    C061604x c061604x = new C061604x();
                    c061604x.A04("MESSENGER_AUTOCOMPOSE");
                    if (!c061604x.A00().A04(context, intent, autoComposeAuthorityIntentHandler.A05)) {
                        C0H5 c0h5A00 = AbstractC07730Ca.A00(context, intent);
                        if (c0h5A00 == null || (string = c0h5A00.toString()) == null) {
                            string = StrictModeDI.empty;
                        }
                        C273418w.A06(autoComposeAuthorityIntentHandler.A03).DBI("AutoComposeIntentHandler", AbstractC10760Rg.A0Z("Killing intent without valid domain: ", string));
                        return null;
                    }
                    if (((C34986Gie) C273418w.A0D(autoComposeAuthorityIntentHandler.A02)).BPm(data4)) {
                        return null;
                    }
                    String queryParameter19 = data4.getQueryParameter(MDp.__redex_internal_original_name);
                    String queryParameter20 = data4.getQueryParameter("m");
                    String queryParameter21 = data4.getQueryParameter("tid");
                    String queryParameter22 = data4.getQueryParameter("ttype");
                    if (queryParameter19 == null || queryParameter20 == null || queryParameter21 == null || queryParameter22 == null) {
                        return null;
                    }
                    String queryParameter23 = data4.getQueryParameter("fonexit");
                    long j = Long.parseLong(queryParameter21);
                    if (queryParameter22.equals(ConstantsKt.CAMERA_ID_BACK)) {
                        threadKeyA0A = ((C51S) C273418w.A0D(autoComposeAuthorityIntentHandler.A04)).A02(j);
                        if (threadKeyA0A == null) {
                            throw AnonymousClass001.A0O();
                        }
                    } else {
                        threadKeyA0A = ThreadKey.A0A(j);
                    }
                    ComposerInitParams composerInitParams = new ComposerInitParams(null, null, null, Uri.decode(queryParameter20), null, AnonymousClass001.A0x(), queryParameter19.equals(ConstantsKt.CAMERA_ID_BACK), false, false, false, false, ConstantsKt.CAMERA_ID_BACK.equals(data4.getQueryParameter("adkeyboard")), ConstantsKt.CAMERA_ID_BACK.equals(data4.getQueryParameter("expandcomposer")), false, false);
                    ECm eCm = new ECm();
                    eCm.A06 = composerInitParams;
                    if (ConstantsKt.CAMERA_ID_BACK.equals(queryParameter23)) {
                        eCm.A0L = true;
                    }
                    intentA03 = AbstractC76803hP.A03();
                    A0w(intentA03, threadKeyA0A, "openDefaultThreadWithAutoCompose");
                    parcelableA00 = eCm.A00();
                    str3 = "intent_handler_delegate_arg2";
                    intentA03.putExtra(str3, parcelableA00);
                    return intentA03;
                }
                return null;
            case -1247844516:
                if (str.equals("com.facebook.payments.p2m.intents.ThirdPartyPlatformIntentHandler")) {
                    ThirdPartyPlatformIntentHandler thirdPartyPlatformIntentHandler = (ThirdPartyPlatformIntentHandler) C273418w.A0D(c3v0.A2g);
                    Uri data5 = intent.getData();
                    if (data5 == null || !thirdPartyPlatformIntentHandler.A00.A01(data5)) {
                        return null;
                    }
                    String queryParameter24 = data5.getQueryParameter("id");
                    String queryParameter25 = data5.getQueryParameter("project_code");
                    String queryParameter26 = data5.getQueryParameter("platform_name");
                    N3I n3i = new N3I("com.bloks.www.payments.person_to_merchant.third_party_platform");
                    if (queryParameter24 != null) {
                        n3i.A02("id", queryParameter24);
                    }
                    if (queryParameter25 != null) {
                        n3i.A02("project_code", queryParameter25);
                    }
                    if (queryParameter26 != null) {
                        n3i.A02("platform_name", queryParameter26);
                    }
                    A0u(context, AbstractC76803hP.A06(), n3i);
                    return null;
                }
                return null;
            case -1220806169:
                if (str.equals("com.facebook.presence.note.ui.creation.NotesCreationIntentHandler")) {
                    C273418w.A0G(c3v0.A2j);
                    C81433qH.A03(EnumC81683qh.QP, null, (C81433qH) C1C7.A02(null, fbUserSession, 83211), null, 0, false, true);
                    Intent intentA036 = AbstractC76803hP.A03();
                    intentA036.putExtra("intent_handler_delegate_method", "openNotesCreation");
                    return intentA036;
                }
                return null;
            case -1060365113:
                if (str.equals("com.facebook.messaging.dma.intenthandler.MsplitContactImportDeeplinkHandler")) {
                    C273418w.A0G(c3v0.A0p);
                    Uri data6 = intent.getData();
                    String queryParameter27 = data6 != null ? data6.getQueryParameter("nonce") : null;
                    strA00 = AbstractC44809L6o.A00(469);
                    queryParameter = data6 != null ? data6.getQueryParameter(strA00) : null;
                    intentA0E = C18N.A0E(context, MsplitContactImportLauncherActivity.class);
                    intentA0E.putExtra("nonce", queryParameter27);
                    intentA0E.putExtra(strA00, queryParameter);
                    return intentA0E;
                }
                return null;
            case -1036580735:
                if (str.equals("com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler")) {
                    MessengerUpdateIntentHandler messengerUpdateIntentHandler = (MessengerUpdateIntentHandler) C273418w.A0D(c3v0.A2T);
                    String packageName = context.getPackageName();
                    C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                    try {
                        C24750yX.A0F(packageName);
                        c111455Kn.A06(context, packageName);
                    } catch (ActivityNotFoundException unused) {
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), packageName));
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        ((C06I) C273418w.A0D(messengerUpdateIntentHandler.A00)).A06().A0B(context, new Intent("android.intent.action.VIEW", uriA04));
                    }
                }
                return null;
            case -978011323:
                if (str.equals("com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler")) {
                    SecretConversationUserThreadIntentHandler secretConversationUserThreadIntentHandler = (SecretConversationUserThreadIntentHandler) C273418w.A0D(c3v0.A2M);
                    Uri data7 = intent.getData();
                    if (data7 == null || (queryParameter2 = data7.getQueryParameter("target_user_id")) == null) {
                        return null;
                    }
                    ((Executor) C272118f.A01(16437)).execute(new RunnableC28891DiS(context, fbUserSession, AbstractC29061Hl.A02(fbUserSession, 82943), secretConversationUserThreadIntentHandler, queryParameter2));
                    return null;
                }
                return null;
            case -954955117:
                if (str.equals("com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler")) {
                    C273418w.A0G(c3v0.A1k);
                    return C4TN.A00(context, "phone_number_flow");
                }
                return null;
            case -935676522:
                if (str.equals("com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationHardBlockIntentHandler")) {
                    C273418w.A0G(c3v0.A2U);
                    C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                    C272118f.A01(65933);
                    A0u(context, c44827L7jA06, new N3I("com.bloks.www.messenger.periodic_deprecation.hard_block"));
                    PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                    AbstractC70273Kf.A00(C3FN.A00, "HARD_BLOCK_SCREEN_LAUNCHED", "INTENT_BLOKS_LAUNCHER");
                    return null;
                }
                return null;
            case -901817122:
                if (str.equals("com.facebook.messaging.communitymessaging.intent.CommunityTabIntentHandler")) {
                    CommunityTabIntentHandler communityTabIntentHandler = (CommunityTabIntentHandler) C273418w.A0D(c3v0.A0f);
                    Uri data8 = intent.getData();
                    if (data8 == null) {
                        throw AnonymousClass001.A0P("incoming intent uri cannot be null");
                    }
                    C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                    CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra(AbstractC93724aA.A00(427));
                    if (!c41121qz.A00() && communityMessagingNotificationsLoggerModel != null) {
                        C5JW.A00((C5JW) AbstractC272018e.A05(83072), new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, communityMessagingNotificationsLoggerModel.A04, communityMessagingNotificationsLoggerModel.A07, communityMessagingNotificationsLoggerModel.A05, null, "community_chats_unavailable", "notification", communityMessagingNotificationsLoggerModel.A0B, null, communityMessagingNotificationsLoggerModel.A0C, null, C18O.A0x("reason", "ia_unavailable")));
                    }
                    String queryParameter28 = data8.getQueryParameter("create_channel");
                    boolean z2 = (queryParameter28 != null && Boolean.parseBoolean(queryParameter28)) || ((queryParameter3 = data8.getQueryParameter("chat_template")) != null && Boolean.parseBoolean(queryParameter3));
                    Boolean boolA0F = AbstractC76803hP.A0F(data8, "create_nickname");
                    Boolean boolA0F2 = AbstractC76803hP.A0F(data8, "edit_contextual_profile");
                    Boolean boolA0F3 = AbstractC76803hP.A0F(data8, "create_chat_suggestion");
                    Boolean boolA0F4 = AbstractC76803hP.A0F(data8, "set_channel_notification");
                    Boolean boolA0F5 = AbstractC76803hP.A0F(data8, "set_community_notification");
                    Boolean boolA0F6 = AbstractC76803hP.A0F(data8, "show_channel_member_list");
                    String queryParameter29 = data8.getQueryParameter("open_channel_list");
                    boolean z3 = queryParameter29 != null ? Boolean.parseBoolean(queryParameter29) : true;
                    Boolean boolA0F7 = AbstractC76803hP.A0F(data8, C18M.A00(113));
                    Boolean boolA0F8 = AbstractC76803hP.A0F(data8, "open_pending_member_requests_screen");
                    boolean z4 = Boolean.parseBoolean(data8.getQueryParameter("open_pending_member_chat_suggestions_screen"));
                    Boolean boolA0F9 = AbstractC76803hP.A0F(data8, "open_thread_member_requests_screen");
                    Boolean boolA0F10 = AbstractC76803hP.A0F(data8, "open_channel_direct_invite_sheet");
                    intent.putExtra("parent_surface", data8.getQueryParameter("parent_surface"));
                    String queryParameter30 = data8.getQueryParameter("turn_off_channel_quiet_mode");
                    Boolean boolValueOf = queryParameter30 != null ? Boolean.valueOf(Boolean.parseBoolean(queryParameter30)) : null;
                    Boolean boolA0F11 = AbstractC76803hP.A0F(data8, "edit_channel");
                    String queryParameter31 = data8.getQueryParameter("group_id");
                    queryParameter = data8.getQueryParameter("community_id");
                    intent.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, data8.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE));
                    intent.putExtra("extra_thread_view_source", AbstractC136606an.A01(EnumC28021Bz.A1r, data8.getQueryParameter("extra_thread_view_source")));
                    String queryParameter32 = data8.getQueryParameter("threadkey");
                    if (queryParameter32 == null) {
                        queryParameter32 = data8.getQueryParameter("thread_key");
                    }
                    String queryParameter33 = data8.getQueryParameter("action");
                    String queryParameter34 = data8.getQueryParameter("admin_assist_upsell_learn_more_action");
                    queryParameter4 = data8.getQueryParameter("channel_creation_entry_point");
                    String queryParameter35 = data8.getQueryParameter("general_chat_interstitial");
                    Boolean boolValueOf2 = queryParameter35 != null ? Boolean.valueOf(Boolean.parseBoolean(queryParameter35)) : null;
                    String queryParameter36 = data8.getQueryParameter("parent_surface");
                    String queryParameter37 = data8.getQueryParameter("is_request_to_join_selected");
                    boolean z5 = queryParameter37 != null ? Boolean.parseBoolean(queryParameter37) : false;
                    String queryParameter38 = data8.getQueryParameter("from_notification");
                    boolean z6 = queryParameter38 != null ? Boolean.parseBoolean(queryParameter38) : false;
                    String queryParameter39 = data8.getQueryParameter("show_campus_community_onboarding_flow");
                    boolean z7 = queryParameter39 != null ? Boolean.parseBoolean(queryParameter39) : false;
                    boolean z8 = Boolean.parseBoolean(data8.getQueryParameter("show_chat_host_invite_picker"));
                    String queryParameter40 = data8.getQueryParameter(AbstractC22351AkC.A00(70));
                    if ((!C24750yX.areEqual(boolValueOf2, true) || !C24750yX.areEqual(queryParameter36, AbstractC22351AkC.A00(438)) || queryParameter31 == null || queryParameter == null) && (!C24750yX.areEqual(boolValueOf2, true) || !C24750yX.areEqual(queryParameter36, AbstractC22351AkC.A00(464)) || queryParameter31 == null || queryParameter == null)) {
                        if (C24750yX.areEqual(boolA0F10, true) && queryParameter != null && queryParameter31 != null) {
                            parcelableA00 = ThreadKey.A0Q(queryParameter32, true);
                            if (parcelableA00 != null) {
                                intentA03 = AbstractC76803hP.A03();
                                str10 = "openChannelDirectInviteSheet";
                                A0x(intentA03, str10, queryParameter31, queryParameter);
                                str3 = "intent_handler_delegate_arg3";
                                intentA03.putExtra(str3, parcelableA00);
                                return intentA03;
                            }
                            intentA035 = AbstractC76803hP.A03();
                            str11 = "intent_handler_delegate_method";
                            str12 = "openCommunitiesList";
                            intentA035.putExtra(str11, str12);
                            return intentA035;
                        }
                        if (z2) {
                            if (queryParameter31 != null) {
                                intentA032 = AbstractC76803hP.A03();
                                str13 = "createCommunityChannel";
                                A0x(intentA032, str13, queryParameter31, queryParameter);
                                intentA032.putExtra("intent_handler_delegate_arg3", z5);
                                if (queryParameter4 != null) {
                                    str14 = "intent_handler_delegate_arg4";
                                    intentA032.putExtra(str14, queryParameter4);
                                    return intentA032;
                                }
                                return intentA032;
                            }
                            cls2 = CommunityTabIntentHandler.class;
                            strA0Z = "Group id cannot be null for channel creation";
                            C18960nH.A02(cls2, strA0Z);
                            intentA035 = AbstractC76803hP.A03();
                            str11 = "intent_handler_delegate_method";
                            str12 = "openCommunitiesList";
                        } else if (C24750yX.areEqual(boolA0F, true)) {
                            if (queryParameter != null) {
                                intentA0E = AbstractC76803hP.A03();
                                str4 = "intent_handler_delegate_method";
                                str5 = "createCommunityNickname";
                            } else {
                                cls2 = CommunityTabIntentHandler.class;
                                strA0Z = "Community id cannot be null for nickname creation";
                                C18960nH.A02(cls2, strA0Z);
                                intentA035 = AbstractC76803hP.A03();
                                str11 = "intent_handler_delegate_method";
                                str12 = "openCommunitiesList";
                            }
                        } else if (!C24750yX.areEqual(boolA0F2, true)) {
                            if (C24750yX.areEqual(boolA0F3, true)) {
                                if (queryParameter31 != null) {
                                    intentA032 = AbstractC76803hP.A03();
                                    str13 = "suggestCommunityChannel";
                                    A0x(intentA032, str13, queryParameter31, queryParameter);
                                    intentA032.putExtra("intent_handler_delegate_arg3", z5);
                                    if (queryParameter4 != null) {
                                    }
                                    return intentA032;
                                }
                                cls2 = CommunityTabIntentHandler.class;
                                strA0Z = "Group id cannot be null for channel suggestion";
                            } else if (C24750yX.areEqual(boolA0F11, true)) {
                                parcelableA00 = ThreadKey.A0Q(queryParameter32, true);
                                if (parcelableA00 != null) {
                                    intentA03 = AbstractC76803hP.A03();
                                    str8 = "intent_handler_delegate_method";
                                    str9 = "openEditChannel";
                                    intentA03.putExtra(str8, str9);
                                    str3 = "intent_handler_delegate_arg1";
                                    intentA03.putExtra(str3, parcelableA00);
                                    return intentA03;
                                }
                                cls2 = CommunityTabIntentHandler.class;
                                strA0Z = "Thread key cannot be null for channel edit";
                            } else {
                                if (!z7 || !C18N.A1X(C273418w.A09(communityTabIntentHandler.A01), 36326021640772502L)) {
                                    if (queryParameter34 != null && queryParameter31 != null && queryParameter != null) {
                                        intentA034 = AbstractC76803hP.A03();
                                        intentA034.putExtra("intent_handler_delegate_method", "handleAdminAssistBottomSheetUpsell");
                                        intentA034.putExtra("intent_handler_delegate_arg1", queryParameter34);
                                    } else if (C24750yX.areEqual(boolA0F4, true)) {
                                        ThreadKey threadKeyA0Q = ThreadKey.A0Q(queryParameter32, true);
                                        if (threadKeyA0Q != null) {
                                            C273418w.A0G(communityTabIntentHandler.A00);
                                            parcelableA00 = ThreadKey.A05(threadKeyA0Q.A0w());
                                            intentA03 = AbstractC76803hP.A03();
                                            str8 = "intent_handler_delegate_method";
                                            str9 = "handleCommunityChannelNotificationSetting";
                                            intentA03.putExtra(str8, str9);
                                            str3 = "intent_handler_delegate_arg1";
                                            intentA03.putExtra(str3, parcelableA00);
                                            return intentA03;
                                        }
                                        intentA035 = AbstractC76803hP.A03();
                                        str11 = "intent_handler_delegate_method";
                                        str12 = "openCommunitiesList";
                                    } else {
                                        if (C24750yX.areEqual(boolA0F6, true)) {
                                            ThreadKey threadKeyA0Q2 = ThreadKey.A0Q(queryParameter32, true);
                                            if (threadKeyA0Q2 != null && queryParameter31 != null && queryParameter != null) {
                                                C273418w.A0G(communityTabIntentHandler.A00);
                                                parcelableA00 = ThreadKey.A05(threadKeyA0Q2.A0w());
                                                intentA03 = AbstractC76803hP.A03();
                                                str10 = "handleChannelMemberList";
                                                A0x(intentA03, str10, queryParameter31, queryParameter);
                                                str3 = "intent_handler_delegate_arg3";
                                                intentA03.putExtra(str3, parcelableA00);
                                                return intentA03;
                                            }
                                        } else if (C24750yX.areEqual(boolValueOf, true)) {
                                            parcelableA00 = ThreadKey.A0Q(queryParameter32, true);
                                            if (parcelableA00 != null) {
                                                intentA03 = AbstractC76803hP.A03();
                                                str8 = "intent_handler_delegate_method";
                                                str9 = "handleTurnOffChannelQuietMode";
                                                intentA03.putExtra(str8, str9);
                                                str3 = "intent_handler_delegate_arg1";
                                                intentA03.putExtra(str3, parcelableA00);
                                                return intentA03;
                                            }
                                        } else if (C24750yX.areEqual(boolA0F7, true)) {
                                            ThreadKey threadKeyA0Q3 = ThreadKey.A0Q(queryParameter32, true);
                                            String queryParameter41 = data8.getQueryParameter("thread_name");
                                            if (threadKeyA0Q3 != null && queryParameter41 != null) {
                                                C273418w.A0G(communityTabIntentHandler.A00);
                                                ThreadKey threadKeyA05 = ThreadKey.A05(threadKeyA0Q3.A0w());
                                                Intent intentA037 = AbstractC76803hP.A03();
                                                A0w(intentA037, threadKeyA05, "handleChatCaptainInvite");
                                                intentA037.putExtra("intent_handler_delegate_arg2", queryParameter41);
                                                intentA037.putExtra("intent_handler_delegate_arg3", queryParameter);
                                                intentA037.putExtra("intent_handler_delegate_arg4", queryParameter31);
                                                intentA037.putExtra("intent_handler_delegate_arg5", z6);
                                                return intentA037;
                                            }
                                        } else if (z8 && queryParameter != null && queryParameter31 != null && queryParameter32 != null) {
                                            ThreadKey threadKeyA0Q4 = ThreadKey.A0Q(queryParameter32, true);
                                            intentA034 = AbstractC76803hP.A03();
                                            A0w(intentA034, threadKeyA0Q4, "handleChatHostInvitePicker");
                                        } else if (C24750yX.areEqual(boolA0F9, true)) {
                                            if (queryParameter32 != null) {
                                                ThreadKey.A0Q(queryParameter32, true);
                                                intentA033 = AbstractC76803hP.A03();
                                                A0x(intentA033, "openThreadRequestsInCommunityInfo", queryParameter32, queryParameter31);
                                                intentA033.putExtra("intent_handler_delegate_arg3", queryParameter);
                                                str7 = "intent_handler_delegate_arg4";
                                                intentA033.putExtra(str7, z3);
                                                return intentA033;
                                            }
                                        } else if (queryParameter32 != null) {
                                            ThreadKey threadKeyA0Q5 = ThreadKey.A0Q(queryParameter32, true);
                                            if (threadKeyA0Q5 != null) {
                                                C273418w.A0G(communityTabIntentHandler.A00);
                                                ThreadKey threadKeyA052 = ThreadKey.A05(threadKeyA0Q5.A0w());
                                                intentA0E = AbstractC76803hP.A03();
                                                A0w(intentA0E, threadKeyA052, "openThreadListAndCommunityChannel");
                                                intentA0E.putExtra("intent_handler_delegate_arg2", queryParameter31);
                                                strA00 = "intent_handler_delegate_arg3";
                                                intentA0E.putExtra(strA00, queryParameter);
                                                return intentA0E;
                                            }
                                            cls2 = CommunityTabIntentHandler.class;
                                            strA0Z = AbstractC10760Rg.A0Z("Invalid ThreadKey: ", queryParameter32);
                                        } else {
                                            if (queryParameter != null && queryParameter33 != null) {
                                                intentA0E = AbstractC76803hP.A03();
                                                intentA0E.putExtra("intent_handler_delegate_method", "handleCommunityAdminAction");
                                                intentA0E.putExtra("intent_handler_delegate_arg1", queryParameter33);
                                                strA00 = "intent_handler_delegate_arg2";
                                                intentA0E.putExtra(strA00, queryParameter);
                                                return intentA0E;
                                            }
                                            if (!C24750yX.areEqual(boolA0F5, true)) {
                                                if (!C24750yX.areEqual(boolA0F8, true) || queryParameter == null || queryParameter31 == null) {
                                                    if (!z4 || queryParameter == null) {
                                                        if (queryParameter31 == null) {
                                                        }
                                                    } else if (queryParameter31 != null) {
                                                        intentA033 = AbstractC76803hP.A03();
                                                        str6 = "openPendingMemberChatSuggestionsScreen";
                                                    }
                                                    if (queryParameter40 != null && !AbstractC18130li.A0Q(queryParameter40)) {
                                                        Intent intentA038 = AbstractC76803hP.A03();
                                                        A0x(intentA038, "openThreadListAndCommunityChannelListWithAutoOpenedCoreEvent", queryParameter31, queryParameter);
                                                        intentA038.putExtra("intent_handler_delegate_arg3", queryParameter40);
                                                        return intentA038;
                                                    }
                                                    intentA0E = AbstractC76803hP.A03();
                                                    str4 = "intent_handler_delegate_method";
                                                    str5 = "openThreadListAndCommunityChannelList";
                                                } else {
                                                    intentA033 = AbstractC76803hP.A03();
                                                    str6 = "openPendingMemberRequestsScreen";
                                                }
                                                A0x(intentA033, str6, queryParameter31, queryParameter);
                                                str7 = "intent_handler_delegate_arg3";
                                                intentA033.putExtra(str7, z3);
                                                return intentA033;
                                            }
                                            intentA0E = AbstractC76803hP.A03();
                                            str4 = "intent_handler_delegate_method";
                                            str5 = "handleCommunityNotificationSetting";
                                        }
                                        intentA035 = AbstractC76803hP.A03();
                                        str11 = "intent_handler_delegate_method";
                                        str12 = "openCommunitiesList";
                                    }
                                    intentA034.putExtra("intent_handler_delegate_arg2", queryParameter);
                                    intentA034.putExtra("intent_handler_delegate_arg3", queryParameter31);
                                    return intentA034;
                                }
                                intentA035 = AbstractC76803hP.A03();
                                str11 = "intent_handler_delegate_method";
                                str12 = "openCampusCommunityOnboarding";
                            }
                            C18960nH.A02(cls2, strA0Z);
                            intentA035 = AbstractC76803hP.A03();
                            str11 = "intent_handler_delegate_method";
                            str12 = "openCommunitiesList";
                        } else if (queryParameter != null) {
                            intentA0E = AbstractC76803hP.A03();
                            str4 = "intent_handler_delegate_method";
                            str5 = "editContextualProfile";
                        } else {
                            cls2 = CommunityTabIntentHandler.class;
                            strA0Z = "Community id cannot be null for editing contextual profile";
                            C18960nH.A02(cls2, strA0Z);
                            intentA035 = AbstractC76803hP.A03();
                            str11 = "intent_handler_delegate_method";
                            str12 = "openCommunitiesList";
                        }
                        intentA035.putExtra(str11, str12);
                        return intentA035;
                    }
                    intentA0E = AbstractC76803hP.A03();
                    str4 = "intent_handler_delegate_method";
                    str5 = "openCommunityChannelList";
                    intentA0E.putExtra(str4, str5);
                    intentA0E.putExtra("intent_handler_delegate_arg1", queryParameter31);
                    strA00 = "intent_handler_delegate_arg2";
                    intentA0E.putExtra(strA00, queryParameter);
                    return intentA0E;
                }
                return null;
            case -802755903:
                if (str.equals("com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler")) {
                    C273418w.A0G(c3v0.A1U);
                    Intent intentA0E3 = C18N.A0E(context, MontageComposerActivity.class);
                    intentA0E3.setFlags(67108864);
                    intentA0E3.putExtra("fragment_params", AbstractC08260Ek.A00(intent.getParcelableExtra("fragment_params")));
                    return intentA0E3;
                }
                return null;
            case -741417280:
                if (str.equals("com.facebook.stickers.store.StickerStoreIntentHandler")) {
                    C273418w.A0G(c3v0.A2q);
                    Intent intentA0E4 = C18N.A0E(context, StickerStoreActivity.class);
                    Uri data9 = intent.getData();
                    Preconditions.checkNotNull(data9);
                    List<String> pathSegments = data9.getPathSegments();
                    if (!pathSegments.isEmpty()) {
                        intentA0E4.putExtra("stickerId", (String) C18N.A0p(pathSegments));
                        if (pathSegments.size() > 1 && "auto".equals(pathSegments.get(1))) {
                            intentA0E4.putExtra(AbstractC44809L6o.A00(158), true);
                        }
                    }
                    intentA0E4.putExtra(AbstractC93724aA.A00(204), EnumC147146tj.A06);
                    return intentA0E4;
                }
                return null;
            case -722032086:
                if (str.equals("com.facebook.messaging.communitymessaging.intent.CommunityCreationIntentHandler")) {
                    Uri uriA0p5 = A0p(intent, c3v0.A0b);
                    String queryParameter42 = uriA0p5 != null ? uriA0p5.getQueryParameter("upgraded_from_group_thread_id") : null;
                    Uri data10 = intent.getData();
                    String queryParameter43 = data10 != null ? data10.getQueryParameter("community_creation_entrypoint") : null;
                    Uri data11 = intent.getData();
                    queryParameter4 = data11 != null ? data11.getQueryParameter("community_id") : null;
                    intentA032 = AbstractC76803hP.A03();
                    A0x(intentA032, "createCommunity", queryParameter42, queryParameter43);
                    str14 = "intent_handler_delegate_arg3";
                    intentA032.putExtra(str14, queryParameter4);
                    return intentA032;
                }
                return null;
            case -573082007:
                if (str.equals("com.facebook.messaging.communitymessaging.intent.CommunitySubThreadIntentHandler")) {
                    return ((CommunitySubThreadIntentHandler) C273418w.A0D(c3v0.A0d)).A00(intent);
                }
                return null;
            case -534184219:
                if (str.equals("com.facebook.messaging.sharing.ThirdPartyShareIntentHandler")) {
                    return ((ThirdPartyShareIntentHandler) C273418w.A0D(c3v0.A26)).A01.A00(intent);
                }
                return null;
            case -511549308:
                if (str.equals("com.facebook.messaging.fxcal.transferyourinformation.TYIRedirectUrlHandler")) {
                    C273418w.A0G(c3v0.A14);
                    Intent intentA0E5 = C18N.A0E(context, TYIRedirectActivity.class);
                    intentA0E5.setData(intent.getData());
                    return intentA0E5;
                }
                return null;
            case -498456430:
                if (!str.equals("com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler") || (uriA0p = A0p(intent, c3v0.A2S)) == null) {
                    return null;
                }
                String queryParameter44 = uriA0p.getQueryParameter("page_id");
                String strA003 = AbstractC93724aA.A00(198);
                String queryParameter45 = uriA0p.getQueryParameter(strA003);
                String queryParameter46 = uriA0p.getQueryParameter("referral_component");
                if (queryParameter44 == null || queryParameter45 == null || queryParameter46 == null) {
                    return null;
                }
                C44827L7j c44827L7jA062 = AbstractC76803hP.A06();
                N3I n3iA072 = AbstractC76803hP.A07("com.bloks.www.lbo.bo.interest_form", "page_id", queryParameter44);
                n3iA072.A02(strA003, queryParameter45);
                n3iA072.A02("referral_component", queryParameter46);
                n3iA072.A02("session_id", C18O.A0e());
                A0u(context, c44827L7jA062, n3iA072);
                return null;
            case -486398757:
                if (str.equals("com.facebook.messaging.aibot.aiplugins.search.intent.AISearchSourceBottomSheetIntentHandler")) {
                    return C18N.A0E(context, AISearchSourceBottomSheetActivity.class).setData(A0p(intent, c3v0.A05));
                }
                return null;
            case -347216272:
                if (str.equals("com.facebook.messaging.accountrecovery.deeplink.PushToSessionDeepLink")) {
                    C273418w.A0G(c3v0.A02);
                    Uri data12 = intent.getData();
                    if (data12 == null) {
                        return null;
                    }
                    Object queryParameter47 = data12.getQueryParameter("notif_logged_out_app_id");
                    if (queryParameter47 == null) {
                        queryParameter47 = 0;
                    }
                    String queryParameter48 = data12.getQueryParameter("notif_logged_out_interface");
                    if (queryParameter48 == null || (queryParameter5 = data12.getQueryParameter("notif_medium")) == null) {
                        return null;
                    }
                    N3I n3i2 = new N3I("com.bloks.www.bloks.account.recovery.otp.screen");
                    n3i2.A02("notif_logged_out_app_id", queryParameter47.toString());
                    n3i2.A02("notif_logged_out_interface", queryParameter48);
                    n3i2.A02("notif_medium", queryParameter5);
                    A0u(context, AbstractC76803hP.A06(), n3i2);
                    return null;
                }
                return null;
            case -304033566:
                if (str.equals("com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerDeeplinkHandler")) {
                    Uri uriA0p6 = A0p(intent, c3v0.A04);
                    String queryParameter49 = uriA0p6 != null ? uriA0p6.getQueryParameter("entrypoint") : null;
                    Intent intentA0E6 = C18N.A0E(context, MessengerAccountThemePickerLauncherActivity.class);
                    intentA0E6.putExtra(AbstractC22351AkC.A00(58), queryParameter49);
                    return intentA0E6;
                }
                return null;
            case -276992004:
                if (str.equals("com.facebook.messaging.threads.intents.intentskt.SavedReplyIntentHandler")) {
                    C273418w.A0G(c3v0.A2W);
                    AbstractC272018e.A05(100695);
                    C34389GLm.A01(context, fbUserSession, null, null, null);
                    return null;
                }
                return null;
            case -131778731:
                if (str.equals("com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsAppSelectionDeepLinkHandler")) {
                    Intent intentA0o2 = A0o(c3v0.A0n);
                    intentA0o2.putExtra("intent_handler_delegate_method", "openDMAInteropAppSelection");
                    return intentA0o2;
                }
                return null;
            case -112406555:
                if (str.equals("com.facebook.messaging.threadlist.pin.nux.PinThreadNuxIntentHandler")) {
                    C273418w.A0G(c3v0.A2D);
                    return C18N.A0E(context, PinNuxBottomSheetActivity.class);
                }
                return null;
            case -81974124:
                if (str.equals("com.facebook.messaging.business.ads.orderhistory.intents.InboxOrderHistoryDeeplinkIntentHandler")) {
                    C273418w.A0G(c3v0.A0K);
                    return C18N.A0E(context, InboxOrderHistorySettingActivity.class);
                }
                return null;
            case 614136887:
                if (str.equals("com.facebook.messaging.business.messengerextensions.MessengerExtensionsIntentHandler")) {
                    MessengerExtensionsIntentHandler messengerExtensionsIntentHandler = (MessengerExtensionsIntentHandler) C273418w.A0D(c3v0.A0R);
                    if (intent.getData() != null) {
                        Uri data13 = intent.getData();
                        if (data13 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (FiH.A00(data13)) {
                            C32156Ezz c32156Ezz = messengerExtensionsIntentHandler.A01;
                            Uri data14 = intent.getData();
                            if (data14 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c32156Ezz.A03(context, data14, fbUserSession, new CallToActionContextParams(new GJL()), null);
                        }
                    }
                }
                return null;
            case 680048454:
                if (str.equals("com.facebook.payments.p2p.messenger.opg.P2pOpgUniversalLinkHandler")) {
                    C273418w.A0G(c3v0.A2i);
                    try {
                        Uri data15 = intent.getData();
                        if (data15 != null) {
                            String queryParameter50 = data15.getQueryParameter("code");
                            String queryParameter51 = data15.getQueryParameter("state");
                            if (AbstractC12100Xa.A15(AbstractC16250gj.A1H("paypal", "venmo"), data15.getLastPathSegment()) && queryParameter50 != null && queryParameter50.length() != 0 && queryParameter51 != null && queryParameter51.length() != 0) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                linkedHashMapA10.put("code", queryParameter50);
                                linkedHashMapA10.put("state", queryParameter51);
                                String strBGH = ((FbSharedPreferences) C272118f.A01(65663)).BGH(((C29071Hm) C1C7.A02(null, fbUserSession, 131496)).A00("p2p_opg_recipient_id"));
                                if (strBGH != null && strBGH.length() != 0) {
                                    linkedHashMapA10.put("recipient_id", strBGH);
                                }
                                String strBGH2 = ((FbSharedPreferences) C272118f.A01(65663)).BGH(((C29071Hm) C1C7.A02(null, fbUserSession, 131496)).A00("p2p_opg_pkce_verifier"));
                                if (strBGH2 != null && strBGH2.length() != 0) {
                                    linkedHashMapA10.put("pkce_verifier", strBGH2);
                                }
                                linkedHashMapA10.put("completion_url", data15.toString());
                                try {
                                    LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    BitSet bitSet = new BitSet(1);
                                    mapA0w.put("action_type", "p2p_opg_account_logged_in");
                                    bitSet.set(0);
                                    if (!linkedHashMapA10.isEmpty()) {
                                        mapA0w.put("extra_data", linkedHashMapA10);
                                    }
                                    OXG oxg = new OXG() { // from class: X.4XI
                                        @Override // p000X.OXG
                                        public void onFailure(Throwable th) {
                                        }

                                        @Override // p000X.OXG
                                        public void onSuccess() {
                                        }
                                    };
                                    if (bitSet.nextClearBit(0) < 1) {
                                        throw AnonymousClass001.A0P("Missing Required Props");
                                    }
                                    C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00("com.bloks.www.payments.person_to_merchant.async_controller");
                                    c46941MXfA00.A03 = C3K5.A01(mapA0w);
                                    c46941MXfA00.A02 = mapA0w2;
                                    c46941MXfA00.A00 = oxg;
                                    c46941MXfA00.A00(context, lAoA00);
                                    return null;
                                } catch (Exception unused3) {
                                }
                            }
                        }
                        return null;
                    } catch (Exception unused4) {
                        return null;
                    }
                }
                return null;
            case 738162441:
                if (str.equals("com.facebook.zero.messenger.internal.deeplink.ZeroIntentHandler")) {
                    Uri uriA0p7 = A0p(intent, c3v0.A2r);
                    intentA032 = null;
                    String string2 = uriA0p7 != null ? uriA0p7.toString() : null;
                    if (!(string2 == null ? false : string2.equals("fb-messenger-secure://zero/settings"))) {
                        String string3 = uriA0p7 != null ? uriA0p7.toString() : null;
                        cls3 = string3 == null ? false : string3.equals("fb-messenger-secure://zero/e2e") ? ZeroE2ETestActivity.class : ZeroInternSettingsActivity.class;
                        return intentA032;
                    }
                    return C18N.A0E(context, cls3);
                }
                return null;
            case 806637385:
                if (str.equals("com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler")) {
                    Uri uriA0p8 = A0p(intent, c3v0.A1z);
                    if (uriA0p8 == null) {
                        cls4 = CommunityMessagingJoinCommunityIntentHandler.class;
                        str15 = "Incoming intent has no data";
                    } else {
                        String queryParameter52 = uriA0p8.getQueryParameter("group_id");
                        String queryParameter53 = uriA0p8.getQueryParameter("community_id");
                        if (queryParameter52 != null && queryParameter53 != null) {
                            String queryParameter54 = uriA0p8.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                            String queryParameter55 = uriA0p8.getQueryParameter("community_channel_invite_entrypoint");
                            Integer numA0e3 = queryParameter55 != null ? AbstractC18180ln.A0e(queryParameter55) : null;
                            String queryParameter56 = uriA0p8.getQueryParameter("community_channel_invite_logging_entrypoint");
                            intent.putExtra("group_id", queryParameter52);
                            intent.putExtra("community_id", queryParameter53);
                            intent.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter54);
                            intent.putExtra("community_messaging_join_community", true);
                            CommunityMessagingJoinFlowEntrypoint[] communityMessagingJoinFlowEntrypointArrValues = CommunityMessagingJoinFlowEntrypoint.values();
                            int length = communityMessagingJoinFlowEntrypointArrValues.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                    CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = communityMessagingJoinFlowEntrypointArrValues[i3];
                                    int i4 = communityMessagingJoinFlowEntrypoint.value;
                                    if (numA0e3 == null || i4 != numA0e3.intValue()) {
                                        i3++;
                                    } else {
                                        i2 = communityMessagingJoinFlowEntrypoint.value;
                                    }
                                } else {
                                    i2 = -1;
                                }
                            }
                            intent.putExtra("community_channel_invite_entrypoint", i2);
                            intent.putExtra("community_channel_invite_logging_entrypoint", queryParameter56);
                            intentA035 = AbstractC76803hP.A03();
                            str11 = "intent_handler_delegate_method";
                            str12 = "handleCommunityMessagingJoinCommunity";
                            intentA035.putExtra(str11, str12);
                            return intentA035;
                        }
                        cls4 = CommunityMessagingJoinCommunityIntentHandler.class;
                        str15 = "Incoming intent has no groupId or communityId";
                    }
                    C18960nH.A02(cls4, str15);
                    return null;
                }
                return null;
            case 823815470:
                if (str.equals("com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsSecondNuxIntentHandler")) {
                    C273418w.A0G(c3v0.A2c);
                    A0u(context, AbstractC76803hP.A06(), new N3I("com.bloks.www.messenger.youth_defaults_second_nux"));
                    return null;
                }
                return null;
            case 841546960:
                if (str.equals("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsIntentHandler")) {
                    C273418w.A0G(c3v0.A2Z);
                    return C18N.A0E(context, MessageRequestsActivity.class);
                }
                return null;
            case 842574269:
                if (str.equals("com.facebook.messaging.omnipicker.ThirdPartyComposeIntentHandler")) {
                    C273418w.A0G(c3v0.A1o);
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putBoolean("EXTRA_OPEN_OMNI_PICKER", true);
                    Intent intentA039 = AbstractC76803hP.A03();
                    A0y(bundleA0G2);
                    bundleA0G2.putInt("intent_handler_delegate_arg1", 0);
                    intentA039.putExtras(bundleA0G2);
                    return intentA039;
                }
                return null;
            case 886727481:
                if (str.equals("com.facebook.payments.p2p.messenger.common.intents.ThirdPartyPaymentAuthorityIntentHandler")) {
                    C273418w.A0G(c3v0.A2h);
                    return null;
                }
                return null;
            case 920408859:
                if (str.equals("com.facebook.messaging.groups.tab.GroupsTabIntentHandler")) {
                    Intent intentA0o3 = A0o(c3v0.A17);
                    Bundle bundleA0G3 = C18N.A0G();
                    Uri data16 = intent.getData();
                    if (data16 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    bundleA0G3.putString("EXTRA_FOCUS_TAB_ENTRY_POINT", data16.getQueryParameter("entry_point"));
                    bundleA0G3.putString("intent_handler_delegate_method", "openHomeTab");
                    AbstractC83903v8.A00(intentA0o3, C0RG.A0C, "intent_handler_delegate_arg1");
                    intentA0o3.putExtras(bundleA0G3);
                    return intentA0o3;
                }
                return null;
            case 1020078720:
                if (str.equals("com.facebook.messaging.bubbles.intent.BubblesAppNotificationSettingsIntentHandler")) {
                    return ((BubblesAppNotificationSettingsIntentHandler) C273418w.A0D(c3v0.A0H)).A00(context);
                }
                return null;
            case 1097141594:
                if (str.equals("com.facebook.messaging.dma.intenthandler.MsplitSecureWebviewLauncher")) {
                    Uri uriA0p9 = A0p(intent, c3v0.A0q);
                    String strA004 = AbstractC44809L6o.A00(55);
                    if (uriA0p9 == null || (queryParameter6 = uriA0p9.getQueryParameter(strA004)) == null) {
                        queryParameter6 = "https://m.facebook.com/msplit/export-contact-starter";
                    }
                    String strA005 = AbstractC44809L6o.A00(160);
                    if (uriA0p9 == null || (queryParameter7 = uriA0p9.getQueryParameter(strA005)) == null) {
                        queryParameter7 = "https://m.facebook.com/msplit/close-webview";
                    }
                    Intent intentA0310 = AbstractC76803hP.A03();
                    intentA0310.putExtra(strA004, queryParameter6);
                    intentA0310.putExtra(strA005, queryParameter7);
                    intentA0310.putExtra("entrypoint", "QP");
                    intentA0310.setClass(context, MsplitContactExportWebviewLauncher.class);
                    intentA0310.setFlags(268435456);
                    return intentA0310;
                }
                return null;
            case 1548527413:
                if (str.equals("com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler")) {
                    C273418w.A0G(c3v0.A0M);
                    String stringExtra7 = intent.getStringExtra(ECE.A00(367));
                    String stringExtra8 = intent.getStringExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_PAGE_ID");
                    String stringExtra9 = intent.getStringExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_CALL_ID");
                    C34685Gdd c34685Gdd = (C34685Gdd) AbstractC272018e.A07(context, 100706);
                    Integer num = C0RG.A01;
                    c34685Gdd.A07(context, num, stringExtra8, stringExtra9, stringExtra7);
                    PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("PageIncomingCallNotificationConstNOTIFICATION_PENDING_INTENT");
                    if (stringExtra7 == null) {
                        return null;
                    }
                    switch (stringExtra7.hashCode()) {
                        case -2034635050:
                            if (!stringExtra7.equals("DECLINE")) {
                                return null;
                            }
                            ((C187478rr) AbstractC272018e.A07(context, 69058)).A02(stringExtra8, C0RG.A0C, stringExtra9);
                            if (pendingIntent == null) {
                                return null;
                            }
                            try {
                                pendingIntent.send();
                                return null;
                            } catch (PendingIntent.CanceledException unused5) {
                                return null;
                            }
                        case -1382453013:
                            if (!stringExtra7.equals("NOTIFICATION")) {
                                return null;
                            }
                            A0t(pendingIntent, context, intent, fbUserSession, (GDO) AbstractC272018e.A07(context, 100494));
                            c187478rr = (C187478rr) AbstractC272018e.A07(context, 69058);
                            num = C0RG.A00;
                            c187478rr.A02(stringExtra8, num, stringExtra9);
                            return null;
                        case 1446968861:
                            str16 = "START_RTC_ENGINE";
                            if (!stringExtra7.equals(str16)) {
                                return null;
                            }
                            if (pendingIntent == null) {
                            }
                            break;
                        case 1924835592:
                            if (!stringExtra7.equals("ACCEPT")) {
                                return null;
                            }
                            A0t(pendingIntent, context, intent, fbUserSession, (GDO) AbstractC272018e.A07(context, 100494));
                            c187478rr = (C187478rr) AbstractC272018e.A07(context, 69058);
                            c187478rr.A02(stringExtra8, num, stringExtra9);
                            return null;
                        case 2012838315:
                            str16 = "DELETE";
                            if (!stringExtra7.equals(str16)) {
                            }
                            if (pendingIntent == null) {
                            }
                            break;
                        default:
                            return null;
                    }
                }
                return null;
            case 1762741777:
                if (str.equals("com.facebook.messaging.aibot.links.AiGroupActivityIntentHandler")) {
                    Uri uriA0p10 = A0p(intent, c3v0.A09);
                    intentA032 = null;
                    intentA032 = null;
                    if (uriA0p10 != null) {
                        boolean z9 = false;
                        String str25 = uriA0p10.getPathSegments().get(0);
                        C24750yX.A0C(str25);
                        Long lA0g = AbstractC18180ln.A0g(str25);
                        if (lA0g != null) {
                            long jLongValue = lA0g.longValue();
                            String queryParameter57 = uriA0p10.getQueryParameter("name");
                            String strDecode = queryParameter57 != null ? URLDecoder.decode(queryParameter57, "UTF-8") : null;
                            String queryParameter58 = uriA0p10.getQueryParameter("bot_ids");
                            if (queryParameter58 == null) {
                                queryParameter58 = "";
                            }
                            List listA0w = C18O.A0w(queryParameter58, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator it = listA0w.iterator();
                            while (it.hasNext()) {
                                Long lA0g2 = AbstractC18180ln.A0g(AnonymousClass001.A0h(it));
                                if (lA0g2 != null) {
                                    arrayListA0t.add(lA0g2);
                                }
                            }
                            long[] jArrA19 = AbstractC12100Xa.A19(arrayListA0t);
                            String queryParameter59 = uriA0p10.getQueryParameter("is_rpg");
                            if (queryParameter59 != null && (numA0e2 = AbstractC18180ln.A0e(queryParameter59)) != null && numA0e2.intValue() == 1) {
                                z9 = true;
                            }
                            bundleA0G = C18N.A0G();
                            bundleA0G.putString("intent_handler_delegate_method", "openAiGroupActivity");
                            bundleA0G.putLong("intent_handler_delegate_arg1", jLongValue);
                            long jA01 = AbstractC76803hP.A01(fbUserSession);
                            int length2 = jArrA19.length;
                            long[] jArrCopyOf = Arrays.copyOf(jArrA19, length2 + 1);
                            jArrCopyOf[length2] = jA01;
                            bundleA0G.putLongArray("intent_handler_delegate_arg2", jArrCopyOf);
                            bundleA0G.putString("intent_handler_delegate_arg3", strDecode);
                            bundleA0G.putBoolean("intent_handler_delegate_arg4", z9);
                            intentA0o = AbstractC76803hP.A03();
                            intentA0o.putExtras(bundleA0G);
                            return intentA0o;
                        }
                    }
                    return intentA032;
                }
                return null;
            case 1871898296:
                if (str.equals("com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler")) {
                    AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler = (AddFriendInSmallGroupRequestIntentHandler) C273418w.A0D(c3v0.A0w);
                    C273418w.A0G(addFriendInSmallGroupRequestIntentHandler.A01);
                    intentA032 = null;
                    intentA032 = null;
                    intentA032 = null;
                    intentA032 = null;
                    if (C18N.A1X(C1CO.A08(), 36323148307714006L) && (data = intent.getData()) != null && (lA0s = A0s(data)) != null) {
                        long jLongValue2 = lA0s.longValue();
                        Long lA0r = A0r(data);
                        String queryParameter60 = data.getQueryParameter("how_found");
                        addFriendInSmallGroupRequestIntentHandler.A00 = (queryParameter60 == null || (numA0e = AbstractC18180ln.A0e(queryParameter60)) == null) ? 2 : numA0e.intValue();
                        long jA012 = AbstractC76803hP.A01(fbUserSession);
                        if (lA0r == null || lA0r.longValue() != jA012) {
                            C18960nH.A0G("AddFriendInSmallGroupRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
                            return null;
                        }
                        AbstractC272018e.A05(82507);
                        DAB.A03(fbUserSession, new KEI(0, jLongValue2, context, fbUserSession, addFriendInSmallGroupRequestIntentHandler), addFriendInSmallGroupRequestIntentHandler.A00, jLongValue2);
                    }
                    return intentA032;
                }
                return null;
            case 2003017232:
                if (!str.equals("com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowDeeplinkHandler") || (uriA0p2 = A0p(intent, c3v0.A2k)) == null) {
                    return null;
                }
                String queryParameter61 = uriA0p2.getQueryParameter("flow_name");
                String queryParameter62 = uriA0p2.getQueryParameter("app_id");
                String queryParameter63 = uriA0p2.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                String queryParameter64 = uriA0p2.getQueryParameter("extra_params");
                String queryParameter65 = uriA0p2.getQueryParameter("device_id");
                final String queryParameter66 = uriA0p2.getQueryParameter("trigger_key");
                if (queryParameter66 == null) {
                    if (queryParameter61 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC47337MgP.A00(context, null, null, queryParameter61, queryParameter63, queryParameter65, queryParameter62, queryParameter64);
                    return null;
                }
                final C4UW c4uw = (C4UW) C1C7.A02(null, fbUserSession, 131710);
                synchronized (c4uw) {
                    HashSet hashSet = c4uw.A01;
                    if (hashSet.contains(queryParameter66)) {
                        z = false;
                    } else {
                        hashSet.add(queryParameter66);
                        z = true;
                    }
                }
                if (!z) {
                    return null;
                }
                C47829Mow c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
                if (queryParameter61 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC47337MgP.A00(context, new AbstractC27805D5f() { // from class: X.4Qc
                    @Override // p000X.AbstractC27805D5f
                    public void A02() {
                        c4uw.A00(queryParameter66);
                    }

                    @Override // p000X.AbstractC27805D5f
                    public void A03() {
                        c4uw.A00(queryParameter66);
                    }

                    @Override // p000X.AbstractC27805D5f
                    public void A04() {
                        c4uw.A00(queryParameter66);
                    }

                    @Override // p000X.AbstractC27805D5f
                    public void A05() {
                        c4uw.A00(queryParameter66);
                    }

                    @Override // p000X.AbstractC27805D5f
                    public void A06() {
                        c4uw.A00(queryParameter66);
                    }
                }, c47829Mow, queryParameter61, queryParameter63, queryParameter65, queryParameter62, queryParameter64);
                return null;
            case 2056779445:
                if (str.equals("com.facebook.messaging.nativepagereply.accountswitch.appredirect.UserThreadWithAccountSwitchIntentHandler")) {
                    UserThreadWithAccountSwitchIntentHandler userThreadWithAccountSwitchIntentHandler = (UserThreadWithAccountSwitchIntentHandler) C273418w.A0D(c3v0.A1c);
                    Uri data17 = intent.getData();
                    if (data17 == null) {
                        return null;
                    }
                    String queryParameter67 = data17.getQueryParameter(AnonymousClass000.A00(194));
                    String queryParameter68 = data17.getQueryParameter("page_id");
                    String queryParameter69 = data17.getQueryParameter("account_switch_redirect_source");
                    if (queryParameter67 != null) {
                        if (C18P.A1Q(98344)) {
                            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
                            if (viewerContext != null) {
                                str17 = viewerContext.mUserId;
                                if (Objects.equal(str17, queryParameter67)) {
                                    if (!((C2AO) userThreadWithAccountSwitchIntentHandler.A03.get()).A09()) {
                                        return ((C34155G9s) userThreadWithAccountSwitchIntentHandler.A02.get()).A00();
                                    }
                                    String queryParameter70 = data17.getQueryParameter("sender_id");
                                    String queryParameter71 = data17.getQueryParameter("page_name");
                                    if (((queryParameter69 == null || !queryParameter69.equals("fblite_profile_plus_inbox_entry")) && AbstractC29281Ij.A0A(queryParameter70)) || AbstractC29281Ij.A0A(queryParameter68)) {
                                        return null;
                                    }
                                    ((GKI) userThreadWithAccountSwitchIntentHandler.A00.get()).A01(context, null, fbUserSession, null, null, queryParameter68, queryParameter70, queryParameter71, queryParameter69, false);
                                    return null;
                                }
                            }
                        } else {
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                            str17 = fbUserSessionImpl.A00;
                            if (!fbUserSessionImpl.A04) {
                                if (Objects.equal(str17, queryParameter67)) {
                                }
                            }
                        }
                    }
                    userThreadWithAccountSwitchIntentHandler.A01.get();
                    String str26 = queryParameter67;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_app_redirect_account_mismatch_impression");
                    if (c62112rgA0A.isSampled() && queryParameter69 != null) {
                        c62112rgA0A.A7f("event_location", AbstractC93724aA.A00(31));
                        C4OX c4ox = new C4OX();
                        c4ox.A07(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter69);
                        if (queryParameter67 == null) {
                            str26 = "";
                        }
                        c4ox.A07("target_user_id", str26);
                        if (queryParameter68 == null) {
                            queryParameter68 = "";
                        }
                        c4ox.A07(ECE.A00(712), queryParameter68);
                        c62112rgA0A.A7h(c4ox, "event_data");
                        c62112rgA0A.A6X("page_id", null);
                        c62112rgA0A.A7f("referrer", null);
                        c62112rgA0A.Beo();
                    }
                    Intent intentA00 = ((C34155G9s) userThreadWithAccountSwitchIntentHandler.A02.get()).A00();
                    intentA00.putExtra("EXTRA_SHOW_ACCOUNT_MISMATCH_DIALOG", true);
                    intentA00.putExtra("switch_accounts_text", context.getString(2132018604));
                    intentA00.putExtra("extra_account_switch_target_uid", queryParameter67);
                    intentA00.putExtra("extra_account_switch_redirect_source", queryParameter69);
                    return intentA00;
                }
                return null;
            case 2136077174:
                if (!str.equals("com.facebook.messaging.aibot.links.MessengerSilverstoneDeeplinkHandler") || (uriA0p3 = A0p(intent, c3v0.A0A)) == null) {
                    return null;
                }
                C48735NOn.A00.A04(context, uriA0p3);
                return null;
            case 2141044579:
                if (str.equals("com.facebook.payments.p2m.intents.P2mIntentHandler")) {
                    P2mIntentHandler p2mIntentHandler = (P2mIntentHandler) C273418w.A0D(c3v0.A2f);
                    Uri data18 = intent.getData();
                    if (data18 == null) {
                        return null;
                    }
                    if (p2mIntentHandler.A06.A01(data18)) {
                        intentA0E2 = C18N.A0E(context, AttachReceiptIntentHandlerActivity.class);
                        A0v(intentA0E2, data18, "product_type");
                        A0v(intentA0E2, data18, "invoice_id");
                        str21 = "page_id";
                    } else {
                        if (!p2mIntentHandler.A07.A01(data18)) {
                            if (p2mIntentHandler.A05.A01(data18)) {
                                str18 = TraceFieldType.ContentType;
                                queryParameter9 = data18.getQueryParameter(TraceFieldType.ContentType);
                                str19 = "target_id";
                                queryParameter10 = data18.getQueryParameter("target_id");
                                strA002 = ECE.A00(55);
                                queryParameter11 = data18.getQueryParameter(strA002);
                                str20 = "extra_data";
                                queryParameter12 = data18.getQueryParameter("extra_data");
                                cls5 = P2mInformationalBottomSheetActivity.class;
                            } else {
                                if (p2mIntentHandler.A00.A01(data18)) {
                                    C53395QFk c53395QFk = (C53395QFk) AbstractC272018e.A05(148221);
                                    String queryParameter72 = data18.getQueryParameter(AnonymousClass000.A00(288));
                                    String queryParameter73 = data18.getQueryParameter("app_switch_url");
                                    String queryParameter74 = data18.getQueryParameter("app_install_android_url");
                                    boolean z10 = false;
                                    if (queryParameter72 != null) {
                                        try {
                                            context.getPackageManager().getPackageInfo(queryParameter72, 0);
                                            z10 = true;
                                        } catch (PackageManager.NameNotFoundException unused6) {
                                        }
                                    }
                                    if (z10) {
                                        intent2 = new Intent("android.intent.action.VIEW");
                                        intent2.setData(queryParameter73 != null ? C0C4.A04(queryParameter73) : null);
                                        intent2.setPackage(queryParameter72);
                                        c10eA0A = C09a.A00().A0A();
                                    } else {
                                        C0M4 c0m4 = c53395QFk.A00.A00;
                                        if (((C111455Kn) c0m4.get()).A08() && ((C111455Kn) c0m4.get()).A09() && queryParameter72 != null) {
                                            ((C111455Kn) c0m4.get()).A06(context, queryParameter72);
                                            return null;
                                        }
                                        intent2 = new Intent("android.intent.action.VIEW", queryParameter74 != null ? C0C4.A04(queryParameter74) : null);
                                        c10eA0A = C09a.A00().A06();
                                    }
                                    c10eA0A.A0B(context, intent2);
                                    return null;
                                }
                                if (!p2mIntentHandler.A01.A01(data18)) {
                                    boolean zA01 = p2mIntentHandler.A02.A01(data18);
                                    String strA006 = AbstractC93724aA.A00(433);
                                    if (zA01) {
                                        String queryParameter75 = data18.getQueryParameter(strA006);
                                        if (queryParameter75 == null) {
                                            throw AnonymousClass001.A0P("order_id must not be null");
                                        }
                                        String queryParameter76 = data18.getQueryParameter(AbstractC44809L6o.A00(68));
                                        if (queryParameter76 == null) {
                                            throw AnonymousClass001.A0P("receiver_id must not be null");
                                        }
                                        C95914eP.A06().A00(context, queryParameter75, queryParameter76);
                                        return null;
                                    }
                                    if (p2mIntentHandler.A03.A01(data18)) {
                                        queryParameter8 = data18.getQueryParameter(strA006);
                                        n3iA07 = new N3I(AbstractC165597oP.A00(154));
                                        if (queryParameter8 == null || queryParameter8.length() == 0) {
                                            return null;
                                        }
                                    } else {
                                        if (!p2mIntentHandler.A04.A01(data18)) {
                                            return null;
                                        }
                                        String strA007 = C18M.A00(234);
                                        String queryParameter77 = data18.getQueryParameter(strA007);
                                        String queryParameter78 = data18.getQueryParameter("entry_point");
                                        String queryParameter79 = data18.getQueryParameter("confirmation_context");
                                        n3iA07 = AbstractC76803hP.A07("com.bloks.www.p2p.payment.composer", strA007, queryParameter77);
                                        n3iA07.A02("entry_point", queryParameter78);
                                        n3iA07.A02("confirmation_context", queryParameter79);
                                        strA006 = "prefill_amount";
                                        queryParameter8 = "0.0";
                                    }
                                    n3iA07.A02(strA006, queryParameter8);
                                    A0u(context, AbstractC76803hP.A06(), n3iA07);
                                    return null;
                                }
                                str18 = "action_type";
                                queryParameter9 = data18.getQueryParameter("action_type");
                                str19 = "target_id";
                                queryParameter10 = data18.getQueryParameter("target_id");
                                strA002 = "entry_point";
                                queryParameter11 = data18.getQueryParameter("entry_point");
                                str20 = "extra_data";
                                queryParameter12 = data18.getQueryParameter("extra_data");
                                cls5 = AsyncControllerFragmentActivity.class;
                            }
                            Intent flags = C18N.A0E(context, cls5).putExtra(str18, queryParameter9).putExtra(str19, queryParameter10).putExtra(strA002, queryParameter11).putExtra(str20, queryParameter12).setFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
                            C24750yX.A0C(flags);
                            return flags;
                        }
                        intentA0E2 = C18N.A0E(context, AttachReceiptActivity.class);
                        A0v(intentA0E2, data18, "product_type");
                        A0v(intentA0E2, data18, "invoice_id");
                        A0v(intentA0E2, data18, "page_id");
                        str21 = "entry_point";
                    }
                    A0v(intentA0E2, data18, str21);
                    return intentA0E2;
                }
                return null;
            default:
                return null;
        }
    }

    public static Intent A08(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str, int i) {
        switch (i) {
            case -2122769646:
                return A01(context, intent, fbUserSession, c3v0, str);
            case -2102122576:
                return A0d(intent, c3v0, str);
            case -2064130008:
                return A0Y(intent, fbUserSession, c3v0, context, str);
            case -2045038988:
                return A0E(context, intent, c3v0, str);
            case -2030179016:
                return A0K(context, intent, c3v0, str);
            case -1806983320:
                return A0X(intent, fbUserSession, c3v0, context, str);
            case -1712446850:
                return A0L(context, intent, c3v0, str);
            case -1603048476:
                return A0Z(intent, fbUserSession, c3v0, str);
            case -1478295700:
                return A03(context, intent, fbUserSession, c3v0, str);
            case -1400118589:
                return A0H(context, intent, c3v0, str);
            case -1361424042:
                return A04(context, intent, fbUserSession, c3v0, str);
            case -1259316469:
                return A0W(intent, fbUserSession, c3v0, context, str);
            case -1176408929:
                return A0N(context, intent, c3v0, str);
            case -1155478231:
                return A0g(intent, c3v0, str);
            case -704351218:
                return A0B(context, intent, c3v0, fbUserSession, str);
            case -645137457:
                return A0F(context, intent, c3v0, str);
            case -617880101:
                return A05(context, intent, fbUserSession, c3v0, str);
            case -593928557:
                return A0S(context, c3v0, str);
            case -387598167:
                return A0R(context, c3v0, str);
            case -346075844:
                return A0h(intent, c3v0, str);
            case -163966505:
                return A0j(intent, c3v0, str);
            case -51666563:
                return A0I(context, intent, c3v0, str);
            case 54453769:
                return A0U(context, c3v0, str);
            case 76845825:
                return A0M(context, intent, c3v0, str);
            case 125115297:
                return A0c(intent, c3v0, fbUserSession, str);
            case 166058145:
                return A0m(intent, c3v0, str);
            case 304576840:
                return A0l(intent, c3v0, str);
            case 333200061:
                return A0f(intent, c3v0, str);
            case 354686349:
                return A0D(context, intent, c3v0, str);
            case 390676435:
                return A0k(intent, c3v0, str);
            case 473699616:
                return A0G(context, intent, c3v0, str);
            case 476098727:
                return A0P(context, intent, c3v0, str);
            case 625816018:
                return A0a(intent, fbUserSession, c3v0, str);
            case 634831415:
                return A0i(intent, c3v0, str);
            case 676646837:
                return A0O(context, intent, c3v0, str);
            case 721716070:
                return A02(context, intent, fbUserSession, c3v0, str);
            case 789847411:
                return A0J(context, intent, c3v0, str);
            case 829910516:
                return A0C(context, intent, c3v0, fbUserSession, str);
            case 879051133:
                return A0T(context, c3v0, str);
            case 1343999614:
                return A0A(context, intent, c3v0, fbUserSession, str);
            case 1554910711:
                return A0b(intent, c3v0, fbUserSession, str);
            case 1738652867:
                return A0Q(context, fbUserSession, c3v0, str);
            case 1830966226:
                return A0e(intent, c3v0, str);
            default:
                return A06(context, intent, fbUserSession, c3v0, str, i);
        }
    }

    public static Intent A09(Context context, Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str, int i) throws NumberFormatException {
        Intent intentA0o;
        String str2;
        String str3;
        Intent intentA0o2;
        Bundle bundleA0G;
        Uri uriA0p;
        String queryParameter;
        Long lA0g;
        String str4;
        Uri uriA0p2;
        String queryParameter2;
        Uri uriA0p3;
        String queryParameter3;
        switch (i) {
            case -2112641696:
                if (!str.equals("com.facebook.messaging.chatheads.channel.ChatHeadsChannelSettingsIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A0V);
                return A0V(context, (C40341pU) C272118f.A01(66069));
            case -2091380904:
                if (!str.equals("com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A1j);
                return C4TN.A00(context, AbstractC44809L6o.A00(379));
            case -1987288808:
                if (!str.equals("com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityQPIntentHandler")) {
                    return null;
                }
                intentA0o = A0o(c3v0.A1u);
                str2 = "intent_handler_delegate_method";
                str3 = "openBCPollsNuxBottomSheet";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            case -1987190637:
                if (!str.equals("com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler")) {
                    return null;
                }
                intentA0o2 = A0o(c3v0.A0t);
                bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("extra_launch_family_center", true);
                bundleA0G.putString("extra_family_center_url", String.valueOf(intent.getData()));
                A0y(bundleA0G);
                bundleA0G.putInt("intent_handler_delegate_arg1", 67108864);
                intentA0o2.putExtras(bundleA0G);
                return intentA0o2;
            case -1838269665:
                if (!str.equals("com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A0G);
                EnumC25912CJk enumC25912CJk = EnumC25912CJk.A03;
                Intent intentA0E = C18N.A0E(context, AvatarUsabilitySettingActivity.class);
                intentA0E.putExtra(AbstractC22351AkC.A00(58), enumC25912CJk);
                return intentA0E;
            case -1785731099:
                if (!str.equals("com.facebook.messaging.omnipicker.OmnipickerIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A1n);
                return null;
            case -1765513421:
                if (!str.equals("com.facebook.messaging.wellbeing.nido.nux.deeplink.NidoEnrollmentAndGraduationNuxIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A2X);
                A0u(context, AbstractC76803hP.A06(), new N3I("com.bloks.www.well_being.youth.messenger_nido.enrollment_and_graduation_nux"));
                return null;
            case -1618808087:
                if (!str.equals("com.facebook.messaging.threads.intents.ArmadilloGroupThreadIntentHandler")) {
                    return null;
                }
                Object objA0D = C273418w.A0D(c3v0.A2F);
                Uri data = intent.getData();
                if (data == null) {
                    return null;
                }
                AbstractC42681u7.A02(null, null, new C29049DmB(context, objA0D, fbUserSession, data, null, 17), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                return null;
            case -1612220633:
                if (!str.equals("com.facebook.messaging.threads.intents.ResponsiveGuideIntentHandler") || (uriA0p2 = A0p(intent, c3v0.A2K)) == null || (queryParameter2 = uriA0p2.getQueryParameter("page_id")) == null) {
                    return null;
                }
                A0u(context, AbstractC76803hP.A06(), AbstractC76803hP.A07("com.bloks.www.business_messaging.responsive_guide_bottomsheet", "page_id", queryParameter2));
                return null;
            case -1530711388:
                if (!str.equals("com.facebook.messaging.msys.thread.composer.discover.MessengerMetaAiPromptGalleryDeeplinkHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A1Z);
                Intent intentA0E2 = C18N.A0E(context, AiBotDiscoverActivity.class);
                intentA0E2.putExtra("comes_from_deeplink", true);
                return intentA0E2;
            case -1518600862:
                if (!str.equals("com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiimAutoPinQPUnpinIntentHandler") || (uriA0p = A0p(intent, c3v0.A1s)) == null || (queryParameter = uriA0p.getQueryParameter("channel_id")) == null || (lA0g = AbstractC18180ln.A0g(queryParameter)) == null) {
                    return null;
                }
                long jLongValue = lA0g.longValue();
                Intent intentA0E3 = C18N.A0E(context, BiiMAutoPinQPActivity.class);
                intentA0E3.putExtra("channel_id", jLongValue);
                return intentA0E3;
            case -1466337013:
                if (!str.equals("com.facebook.messenger.languages.AndroidLocaleSettingsIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A2e);
                str4 = "android.settings.LOCALE_SETTINGS";
                intentA0o = new Intent(str4);
                str2 = "intent_handler_delegate_method";
                str3 = "startNonFacebookActivity";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            case -1310818155:
                if (!str.equals("com.facebook.messaging.inbox2.activenow.tab.ActiveNowTabIntentHandler")) {
                    return null;
                }
                intentA0o2 = A0o(c3v0.A1B);
                bundleA0G = C18N.A0G();
                bundleA0G.putString("friends_focus_subtab", "active");
                bundleA0G.putString("intent_handler_delegate_method", "openHomeTab");
                AbstractC83903v8.A00(intentA0o2, C0RG.A1O, "intent_handler_delegate_arg1");
                intentA0o2.putExtras(bundleA0G);
                return intentA0o2;
            case -1268594244:
                if (!str.equals("com.facebook.messaging.business.bizrtc.deeplink.PageSettingsNotificationHandler") || (uriA0p3 = A0p(intent, c3v0.A0L)) == null || (queryParameter3 = uriA0p3.getQueryParameter("page_id")) == null || !((ENS) AbstractC272018e.A05(100713)).A00(queryParameter3)) {
                    return null;
                }
                GKI gki = (GKI) AbstractC272018e.A05(100492);
                LruCache lruCache = C0C4.A00;
                gki.A01(context, new Intent("com.facebook.orca.notify.SECURE_VIEW", Uri.parse("fb-messenger://notif_sound_pref")), fbUserSession, null, null, queryParameter3, null, null, null, false);
                return null;
            case 1281531257:
                if (!str.equals("com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A29);
                str4 = "android.settings.DATE_SETTINGS";
                intentA0o = new Intent(str4);
                str2 = "intent_handler_delegate_method";
                str3 = "startNonFacebookActivity";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            case 1293549731:
                if (!str.equals("com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler")) {
                    return null;
                }
                intentA0o = A0o(c3v0.A0Z);
                str2 = "intent_handler_delegate_method";
                str3 = "openInThreadEventCreation";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            case 1372380295:
                if (!str.equals("com.facebook.messaging.nativepagereply.toolstab.intent.BusinessToolsTabIntentHandler")) {
                    return null;
                }
                intentA0o = A0o(c3v0.A1i);
                str2 = "intent_handler_delegate_method";
                str3 = "handleBusinessToolsTabIntent";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            case 1464418455:
                if (!str.equals("com.facebook.messaging.friending.intent.TurnOnNewFriendChatsRequestHandler")) {
                    return null;
                }
                C273418w.A0G(c3v0.A12);
                ((C32928FfJ) AbstractC272018e.A07(context, 99590)).A00(fbUserSession, true);
                return null;
            case 1796867320:
                if (!str.equals("com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler")) {
                    return null;
                }
                ((L77) C273418w.A0D(((DrawOverOtherAppsSettingsIntentHandler) C273418w.A0D(c3v0.A2A)).A00)).A03();
                return null;
            case 1820396088:
                if (!str.equals("com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler")) {
                    return null;
                }
                intentA0o = A0o(c3v0.A27);
                str2 = "intent_handler_delegate_method";
                str3 = "openReshareHub";
                intentA0o.putExtra(str2, str3);
                return intentA0o;
            default:
                return A08(context, intent, fbUserSession, c3v0, str, i);
        }
    }

    public static Intent A0A(Context context, Intent intent, C3v0 c3v0, AnonymousClass473 anonymousClass473, String str) throws NumberFormatException {
        ImmutableList immutableListM410of;
        ImmutableList immutableListA01;
        GLM glm;
        ThreadSummary threadSummaryA05;
        if (!str.equals("com.facebook.messaging.groups.create.GroupComposeIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A15);
        AnonymousClass066.A00(uriA0p);
        String queryParameter = uriA0p.getQueryParameter(C18M.A00(2183));
        if (AbstractC29281Ij.A0A(queryParameter)) {
            queryParameter = "TRUSTED_INTENT";
        }
        String str2 = intent.getBooleanExtra("from_notification", false) ? "notification" : intent.getBooleanExtra("from_shortcut", false) ? "shortcut" : intent.getBooleanExtra("is_diode", false) ? "diode" : "android_external";
        FKD fkd = FKD.NAMED;
        EnumC36031h3 enumC36031h3 = EnumC36031h3.A0D;
        Preconditions.checkNotNull(queryParameter);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList.Builder builder2 = new ImmutableList.Builder();
        String queryParameter2 = uriA0p.getQueryParameter("prefilled_name");
        String str3 = AbstractC29281Ij.A0A(queryParameter2) ? null : queryParameter2;
        String queryParameter3 = uriA0p.getQueryParameter("preselected_user_ids");
        if (AbstractC29281Ij.A0A(queryParameter3)) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            immutableListM410of = ImmutableList.copyOf(queryParameter3.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
            builder2.addAll(immutableListM410of);
        }
        String queryParameter4 = uriA0p.getQueryParameter("thread_id");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!AbstractC29281Ij.A0A(queryParameter4)) {
            try {
                C36611i3 c36611i3 = (C36611i3) C1C7.A04(anonymousClass473, 16671);
                long j = Long.parseLong(queryParameter4);
                String queryParameter5 = uriA0p.getQueryParameter("thread_type");
                if ("ONE_TO_ONE".equals(queryParameter5)) {
                    String queryParameter6 = uriA0p.getQueryParameter("target_user_id");
                    if (!AbstractC29281Ij.A0A(queryParameter6)) {
                        arrayListA0t.add(queryParameter6);
                    }
                } else if ("GROUP".equals(queryParameter5) && (threadSummaryA05 = c36611i3.A05(ThreadKey.A0A(j))) != null) {
                    C4GG it = threadSummaryA05.A1B.iterator();
                    while (it.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                        String strA02 = C2NN.A02(threadParticipant);
                        if (!strA02.equals(threadParticipant.A08.f3830id)) {
                            arrayListA0t.add(strA02);
                        }
                    }
                }
            } catch (NullPointerException | NumberFormatException e) {
                AbstractC19000nL.A04("GroupComposeIntentHandler", e instanceof NullPointerException ? "NullPointerException while processing thread_id parameter" : "NumberFormatException while parsing thread_id parameter", e);
                return null;
            }
        }
        String queryParameter7 = uriA0p.getQueryParameter("entry_source_id");
        String str4 = AbstractC29281Ij.A0A(queryParameter7) ? null : queryParameter7;
        String queryParameter8 = uriA0p.getQueryParameter("fb_group_id");
        String queryParameter9 = uriA0p.getQueryParameter("action_target");
        String str5 = AbstractC29281Ij.A0A(queryParameter9) ? null : queryParameter9;
        String queryParameter10 = uriA0p.getQueryParameter("surface");
        String str6 = AbstractC29281Ij.A0A(queryParameter10) ? null : queryParameter10;
        String queryParameter11 = uriA0p.getQueryParameter(AbstractC36434HSp.A00(103));
        String str7 = AbstractC29281Ij.A0A(queryParameter11) ? null : queryParameter11;
        String queryParameter12 = uriA0p.getQueryParameter("suggested_chat_name");
        if (!AbstractC29281Ij.A0A(queryParameter12)) {
            str3 = queryParameter12;
        }
        String queryParameter13 = uriA0p.getQueryParameter(C18M.A00(2169));
        String str8 = AbstractC29281Ij.A0A(queryParameter13) ? null : queryParameter13;
        String queryParameter14 = uriA0p.getQueryParameter(C18M.A00(2171));
        String str9 = AbstractC29281Ij.A0A(queryParameter14) ? null : queryParameter14;
        String queryParameter15 = uriA0p.getQueryParameter(C18M.A00(2170));
        String str10 = AbstractC29281Ij.A0A(queryParameter15) ? null : queryParameter15;
        String queryParameter16 = uriA0p.getQueryParameter("app_switch_log_event_id");
        String str11 = AbstractC29281Ij.A0A(queryParameter16) ? null : queryParameter16;
        if (!uriA0p.getBooleanQueryParameter("start_separate_activity", false)) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("EXTRA_START_PINNED_THREAD_CREATION_FLOW", true);
            bundleA0G.putParcelable("EXTRA_CREATE_PINNED_THREAD", new CreateGroupFragmentParams(enumC36031h3, fkd, builder, builder2, str2, queryParameter, str5, str11, queryParameter8, str4, str7, str3, str6, str8, str10, str9));
            Intent intentA03 = AbstractC76803hP.A03();
            A0y(bundleA0G);
            bundleA0G.putInt("intent_handler_delegate_arg1", 67108864);
            return intentA03;
        }
        HRX hrx = (HRX) AbstractC272018e.A05(99865);
        AbstractC272018e.A05(99862);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(anonymousClass473, 65744);
        if (C0DB.A00(arrayListA0t)) {
            immutableListA01 = c48332Ba.A01(ImmutableList.copyOf((Collection) UserKey.A03(arrayListA0t)));
            glm = GRU.A02(FLD.A06);
            glm.A02(2132029517);
            glm.A01(2132029496);
            glm.A0X = true;
            glm.A0S = false;
            glm.A0L = true;
        } else {
            immutableListA01 = c48332Ba.A01(ImmutableList.copyOf((Collection) UserKey.A03(immutableListM410of)));
            FLD fld = FLD.A04;
            C24750yX.A0G(queryParameter8, 1);
            glm = new GLM();
            glm.A03(fld);
            glm.A0C = queryParameter8;
            glm.A0F = queryParameter13;
            glm.A0H = queryParameter14;
            glm.A0G = queryParameter15;
            glm.A0D = queryParameter12;
            glm.A0M = true;
            glm.A0S = true;
            glm.A0L = true;
            glm.A0Y = true;
        }
        Intent intentB3A = hrx.B3A(context, new M4OmnipickerParam(glm), immutableListA01);
        intentB3A.setFlags(67108864);
        return intentB3A;
    }

    public static Intent A0B(Context context, Intent intent, C3v0 c3v0, AnonymousClass473 anonymousClass473, String str) {
        String str2;
        long j;
        Uri uriA0A;
        if (!str.equals("com.facebook.messaging.phonebookintegration.contactsrowclickhandler.ContactRowMessengerClickIntentHandler")) {
            return null;
        }
        ContactRowMessengerClickIntentHandler contactRowMessengerClickIntentHandler = (ContactRowMessengerClickIntentHandler) C273418w.A0D(c3v0.A1p);
        C273418w c273418wA00 = C273518x.A00(68747);
        Intent intentA03 = AbstractC76803hP.A03();
        if (intent.getData() == null) {
            return intentA03;
        }
        Uri uriA0p = A0p(intent, contactRowMessengerClickIntentHandler.A02);
        C24750yX.A0K(uriA0p, "null cannot be cast to non-null type android.net.Uri");
        C24750yX.A0G(uriA0p, 1);
        HTL htl = (HTL) AbstractC272018e.A05(407);
        int i = 0;
        String strA00 = C18M.A00(383);
        C37038HhX c37038HhXA05 = htl.A05(C09J.A01(context.getContentResolver(), uriA0p, null, null, new String[]{strA00}, null, 1883031517));
        while (c37038HhXA05.moveToNext()) {
            i = c37038HhXA05.getInt(c37038HhXA05.getColumnIndexOrThrow(strA00));
        }
        C37038HhX c37038HhXA052 = ((HTL) AbstractC272018e.A05(407)).A05(C09J.A01(context.getContentResolver(), ContactsContract.RawContactsEntity.CONTENT_URI, "mimetype IN ('vnd.android.cursor.item/phone_v2')", null, new String[]{strA00, "_id", "data1"}, null, -904886861));
        HTL htl2 = (HTL) AbstractC272018e.A05(407);
        C38171l0 c38171l0 = new C38171l0(C18M.A00(41), AnonymousClass000.A00(14));
        C37038HhX c37038HhXA053 = htl2.A05(C09J.A01(context.getContentResolver(), ContactsContract.RawContacts.CONTENT_URI, c38171l0.A01(), null, new String[]{strA00, "_id", "display_name"}, c38171l0.A02(), 1326005628));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (c37038HhXA053.moveToNext()) {
            linkedHashSet.add(Integer.valueOf(c37038HhXA053.getInt(c37038HhXA053.getColumnIndexOrThrow(strA00))));
        }
        while (true) {
            if (!c37038HhXA052.moveToNext()) {
                str2 = "";
                break;
            }
            int i2 = c37038HhXA052.getInt(c37038HhXA052.getColumnIndexOrThrow(strA00));
            int i3 = c37038HhXA052.getInt(c37038HhXA052.getColumnIndexOrThrow("_id"));
            String string = c37038HhXA052.getString(c37038HhXA052.getColumnIndexOrThrow("data1"));
            if (linkedHashSet.contains(Integer.valueOf(i2)) && i == i2) {
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                str2 = new C23926BRd(i2, i3, string, "").A03;
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str2.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str2.charAt(i4);
            if (Character.isDigit(cCharAt)) {
                sbA0k.append(cCharAt);
            }
        }
        String string2 = sbA0k.toString();
        CBM cbm = (CBM) C1C7.A02(null, anonymousClass473, 82290);
        C273418w.A0G(contactRowMessengerClickIntentHandler.A00);
        C24750yX.A0G(cbm, 2);
        C24750yX.A0G(string2, 3);
        ECS ecs = (ECS) ((MailboxNullable) cbm.A00(null).get()).value;
        if (ecs != null) {
            int count = ecs.mResultSet.getCount();
            for (int i5 = 0; i5 < count; i5++) {
                String string3 = ecs.mResultSet.getString(i5, 1);
                C24750yX.A0C(string3);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                int length2 = string3.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    char cCharAt2 = string3.charAt(i6);
                    if (Character.isDigit(cCharAt2)) {
                        sbA0k2.append(cCharAt2);
                    }
                }
                if (C24750yX.areEqual(sbA0k2.toString(), string2)) {
                    j = ecs.mResultSet.getLong(i5, 0);
                    break;
                }
            }
            j = 0;
        } else {
            j = 0;
        }
        String strA0X = AbstractC10760Rg.A0X(C18M.A00(183), j, C18M.A00(266));
        if (C18N.A1X(C273418w.A09(c273418wA00), 36323517674967325L)) {
            LruCache lruCache = C0C4.A00;
            uriA0A = Uri.parse(strA0X);
        } else {
            uriA0A = ((C122035or) C273418w.A0D(contactRowMessengerClickIntentHandler.A01)).A0A(String.valueOf(j));
        }
        C24750yX.A0F(uriA0A);
        Intent intent2 = new Intent("android.intent.action.VIEW", uriA0A);
        intent2.putExtra("extra_thread_view_source", EnumC28021Bz.A1q);
        return intent2;
    }

    public static Intent A0C(Context context, Intent intent, C3v0 c3v0, Object obj, String str) {
        Uri uriA0p;
        ThreadKey threadKeyA0N;
        if (str.equals("com.facebook.messaging.threads.intents.ThreadNotificationSettingIntentHandler") && (uriA0p = A0p(intent, c3v0.A2O)) != null) {
            String queryParameter = uriA0p.getQueryParameter("target_user_id");
            String queryParameter2 = uriA0p.getQueryParameter("thread_id");
            String queryParameter3 = uriA0p.getQueryParameter("thread_type");
            if (queryParameter3 != null) {
                try {
                    if ("GROUP".equals(queryParameter3)) {
                        if (queryParameter2 != null) {
                            threadKeyA0N = ThreadKey.A0A(Long.parseLong(queryParameter2));
                            return ((G6x) AbstractC272018e.A05(69331)).A00(context, threadKeyA0N, new C27797D4s().A01(), "NOTIFICATION", null, 1009, true);
                        }
                    } else if ("ONE_TO_ONE".equals(queryParameter3) && queryParameter != null) {
                        threadKeyA0N = ThreadKey.A0N(Long.parseLong(queryParameter), AbstractC76803hP.A01(obj));
                        return ((G6x) AbstractC272018e.A05(69331)).A00(context, threadKeyA0N, new C27797D4s().A01(), "NOTIFICATION", null, 1009, true);
                    }
                } catch (NumberFormatException unused) {
                    throw AnonymousClass001.A0T("Error while parsing viewer user id and other user id");
                }
            }
        }
        return null;
    }

    public static Intent A0D(Context context, Intent intent, C3v0 c3v0, String str) {
        Uri uriA0p;
        String queryParameter;
        Long lA0g;
        if (!str.equals("com.facebook.messaging.communitymessaging.ccdeprecation.intent.MessengerCommunitiesCCDeprecationNUXDeeplinkIntentHandler") || (uriA0p = A0p(intent, c3v0.A0X)) == null || (queryParameter = uriA0p.getQueryParameter("community_id")) == null || (lA0g = AbstractC18180ln.A0g(queryParameter)) == null) {
            return null;
        }
        C272118f.A01(147712);
        HXU.A00(context);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, false);
        C44971LEw c44971LEw = new C44971LEw(null, false, true, null, 50);
        Map mapA0x = C18O.A0x("community_id", lA0g);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.putAll(mapA0x);
        if (new BitSet(0).nextClearBit(0) < 0) {
            throw AnonymousClass001.A0P(AbstractC165597oP.A00(65));
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AbstractC92704Vp.A00.contains(entryA13.getKey())) {
                linkedHashMapA102.put(entryA13.getKey(), entryA13.getValue());
            }
        }
        new C48944Ndo(true, "com.bloks.www.screen_query.msg.BloksMessengerCommunitiesCCDeprecationNUXBottomSheetScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 5L, true).A01(context, c44971LEw, hyaA00);
        return null;
    }

    public static Intent A0E(Context context, Intent intent, C3v0 c3v0, String str) {
        String str2;
        if (!str.equals("com.facebook.messaging.aibot.quickpromotion.AiBotQPIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A0D);
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        String queryParameter = data.getQueryParameter("action");
        for (Integer num : C0RG.A00(2)) {
            if ((1 - num.intValue() != 0 ? "try_it" : "create").equals(queryParameter)) {
                if (num == C0RG.A01) {
                    Intent intentA0E = C18N.A0E(context, AiStudioCreationFragmentActivity.class);
                    intentA0E.putExtra(AbstractC22351AkC.A00(97), AiBotQPIntentHandler.A00(data));
                    return intentA0E;
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("EXTRA_LAUNCH_AI_BOT_ENTRY_POINT", AiBotQPIntentHandler.A00(data));
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    str2 = "EXTRA_LAUNCH_AI_BOT_PICKER";
                } else {
                    if (iIntValue != 1) {
                        throw new C0zg();
                    }
                    str2 = "EXTRA_LAUNCH_UGC_CREATION";
                }
                bundleA0G.putBoolean(str2, true);
                A0y(bundleA0G);
                bundleA0G.putInt("intent_handler_delegate_arg1", 0);
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.putExtras(bundleA0G);
                return intentA03;
            }
        }
        return null;
    }

    public static Intent A0F(Context context, Intent intent, C3v0 c3v0, String str) {
        String queryParameter;
        if (!str.equals("com.facebook.bloks.messenger.internal.BloksScreenIntentHandler")) {
            return null;
        }
        C273418w.A0G(((BloksScreenIntentHandler) C273418w.A0D(c3v0.A00)).A00);
        if (!GEJ.A00(context, intent)) {
            C18960nH.A0F("BloksScreenIntentHandler", "Bloks deep link triggered but either the app or user is not permitted to handle deep links. Ignoring deep link.");
            return null;
        }
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter(AnonymousClass000.A00(208))) == null) {
            return null;
        }
        N3I n3i = new N3I(queryParameter);
        try {
            String queryParameter2 = data.getQueryParameter("bloks_screen_params");
            if (queryParameter2 != null) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(URLDecoder.decode(queryParameter2, "UTF-8")).optJSONObject(ECE.A00(85));
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itKeys);
                        C24750yX.A0F(strA0h);
                        n3i.A02(strA0h, jSONObjectOptJSONObject.optString(strA0h));
                    }
                }
            }
        } catch (UnsupportedEncodingException | JSONException e) {
            C18960nH.A0H("BloksScreenIntentHandler", "No screen params.", e);
        }
        A0u(context, AbstractC76803hP.A06(), n3i);
        return null;
    }

    public static Intent A0G(Context context, Intent intent, C3v0 c3v0, String str) {
        if (str.equals("com.facebook.messaging.search.messages.MessageSearchIntentHandler")) {
            C273418w.A0G(c3v0.A24);
            String strA00 = AbstractC93724aA.A00(100);
            String stringExtra = intent.getStringExtra(strA00);
            String strA002 = AbstractC93724aA.A00(77);
            String stringExtra2 = intent.getStringExtra(strA002);
            String strA003 = ECE.A00(580);
            String stringExtra3 = intent.getStringExtra(strA003);
            String stringExtra4 = intent.getStringExtra("session_id");
            Parcelable parcelableExtra = intent.getParcelableExtra("thread_key");
            if (parcelableExtra != null || (stringExtra != null && !AbstractC18130li.A0Q(stringExtra))) {
                String strA004 = ECE.A00(675);
                Parcelable parcelableExtra2 = intent.getParcelableExtra(strA004);
                String stringExtra5 = intent.getStringExtra("message_id");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("query_matches");
                Intent intentA0E = C18N.A0E(context, MessageSearchActivity.class);
                intentA0E.putExtra(strA00, stringExtra);
                intentA0E.putExtra(strA002, stringExtra2);
                intentA0E.putExtra(strA003, stringExtra3);
                intentA0E.putExtra("session_id", stringExtra4);
                intentA0E.putExtra("thread_key", parcelableExtra);
                intentA0E.putExtra(strA004, parcelableExtra2);
                intentA0E.putExtra("message_id", stringExtra5);
                intentA0E.putExtra("query_matches", parcelableArrayListExtra);
                if (stringExtra2 == null || AbstractC18130li.A0Q(stringExtra2) || !stringExtra2.equals(C18M.A00(58)) || parcelableExtra == null) {
                    return intentA0E;
                }
                intentA0E.putExtra("open_search_dialog_on_start", true);
                return intentA0E;
            }
        }
        return null;
    }

    public static Intent A0H(Context context, Intent intent, C3v0 c3v0, String str) {
        Uri uriA0p;
        boolean zEquals;
        if (str.equals("com.facebook.messaging.fxcal.settings.FxCalSettingsIntentHandler") && (uriA0p = A0p(intent, c3v0.A13)) != null) {
            String host = uriA0p.getHost();
            String path = uriA0p.getPath();
            String authority = uriA0p.getAuthority();
            if ("fxcal".equals(host) && (((zEquals = "/settings".equals(path)) || "/settings/individual_setting".equals(path)) && "fxcal".equals(authority))) {
                if (zEquals) {
                    return AbstractC47193Me1.A00(context, AbstractC165597oP.A00(48), null, null);
                }
                Intent intentPutExtra = C18N.A0E(context, FxSettingsIndividualSettingDeeplinkActivity.class).putExtra("launch_uri", C24750yX.A03(uriA0p));
                C24750yX.A0C(intentPutExtra);
                intentPutExtra.addFlags(67108864);
                return intentPutExtra;
            }
        }
        return null;
    }

    public static Intent A0I(Context context, Intent intent, C3v0 c3v0, String str) {
        Uri uriA0p;
        if (!str.equals("com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler") || (uriA0p = A0p(intent, c3v0.A1L)) == null) {
            return null;
        }
        String queryParameter = uriA0p.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
        if (((C32845FdD) AbstractC272018e.A07(context, 99876)).A00(queryParameter) == null) {
            return null;
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        Iterator<String> it = uriA0p.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String queryParameter2 = uriA0p.getQueryParameter(strA0h);
            if (queryParameter2 != null) {
                builder.put(strA0h, queryParameter2);
            }
        }
        Intent intentPutExtra = C18N.A0E(context, LocationSharingShareSheetActivity.class).putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter).putExtra("params", builder.build());
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }

    public static Intent A0J(Context context, Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.quicksnap.intenthandler.QuicksnapIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A21);
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        List<String> pathSegments = data.getPathSegments();
        String authority = data.getAuthority();
        if (authority == null) {
            return null;
        }
        int iHashCode = authority.hashCode();
        if (iHashCode == -569187791) {
            if (!authority.equals("quicksnap_reaction")) {
                return null;
            }
            C24750yX.A0F(pathSegments);
            String str2 = (String) AbstractC12100Xa.A0a(pathSegments, 0);
            if (str2 == null) {
                str2 = "";
            }
            return AbstractC26482CeH.A00(context, str2, "", false);
        }
        if (iHashCode != 1301698359 || !authority.equals("quicksnap")) {
            return null;
        }
        C24750yX.A0F(pathSegments);
        String str3 = (String) AbstractC12100Xa.A0a(pathSegments, 0);
        if (str3 == null) {
            str3 = "";
        }
        return AbstractC26482CeH.A00(context, "", str3, false);
    }

    public static Intent A0K(Context context, Intent intent, C3v0 c3v0, String str) {
        String strA0w;
        Class cls;
        if (!str.equals("com.facebook.messaging.msys.thread.perftest.burner.BurnerIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A1a);
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments.size() != 1 || (strA0w = C18N.A0w(pathSegments, 0)) == null) {
            return null;
        }
        int iHashCode = strA0w.hashCode();
        if (iHashCode != -1962503687) {
            if (iHashCode != 3526536) {
                if (iHashCode != 1082290915 || !strA0w.equals("receive")) {
                    return null;
                }
                cls = MessengerInternalBurnerBulkReceiveActivity.class;
            } else {
                if (!strA0w.equals("send")) {
                    return null;
                }
                cls = MessengerInternalBurnerBulkSendActivity.class;
            }
        } else {
            if (!strA0w.equals("history_flow")) {
                return null;
            }
            cls = MessengerInternalBurnerHistoryFlowActivity.class;
        }
        return C18N.A0E(context, cls);
    }

    public static Intent A0L(Context context, Intent intent, C3v0 c3v0, String str) {
        String str2;
        List<String> pathSegments;
        if (!str.equals("com.facebook.messaging.encryptedbackups.intenthandler.EncryptedBackupDeeplinkIntentHandler")) {
            return null;
        }
        EncryptedBackupDeeplinkIntentHandler encryptedBackupDeeplinkIntentHandler = (EncryptedBackupDeeplinkIntentHandler) C273418w.A0D(c3v0.A0s);
        Uri data = intent.getData();
        if (data == null || (pathSegments = data.getPathSegments()) == null || (str2 = (String) AbstractC12100Xa.A0V(pathSegments)) == null) {
            str2 = "";
        }
        Uri data2 = intent.getData();
        Intent intentA00 = ((C27398CuL) C273418w.A0D(encryptedBackupDeeplinkIntentHandler.A00)).A00(context, str2, data2 != null ? data2.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE) : null);
        if (intentA00 != null) {
            return intentA00;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("intent_handler_delegate_method", "openThreadList");
        return intentA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A0M(Context context, Intent intent, C3v0 c3v0, String str) {
        boolean z;
        Class cls;
        if (!str.equals("com.facebook.messaging.mreg.MSiteRegNonceIntentHandler")) {
            return null;
        }
        MSiteRegNonceIntentHandler mSiteRegNonceIntentHandler = (MSiteRegNonceIntentHandler) C273418w.A0D(c3v0.A1W);
        Uri data = intent.getData();
        if (data != null) {
            String path = data.getPath();
            if ("/fbauth".equals(path)) {
                boolean zBYw = ((C4BJ) C273418w.A0D(mSiteRegNonceIntentHandler.A00)).BYw();
                String queryParameter = data.getQueryParameter("client_key");
                String queryParameter2 = data.getQueryParameter("uid");
                String queryParameter3 = data.getQueryParameter("nonce");
                C0M4 c0m4 = mSiteRegNonceIntentHandler.A01.A00;
                C3LI c3li = (C3LI) c0m4.get();
                if (queryParameter3 != null) {
                    boolean z2 = queryParameter3.length() == 0;
                    boolean z3 = !z2;
                    String str2 = queryParameter2;
                    String str3 = queryParameter;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (queryParameter2 == null) {
                        str2 = "";
                    }
                    mapA0w.put("uid", str2);
                    if (queryParameter == null) {
                        str3 = "";
                    }
                    mapA0w.put("client_key", str3);
                    mapA0w.put("nonce", String.valueOf(z3));
                    mapA0w.put("logged_in", String.valueOf(zBYw));
                    C3LI.A00(c3li, "msite_deeplink_received", mapA0w);
                    C0M4 c0m42 = mSiteRegNonceIntentHandler.A02.A00;
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ((C83923vA) c0m42.get()).A01.get();
                    C28051Cd c28051Cd = AbstractC37941kT.A08;
                    String strBGI = fbSharedPreferences.BGI(c28051Cd, "");
                    if (TextUtils.isEmpty(strBGI) || !strBGI.equals(queryParameter)) {
                        C3LI c3li2 = (C3LI) c0m4.get();
                        String strBGI2 = ((FbSharedPreferences) ((C83923vA) c0m42.get()).A01.get()).BGI(c28051Cd, "");
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        mapA0w2.put("uid", queryParameter2);
                        mapA0w2.put("client_key_local", strBGI2);
                        mapA0w2.put("client_key", queryParameter);
                        C3LI.A00(c3li2, "client_key_miss_match", mapA0w2);
                        intent.setData(null);
                    }
                    intent.putExtra("intent_auth_type_extra_key", AbstractC44809L6o.A00(330));
                    cls = zBYw ? SwitchAccountActivity.class : AccountLoginActivity.class;
                }
                return C18N.A0E(context, cls);
            }
            if ("/nativesso".equals(path)) {
                boolean zBYw2 = ((C4BJ) C273418w.A0D(mSiteRegNonceIntentHandler.A00)).BYw();
                Uri data2 = intent.getData();
                boolean z4 = true;
                if (data2 != null) {
                    String queryParameter4 = data2.getQueryParameter("token");
                    if (queryParameter4 != null) {
                        boolean z5 = queryParameter4.length() == 0;
                        z4 = !z5;
                        String queryParameter5 = data2.getQueryParameter("blob");
                        z = !(queryParameter5 == null || queryParameter5.length() == 0);
                    }
                    return C18N.A0E(context, cls);
                }
                z = true;
                C3LI c3li3 = (C3LI) C273418w.A0D(mSiteRegNonceIntentHandler.A01);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                mapA0w3.put("logged_in", String.valueOf(zBYw2));
                mapA0w3.put("non_empty_token_hash", String.valueOf(z4));
                mapA0w3.put("non_empty_blob", String.valueOf(z));
                C3LI.A00(c3li3, "native_sso_deeplink_received", mapA0w3);
                intent.putExtra("intent_auth_type_extra_key", AbstractC44809L6o.A00(329));
            }
            return C18N.A0E(context, cls);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A0N(Context context, Intent intent, C3v0 c3v0, String str) {
        String strA00;
        EnumC32451FKt enumC32451FKt;
        String str2;
        String stringExtra;
        if (!str.equals("com.facebook.messaging.rtc.crossprofile.handler.CrossProfileIncomingCallNotificationIntentHandler")) {
            return null;
        }
        CrossProfileIncomingCallNotificationIntentHandler crossProfileIncomingCallNotificationIntentHandler = (CrossProfileIncomingCallNotificationIntentHandler) C273418w.A0D(c3v0.A22);
        String stringExtra2 = intent.getStringExtra("CROSS_PROFILE_CALL_ACTION");
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC76803hP.A0G(context));
        if (stringExtra2 != null) {
            switch (stringExtra2.hashCode()) {
                case -2034635050:
                    str2 = "DECLINE";
                    if (stringExtra2.equals(str2) && (stringExtra = intent.getStringExtra("CROSS_PROFILE_CALL_ID")) != null) {
                        ((AnonymousClass531) C273418w.A0D(((C34024G0r) C273418w.A0D(crossProfileIncomingCallNotificationIntentHandler.A00)).A00)).A09(stringExtra, 10240);
                        break;
                    }
                    break;
                case -1905312150:
                    str2 = "DISMISS";
                    if (stringExtra2.equals(str2)) {
                        ((AnonymousClass531) C273418w.A0D(((C34024G0r) C273418w.A0D(crossProfileIncomingCallNotificationIntentHandler.A00)).A00)).A09(stringExtra, 10240);
                        break;
                    }
                    break;
                case 1669513305:
                    strA00 = AbstractC93724aA.A00(110);
                    if (stringExtra2.equals(strA00)) {
                        String stringExtra3 = intent.getStringExtra("CROSS_PROFILE_CALL_CALLEE_ID");
                        String stringExtra4 = intent.getStringExtra("CROSS_PROFILE_CALL_CALLEE_NAME");
                        MessengerAccountType messengerAccountType = MessengerAccountType.A03;
                        int intExtra = intent.getIntExtra("CROSS_PROFILE_CALL_CALLEE_ACCOUNT_TYPE", messengerAccountType.value);
                        if (intExtra == messengerAccountType.value) {
                            enumC32451FKt = EnumC32451FKt.A05;
                        } else if (intExtra == MessengerAccountType.A08.value) {
                            enumC32451FKt = EnumC32451FKt.A04;
                        } else if (intExtra == MessengerAccountType.A07.value) {
                            enumC32451FKt = EnumC32451FKt.A03;
                        }
                        if (stringExtra3 != null) {
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            String strA002 = ECE.A00(89);
                            if (!hashSetA0x.contains(strA002)) {
                                hashSetA0x = C18O.A0s(strA002, hashSetA0x);
                            }
                            String str3 = stringExtra4 != null ? stringExtra4 : "";
                            C0M4 c0m4 = crossProfileIncomingCallNotificationIntentHandler.A01.A00;
                            ((GDO) c0m4.get()).A02(intent);
                            ((GDO) c0m4.get()).A01(context, fbUserSessionA08, new MessengerAccountSwitchUiInfo(enumC32451FKt, str3, null, stringExtra3, hashSetA0x), stringExtra3, EEG.A0Y.sourceName);
                            break;
                        } else {
                            C18960nH.A0F(CrossProfileIncomingCallNotificationIntentHandler.A02, "Failed to trigger profile switch, missing target user id");
                            break;
                        }
                    }
                    break;
                case 1924835592:
                    strA00 = "ACCEPT";
                    if (stringExtra2.equals(strA00)) {
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A0O(Context context, Intent intent, C3v0 c3v0, String str) {
        long j;
        if (!str.equals("com.facebook.messaging.memories.intent.MemoriesViewerIntentHandler")) {
            return null;
        }
        MemoriesViewerIntentHandler memoriesViewerIntentHandler = (MemoriesViewerIntentHandler) C273418w.A0D(c3v0.A1R);
        Intent intentA0E = C18N.A0E(context, MemoryViewerActivity.class);
        Uri data = intent.getData();
        if (data == null || data.getPathSegments().isEmpty() || !C24750yX.areEqual(data.getPathSegments().get(0), "viewer")) {
            return null;
        }
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525537389606L);
        String queryParameter = data.getQueryParameter("message_id");
        String queryParameter2 = data.getQueryParameter("memory_id");
        String strA00 = AbstractC22351AkC.A00(24);
        String queryParameter3 = data.getQueryParameter(strA00);
        if (queryParameter3 == null) {
            j = 6;
        } else {
            int iHashCode = queryParameter3.hashCode();
            if (iHashCode != 534495637) {
                if (iHashCode != 595233003) {
                    if (iHashCode == 1692162257 && queryParameter3.equals(C18M.A00(110))) {
                        j = 4;
                    }
                } else if (queryParameter3.equals("notification")) {
                    j = 0;
                }
            } else if (queryParameter3.equals(C18M.A00(1379))) {
                j = 1;
            }
        }
        intentA0E.putExtra(strA00, j);
        if (j == 0) {
            C209559xq c209559xq = memoriesViewerIntentHandler.A00;
            c209559xq.A00();
            c209559xq.A02("entrypoint_notif");
        }
        if (queryParameter == null) {
            if (queryParameter2 == null) {
                return null;
            }
            C24750yX.A0F(intentA0E.putExtra("memory_id", queryParameter2));
            return intentA0E;
        }
        intentA0E.putExtra("message_id", queryParameter);
        C209559xq c209559xq2 = memoriesViewerIntentHandler.A00;
        c209559xq2.A00();
        c209559xq2.A02("entrypoint_xma");
        return intentA0E;
    }

    public static Intent A0P(Context context, Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.accountswitch.SwitchAccountIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A03);
        Uri data = intent.getData();
        if (data == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = data.getPathSegments();
        if (!pathSegments.isEmpty() && "halfsheetaccountswitcher".equals(pathSegments.get(0))) {
            Intent intentA03 = AbstractC76803hP.A03();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("EXTRA_OPEN_HALF_SHEET_ACCOUNT_SWITCHER", true);
            bundleA0G.putInt("intent_handler_delegate_arg1", 0);
            A0y(bundleA0G);
            intentA03.putExtras(bundleA0G);
            return intentA03;
        }
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        Intent intentA0E = C18N.A0E(context, SwitchAccountActivity.class);
        intentA0E.setFlags(67108864);
        Uri data2 = intent.getData();
        if (data2 == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments2 = data2.getPathSegments();
        if (!pathSegments2.isEmpty() && "triggersso".equals(pathSegments2.get(0))) {
            intentA0E.setAction("com.facebook.messaging.accountswitch.TRIGGER_SSO");
        }
        AbstractC76803hP.A0M(intent, intentA0E, "from_notification");
        AbstractC76803hP.A0O(intent, intentA0E, "extra_account_switch_target_uid");
        AbstractC76803hP.A0O(intent, intentA0E, "extra_account_switch_redirect_source");
        if (!intent.hasExtra("silent_switch_account")) {
            return intentA0E;
        }
        intentA0E.putExtra("silent_switch_account", intent.getBooleanExtra("silent_switch_account", false));
        Parcelable parcelableExtra = intent.getParcelableExtra("pending_intent_post_switch_account");
        if (parcelableExtra == null) {
            return intentA0E;
        }
        AbstractC84093vT.A00.add(parcelableExtra);
        return intentA0E;
    }

    public static Intent A0Q(Context context, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.invites.intent.MessengerShareUsernameIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A1F);
        AbstractC272018e.A05(163910);
        String strA01 = C27825D8f.A01(fbUserSession, AbstractC22351AkC.A00(550));
        Intent type = new Intent(AnonymousClass000.A00(23)).setType("text/plain");
        C24750yX.A0C(type);
        type.putExtra(AnonymousClass000.A00(58), AbstractC10760Rg.A0b(context.getResources().getString(2132024474), strA01, ' '));
        C09a.A00().A09().A0B(context, Intent.createChooser(type, context.getResources().getString(2132033027)));
        return null;
    }

    public static Intent A0R(Context context, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.secretconversations.intents.SecretConversationsEducationNUXDeeplinkIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A25);
        HXU.A00(context);
        C44971LEw c44971LEw = new C44971LEw(null, false, null, null, 80);
        Map mapA0D = C05A.A0D(C18N.A17("go_to_other_chat_callback", null), C18N.A17("is_post_cutover", null), C18N.A17("is_self_thread", null), C18N.A17("user_fbid", null), C18N.A17("user_name", null));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.putAll(mapA0D);
        if (new BitSet(0).nextClearBit(0) < 0) {
            throw AnonymousClass001.A0P(AbstractC165597oP.A00(65));
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AbstractC34579Gbq.A00.contains(entryA13.getKey())) {
                linkedHashMapA102.put(entryA13.getKey(), entryA13.getValue());
            }
        }
        new C48944Ndo(true, "com.bloks.www.armadillo.secret_conversations.education_nux.bottom_sheet", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 600L, true).A01(context, c44971LEw, AbstractC40364JBh.A00(context, null, false));
        return null;
    }

    public static Intent A0S(Context context, C3v0 c3v0, String str) {
        NotificationChannel notificationChannelA0E;
        Intent intent;
        if (!str.equals("com.facebook.messaging.notify.permissions.deeplink.NotificationUnmuteIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A1m);
        if (((InterfaceC879447u) C272118f.A01(66066)).BZb()) {
            C273418w c273418wA00 = C273518x.A00(66069);
            C40351pV c40351pV = (C40351pV) C272118f.A01(68117);
            C273418w c273418wA01 = C273318u.A01(context, 16689);
            if (!c40351pV.A03()) {
                return null;
            }
            C0M4 c0m4 = c273418wA01.A00;
            if ((((C40321pS) c0m4.get()).A08(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) && ((C40321pS) c0m4.get()).A09(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS)) || (notificationChannelA0E = ((C40341pU) C273418w.A0D(c273418wA00)).A0E("messenger_orca_050_messaging")) == null) {
                return null;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
            intent.putExtra(ECE.A00(49), ((PackageItemInfo) applicationInfo).packageName);
            intent.putExtra("android.provider.extra.CHANNEL_ID", notificationChannelA0E.getId());
        } else {
            intent = AbstractC33232Fm8.A00(context);
        }
        intent.putExtra("intent_handler_delegate_method", "startNonFacebookActivity");
        return intent;
    }

    public static Intent A0T(Context context, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.bubbles.intent.SamsungFloatingNotificationsSettingsIntentHandler")) {
            return null;
        }
        if (!((C48202Ak) C273418w.A0D(((SamsungFloatingNotificationsSettingsIntentHandler) C273418w.A0D(c3v0.A0I)).A01)).A00()) {
            C18960nH.A0G("SamsungFloatingNotificationsSettingsIntentHandler", "IntentHandler should not have been invoked for this device because bubbles are not available");
            return null;
        }
        Intent intent = new Intent("com.samsung.settings.APP_NOTIFICATION_FLOATING_ICON_SETTINGS");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || intent.resolveActivity(packageManager) == null) {
            C18960nH.A0N("SamsungFloatingNotificationsSettingsIntentHandler", "Couldn't find any Activity component able to handle intent action %s", "com.samsung.settings.APP_NOTIFICATION_FLOATING_ICON_SETTINGS");
            return null;
        }
        intent.putExtra("intent_handler_delegate_method", "startNonFacebookActivity");
        return intent;
    }

    public static Intent A0U(Context context, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.upsell.AddPhoneNumberNuxIntentHandler")) {
            return null;
        }
        C273418w.A0G(c3v0.A2d);
        HXU.A00(context);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumEntries enumEntries = LFq.A01;
        EnumC44982LFw enumC44982LFw = EnumC44982LFw.A06;
        LG4 lg4A03 = L7U.A03(mja, mj6, num);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4A03;
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        HashMap mapA01 = C3K5.A01(C18O.A0x("contact_point_type", ECE.A00(3)));
        L7Y.A03(context, c49946O5f, "com.bloks.www.fx.settings.contact_point.add", AnonymousClass001.A0t(), AnonymousClass001.A0w(), C05A.A0E(), mapA01);
        return null;
    }

    public static final Intent A0V(Context context, C40341pU c40341pU) {
        C24750yX.A0G(c40341pU, 2);
        NotificationChannel notificationChannelA0E = c40341pU.A0E("messenger_orca_900_chathead_active");
        if (notificationChannelA0E == null) {
            return null;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
        intent.putExtra(ECE.A00(49), ((PackageItemInfo) applicationInfo).packageName);
        intent.putExtra("android.provider.extra.CHANNEL_ID", notificationChannelA0E.getId());
        intent.putExtra("intent_handler_delegate_method", "startNonFacebookActivity");
        return intent;
    }

    public static Intent A0W(Intent intent, FbUserSession fbUserSession, C3v0 c3v0, Object obj, String str) {
        Uri data;
        Long lA0s;
        if (!str.equals("com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler")) {
            return null;
        }
        Object objA0D = C273418w.A0D(c3v0.A0x);
        if (!C18N.A1X(C1CO.A08(), 36321198392493430L) || (data = intent.getData()) == null || (lA0s = A0s(data)) == null) {
            return null;
        }
        long jLongValue = lA0s.longValue();
        Long lA0r = A0r(data);
        long jA01 = AbstractC76803hP.A01(fbUserSession);
        if (lA0r == null || lA0r.longValue() != jA01) {
            C18960nH.A0G("DeleteFriendRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
            return null;
        }
        AbstractC272018e.A05(82507);
        DAB.A02(fbUserSession, new HT7(3, obj, fbUserSession, objA0D), 2, jLongValue);
        return null;
    }

    public static Intent A0X(Intent intent, FbUserSession fbUserSession, C3v0 c3v0, Object obj, String str) {
        Uri data;
        Long lA0s;
        if (!str.equals("com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler")) {
            return null;
        }
        Object objA0D = C273418w.A0D(c3v0.A11);
        if (!C18N.A1X(C1CO.A08(), 36321198392493430L) || (data = intent.getData()) == null || (lA0s = A0s(data)) == null) {
            return null;
        }
        long jLongValue = lA0s.longValue();
        Long lA0r = A0r(data);
        long jA01 = AbstractC76803hP.A01(fbUserSession);
        if (lA0r == null || lA0r.longValue() != jA01) {
            C18960nH.A0G("SendFriendRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
            return null;
        }
        AbstractC272018e.A05(82507);
        DAB.A03(fbUserSession, new KEI(1, jLongValue, obj, fbUserSession, objA0D), 2, jLongValue);
        return null;
    }

    public static Intent A0Y(Intent intent, FbUserSession fbUserSession, C3v0 c3v0, Object obj, String str) {
        Uri data;
        Long lA0s;
        if (!str.equals("com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler")) {
            return null;
        }
        Object objA0D = C273418w.A0D(c3v0.A0v);
        if (!C18N.A1X(C1CO.A08(), 36321198392493430L) || (data = intent.getData()) == null || (lA0s = A0s(data)) == null) {
            return null;
        }
        long jLongValue = lA0s.longValue();
        Long lA0r = A0r(data);
        long jA01 = AbstractC76803hP.A01(fbUserSession);
        if (lA0r == null || lA0r.longValue() != jA01) {
            C18960nH.A0G("AcceptFriendRequestIntentHandler", "Session viewer is not matched with intent url passed viewer");
            return null;
        }
        AbstractC272018e.A05(82507);
        DAB.A00(fbUserSession, new HT7(2, obj, fbUserSession, objA0D), 2, jLongValue);
        return null;
    }

    public static Intent A0Z(Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        String queryParameter;
        if (!str.equals("com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler")) {
            return null;
        }
        ArmadilloOneToOneJidIntentHandler armadilloOneToOneJidIntentHandler = (ArmadilloOneToOneJidIntentHandler) C273418w.A0D(c3v0.A2R);
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter("thread_jid")) == null) {
            return null;
        }
        Number number = (Number) ((C176938Pv) C273418w.A0D(armadilloOneToOneJidIntentHandler.A00)).A00(fbUserSession, Long.parseLong(queryParameter)).get();
        if (number != null) {
            return A0n(ThreadKey.A02(number.longValue()));
        }
        return null;
    }

    public static Intent A0a(Intent intent, FbUserSession fbUserSession, C3v0 c3v0, String str) {
        String queryParameter;
        if (!str.equals("com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler")) {
            return null;
        }
        ArmadilloGroupJidIntentHandler armadilloGroupJidIntentHandler = (ArmadilloGroupJidIntentHandler) C273418w.A0D(c3v0.A2Q);
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter("thread_jid")) == null) {
            return null;
        }
        Number number = (Number) ((C176938Pv) C273418w.A0D(armadilloGroupJidIntentHandler.A00)).A00(fbUserSession, Long.parseLong(queryParameter)).get();
        if (number != null) {
            return A0n(ThreadKey.A01(number.longValue()));
        }
        return null;
    }

    public static Intent A0b(Intent intent, C3v0 c3v0, AnonymousClass473 anonymousClass473, String str) throws NumberFormatException {
        if (!str.equals("com.facebook.messaging.threads.intents.PendingGeneralRoomThreadIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A2J);
        if (uriA0p == null) {
            throw AnonymousClass001.A0O();
        }
        String queryParameter = uriA0p.getQueryParameter("fb_group_id");
        String queryParameter2 = uriA0p.getQueryParameter(ECE.A00(163));
        String queryParameter3 = uriA0p.getQueryParameter("group_pic_uri");
        if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
            return null;
        }
        intent.putExtra("pending_group_general_thread", new GroupThreadAssociatedFbGroup(EnumC30398ELh.A05, queryParameter2, queryParameter3, 0, 0, Long.parseLong(queryParameter), false));
        GKE gke = (GKE) C1C7.A05(anonymousClass473, 99856);
        ThreadKey threadKeyA00 = GKE.A00(gke, ImmutableList.m411of((Object) gke.A03), "pending_room_thread", queryParameter);
        C24750yX.A0C(threadKeyA00);
        return A0n(threadKeyA00);
    }

    public static Intent A0c(Intent intent, C3v0 c3v0, AnonymousClass473 anonymousClass473, String str) {
        String queryParameter;
        if (!str.equals("com.facebook.messaging.friending.intent.FriendRequestHomeIntentHandler")) {
            return null;
        }
        FriendRequestHomeIntentHandler friendRequestHomeIntentHandler = (FriendRequestHomeIntentHandler) C273418w.A0D(c3v0.A0y);
        String stringExtra = intent.getStringExtra(AbstractC93724aA.A00(1430));
        if (stringExtra == null) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter("user_id")) == null) {
            queryParameter = "";
        }
        bundleA0G.putString("user_id", queryParameter);
        bundleA0G.putBoolean("EXTRA_OPEN_FRIEND_REQUEST_FOLDER", true);
        String stringExtra2 = intent.getStringExtra(AbstractC93724aA.A00(1428));
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("notif_type");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = intent.getStringExtra("push_infra_notif_id");
        String str2 = stringExtra4 != null ? stringExtra4 : "";
        GQ6 gq6 = (GQ6) C273418w.A0D(friendRequestHomeIntentHandler.A00);
        GQ6.A00(Pil.NOTIF_CLICKED, gq6, stringExtra2, str2, stringExtra3);
        GQ6.A01(Pim.NOTIF_CLICKED, gq6, stringExtra2, str2);
        Object obj = new Object() { // from class: X.4TL
        };
        EZI ezi = new EZI(47);
        ezi.A0B("notif_ids", C24750yX.A07(stringExtra));
        ezi.A0A("environment", C18M.A00(783));
        ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, "msgr_friend_request_notif");
        ezi.A0A(AbstractC36434HSp.A00(132), "MARK_READ");
        ezi.A0A(AnonymousClass000.A00(26), C1MS.A00((C4L1) C273418w.A0D(C4Tj.A01), ((C47l) C273418w.A0D(C4Tj.A00)).ALo()).A01());
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(ezi, "input");
        C84803wu c84803wu = new C84803wu(C91644Pp.class, "MSGNotificationsUpdateSeenOrReadMutation", null, "input", "fbandroid", -841089725, 192, 4131073646L, 4131073646L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C1E6.A0E(new C4NI(obj, 0), ((C1OB) C1C7.A02(null, anonymousClass473, 16586)).A06(new C99824lL((C84803wu) new C99824lL(c84803wu).A0N)), (Executor) C272118f.A01(16436));
        Intent intentA03 = AbstractC76803hP.A03();
        A0y(bundleA0G);
        bundleA0G.putInt("intent_handler_delegate_arg1", 0);
        intentA03.putExtras(bundleA0G);
        return intentA03;
    }

    public static Intent A0d(Intent intent, C3v0 c3v0, String str) throws Exception {
        Intent intentA03;
        String str2;
        String queryParameter;
        if (!str.equals("com.facebook.messaging.communitymessaging.intent.CommunityChannelIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A0a);
        Boolean boolValueOf = null;
        List<String> pathSegments = uriA0p != null ? uriA0p.getPathSegments() : null;
        if (pathSegments == null || pathSegments.size() < 1) {
            C18960nH.A0E("CommunityChannelIntentHandler", "Community channel uri missing thread key, fallback to thread list");
            intentA03 = AbstractC76803hP.A03();
            str2 = "openThreadList";
        } else {
            ThreadKey threadKeyA0Q = ThreadKey.A0Q((String) C18N.A0p(pathSegments), true);
            if (threadKeyA0Q == null) {
                throw AnonymousClass001.A0O();
            }
            Uri data = intent.getData();
            if (data != null && (queryParameter = data.getQueryParameter("create_poll")) != null) {
                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(queryParameter));
            }
            boolean zAreEqual = C24750yX.areEqual(boolValueOf, true);
            intentA03 = AbstractC76803hP.A03();
            if (!zAreEqual) {
                A0w(intentA03, threadKeyA0Q, "openCommunityChannel");
                return intentA03;
            }
            str2 = "createPoll";
        }
        intentA03.putExtra("intent_handler_delegate_method", str2);
        return intentA03;
    }

    public static Intent A0e(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.commerce.qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler")) {
            return null;
        }
        if (!((QAManagePrivateReplyIntentHandler) C273418w.A0D(c3v0.A0W)).A00.A01(intent.getData())) {
            return null;
        }
        Uri data = intent.getData();
        String queryParameter = data != null ? data.getQueryParameter(C18M.A00(1398)) : null;
        Uri data2 = intent.getData();
        String queryParameter2 = data2 != null ? data2.getQueryParameter("fb_page_id") : null;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("EXTRA_SHOW_QA_MANAGE_PRIVATE_REPLY", true);
        if (queryParameter != null) {
            bundleA0G.putString("EXTRA_IG_MERCHANT_FBID", queryParameter);
        }
        if (queryParameter2 != null) {
            bundleA0G.putString("EXTRA_FB_PAGE_ID", queryParameter2);
        }
        Intent intentA03 = AbstractC76803hP.A03();
        A0y(bundleA0G);
        bundleA0G.putInt("intent_handler_delegate_arg1", 0);
        intentA03.putExtras(bundleA0G);
        return intentA03;
    }

    public static Intent A0f(Intent intent, C3v0 c3v0, String str) {
        String queryParameter;
        Long lA0g;
        if (!str.equals("com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsQpIntentHandler")) {
            return null;
        }
        SidechatsQpIntentHandler sidechatsQpIntentHandler = (SidechatsQpIntentHandler) C273418w.A0D(c3v0.A0h);
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter("thread_id")) == null || (lA0g = AbstractC18180ln.A0g(queryParameter)) == null) {
            return null;
        }
        long jLongValue = lA0g.longValue();
        C273418w.A0G(sidechatsQpIntentHandler.A02);
        ThreadKey threadKeyA05 = ThreadKey.A05(jLongValue);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("EXTRA_SHOW_SIDECHATS_NUX", true);
        bundleA0G.putParcelable("thread_key", threadKeyA05);
        A0y(bundleA0G);
        bundleA0G.putInt("intent_handler_delegate_arg1", 0);
        return AbstractC76803hP.A03().putExtras(bundleA0G);
    }

    public static Intent A0g(Intent intent, C3v0 c3v0, String str) throws Exception {
        String stringExtra;
        if (!str.equals("com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler")) {
            return null;
        }
        ThreadKeyStringIntentHandler threadKeyStringIntentHandler = (ThreadKeyStringIntentHandler) C273418w.A0D(c3v0.A2N);
        Uri data = intent.getData();
        if (data == null || (stringExtra = data.getQueryParameter("thread_key_string")) == null) {
            stringExtra = intent.getStringExtra("thread_key_string");
        }
        if (stringExtra == null) {
            C273418w.A06(threadKeyStringIntentHandler.A00).DBI("ThreadKeyStringIntentHandler", "Null thread key string when opening a thread");
            return null;
        }
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(stringExtra, true);
        if (threadKeyA0Q != null) {
            return A0n(threadKeyA0Q);
        }
        return null;
    }

    public static Intent A0h(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.cuckoo.intents.InteropGroupThreadIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A0l);
        if (uriA0p == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = uriA0p.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        Object objA0p = C18N.A0p(pathSegments);
        C24750yX.A0C(objA0p);
        return A0n(ThreadKey.A0B(Long.parseLong((String) objA0p)));
    }

    public static Intent A0i(Intent intent, C3v0 c3v0, String str) {
        Uri uriA0p;
        String queryParameter;
        Long lA0g;
        String queryParameter2;
        if (!str.equals("com.facebook.messaging.publicchats.quickpromotion.showchannelinpersonalinbox.ShowChannelInPersonalInboxIntentHandler") || (uriA0p = A0p(intent, c3v0.A1v)) == null || (queryParameter = uriA0p.getQueryParameter("thread_id")) == null || (lA0g = AbstractC18180ln.A0g(queryParameter)) == null) {
            return null;
        }
        long jLongValue = lA0g.longValue();
        Uri data = intent.getData();
        if (data == null || (queryParameter2 = data.getQueryParameter("entry_point")) == null) {
            queryParameter2 = "";
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("intent_handler_delegate_method", "showBroadcastChannelInPersonalInbox");
        intentA03.putExtra("intent_handler_delegate_arg1", jLongValue);
        intentA03.putExtra("intent_handler_delegate_arg2", queryParameter2);
        return intentA03;
    }

    public static Intent A0j(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A0e);
        if (uriA0p == null) {
            throw AnonymousClass001.A0P("incoming intent uri cannot be null");
        }
        String queryParameter = uriA0p.getQueryParameter("group_id");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uriA0p.getQueryParameter("community_id");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        Intent intentA03 = AbstractC76803hP.A03();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("intent_handler_delegate_method", "openMemberChatSuggestionCreation");
        bundleA0G.putString("intent_handler_delegate_arg1", queryParameter);
        bundleA0G.putString("intent_handler_delegate_arg2", queryParameter2);
        intentA03.putExtras(bundleA0G);
        return intentA03;
    }

    public static Intent A0k(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.threads.intents.OptimisticGroupThreadIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A2I);
        if (uriA0p == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = uriA0p.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        Object objA0p = C18N.A0p(pathSegments);
        C24750yX.A0C(objA0p);
        return A0n(ThreadKey.A0H(Long.parseLong((String) objA0p)));
    }

    public static Intent A0l(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A0m);
        if (uriA0p == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = uriA0p.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        Object objA0p = C18N.A0p(pathSegments);
        C24750yX.A0C(objA0p);
        return A0n(ThreadKey.A0C(Long.parseLong((String) objA0p)));
    }

    public static Intent A0m(Intent intent, C3v0 c3v0, String str) {
        if (!str.equals("com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoGroupThreadIntentHandler")) {
            return null;
        }
        Uri uriA0p = A0p(intent, c3v0.A1X);
        if (uriA0p == null) {
            throw AnonymousClass001.A0O();
        }
        List<String> pathSegments = uriA0p.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        Object objA0p = C18N.A0p(pathSegments);
        C24750yX.A0C(objA0p);
        return A0n(ThreadKey.A01(Long.parseLong((String) objA0p)));
    }

    public static Intent A0n(Parcelable parcelable) {
        Intent intent = new Intent();
        intent.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
        intent.putExtra("intent_handler_delegate_arg1", parcelable);
        return intent;
    }

    @NeverInline
    public static Intent A0o(C273418w c273418w) {
        c273418w.A00.get();
        return new Intent();
    }

    @NeverInline
    public static Uri A0p(Intent intent, C273418w c273418w) {
        c273418w.A00.get();
        return intent.getData();
    }

    public static C48402Bh A0q(Context context) {
        return ((C32873Fdl) AbstractC272018e.A07(context, 100383)).A00(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    public static final Long A0r(Uri uri) {
        String queryParameter = uri.getQueryParameter("user_id");
        if (queryParameter != null) {
            return AbstractC18180ln.A0g(queryParameter);
        }
        return null;
    }

    public static final Long A0s(Uri uri) {
        String queryParameter = uri.getQueryParameter("target_user_id");
        if (queryParameter != null) {
            return AbstractC18180ln.A0g(queryParameter);
        }
        return null;
    }

    public static final void A0t(PendingIntent pendingIntent, Context context, Intent intent, FbUserSession fbUserSession, GDO gdo) {
        String stringExtra = intent.getStringExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_TARGAET_USER_ID");
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        gdo.A00(pendingIntent);
        gdo.A02(intent);
        gdo.A01(context, fbUserSession, (MessengerAccountSwitchUiInfo) intent.getParcelableExtra("PageIncomingCallNotificationConstACCOUNT_SWITCH_TARGAET_ACCOUNT_UI_INFO"), stringExtra, EEG.A0Y.sourceName);
    }

    @NeverInline
    public static void A0u(Context context, C44827L7j c44827L7j, N3I n3i) {
        c44827L7j.A0B(context, n3i.A00());
    }

    public static void A0v(Intent intent, Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter == null || queryParameter.length() == 0) {
            return;
        }
        intent.putExtra(str, queryParameter);
    }

    public static void A0w(Intent intent, Parcelable parcelable, String str) {
        intent.putExtra("intent_handler_delegate_method", str);
        intent.putExtra("intent_handler_delegate_arg1", parcelable);
    }

    public static void A0x(Intent intent, String str, String str2, String str3) {
        intent.putExtra("intent_handler_delegate_method", str);
        intent.putExtra("intent_handler_delegate_arg1", str2);
        intent.putExtra("intent_handler_delegate_arg2", str3);
    }

    @NeverInline
    public static void A0y(BaseBundle baseBundle) {
        baseBundle.putString("intent_handler_delegate_method", "openHome");
    }

    public static void A0z(Object obj, AbstractMap abstractMap, BitSet bitSet) {
        bitSet.set(4);
        abstractMap.put("customer_id", obj);
        bitSet.set(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:498:0x04ff A[PHI: r8
      0x04ff: PHI (r8v6 android.content.Intent) = (r8v3 android.content.Intent), (r8v9 android.content.Intent) binds: [B:494:0x04f3, B:480:0x04a9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent A10(Context context, Intent intent, FbUserSession fbUserSession, String str) throws Exception {
        C273418w c273418w;
        Intent intentA0o;
        String encodedQuery;
        String queryParameter;
        ThreadKey threadKeyA0A;
        Intent intentA0o2;
        String str2;
        String stringExtra;
        Uri uriA0p;
        String queryParameter2;
        Long lA0g;
        Uri uriA0p2;
        Uri uriA0p3;
        String queryParameter3;
        Long lA0g2;
        Uri uriA0p4;
        String queryParameter4;
        Long lA0g3;
        Uri uriA0p5;
        String queryParameter5;
        Long lA0g4;
        Long lA0g5;
        Uri uriA0p6;
        String queryParameter6;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 3);
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -1899754713:
                if (!str.equals("com.facebook.messaging.aibot.memory.deeplink.ManageAiMemoryDeeplinkHandler")) {
                    return null;
                }
                intentA0o = A0o(this.A0B);
                intentA0o.putExtra("intent_handler_delegate_method", "openManageAiMemoryBottomSheet");
                Uri data = intent.getData();
                encodedQuery = data != null ? data.getEncodedQuery() : null;
                intentA0o.putExtra("intent_handler_delegate_arg1", encodedQuery);
                return intentA0o;
            case -1768041121:
                if (!str.equals("com.facebook.messaging.supporthome.SupportHomeControllerDeeplinkHandler")) {
                    return null;
                }
                C273418w.A0G(this.A28);
                Intent intentA0E = C18N.A0E(context, SupportHomeControllerDeeplinkLauncherActivity.class);
                Uri data2 = intent.getData();
                if (data2 == null || (queryParameter = data2.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE)) == null) {
                    queryParameter = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                return intentA0E.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter);
            case -1566374135:
                if (!str.equals("com.facebook.messaging.aibot.customization.deeplink.AiTextCustomizationIntentHandler")) {
                    return null;
                }
                intentA0o = A0o(this.A08);
                intentA0o.putExtra("intent_handler_delegate_method", "openAiTextCustomization");
                Uri data3 = intent.getData();
                if (data3 != null) {
                    encodedQuery = data3.getQueryParameter("bot_id");
                }
                intentA0o.putExtra("intent_handler_delegate_arg1", encodedQuery);
                return intentA0o;
            case -1487851832:
                if (!str.equals("com.facebook.bloks.messenger.internal.screenqueries.MsgBloksScreenQueryDeeplink")) {
                    return null;
                }
                C273418w.A0G(((MsgBloksScreenQueryDeeplink) C273418w.A0D(this.A01)).A00);
                if (!GEJ.A00(context, intent)) {
                    C18960nH.A0F("MsgBloksScreenQueryDeeplink", "Bloks deep link triggered but either the app or user is not permitted to handle deep links. Ignoring deep link.");
                    return null;
                }
                Uri data4 = intent.getData();
                if (data4 == null) {
                    return null;
                }
                AbstractC47013Mag.A00(context, data4);
                return null;
            case -1306840698:
                if (!str.equals("com.facebook.messaging.threads.intents.GroupThreadIntentHandler")) {
                    return null;
                }
                GroupThreadIntentHandler groupThreadIntentHandler = (GroupThreadIntentHandler) this.A2H.A00.get();
                Uri data5 = intent.getData();
                if (data5 != null) {
                    List<String> pathSegments = data5.getPathSegments();
                    if (pathSegments.size() == 1) {
                        try {
                            String str3 = pathSegments.get(0);
                            C24750yX.A0C(str3);
                            long j = Long.parseLong(str3);
                            if (j > 0) {
                                if ("com.facebook.orca.notify.ACTION_LIKE".equals(intent.getAction())) {
                                    ((MessagingPerformanceLogger) C272118f.A01(66918)).A0O();
                                    ((C32946Ffl) AbstractC272018e.A07(context, 100485)).A00(intent, fbUserSession);
                                    return null;
                                }
                                String queryParameter7 = data5.getQueryParameter("message_id");
                                if (queryParameter7 != null) {
                                    return A00(context, intent, data5, groupThreadIntentHandler, queryParameter7, j);
                                }
                                String stringExtra2 = intent.getStringExtra("extra_launch_uri");
                                if (stringExtra2 != null) {
                                    Uri uriA04 = null;
                                    try {
                                        uriA04 = C0C4.A04(stringExtra2);
                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                    }
                                    String queryParameter8 = uriA04 != null ? uriA04.getQueryParameter("thread_settings_page_id") : null;
                                    if (queryParameter8 != null) {
                                        intent.putExtra("thread_settings_page_id", Integer.parseInt(queryParameter8));
                                    }
                                }
                                if (!groupThreadIntentHandler.A00.A04(context, intent, null)) {
                                    intent.removeExtra("thread_view_cowatch_launcher_params");
                                    intent.removeExtra("entrypoint");
                                }
                                if (data5.getAuthority() != null && "social_channel".equals(data5.getAuthority())) {
                                    threadKeyA0A = ThreadKey.A08(j);
                                } else {
                                    if (data5.getAuthority() == null || !"broadcast_channel".equals(data5.getAuthority())) {
                                        threadKeyA0A = (data5.getAuthority() == null || !"marketplace".equals(data5.getAuthority())) ? ThreadKey.A0A(j) : ThreadKey.A0D(j);
                                        Intent intent2 = new Intent();
                                        intent2.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
                                        intent2.putExtra("intent_handler_delegate_arg1", threadKeyA0A);
                                        return intent2;
                                    }
                                    threadKeyA0A = ThreadKey.A07(j);
                                }
                                String queryParameter9 = data5.getQueryParameter("link_hash");
                                if (queryParameter9 != null) {
                                    String strA00 = AbstractC34251GEu.A00(queryParameter9);
                                    Uri uriA042 = null;
                                    try {
                                        uriA042 = C0C4.A04(strA00);
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                    }
                                    intent.setData(uriA042);
                                    intent.putExtra("thread_key", C18O.A0g(threadKeyA0A));
                                    Intent intentA03 = AbstractC76803hP.A03();
                                    intentA03.putExtra("intent_handler_delegate_method", "openGroupInviteLink");
                                    return intentA03;
                                }
                                Intent intent22 = new Intent();
                                intent22.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
                                intent22.putExtra("intent_handler_delegate_arg1", threadKeyA0A);
                                return intent22;
                            }
                        } catch (NumberFormatException unused3) {
                            return null;
                        }
                    }
                }
                return null;
            case -1194971322:
                if (!str.equals("com.facebook.messaging.marketingmessages.intent.MarketingMessagePushReminderDeepLinkHandler")) {
                    return null;
                }
                intentA0o2 = A0o(this.A1N);
                intentA0o2.putExtra("intent_handler_delegate_method", "openMarketingMessageBottomSheet");
                String stringExtra3 = intent.getStringExtra("marketing_message_page_id");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                intentA0o2.putExtra("intent_handler_delegate_arg1", stringExtra3);
                str2 = "intent_handler_delegate_arg2";
                stringExtra = intent.getStringExtra("topic");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case -1111984720:
                if (!str.equals("com.facebook.messaging.rtc.links.effectlink.ArEffectIntentHandler")) {
                    return null;
                }
                c273418w = this.A23;
                C273418w.A0G(c273418w);
                return null;
            case -1060149011:
                if (!str.equals("com.facebook.messaging.inbox.intent.InboxIntentHandler")) {
                    return null;
                }
                this.A1C.A00.get();
                Intent intent3 = new Intent();
                intent3.putExtra("intent_handler_delegate_method", "openThreadList");
                return intent3;
            case -1006327444:
                if (!str.equals("com.facebook.messaging.publicchats.quickpromotion.bestpractices.BestPracticesQPIntentHandler") || (uriA0p = A0p(intent, this.A1r)) == null || (queryParameter2 = uriA0p.getQueryParameter("thread_id")) == null || (lA0g = AbstractC18180ln.A0g(queryParameter2)) == null) {
                    return null;
                }
                ThreadKey threadKeyA07 = ThreadKey.A07(lA0g.longValue());
                return AbstractC76803hP.A03().putExtra(AbstractC165597oP.A00(19), threadKeyA07).putExtra("intent_handler_delegate_arg1", threadKeyA07).putExtra("intent_handler_delegate_method", "openBCBestPractices");
            case -866301444:
                if (!str.equals("com.facebook.messaging.contactacquisition.PhoneNumberAcquisitionIntentHandler") || (uriA0p2 = A0p(intent, this.A0j)) == null) {
                    return null;
                }
                String queryParameter10 = uriA0p2.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                String queryParameter11 = uriA0p2.getQueryParameter("qp_id");
                Intent intentA0E2 = C18N.A0E(context, NeueNuxActivity.class);
                intentA0E2.setFlags(131072);
                intentA0E2.putExtra("flow_param", "phone_number_flow");
                intentA0E2.putExtra(AbstractC44809L6o.A00(553), queryParameter10);
                intentA0E2.putExtra("qp_id_param", queryParameter11);
                return intentA0E2;
            case -723981864:
                if (!str.equals("com.facebook.messaging.threads.intents.UserThreadIntentHandler")) {
                    return null;
                }
                c273418w = this.A2P;
                C273418w.A0G(c273418w);
                return null;
            case -379912185:
                if (!str.equals("com.facebook.messaging.threadlist.pin.intent.PinThreadIntentHandler") || (uriA0p3 = A0p(intent, this.A2C)) == null || (queryParameter3 = uriA0p3.getQueryParameter("thread_id")) == null || (lA0g2 = AbstractC18180ln.A0g(queryParameter3)) == null) {
                    return null;
                }
                Intent intentPutExtra = C18N.A0E(context, PinThreadFromIntentActivity.class).putExtra("thread_id", lA0g2.longValue());
                C24750yX.A0C(intentPutExtra);
                return intentPutExtra;
            case -227814256:
                if (!str.equals("com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A2b);
                A0u(context, AbstractC76803hP.A06(), new N3I("com.bloks.www.messenger.youth_defaults_first_nux"));
                return null;
            case -138298249:
                if (!str.equals("com.facebook.messaging.history.intent.ChatHistoryDeletionIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A18);
                Intent intentA0E3 = C18N.A0E(context, HistoryActivity.class);
                String strA002 = AbstractC22351AkC.A00(198);
                intentA0E3.putExtra(strA002, Long.valueOf(intent.getLongExtra(strA002, 0L)));
                return intentA0E3;
            case 59732122:
                if (!str.equals("com.facebook.messaging.publicidentity.usernames.quickpromotion.intent.MessengerPublicIdentityUsernamesUpsellNuxIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A1w);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("EXTRA_SHOW_PUBLIC_IDENTITY_USERNAMES_UPSELL_NUX", true);
                A0y(bundleA0G);
                return AbstractC76803hP.A03().putExtras(bundleA0G);
            case 79479922:
                if (!str.equals("com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiiMManualPinQPPinIntentHandler") || (uriA0p4 = A0p(intent, this.A1t)) == null || (queryParameter4 = uriA0p4.getQueryParameter("channel_id")) == null || (lA0g3 = AbstractC18180ln.A0g(queryParameter4)) == null) {
                    return null;
                }
                long jLongValue = lA0g3.longValue();
                Intent intentA0E4 = C18N.A0E(context, BiiMManualPinQPActivity.class);
                intentA0E4.putExtra("channel_id", jLongValue);
                return intentA0E4;
            case 86161610:
                if (!str.equals("com.facebook.messaging.communitymessaging.mccoreevents.intent.MessengerCommunityCoreEventCreationIntentHandler") || (uriA0p5 = A0p(intent, this.A0g)) == null || (queryParameter5 = uriA0p5.getQueryParameter("community_id")) == null || (lA0g4 = AbstractC18180ln.A0g(queryParameter5)) == null) {
                    return null;
                }
                long jLongValue2 = lA0g4.longValue();
                String queryParameter12 = uriA0p5.getQueryParameter("thread_id");
                if (queryParameter12 == null || (lA0g5 = AbstractC18180ln.A0g(queryParameter12)) == null) {
                    return null;
                }
                long jLongValue3 = lA0g5.longValue();
                C272118f.A01(67852);
                C21081A4q.A01(context, null, C0RG.A0Y, jLongValue2, jLongValue3);
                return null;
            case 146965291:
                if (!str.equals("com.facebook.messaging.threads.intents.ResponsiveTrackerIntentHandler") || (uriA0p6 = A0p(intent, this.A2L)) == null || (queryParameter6 = uriA0p6.getQueryParameter("page_id")) == null || !C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, queryParameter6)) {
                    return null;
                }
                A0u(context, AbstractC76803hP.A06(), AbstractC76803hP.A07("com.bloks.www.business_messaging.responsive_guide.responsiveness_tracker", "page_id", queryParameter6));
                return null;
            case 484824912:
                if (!str.equals("com.facebook.messaging.wellbeing.ondevicenudity.userconsent.deeplink.NudityProtectionDefaultOnNuxIntentHandler")) {
                    return null;
                }
                intentA0o2 = A0o(this.A2Y);
                str2 = "intent_handler_delegate_method";
                stringExtra = "openNudityProtectionDefaultOnNux";
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case 564311847:
                if (!str.equals("com.facebook.messaging.privacycheckup.plugins.deeplink.PrivacyCheckupIntentHandler")) {
                    return null;
                }
                intentA0o2 = A0o(this.A1q);
                str2 = "intent_handler_delegate_method";
                stringExtra = "handlePrivacyCheckup";
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case 616074299:
                if (!str.equals("com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A0C);
                Intent intent4 = MemuOnboardingIntentHandler.A00;
                Intent intentA032 = AbstractC76803hP.A03();
                intentA032.putExtra("intent_handler_delegate_method", "openMemuOnboardingBottomSheet");
                if (!intent.hasExtra("memu_onboarding_thread_key") || (threadKey = (ThreadKey) AbstractC27652CzN.A00(intent, ThreadKey.class, "memu_onboarding_thread_key")) == null) {
                    return intentA032;
                }
                intentA032.putExtra("memu_onboarding_thread_key", threadKey);
                return intentA032;
            case 622939175:
                if (!str.equals("com.facebook.messaging.systemsettings.StorageSettingsIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A2B);
                intentA0o2 = new Intent(AbstractC22351AkC.A00(445));
                str2 = "intent_handler_delegate_method";
                stringExtra = "startNonFacebookActivity";
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case 666266845:
                if (!str.equals("com.facebook.messaging.history.nux.handler.ChatHistoryDeletionNuxDeeplinkHandler")) {
                    return null;
                }
                intentA0o2 = A0o(this.A19);
                str2 = "intent_handler_delegate_method";
                stringExtra = "openInboxBulkThreadDeletionNux";
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case 699913029:
                if (!str.equals("com.facebook.messaging.threadlist.unread.qp.UnreadSortQpTryItIntentHandler")) {
                    return null;
                }
                ((C49Y) C273418w.A0D(((UnreadSortQpTryItIntentHandler) C273418w.A0D(this.A2E)).A02)).Cus("com.facebook.orca.ACTION_UNREAD_QP_TRY_IT");
                return null;
            case 1055261407:
                if (!str.equals("com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowIntentHandler")) {
                    return null;
                }
                C273418w.A0G(this.A2l);
                intentA0o2 = C18N.A0E(context, MessengerPrivacyFlowActivity.class);
                intentA0o2.setFlags(268435456);
                Uri data6 = intent.getData();
                if (data6 == null) {
                    return null;
                }
                String queryParameter13 = data6.getQueryParameter("weburi");
                str2 = "flow_name";
                stringExtra = data6.getQueryParameter("flow_name");
                intentA0o2.putExtra(AbstractC44809L6o.A00(149), queryParameter13);
                intentA0o2.putExtra(str2, stringExtra);
                return intentA0o2;
            case 1564407747:
                if (!str.equals("com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoOneToOneThreadIntentHandler")) {
                    return null;
                }
                this.A1Y.A00.get();
                Uri data7 = intent.getData();
                if (data7 == null) {
                    throw AnonymousClass001.A0O();
                }
                List<String> pathSegments2 = data7.getPathSegments();
                if (pathSegments2.size() != 1) {
                    return null;
                }
                String str4 = pathSegments2.get(0);
                C24750yX.A0C(str4);
                threadKeyA0A = ThreadKey.A02(Long.parseLong(str4));
                Intent intent222 = new Intent();
                intent222.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
                intent222.putExtra("intent_handler_delegate_arg1", threadKeyA0A);
                return intent222;
            default:
                return A09(context, intent, fbUserSession, this, str, iHashCode);
        }
    }
}
