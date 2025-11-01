package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.agent.plugins.biim.hintcard.AiAgentComposerBlockHintCardImplementation;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.hintcard.MMCTMComposerDefaultOptInHintCardImplementation;
import com.facebook.messaging.business.plugins.marketingmessaging.hintcard.MMBYOSComposerBlockHintCardImplementation;
import com.facebook.messaging.channels.plugins.pause.adminpausedchannelhintcard.AdminPausedChannelHintCardImplementation;
import com.facebook.messaging.channels.plugins.pause.memberpausedchannelhintcard.MemberPausedChannelHintCardImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.announcementchats.hintcard.AnnouncementChatHintCardImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptaincomposernux.ChatCaptainComposerNuxImplementation;
import com.facebook.messaging.communitymessaging.plugins.pages.hintcard.PagesAPPlusHintCardPluginImplementation;
import com.facebook.messaging.communitymessaging.plugins.participation.participationcomposer.ParticipationComposerImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausedgroupthreadhintcard.PausedGroupThreadHintCardImplementation;
import com.facebook.messaging.communitymessaging.plugins.takedowns.disabledthreadcomposer.DisabledThreadComposerImplementation;
import com.facebook.messaging.creatormessaging.plugins.threadview.holdouthintcard.CreatorMessagingHoldoutHintCardImplementation;
import com.facebook.messaging.cutover.plugins.defaulte2eecomposerblock.DefaultE2EEComposerBlockImplementation;
import com.facebook.messaging.cutover.plugins.dualthreadcutovercomposerblock.DualThreadCutoverComposerBlockImplementation;
import com.facebook.messaging.cutover.plugins.readonlycomposerblock.ReadOnlyThreadComposerBlockImplementation;
import com.facebook.messaging.groups.plugins.groupchatupgradedtocommunity.groupchatpausedandupgradedtocommunityhintcard.GroupChatPausedAndUpgradedToCommunityHintCardImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.hintcard.LeaveGroupHintCardImplementation;
import com.facebook.messaging.integrity.plugins.featurelimits.hintcard.MessengerOnlyAccountsHintCardImplementation;
import com.facebook.messaging.interop.plugins.hintcard.xacreadonly.XacReadOnlyImplementation;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.hintcard.DisableMPThreadHintCardImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.hintcard.HMPSHintCardImplementation;
import com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.listenerhintcard.PublicBroadcastChatListenerHintCardImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.firstmessageprompthintcard.FirstMessagePromptHintCardImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.messageaspagehintcard.MessageAsPageHintCardImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.messaging.quickpromotion.chatentity.composer.plugins.hintcard.privacy.PrivacyHintCardImplementation;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.facialrecognition.messagerestriction.plugins.composer.facerechintcard.FaceRecFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.cannotreply.hintcard.CannotReplyHintCardImplementation;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.hintcard.RestrictHintCardPluginImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.abovecomposer.InviteModelAboveComposerBannerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.composerblock.InviteModeComposerBlockBannerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mrlimit.composerblock.MrLimitComposerBlockBannerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.plugins.composerblock.hintcard.ComposerBlockHintCardImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.scams.marketplace.plugins.hintcard.ScamMarketplaceHintCardImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata.CcDeprecationComposerBlockMetadata;
import com.google.common.collect.ImmutableList;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182118ha {
    public AiAgentComposerBlockHintCardImplementation A00;
    public MMCTMComposerDefaultOptInHintCardImplementation A01;
    public MMBYOSComposerBlockHintCardImplementation A02;
    public AdminPausedChannelHintCardImplementation A03;
    public MemberPausedChannelHintCardImplementation A04;
    public AnnouncementChatHintCardImplementation A05;
    public PagesAPPlusHintCardPluginImplementation A06;
    public ParticipationComposerImplementation A07;
    public PausedGroupThreadHintCardImplementation A08;
    public DisabledThreadComposerImplementation A09;
    public CreatorMessagingHoldoutHintCardImplementation A0A;
    public DefaultE2EEComposerBlockImplementation A0B;
    public DualThreadCutoverComposerBlockImplementation A0C;
    public ReadOnlyThreadComposerBlockImplementation A0D;
    public GroupChatPausedAndUpgradedToCommunityHintCardImplementation A0E;
    public LeaveGroupHintCardImplementation A0F;
    public MessengerOnlyAccountsHintCardImplementation A0G;
    public XacReadOnlyImplementation A0H;
    public DisableMPThreadHintCardImplementation A0I;
    public HMPSHintCardImplementation A0J;
    public PublicBroadcastChatListenerHintCardImplementation A0K;
    public FirstMessagePromptHintCardImplementation A0L;
    public JoinAsPageForJoinedChannelHintCardImplementation A0M;
    public MessageAsPageHintCardImplementation A0N;
    public PublicChannelsThreadPreviewHintCardImplementation A0O;
    public PrivacyHintCardImplementation A0P;
    public ReadOnlyFeatureLimitHintCardImplementation A0Q;
    public FaceRecFeatureLimitHintCardImplementation A0R;
    public CannotReplyHintCardImplementation A0S;
    public RestrictHintCardPluginImplementation A0T;
    public InviteModelAboveComposerBannerImplementation A0U;
    public InviteModeComposerBlockBannerImplementation A0V;
    public MrLimitComposerBlockBannerImplementation A0W;
    public ComposerBlockHintCardImplementation A0X;
    public ScamMarketplaceHintCardImplementation A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;
    public Object A16;
    public Object A17;
    public ChatCaptainComposerNuxImplementation A18;
    public Object A19;
    public Object A1A;
    public final Context A1B;
    public final C0X0 A1C;
    public final FbUserSession A1D;
    public final AbstractC90674Kz A1F;
    public final ThreadSummary A1G;
    public final C60Y A1I;
    public final C60U A1J;
    public final InterfaceC165037nE A1K;
    public final C135196Vp A1L;
    public final ThreadViewParams A1M;
    public final MigColorScheme A1N;
    public final User A1O;
    public final Capabilities A1P;
    public final String A1Q;
    public final InterfaceC141096ir A1R;
    public final C4H2 A1E = C1Y9.A02;
    public final C1YE A1H = C1YE.A01;

    public C182118ha(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, C60Y c60y, C60U c60u, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, C135196Vp c135196Vp, ThreadViewParams threadViewParams, MigColorScheme migColorScheme, User user, Capabilities capabilities, String str) {
        this.A1B = context;
        this.A1C = c0x0;
        this.A1Q = str;
        this.A1N = migColorScheme;
        this.A1D = fbUserSession;
        this.A1G = threadSummary;
        this.A1O = user;
        this.A1I = c60y;
        this.A1L = c135196Vp;
        this.A1R = interfaceC141096ir;
        this.A1P = capabilities;
        this.A1K = interfaceC165037nE;
        this.A1M = threadViewParams;
        this.A1J = c60u;
        this.A1F = abstractC90674Kz;
    }

    public static MMCTMComposerDefaultOptInHintCardImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, C60U c60u, MigColorScheme migColorScheme) {
        C18P.A1I(context, migColorScheme);
        C18O.A1P(c0x0, 5, abstractC90674Kz);
        MMCTMComposerDefaultOptInHintCardImplementation mMCTMComposerDefaultOptInHintCardImplementation = new MMCTMComposerDefaultOptInHintCardImplementation();
        mMCTMComposerDefaultOptInHintCardImplementation.A00 = context;
        mMCTMComposerDefaultOptInHintCardImplementation.A07 = migColorScheme;
        mMCTMComposerDefaultOptInHintCardImplementation.A02 = fbUserSession;
        mMCTMComposerDefaultOptInHintCardImplementation.A05 = threadSummary;
        mMCTMComposerDefaultOptInHintCardImplementation.A01 = c0x0;
        mMCTMComposerDefaultOptInHintCardImplementation.A06 = c60u;
        mMCTMComposerDefaultOptInHintCardImplementation.A03 = abstractC90674Kz;
        mMCTMComposerDefaultOptInHintCardImplementation.A04 = C273518x.A00(67850);
        mMCTMComposerDefaultOptInHintCardImplementation.A08 = AnonymousClass016.A00(C0RG.A0C, new C29673DwS(mMCTMComposerDefaultOptInHintCardImplementation, 24));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mMCTMComposerDefaultOptInHintCardImplementation;
    }

    public static MMBYOSComposerBlockHintCardImplementation A01(Context context, FbUserSession fbUserSession, User user) {
        MMBYOSComposerBlockHintCardImplementation mMBYOSComposerBlockHintCardImplementation = new MMBYOSComposerBlockHintCardImplementation();
        mMBYOSComposerBlockHintCardImplementation.A00 = context;
        mMBYOSComposerBlockHintCardImplementation.A03 = user;
        mMBYOSComposerBlockHintCardImplementation.A01 = fbUserSession;
        mMBYOSComposerBlockHintCardImplementation.A02 = C273318u.A01(context, 66203);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mMBYOSComposerBlockHintCardImplementation;
    }

    public static AnnouncementChatHintCardImplementation A02(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0J(context, fbUserSession);
        AnnouncementChatHintCardImplementation announcementChatHintCardImplementation = new AnnouncementChatHintCardImplementation();
        announcementChatHintCardImplementation.A02 = threadSummary;
        announcementChatHintCardImplementation.A00 = context;
        announcementChatHintCardImplementation.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return announcementChatHintCardImplementation;
    }

    public static DefaultE2EEComposerBlockImplementation A03(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, ThreadViewParams threadViewParams, User user) {
        C24750yX.A0G(context, 1);
        DefaultE2EEComposerBlockImplementation defaultE2EEComposerBlockImplementation = new DefaultE2EEComposerBlockImplementation();
        defaultE2EEComposerBlockImplementation.A00 = context;
        defaultE2EEComposerBlockImplementation.A01 = fbUserSession;
        defaultE2EEComposerBlockImplementation.A05 = user;
        defaultE2EEComposerBlockImplementation.A02 = threadSummary;
        defaultE2EEComposerBlockImplementation.A04 = threadViewParams;
        defaultE2EEComposerBlockImplementation.A03 = interfaceC165037nE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return defaultE2EEComposerBlockImplementation;
    }

    public static DualThreadCutoverComposerBlockImplementation A04(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, ThreadViewParams threadViewParams, User user) {
        C18P.A1I(fbUserSession, context);
        DualThreadCutoverComposerBlockImplementation dualThreadCutoverComposerBlockImplementation = new DualThreadCutoverComposerBlockImplementation();
        dualThreadCutoverComposerBlockImplementation.A01 = fbUserSession;
        dualThreadCutoverComposerBlockImplementation.A00 = context;
        dualThreadCutoverComposerBlockImplementation.A02 = threadSummary;
        dualThreadCutoverComposerBlockImplementation.A05 = user;
        dualThreadCutoverComposerBlockImplementation.A03 = interfaceC165037nE;
        dualThreadCutoverComposerBlockImplementation.A04 = threadViewParams;
        String strA01 = AbstractC65092x8.A01(context, (C45661za) C271818c.A00(16709).get());
        C24750yX.A0C(strA01);
        dualThreadCutoverComposerBlockImplementation.A06 = strA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dualThreadCutoverComposerBlockImplementation;
    }

    public static PublicChannelsThreadPreviewHintCardImplementation A05(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, C135196Vp c135196Vp, ThreadViewParams threadViewParams, MigColorScheme migColorScheme) {
        int i;
        CharSequence charSequenceA0A;
        String str;
        C18O.A1N(context, 1, migColorScheme);
        C24750yX.A0G(fbUserSession, 7);
        PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = new PublicChannelsThreadPreviewHintCardImplementation();
        publicChannelsThreadPreviewHintCardImplementation.A00 = context;
        publicChannelsThreadPreviewHintCardImplementation.A09 = threadSummary;
        publicChannelsThreadPreviewHintCardImplementation.A0A = interfaceC165037nE;
        publicChannelsThreadPreviewHintCardImplementation.A0C = threadViewParams;
        publicChannelsThreadPreviewHintCardImplementation.A0D = migColorScheme;
        publicChannelsThreadPreviewHintCardImplementation.A0B = c135196Vp;
        publicChannelsThreadPreviewHintCardImplementation.A01 = fbUserSession;
        publicChannelsThreadPreviewHintCardImplementation.A03 = C273518x.A00(100340);
        publicChannelsThreadPreviewHintCardImplementation.A02 = C273518x.A00(68126);
        publicChannelsThreadPreviewHintCardImplementation.A06 = C273518x.A00(68129);
        publicChannelsThreadPreviewHintCardImplementation.A05 = C273518x.A00(16730);
        publicChannelsThreadPreviewHintCardImplementation.A08 = AbstractC165607oQ.A0J();
        C273418w c273418wA00 = C273518x.A00(68618);
        publicChannelsThreadPreviewHintCardImplementation.A04 = c273418wA00;
        publicChannelsThreadPreviewHintCardImplementation.A07 = C273518x.A00(69438);
        if (threadViewParams == null || (str = threadViewParams.A0G) == null || str.length() <= 0 || C18N.A1X(C273418w.A08(c273418wA00), 36318990788148060L)) {
            if (C18N.A1X(C273418w.A08(publicChannelsThreadPreviewHintCardImplementation.A04), 36318990788148060L)) {
                i = 2132034254;
            } else {
                i = 2132034253;
                if (C2TH.A08(publicChannelsThreadPreviewHintCardImplementation.A09)) {
                    i = 2132034255;
                }
            }
            charSequenceA0A = AbstractC165607oQ.A0A(context.getString(i));
        } else {
            charSequenceA0A = C22727AqX.A00.A01(publicChannelsThreadPreviewHintCardImplementation.A00, publicChannelsThreadPreviewHintCardImplementation.A01, publicChannelsThreadPreviewHintCardImplementation.A0D, "[creator_name]", str, null, 2132034252, threadViewParams.A0W, false);
        }
        publicChannelsThreadPreviewHintCardImplementation.A0E = charSequenceA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return publicChannelsThreadPreviewHintCardImplementation;
    }

    public static C23910BQn A06(View.OnClickListener onClickListener, String str, String str2, boolean z, boolean z2) {
        return new C23910BQn(onClickListener, EnumC94054aj.A02, str, str2, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0434, code lost:
    
        if (r10.isEmpty() != false) goto L1482;
     */
    /* JADX WARN: Removed duplicated region for block: B:1042:0x14e1 A[Catch: Exception -> 0x1dd1, all -> 0x1dd3, TryCatch #57 {Exception -> 0x1dd1, blocks: (B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33), top: B:1504:0x006a, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x1508  */
    /* JADX WARN: Removed duplicated region for block: B:1055:0x1509  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x152a  */
    /* JADX WARN: Removed duplicated region for block: B:1173:0x178e A[Catch: Exception -> 0x1dd1, all -> 0x1dd3, TryCatch #57 {Exception -> 0x1dd1, blocks: (B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33), top: B:1504:0x006a, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x17ae  */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x17cd  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x182e  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x1cd4 A[Catch: Exception -> 0x1d12, all -> 0x1d16, TryCatch #23 {Exception -> 0x1d12, blocks: (B:1407:0x1c98, B:1409:0x1c9e, B:1425:0x1cd7, B:1427:0x1cf7, B:1429:0x1cfd, B:1430:0x1d08, B:1424:0x1cd4, B:1410:0x1ca3, B:1412:0x1ca9, B:1414:0x1cad, B:1415:0x1cb2, B:1421:0x1ccb, B:1418:0x1cb8, B:1420:0x1cc8, B:1434:0x1d0e, B:1435:0x1d11), top: B:1500:0x1c98, outer: #63 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0366 A[Catch: Exception -> 0x1dd1, all -> 0x1dd3, TRY_LEAVE, TryCatch #57 {Exception -> 0x1dd1, blocks: (B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33), top: B:1504:0x006a, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c A[Catch: all -> 0x1de7, TRY_LEAVE, TryCatch #37 {all -> 0x1de7, blocks: (B:3:0x0004, B:5:0x0010, B:30:0x0065, B:27:0x005b, B:1462:0x1ddf, B:1463:0x1de2, B:31:0x0068, B:33:0x006c, B:1451:0x1dbf, B:1453:0x1dc7, B:1459:0x1dd4, B:47:0x00f5, B:49:0x00f9, B:74:0x0151, B:71:0x0147, B:75:0x0154, B:77:0x0158, B:104:0x0239, B:107:0x0243, B:109:0x0247, B:136:0x02ad, B:133:0x02a3, B:137:0x02b0, B:139:0x02b4, B:172:0x038d, B:175:0x0397, B:177:0x039b, B:227:0x046c, B:224:0x0462, B:228:0x046f, B:230:0x0473, B:232:0x04b3, B:235:0x04bd, B:237:0x04c1, B:267:0x0547, B:264:0x053d, B:268:0x054a, B:270:0x054e, B:280:0x05de, B:283:0x05e8, B:285:0x05ec, B:321:0x066f, B:318:0x0665, B:322:0x0672, B:324:0x0676, B:329:0x0712, B:332:0x071c, B:334:0x0720, B:389:0x0840, B:386:0x0836, B:390:0x0843, B:392:0x0847, B:403:0x08a2, B:406:0x08ac, B:408:0x08b0, B:442:0x0936, B:439:0x092c, B:443:0x0939, B:445:0x093d, B:472:0x0a08, B:476:0x0a18, B:478:0x0a1c, B:503:0x0a90, B:500:0x0a86, B:504:0x0a93, B:506:0x0a97, B:511:0x0b08, B:514:0x0b12, B:516:0x0b16, B:554:0x0ba9, B:551:0x0b9f, B:555:0x0bac, B:557:0x0bb0, B:559:0x0bf2, B:562:0x0bfc, B:564:0x0c00, B:607:0x0c8f, B:604:0x0c85, B:608:0x0c92, B:610:0x0c96, B:612:0x0cd6, B:615:0x0ce0, B:617:0x0ce4, B:649:0x0d67, B:646:0x0d5d, B:650:0x0d6a, B:652:0x0d6e, B:666:0x0de0, B:669:0x0dea, B:671:0x0dee, B:694:0x0e47, B:691:0x0e3d, B:695:0x0e4a, B:697:0x0e4e, B:740:0x0f1d, B:743:0x0f27, B:745:0x0f2b, B:783:0x0fc8, B:780:0x0fbe, B:784:0x0fcb, B:786:0x0fcf, B:804:0x1094, B:807:0x109e, B:809:0x10a2, B:846:0x114b, B:843:0x1141, B:847:0x114e, B:849:0x1152, B:851:0x1189, B:854:0x1193, B:856:0x1197, B:907:0x1269, B:904:0x125f, B:908:0x126c, B:910:0x1270, B:967:0x13a9, B:970:0x13b3, B:972:0x13b7, B:1029:0x14a8, B:1026:0x149e, B:1030:0x14ab, B:1032:0x14af, B:1075:0x15ec, B:1078:0x15f6, B:1080:0x15fa, B:1126:0x169f, B:1123:0x1695, B:1127:0x16a2, B:1129:0x16a6, B:1131:0x16da, B:1134:0x16e4, B:1136:0x16e8, B:1159:0x1748, B:1156:0x173e, B:1160:0x174b, B:1162:0x174f, B:1185:0x1826, B:1188:0x1830, B:1190:0x1834, B:1206:0x1864, B:1203:0x185a, B:1207:0x1867, B:1209:0x186b, B:1214:0x1888, B:1216:0x188c, B:1269:0x19a7, B:1266:0x199d, B:1270:0x19aa, B:1272:0x19ae, B:1280:0x1a2e, B:1283:0x1a38, B:1285:0x1a3c, B:1343:0x1b1d, B:1340:0x1b13, B:1344:0x1b20, B:1346:0x1b24, B:1362:0x1bd2, B:1365:0x1bdc, B:1367:0x1be0, B:1396:0x1c42, B:1393:0x1c38, B:1397:0x1c45, B:1399:0x1c49, B:1401:0x1c80, B:1404:0x1c8a, B:1406:0x1c8e, B:1443:0x1d24, B:1440:0x1d17, B:1444:0x1d27, B:1446:0x1d2b, B:1448:0x1db6, B:110:0x024f, B:112:0x0257, B:114:0x025d, B:115:0x0261, B:117:0x0265, B:122:0x0270, B:124:0x0274, B:128:0x027d, B:127:0x027a, B:126:0x0278, B:130:0x029f, B:131:0x02a1, B:409:0x08ba, B:411:0x08c0, B:425:0x08f5, B:427:0x0910, B:429:0x091d, B:428:0x091b, B:412:0x08c5, B:414:0x08cb, B:416:0x08cf, B:417:0x08d4, B:423:0x08ed, B:420:0x08da, B:422:0x08ea, B:433:0x0923, B:434:0x0926, B:436:0x0928, B:437:0x092a, B:335:0x072a, B:337:0x0730, B:343:0x0748, B:345:0x0754, B:347:0x0758, B:349:0x076d, B:351:0x077d, B:354:0x0787, B:368:0x07e0, B:369:0x0805, B:371:0x080d, B:373:0x0813, B:375:0x0819, B:380:0x0825, B:381:0x082e, B:357:0x0791, B:359:0x0797, B:364:0x07af, B:367:0x07b8, B:379:0x0822, B:338:0x0735, B:340:0x073d, B:341:0x0742, B:383:0x0832, B:384:0x0834, B:1368:0x1bee, B:1370:0x1bf4, B:1378:0x1c0e, B:1380:0x1c12, B:1382:0x1c18, B:1383:0x1c1c, B:1385:0x1c20, B:1388:0x1c30, B:1387:0x1c2e, B:1371:0x1bf9, B:1373:0x1bff, B:1375:0x1c03, B:1376:0x1c08, B:1390:0x1c34, B:1391:0x1c36, B:672:0x0df6, B:674:0x0dfc, B:676:0x0e00, B:678:0x0e04, B:680:0x0e0a, B:682:0x0e10, B:684:0x0e14, B:685:0x0e32, B:686:0x0e35, B:688:0x0e39, B:689:0x0e3b, B:238:0x04cb, B:240:0x04d1, B:246:0x04e9, B:252:0x050b, B:254:0x0510, B:259:0x0535, B:256:0x052c, B:257:0x0532, B:258:0x0533, B:241:0x04d6, B:243:0x04de, B:244:0x04e3, B:261:0x0539, B:262:0x053b, B:1137:0x16f2, B:1139:0x16f8, B:1147:0x1712, B:1149:0x172b, B:1151:0x1736, B:1150:0x1734, B:1140:0x16fd, B:1142:0x1703, B:1144:0x1707, B:1145:0x170c, B:1153:0x173a, B:1154:0x173c, B:746:0x0f35, B:748:0x0f3b, B:762:0x0f70, B:764:0x0f84, B:765:0x0f86, B:767:0x0f8c, B:770:0x0faf, B:769:0x0fad, B:749:0x0f40, B:751:0x0f46, B:753:0x0f4a, B:754:0x0f4f, B:760:0x0f68, B:757:0x0f55, B:759:0x0f65, B:774:0x0fb5, B:775:0x0fb8, B:777:0x0fba, B:778:0x0fbc, B:810:0x10ac, B:812:0x10b2, B:820:0x10cc, B:822:0x10db, B:825:0x10e3, B:829:0x10f0, B:830:0x1106, B:832:0x110d, B:834:0x1124, B:836:0x1128, B:838:0x1132, B:828:0x10ed, B:827:0x10eb, B:813:0x10b7, B:815:0x10bd, B:817:0x10c1, B:818:0x10c6, B:840:0x113d, B:841:0x113f, B:50:0x0103, B:52:0x0109, B:60:0x0123, B:62:0x0127, B:64:0x012d, B:66:0x013f, B:65:0x013d, B:53:0x010e, B:55:0x0114, B:57:0x0118, B:58:0x011d, B:68:0x0143, B:69:0x0145, B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:1457:0x1dd2, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33, B:1191:0x183e, B:1193:0x1844, B:1195:0x184a, B:1198:0x1851, B:1197:0x184e, B:1200:0x1856, B:1201:0x1858, B:6:0x001a, B:8:0x0020, B:16:0x003a, B:18:0x003e, B:20:0x0044, B:22:0x0053, B:21:0x0051, B:9:0x0025, B:11:0x002b, B:13:0x002f, B:14:0x0034, B:24:0x0057, B:25:0x0059, B:618:0x0cec, B:620:0x0cf2, B:627:0x0d15, B:632:0x0d1f, B:635:0x0d29, B:637:0x0d31, B:639:0x0d37, B:641:0x0d3d, B:634:0x0d26, B:629:0x0d19, B:633:0x0d24, B:643:0x0d59, B:644:0x0d5b, B:857:0x11a1, B:859:0x11a7, B:873:0x11dc, B:876:0x11ea, B:878:0x11f2, B:880:0x11fb, B:881:0x11ff, B:883:0x1206, B:885:0x121b, B:890:0x122c, B:891:0x1230, B:893:0x1236, B:894:0x1250, B:889:0x1229, B:860:0x11ac, B:862:0x11b2, B:864:0x11b6, B:865:0x11bb, B:871:0x11d4, B:868:0x11c1, B:870:0x11d1, B:898:0x1256, B:899:0x1259, B:901:0x125b, B:902:0x125d, B:178:0x03a3, B:180:0x03ab, B:182:0x03c2, B:183:0x03c8, B:185:0x03d1, B:191:0x03e4, B:193:0x03e8, B:195:0x03ec, B:196:0x03f4, B:198:0x03fa, B:200:0x040c, B:202:0x0410, B:204:0x0414, B:207:0x041e, B:206:0x041a, B:210:0x0430, B:216:0x0440, B:218:0x0451, B:219:0x045a, B:214:0x043c, B:215:0x043d, B:221:0x045e, B:222:0x0460, B:286:0x05f6, B:288:0x05fc, B:302:0x063a, B:304:0x063e, B:306:0x0646, B:308:0x0656, B:307:0x0654, B:289:0x0601, B:291:0x0607, B:293:0x060b, B:294:0x0610, B:300:0x0632, B:297:0x0616, B:299:0x062f, B:312:0x065c, B:313:0x065f, B:315:0x0661, B:316:0x0663, B:565:0x0c0a, B:567:0x0c10, B:581:0x0c45, B:585:0x0c55, B:587:0x0c59, B:588:0x0c5d, B:590:0x0c63, B:592:0x0c6b, B:593:0x0c74, B:584:0x0c52, B:568:0x0c15, B:570:0x0c1b, B:572:0x0c1f, B:573:0x0c24, B:579:0x0c3d, B:576:0x0c2a, B:578:0x0c3a, B:598:0x0c7c, B:599:0x0c7f, B:601:0x0c81, B:602:0x0c83, B:479:0x0a26, B:481:0x0a2c, B:489:0x0a46, B:491:0x0a61, B:493:0x0a72, B:495:0x0a7e, B:494:0x0a7c, B:482:0x0a31, B:484:0x0a37, B:486:0x0a3b, B:487:0x0a40, B:497:0x0a82, B:498:0x0a84, B:1286:0x1a46, B:1288:0x1a4c, B:1296:0x1a66, B:1298:0x1a75, B:1301:0x1a7b, B:1303:0x1a81, B:1306:0x1a92, B:1308:0x1a96, B:1310:0x1a9a, B:1312:0x1aa7, B:1315:0x1aae, B:1316:0x1ab2, B:1318:0x1ab8, B:1320:0x1ac6, B:1322:0x1aca, B:1323:0x1ace, B:1329:0x1add, B:1331:0x1ae1, B:1333:0x1aeb, B:1335:0x1aef, B:1326:0x1ad6, B:1325:0x1ad4, B:1289:0x1a51, B:1291:0x1a57, B:1293:0x1a5b, B:1294:0x1a60, B:1337:0x1b0f, B:1338:0x1b11, B:1081:0x1604, B:1083:0x160a, B:1091:0x1624, B:1093:0x1633, B:1095:0x1639, B:1100:0x1648, B:1101:0x164c, B:1117:0x1682, B:1118:0x168d, B:1104:0x1651, B:1106:0x1657, B:1108:0x165b, B:1113:0x1669, B:1115:0x167a, B:1112:0x1666, B:1084:0x160f, B:1086:0x1615, B:1088:0x1619, B:1089:0x161e, B:1120:0x1691, B:1121:0x1693, B:1407:0x1c98, B:1409:0x1c9e, B:1425:0x1cd7, B:1427:0x1cf7, B:1429:0x1cfd, B:1430:0x1d08, B:1424:0x1cd4, B:1410:0x1ca3, B:1412:0x1ca9, B:1414:0x1cad, B:1415:0x1cb2, B:1421:0x1ccb, B:1418:0x1cb8, B:1420:0x1cc8, B:1434:0x1d0e, B:1435:0x1d11, B:1437:0x1d13, B:1438:0x1d15, B:1217:0x1896, B:1219:0x189c, B:1227:0x18b6, B:1244:0x18f7, B:1246:0x1906, B:1248:0x190d, B:1250:0x1911, B:1252:0x1915, B:1231:0x18c9, B:1232:0x18cd, B:1234:0x18d3, B:1236:0x18e1, B:1238:0x18e5, B:1239:0x18e9, B:1254:0x191d, B:1256:0x1923, B:1258:0x1931, B:1259:0x1988, B:1261:0x198c, B:1242:0x18f1, B:1241:0x18ef, B:1220:0x18a1, B:1222:0x18a7, B:1224:0x18ab, B:1225:0x18b0, B:1263:0x1999, B:1264:0x199b, B:973:0x13c1, B:975:0x13c7, B:989:0x1415, B:991:0x142a, B:993:0x1430, B:1000:0x143f, B:1002:0x1443, B:1003:0x1447, B:1005:0x144d, B:1007:0x1461, B:1009:0x1469, B:1015:0x1484, B:1016:0x148f, B:1013:0x147e, B:1012:0x147b, B:976:0x13cc, B:978:0x13d2, B:980:0x13d6, B:981:0x13db, B:987:0x140d, B:984:0x13e1, B:986:0x140a, B:1020:0x1495, B:1021:0x1498, B:1023:0x149a, B:1024:0x149c, B:517:0x0b20, B:519:0x0b26, B:533:0x0b5b, B:535:0x0b61, B:537:0x0b69, B:539:0x0b82, B:541:0x0b90, B:540:0x0b8e, B:520:0x0b2b, B:522:0x0b31, B:524:0x0b35, B:525:0x0b3a, B:531:0x0b53, B:528:0x0b40, B:530:0x0b50, B:545:0x0b96, B:546:0x0b99, B:548:0x0b9b, B:549:0x0b9d), top: B:1517:0x0004, inners: #1, #2, #7, #9, #12, #13, #14, #15, #17, #20, #26, #29, #30, #32, #33, #35, #36, #50, #51, #58, #59, #63, #66, #67, #68 }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0a10  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5 A[Catch: all -> 0x1de7, TRY_ENTER, TryCatch #37 {all -> 0x1de7, blocks: (B:3:0x0004, B:5:0x0010, B:30:0x0065, B:27:0x005b, B:1462:0x1ddf, B:1463:0x1de2, B:31:0x0068, B:33:0x006c, B:1451:0x1dbf, B:1453:0x1dc7, B:1459:0x1dd4, B:47:0x00f5, B:49:0x00f9, B:74:0x0151, B:71:0x0147, B:75:0x0154, B:77:0x0158, B:104:0x0239, B:107:0x0243, B:109:0x0247, B:136:0x02ad, B:133:0x02a3, B:137:0x02b0, B:139:0x02b4, B:172:0x038d, B:175:0x0397, B:177:0x039b, B:227:0x046c, B:224:0x0462, B:228:0x046f, B:230:0x0473, B:232:0x04b3, B:235:0x04bd, B:237:0x04c1, B:267:0x0547, B:264:0x053d, B:268:0x054a, B:270:0x054e, B:280:0x05de, B:283:0x05e8, B:285:0x05ec, B:321:0x066f, B:318:0x0665, B:322:0x0672, B:324:0x0676, B:329:0x0712, B:332:0x071c, B:334:0x0720, B:389:0x0840, B:386:0x0836, B:390:0x0843, B:392:0x0847, B:403:0x08a2, B:406:0x08ac, B:408:0x08b0, B:442:0x0936, B:439:0x092c, B:443:0x0939, B:445:0x093d, B:472:0x0a08, B:476:0x0a18, B:478:0x0a1c, B:503:0x0a90, B:500:0x0a86, B:504:0x0a93, B:506:0x0a97, B:511:0x0b08, B:514:0x0b12, B:516:0x0b16, B:554:0x0ba9, B:551:0x0b9f, B:555:0x0bac, B:557:0x0bb0, B:559:0x0bf2, B:562:0x0bfc, B:564:0x0c00, B:607:0x0c8f, B:604:0x0c85, B:608:0x0c92, B:610:0x0c96, B:612:0x0cd6, B:615:0x0ce0, B:617:0x0ce4, B:649:0x0d67, B:646:0x0d5d, B:650:0x0d6a, B:652:0x0d6e, B:666:0x0de0, B:669:0x0dea, B:671:0x0dee, B:694:0x0e47, B:691:0x0e3d, B:695:0x0e4a, B:697:0x0e4e, B:740:0x0f1d, B:743:0x0f27, B:745:0x0f2b, B:783:0x0fc8, B:780:0x0fbe, B:784:0x0fcb, B:786:0x0fcf, B:804:0x1094, B:807:0x109e, B:809:0x10a2, B:846:0x114b, B:843:0x1141, B:847:0x114e, B:849:0x1152, B:851:0x1189, B:854:0x1193, B:856:0x1197, B:907:0x1269, B:904:0x125f, B:908:0x126c, B:910:0x1270, B:967:0x13a9, B:970:0x13b3, B:972:0x13b7, B:1029:0x14a8, B:1026:0x149e, B:1030:0x14ab, B:1032:0x14af, B:1075:0x15ec, B:1078:0x15f6, B:1080:0x15fa, B:1126:0x169f, B:1123:0x1695, B:1127:0x16a2, B:1129:0x16a6, B:1131:0x16da, B:1134:0x16e4, B:1136:0x16e8, B:1159:0x1748, B:1156:0x173e, B:1160:0x174b, B:1162:0x174f, B:1185:0x1826, B:1188:0x1830, B:1190:0x1834, B:1206:0x1864, B:1203:0x185a, B:1207:0x1867, B:1209:0x186b, B:1214:0x1888, B:1216:0x188c, B:1269:0x19a7, B:1266:0x199d, B:1270:0x19aa, B:1272:0x19ae, B:1280:0x1a2e, B:1283:0x1a38, B:1285:0x1a3c, B:1343:0x1b1d, B:1340:0x1b13, B:1344:0x1b20, B:1346:0x1b24, B:1362:0x1bd2, B:1365:0x1bdc, B:1367:0x1be0, B:1396:0x1c42, B:1393:0x1c38, B:1397:0x1c45, B:1399:0x1c49, B:1401:0x1c80, B:1404:0x1c8a, B:1406:0x1c8e, B:1443:0x1d24, B:1440:0x1d17, B:1444:0x1d27, B:1446:0x1d2b, B:1448:0x1db6, B:110:0x024f, B:112:0x0257, B:114:0x025d, B:115:0x0261, B:117:0x0265, B:122:0x0270, B:124:0x0274, B:128:0x027d, B:127:0x027a, B:126:0x0278, B:130:0x029f, B:131:0x02a1, B:409:0x08ba, B:411:0x08c0, B:425:0x08f5, B:427:0x0910, B:429:0x091d, B:428:0x091b, B:412:0x08c5, B:414:0x08cb, B:416:0x08cf, B:417:0x08d4, B:423:0x08ed, B:420:0x08da, B:422:0x08ea, B:433:0x0923, B:434:0x0926, B:436:0x0928, B:437:0x092a, B:335:0x072a, B:337:0x0730, B:343:0x0748, B:345:0x0754, B:347:0x0758, B:349:0x076d, B:351:0x077d, B:354:0x0787, B:368:0x07e0, B:369:0x0805, B:371:0x080d, B:373:0x0813, B:375:0x0819, B:380:0x0825, B:381:0x082e, B:357:0x0791, B:359:0x0797, B:364:0x07af, B:367:0x07b8, B:379:0x0822, B:338:0x0735, B:340:0x073d, B:341:0x0742, B:383:0x0832, B:384:0x0834, B:1368:0x1bee, B:1370:0x1bf4, B:1378:0x1c0e, B:1380:0x1c12, B:1382:0x1c18, B:1383:0x1c1c, B:1385:0x1c20, B:1388:0x1c30, B:1387:0x1c2e, B:1371:0x1bf9, B:1373:0x1bff, B:1375:0x1c03, B:1376:0x1c08, B:1390:0x1c34, B:1391:0x1c36, B:672:0x0df6, B:674:0x0dfc, B:676:0x0e00, B:678:0x0e04, B:680:0x0e0a, B:682:0x0e10, B:684:0x0e14, B:685:0x0e32, B:686:0x0e35, B:688:0x0e39, B:689:0x0e3b, B:238:0x04cb, B:240:0x04d1, B:246:0x04e9, B:252:0x050b, B:254:0x0510, B:259:0x0535, B:256:0x052c, B:257:0x0532, B:258:0x0533, B:241:0x04d6, B:243:0x04de, B:244:0x04e3, B:261:0x0539, B:262:0x053b, B:1137:0x16f2, B:1139:0x16f8, B:1147:0x1712, B:1149:0x172b, B:1151:0x1736, B:1150:0x1734, B:1140:0x16fd, B:1142:0x1703, B:1144:0x1707, B:1145:0x170c, B:1153:0x173a, B:1154:0x173c, B:746:0x0f35, B:748:0x0f3b, B:762:0x0f70, B:764:0x0f84, B:765:0x0f86, B:767:0x0f8c, B:770:0x0faf, B:769:0x0fad, B:749:0x0f40, B:751:0x0f46, B:753:0x0f4a, B:754:0x0f4f, B:760:0x0f68, B:757:0x0f55, B:759:0x0f65, B:774:0x0fb5, B:775:0x0fb8, B:777:0x0fba, B:778:0x0fbc, B:810:0x10ac, B:812:0x10b2, B:820:0x10cc, B:822:0x10db, B:825:0x10e3, B:829:0x10f0, B:830:0x1106, B:832:0x110d, B:834:0x1124, B:836:0x1128, B:838:0x1132, B:828:0x10ed, B:827:0x10eb, B:813:0x10b7, B:815:0x10bd, B:817:0x10c1, B:818:0x10c6, B:840:0x113d, B:841:0x113f, B:50:0x0103, B:52:0x0109, B:60:0x0123, B:62:0x0127, B:64:0x012d, B:66:0x013f, B:65:0x013d, B:53:0x010e, B:55:0x0114, B:57:0x0118, B:58:0x011d, B:68:0x0143, B:69:0x0145, B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:1457:0x1dd2, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33, B:1191:0x183e, B:1193:0x1844, B:1195:0x184a, B:1198:0x1851, B:1197:0x184e, B:1200:0x1856, B:1201:0x1858, B:6:0x001a, B:8:0x0020, B:16:0x003a, B:18:0x003e, B:20:0x0044, B:22:0x0053, B:21:0x0051, B:9:0x0025, B:11:0x002b, B:13:0x002f, B:14:0x0034, B:24:0x0057, B:25:0x0059, B:618:0x0cec, B:620:0x0cf2, B:627:0x0d15, B:632:0x0d1f, B:635:0x0d29, B:637:0x0d31, B:639:0x0d37, B:641:0x0d3d, B:634:0x0d26, B:629:0x0d19, B:633:0x0d24, B:643:0x0d59, B:644:0x0d5b, B:857:0x11a1, B:859:0x11a7, B:873:0x11dc, B:876:0x11ea, B:878:0x11f2, B:880:0x11fb, B:881:0x11ff, B:883:0x1206, B:885:0x121b, B:890:0x122c, B:891:0x1230, B:893:0x1236, B:894:0x1250, B:889:0x1229, B:860:0x11ac, B:862:0x11b2, B:864:0x11b6, B:865:0x11bb, B:871:0x11d4, B:868:0x11c1, B:870:0x11d1, B:898:0x1256, B:899:0x1259, B:901:0x125b, B:902:0x125d, B:178:0x03a3, B:180:0x03ab, B:182:0x03c2, B:183:0x03c8, B:185:0x03d1, B:191:0x03e4, B:193:0x03e8, B:195:0x03ec, B:196:0x03f4, B:198:0x03fa, B:200:0x040c, B:202:0x0410, B:204:0x0414, B:207:0x041e, B:206:0x041a, B:210:0x0430, B:216:0x0440, B:218:0x0451, B:219:0x045a, B:214:0x043c, B:215:0x043d, B:221:0x045e, B:222:0x0460, B:286:0x05f6, B:288:0x05fc, B:302:0x063a, B:304:0x063e, B:306:0x0646, B:308:0x0656, B:307:0x0654, B:289:0x0601, B:291:0x0607, B:293:0x060b, B:294:0x0610, B:300:0x0632, B:297:0x0616, B:299:0x062f, B:312:0x065c, B:313:0x065f, B:315:0x0661, B:316:0x0663, B:565:0x0c0a, B:567:0x0c10, B:581:0x0c45, B:585:0x0c55, B:587:0x0c59, B:588:0x0c5d, B:590:0x0c63, B:592:0x0c6b, B:593:0x0c74, B:584:0x0c52, B:568:0x0c15, B:570:0x0c1b, B:572:0x0c1f, B:573:0x0c24, B:579:0x0c3d, B:576:0x0c2a, B:578:0x0c3a, B:598:0x0c7c, B:599:0x0c7f, B:601:0x0c81, B:602:0x0c83, B:479:0x0a26, B:481:0x0a2c, B:489:0x0a46, B:491:0x0a61, B:493:0x0a72, B:495:0x0a7e, B:494:0x0a7c, B:482:0x0a31, B:484:0x0a37, B:486:0x0a3b, B:487:0x0a40, B:497:0x0a82, B:498:0x0a84, B:1286:0x1a46, B:1288:0x1a4c, B:1296:0x1a66, B:1298:0x1a75, B:1301:0x1a7b, B:1303:0x1a81, B:1306:0x1a92, B:1308:0x1a96, B:1310:0x1a9a, B:1312:0x1aa7, B:1315:0x1aae, B:1316:0x1ab2, B:1318:0x1ab8, B:1320:0x1ac6, B:1322:0x1aca, B:1323:0x1ace, B:1329:0x1add, B:1331:0x1ae1, B:1333:0x1aeb, B:1335:0x1aef, B:1326:0x1ad6, B:1325:0x1ad4, B:1289:0x1a51, B:1291:0x1a57, B:1293:0x1a5b, B:1294:0x1a60, B:1337:0x1b0f, B:1338:0x1b11, B:1081:0x1604, B:1083:0x160a, B:1091:0x1624, B:1093:0x1633, B:1095:0x1639, B:1100:0x1648, B:1101:0x164c, B:1117:0x1682, B:1118:0x168d, B:1104:0x1651, B:1106:0x1657, B:1108:0x165b, B:1113:0x1669, B:1115:0x167a, B:1112:0x1666, B:1084:0x160f, B:1086:0x1615, B:1088:0x1619, B:1089:0x161e, B:1120:0x1691, B:1121:0x1693, B:1407:0x1c98, B:1409:0x1c9e, B:1425:0x1cd7, B:1427:0x1cf7, B:1429:0x1cfd, B:1430:0x1d08, B:1424:0x1cd4, B:1410:0x1ca3, B:1412:0x1ca9, B:1414:0x1cad, B:1415:0x1cb2, B:1421:0x1ccb, B:1418:0x1cb8, B:1420:0x1cc8, B:1434:0x1d0e, B:1435:0x1d11, B:1437:0x1d13, B:1438:0x1d15, B:1217:0x1896, B:1219:0x189c, B:1227:0x18b6, B:1244:0x18f7, B:1246:0x1906, B:1248:0x190d, B:1250:0x1911, B:1252:0x1915, B:1231:0x18c9, B:1232:0x18cd, B:1234:0x18d3, B:1236:0x18e1, B:1238:0x18e5, B:1239:0x18e9, B:1254:0x191d, B:1256:0x1923, B:1258:0x1931, B:1259:0x1988, B:1261:0x198c, B:1242:0x18f1, B:1241:0x18ef, B:1220:0x18a1, B:1222:0x18a7, B:1224:0x18ab, B:1225:0x18b0, B:1263:0x1999, B:1264:0x199b, B:973:0x13c1, B:975:0x13c7, B:989:0x1415, B:991:0x142a, B:993:0x1430, B:1000:0x143f, B:1002:0x1443, B:1003:0x1447, B:1005:0x144d, B:1007:0x1461, B:1009:0x1469, B:1015:0x1484, B:1016:0x148f, B:1013:0x147e, B:1012:0x147b, B:976:0x13cc, B:978:0x13d2, B:980:0x13d6, B:981:0x13db, B:987:0x140d, B:984:0x13e1, B:986:0x140a, B:1020:0x1495, B:1021:0x1498, B:1023:0x149a, B:1024:0x149c, B:517:0x0b20, B:519:0x0b26, B:533:0x0b5b, B:535:0x0b61, B:537:0x0b69, B:539:0x0b82, B:541:0x0b90, B:540:0x0b8e, B:520:0x0b2b, B:522:0x0b31, B:524:0x0b35, B:525:0x0b3a, B:531:0x0b53, B:528:0x0b40, B:530:0x0b50, B:545:0x0b96, B:546:0x0b99, B:548:0x0b9b, B:549:0x0b9d), top: B:1517:0x0004, inners: #1, #2, #7, #9, #12, #13, #14, #15, #17, #20, #26, #29, #30, #32, #33, #35, #36, #50, #51, #58, #59, #63, #66, #67, #68 }] */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0d1f A[Catch: Exception -> 0x0d58, all -> 0x0d5c, TryCatch #52 {Exception -> 0x0d58, blocks: (B:618:0x0cec, B:620:0x0cf2, B:627:0x0d15, B:632:0x0d1f, B:635:0x0d29, B:637:0x0d31, B:639:0x0d37, B:641:0x0d3d, B:634:0x0d26, B:629:0x0d19, B:633:0x0d24), top: B:1511:0x0cec, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0d29 A[Catch: Exception -> 0x0d58, all -> 0x0d5c, TryCatch #52 {Exception -> 0x0d58, blocks: (B:618:0x0cec, B:620:0x0cf2, B:627:0x0d15, B:632:0x0d1f, B:635:0x0d29, B:637:0x0d31, B:639:0x0d37, B:641:0x0d3d, B:634:0x0d26, B:629:0x0d19, B:633:0x0d24), top: B:1511:0x0cec, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:958:0x1347  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x136f A[Catch: Exception -> 0x1dd1, all -> 0x1dd3, TryCatch #57 {Exception -> 0x1dd1, blocks: (B:34:0x0074, B:37:0x0095, B:42:0x009d, B:45:0x00a5, B:46:0x00cd, B:78:0x0160, B:79:0x016d, B:81:0x0174, B:83:0x017f, B:85:0x0183, B:86:0x0191, B:88:0x01bb, B:90:0x01c1, B:91:0x01c9, B:93:0x01cf, B:95:0x01dc, B:98:0x01e4, B:99:0x01ec, B:101:0x01f2, B:103:0x021a, B:140:0x02bc, B:142:0x02d9, B:144:0x02e2, B:146:0x02e6, B:147:0x02ea, B:149:0x02f6, B:151:0x02fc, B:152:0x02fe, B:153:0x0309, B:155:0x030e, B:156:0x0310, B:163:0x031e, B:164:0x0320, B:166:0x0324, B:168:0x032a, B:170:0x033b, B:171:0x0366, B:231:0x047b, B:271:0x0556, B:279:0x05d8, B:1212:0x1881, B:1213:0x1887, B:325:0x067e, B:327:0x06cf, B:328:0x06d9, B:393:0x084f, B:396:0x0867, B:402:0x0881, B:399:0x0875, B:446:0x0945, B:448:0x0959, B:450:0x0964, B:452:0x0968, B:453:0x0980, B:455:0x098e, B:457:0x0999, B:458:0x09a3, B:460:0x09af, B:464:0x09c6, B:466:0x09ca, B:469:0x09dc, B:462:0x09b6, B:475:0x0a12, B:507:0x0a9f, B:509:0x0ac1, B:510:0x0ad2, B:558:0x0bb8, B:611:0x0c9e, B:653:0x0d76, B:655:0x0d7c, B:660:0x0d88, B:662:0x0db4, B:663:0x0db6, B:657:0x0d82, B:659:0x0d86, B:665:0x0ddd, B:698:0x0e56, B:700:0x0e5c, B:705:0x0e68, B:707:0x0e7b, B:709:0x0e7f, B:711:0x0e85, B:712:0x0e8e, B:731:0x0ee2, B:733:0x0ee6, B:735:0x0ef3, B:738:0x0efd, B:737:0x0ef9, B:739:0x0f04, B:715:0x0eb8, B:717:0x0ec1, B:719:0x0ec5, B:722:0x0ecd, B:702:0x0e62, B:704:0x0e66, B:723:0x0ed2, B:787:0x0fd7, B:789:0x0fe3, B:790:0x0fe5, B:792:0x1000, B:794:0x1004, B:795:0x1008, B:800:0x1014, B:802:0x101e, B:803:0x1020, B:850:0x115a, B:911:0x1278, B:913:0x1286, B:915:0x1298, B:917:0x129e, B:919:0x12a2, B:921:0x12a8, B:922:0x12ac, B:924:0x12c1, B:925:0x12c3, B:927:0x12c9, B:929:0x12cd, B:930:0x12d1, B:932:0x12d5, B:934:0x12d9, B:935:0x12dd, B:936:0x12e6, B:938:0x1300, B:940:0x1304, B:942:0x130b, B:943:0x131c, B:954:0x133c, B:956:0x1340, B:962:0x134d, B:963:0x1360, B:965:0x137e, B:964:0x136f, B:966:0x138a, B:945:0x1321, B:948:0x132b, B:1033:0x14b7, B:1035:0x14c3, B:1037:0x14d3, B:1039:0x14d9, B:1040:0x14dd, B:1042:0x14e1, B:1044:0x14e9, B:1046:0x14ed, B:1048:0x14f3, B:1049:0x14f7, B:1056:0x150b, B:1057:0x150f, B:1059:0x151b, B:1061:0x151f, B:1063:0x1525, B:1066:0x152e, B:1068:0x1532, B:1069:0x1536, B:1070:0x153f, B:1072:0x1567, B:1073:0x15bb, B:1074:0x15de, B:1130:0x16ae, B:1163:0x1757, B:1165:0x1768, B:1167:0x176c, B:1168:0x1772, B:1170:0x1776, B:1171:0x177a, B:1173:0x178e, B:1174:0x17a1, B:1181:0x17b6, B:1184:0x17d0, B:1210:0x1873, B:1273:0x19b6, B:1275:0x19c5, B:1277:0x19c9, B:1278:0x19cd, B:1347:0x1b2c, B:1349:0x1b55, B:1351:0x1b59, B:1352:0x1b61, B:1357:0x1b69, B:1359:0x1b8e, B:1360:0x1b94, B:1400:0x1c51, B:1447:0x1d33), top: B:1504:0x006a, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:969:0x13b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C182218hm A07(C182118ha c182118ha, C1YE c1ye, Object obj, AtomicInteger atomicInteger) {
        long j;
        boolean zA0F;
        int i;
        Object obj2;
        MessagesCollection messagesCollection;
        ImmutableList immutableList;
        InterfaceC22304AjR interfaceC22304AjR;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Capabilities capabilities;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj4;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj5;
        ThreadKey threadKey;
        boolean zBooleanValue4;
        Boolean bool4;
        Object obj6;
        Object next;
        boolean zBooleanValue5;
        Boolean bool5;
        Object obj7;
        C2M9 c2m9;
        int iOrdinal;
        ImmutableList immutableList2;
        boolean zBooleanValue6;
        Boolean bool6;
        Object obj8;
        C182218hm c182218hm;
        long j2;
        boolean zA00;
        Boolean bool7;
        Object obj9;
        ThreadSummary threadSummary;
        C33901cz c33901cz;
        boolean zA002;
        Boolean bool8;
        Object obj10;
        ThreadKey threadKey2;
        C33901cz c33901cz2;
        EnumC182828j0 enumC182828j0;
        MessagesCollection messagesCollection2;
        ImmutableList immutableList3;
        Name name;
        boolean zA003;
        Boolean bool9;
        Object obj11;
        MessagesCollection messagesCollection3;
        ImmutableList immutableList4;
        int i2;
        Long lValueOf;
        final boolean zA03;
        ThreadKey threadKey3;
        boolean zA004;
        Boolean bool10;
        Object obj12;
        boolean zA005;
        Boolean bool11;
        Object obj13;
        Capabilities capabilities2;
        CharSequence charSequenceA0k;
        ThreadParticipant threadParticipantA02;
        C2LD c2ldA01;
        String string;
        ThreadKey threadKey4;
        ParticipantInfo participantInfo;
        String str;
        ParticipantInfo participantInfo2;
        String str2;
        int iOrdinal2;
        String string2;
        C1CQ c1cq;
        int iOrdinal3;
        String strA0t;
        A7g a7g;
        C1CQ c1cq2;
        ThreadKey threadKey5;
        String str3;
        ThreadParticipant threadParticipantA022;
        ParticipantInfo participantInfo3;
        String str4;
        boolean zA006;
        Boolean bool12;
        Object obj14;
        Object next2;
        ThreadKey threadKey6;
        boolean zBooleanValue7;
        Boolean bool13;
        Object obj15;
        EnumC28021Bz enumC28021BzBJI;
        int i3;
        String strA03;
        Object[] objArr;
        Name name2;
        ThreadKey threadKey7;
        String strA15;
        ThreadKey threadKey8;
        Object obj16;
        ThreadSummary threadSummary2;
        ThreadKey threadKey9;
        EnumC28021Bz enumC28021BzBJI2;
        Object obj17;
        boolean zA007;
        Boolean bool14;
        Object obj18;
        Context context;
        String string3;
        Long lValueOf2;
        boolean zBooleanValue8;
        Boolean bool15;
        Object obj19;
        int i4;
        boolean zBooleanValue9;
        Object obj20;
        boolean zBooleanValue10;
        Object obj21;
        int i5;
        GroupThreadData groupThreadDataAqk;
        ThreadKey threadKey10;
        Object obj22;
        ThreadPreviewParams threadPreviewParams;
        String str5;
        Object next3;
        boolean zA008;
        ArrayList arrayListA1R;
        boolean zA009;
        Boolean bool16;
        Object obj23;
        ThreadSummary threadSummary3;
        boolean zA0010;
        Boolean bool17;
        Object obj24;
        ThreadSummary threadSummary4;
        try {
            if (c182118ha.A0f != null) {
                if (c182118ha.A0f == obj) {
                }
                return c182218hm;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.communitymessaging.announcementchats.hintcard.AnnouncementChatHintCardImplementation");
            try {
                try {
                    Boolean boolA0D = A0D(c182118ha, "com.facebook.messaging.communitymessaging.plugins.announcementchats.CommunitymessagingAnnouncementchatsKillSwitch");
                    if (boolA0D != null) {
                        zA0010 = boolA0D.booleanValue();
                    } else {
                        int i6 = C1Y5.A00;
                        zA0010 = (AbstractC141466jc.A00 != i6 || (bool17 = AbstractC141466jc.A01) == null) ? AbstractC141466jc.A00(c1ye, atomicInteger, i6) : bool17.booleanValue();
                    }
                    if (zA0010 && (threadSummary4 = c182118ha.A1G) != null && AbstractC52392Tx.A00(threadSummary4)) {
                        c182118ha.A05 = A02(c182118ha.A1B, c182118ha.A1D, threadSummary4);
                        obj24 = C1Y5.A02;
                    } else {
                        obj24 = C1Y5.A03;
                    }
                    c182118ha.A0f = obj24;
                    C18P.A17(c1ye);
                    try {
                        try {
                            if (c182118ha.A0f == obj) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.announcementchats.hintcard.AnnouncementChatHintCardImplementation", "getHintCard");
                                AnnouncementChatHintCardImplementation announcementChatHintCardImplementation = c182118ha.A05;
                                ThreadSummary threadSummary5 = announcementChatHintCardImplementation.A02;
                                Context context2 = announcementChatHintCardImplementation.A00;
                                FbUserSession fbUserSession = announcementChatHintCardImplementation.A01;
                                C24750yX.A0H(context2, 1, fbUserSession);
                                boolean z = true;
                                ThreadParticipant threadParticipantA01 = ((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession, threadSummary5);
                                if (!C182188hi.A00(threadParticipantA01) && (threadParticipantA01 == null || !threadParticipantA01.A0G)) {
                                    z = false;
                                }
                                c182218hm = (threadSummary5 != null && AbstractC52392Tx.A00(threadSummary5) && z) ? new C182218hm(null, null, null, null, null, null, context2.getString(2132018586), null, null, 0.0f, 0.0f, 1048537, false, false, false) : new C182218hm(null, null, null, null, null, null, context2.getString(2132018591), null, null, 0.0f, 0.0f, 1048537, true, false, false);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            } else {
                                if (c182118ha.A0u == null) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("messaging.publicchats.broadcastchats.threadview.listenerhintcard.PublicBroadcastChatListenerHintCardImplementation");
                                    try {
                                        try {
                                            Boolean boolA0D2 = A0D(c182118ha, "com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.PublicchatsBroadcastchatsThreadviewKillSwitch");
                                            if (boolA0D2 != null) {
                                                zA009 = boolA0D2.booleanValue();
                                            } else {
                                                int i7 = C1Y5.A00;
                                                zA009 = (AbstractC179798ci.A00 != i7 || (bool16 = AbstractC179798ci.A01) == null) ? AbstractC179798ci.A00(c1ye, atomicInteger, i7) : bool16.booleanValue();
                                            }
                                            if (zA009 && (threadSummary3 = c182118ha.A1G) != null && C2TH.A0D(threadSummary3)) {
                                                c182118ha.A0K = new PublicBroadcastChatListenerHintCardImplementation(c182118ha.A1B, c182118ha.A1D, threadSummary3, c182118ha.A1N);
                                                obj23 = C1Y5.A02;
                                            } else {
                                                obj23 = C1Y5.A03;
                                            }
                                            c182118ha.A0u = obj23;
                                            C18P.A17(c1ye);
                                        } catch (Exception e) {
                                            c182118ha.A0u = obj;
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (c182118ha.A0u != obj) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.publicchats.broadcastchats.threadview.listenerhintcard.PublicBroadcastChatListenerHintCardImplementation", "getHintCard");
                                    PublicBroadcastChatListenerHintCardImplementation publicBroadcastChatListenerHintCardImplementation = c182118ha.A0K;
                                    ThreadSummary threadSummary6 = publicBroadcastChatListenerHintCardImplementation.A02;
                                    ImmutableList immutableList5 = threadSummary6.A1B;
                                    C24750yX.A0C(immutableList5);
                                    Iterator<E> it = immutableList5.iterator();
                                    while (true) {
                                        str5 = null;
                                        if (!it.hasNext()) {
                                            next3 = null;
                                            break;
                                        }
                                        next3 = it.next();
                                        if (((ThreadParticipant) next3).A0F) {
                                            break;
                                        }
                                    }
                                    ThreadParticipant threadParticipant = (ThreadParticipant) next3;
                                    if (threadParticipant != null) {
                                        ParticipantInfo participantInfo4 = threadParticipant.A05;
                                        str5 = participantInfo4.A0A.A00;
                                        zA008 = participantInfo4.A0I.A00(23);
                                    } else {
                                        zA008 = false;
                                    }
                                    Boolean boolValueOf = Boolean.valueOf(zA008);
                                    C1921894a c1921894a = C1921894a.A00;
                                    Context context3 = publicBroadcastChatListenerHintCardImplementation.A00;
                                    CharSequence charSequenceA00 = c1921894a.A00(context3, publicBroadcastChatListenerHintCardImplementation.A03, str5, boolValueOf.booleanValue());
                                    ThreadKey threadKey11 = threadSummary6.A0i;
                                    C24750yX.A0C(threadKey11);
                                    ImmutableList immutableList6 = ((C137456cJ) AbstractC29061Hl.A06(publicBroadcastChatListenerHintCardImplementation.A01, 69131)).A01(threadKey11).A00;
                                    if (immutableList6 == null || immutableList6.isEmpty()) {
                                        arrayListA1R = null;
                                    } else {
                                        ArrayList<QuickReplyItem> arrayListA0t = AnonymousClass001.A0t();
                                        Iterator<E> it2 = immutableList6.iterator();
                                        while (it2.hasNext()) {
                                            Object next4 = it2.next();
                                            if (((QuickReplyItem) next4).A02 == C8Y2.FANDOM) {
                                                arrayListA0t.add(next4);
                                            }
                                        }
                                        arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                        for (QuickReplyItem quickReplyItem : arrayListA0t) {
                                            String str6 = quickReplyItem.A0B;
                                            C24750yX.A0B(str6);
                                            arrayListA1R.add(A06(new A7x(4, context3, quickReplyItem, threadKey11, publicBroadcastChatListenerHintCardImplementation), str6, quickReplyItem.A08, true, false));
                                        }
                                    }
                                    c182218hm = new C182218hm(null, null, null, null, null, charSequenceA00, null, C0RG.A0j, arrayListA1R, 0.0f, 0.0f, 524270, false, false, false);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    if (c182118ha.A0y == null) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A02("messaging.publicchats.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation");
                                        try {
                                            try {
                                                if (AbstractC165647oU.A1O(c182118ha.A1E, c1ye, atomicInteger)) {
                                                    ThreadSummary threadSummary7 = c182118ha.A1G;
                                                    ThreadViewParams threadViewParams = c182118ha.A1M;
                                                    if ((threadSummary7 != null ? threadSummary7.Adv() : null) == C2MO.A0B && C2TH.A0C(threadSummary7) && (threadViewParams == null || (threadPreviewParams = threadViewParams.A0F) == null || !threadPreviewParams.A03)) {
                                                        c182118ha.A0O = A05(c182118ha.A1B, c182118ha.A1D, threadSummary7, c182118ha.A1K, c182118ha.A1L, threadViewParams, c182118ha.A1N);
                                                        obj22 = C1Y5.A02;
                                                    }
                                                    c182118ha.A0y = obj22;
                                                    C18P.A17(c1ye);
                                                }
                                                obj22 = C1Y5.A03;
                                                c182118ha.A0y = obj22;
                                                C18P.A17(c1ye);
                                            } catch (Exception e2) {
                                                c182118ha.A0y = obj;
                                                throw e2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c182118ha.A0y != obj) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.publicchats.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation", "getHintCard");
                                        PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = c182118ha.A0O;
                                        C179708cY.A00((C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06)).markerEnd(947009982, (short) 2);
                                        ThreadSummary threadSummary8 = publicChannelsThreadPreviewHintCardImplementation.A09;
                                        if (C2TH.A08(threadSummary8)) {
                                            C273418w.A0G(publicChannelsThreadPreviewHintCardImplementation.A03);
                                            FbUserSession fbUserSession2 = publicChannelsThreadPreviewHintCardImplementation.A01;
                                            Long lA12 = (threadSummary8 == null || (threadKey10 = threadSummary8.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey10);
                                            String strA01 = PublicChannelsThreadPreviewHintCardImplementation.A01(publicChannelsThreadPreviewHintCardImplementation);
                                            boolean zA032 = PublicChannelsThreadPreviewHintCardImplementation.A03(publicChannelsThreadPreviewHintCardImplementation);
                                            ThreadSummary threadSummary9 = publicChannelsThreadPreviewHintCardImplementation.A09;
                                            C30185ECc.A09(fbUserSession2, lA12, strA01, 13, zA032, (threadSummary9 == null || (groupThreadDataAqk = threadSummary9.Aqk()) == null) ? false : groupThreadDataAqk.A0F, false);
                                        }
                                        ThreadViewParams threadViewParams2 = publicChannelsThreadPreviewHintCardImplementation.A0C;
                                        if ((threadViewParams2 != null ? threadViewParams2.A0E : null) == EnumC28021Bz.A0j) {
                                            c182218hm = new C182218hm(null, null, null, PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation, true), null, publicChannelsThreadPreviewHintCardImplementation.A0E, null, C0RG.A07, null, 0.0f, AbstractC165607oQ.A00(), 1048042, false, false, false);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if ((threadViewParams2 != null ? threadViewParams2.A0E : null) != EnumC28021Bz.A1y && PublicChannelsThreadPreviewHintCardImplementation.A04(publicChannelsThreadPreviewHintCardImplementation) && !C18N.A1X(C273418w.A08(publicChannelsThreadPreviewHintCardImplementation.A04), 36318990788148060L)) {
                                                c182218hm = new C182218hm(null, null, null, PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation, true), PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation, false), publicChannelsThreadPreviewHintCardImplementation.A0E, null, C0RG.A07, null, 0.0f, AbstractC165607oQ.A00(), 1043938, false, true, false);
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        }
                                    } else {
                                        if (c182118ha.A0v == null) {
                                            try {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("messaging.publicchats.threadview.firstmessageprompthintcard.FirstMessagePromptHintCardImplementation");
                                                try {
                                                    if (AbstractC165647oU.A1O(c182118ha.A1E, c1ye, atomicInteger)) {
                                                        Context context4 = c182118ha.A1B;
                                                        ThreadSummary threadSummary10 = c182118ha.A1G;
                                                        C60Y c60y = c182118ha.A1I;
                                                        Capabilities capabilities3 = c182118ha.A1P;
                                                        C18O.A1M(context4, 0, c182118ha.A1D);
                                                        C271918d c271918dA00 = C271918d.A00(100163);
                                                        boolean zA0011 = capabilities3 != null ? capabilities3.A00(133) : false;
                                                        if (C2TH.A07(threadSummary10) && ((C113355Tl) c271918dA00.get()).A09(threadSummary10) && zA0011) {
                                                            if (c60y != null && (messagesCollection = c60y.A01) != null && (immutableList = messagesCollection.A01) != null) {
                                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                Iterator<E> it3 = immutableList.iterator();
                                                                while (it3.hasNext()) {
                                                                    Object next5 = it3.next();
                                                                    Message message = (Message) next5;
                                                                    C24750yX.A0F(message);
                                                                    C2A9 c2a9A04 = message.A04();
                                                                    if (c2a9A04 == C2A9.A0N || (c2a9A04 == C2A9.A04 && (((interfaceC22304AjR = message.A09) != null && interfaceC22304AjR.BG0() != null) || message.A0F().A00(context4.getString(2132018113))))) {
                                                                        arrayListA0t2.add(next5);
                                                                    }
                                                                }
                                                            }
                                                            if (!C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990788475744L)) {
                                                                c182118ha.A0L = new FirstMessagePromptHintCardImplementation(context4);
                                                                obj2 = C1Y5.A02;
                                                            }
                                                            c182118ha.A0v = obj2;
                                                            C18P.A17(c1ye);
                                                        }
                                                    }
                                                    obj2 = C1Y5.A03;
                                                    c182118ha.A0v = obj2;
                                                    C18P.A17(c1ye);
                                                } catch (Exception e3) {
                                                    c182118ha.A0v = obj;
                                                    throw e3;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (c182118ha.A0v != obj) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.threadview.firstmessageprompthintcard.FirstMessagePromptHintCardImplementation", "getHintCard");
                                            Context context5 = c182118ha.A0L.A00;
                                            c182218hm = new C182218hm(C29V.A09, C29T.A03, C29T.A02, null, null, context5.getString(2132034153), context5.getString(2132034152), null, null, 0.0f, AbstractC165607oQ.A02(EnumC45451zD.A09), 1046620, false, false, false);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (c182118ha.A12 == null) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("messaging.wellbeing.selfremediation.restrict.hintcard.RestrictHintCardPluginImplementation");
                                                try {
                                                    try {
                                                        Boolean boolA0D3 = A0D(c182118ha, "com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.WellbeingSelfremediationRestrictKillSwitch");
                                                        if (boolA0D3 != null) {
                                                            zBooleanValue10 = boolA0D3.booleanValue();
                                                        } else {
                                                            int i8 = C1Y5.A00;
                                                            Boolean boolA00 = AbstractC182678il.A00(i8);
                                                            zBooleanValue10 = boolA00 != null ? boolA00.booleanValue() : AbstractC182678il.A01(c1ye, atomicInteger, i8);
                                                        }
                                                        if (zBooleanValue10) {
                                                            Context context6 = c182118ha.A1B;
                                                            User user = c182118ha.A1O;
                                                            C135196Vp c135196Vp = c182118ha.A1L;
                                                            C02M.A05("Companion.isNeeded", 1429875821);
                                                            boolean zA0012 = false;
                                                            if (user == null) {
                                                                i5 = 1376845766;
                                                            } else if (c135196Vp == null) {
                                                                i5 = 2146677043;
                                                            } else {
                                                                try {
                                                                    zA0012 = C5S5.A00(user);
                                                                    i5 = -666816198;
                                                                } catch (Throwable th4) {
                                                                    C02M.A00(-344721703);
                                                                    throw th4;
                                                                }
                                                            }
                                                            C02M.A00(i5);
                                                            if (zA0012) {
                                                                c182118ha.A0T = A09(context6, c182118ha.A1C, c182118ha.A1D, c182118ha.A1G, c135196Vp, user);
                                                                obj21 = C1Y5.A02;
                                                            }
                                                            c182118ha.A12 = obj21;
                                                            C18P.A17(c1ye);
                                                        }
                                                        obj21 = C1Y5.A03;
                                                        c182118ha.A12 = obj21;
                                                        C18P.A17(c1ye);
                                                    } catch (Exception e4) {
                                                        c182118ha.A12 = obj;
                                                        throw e4;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                            if (c182118ha.A12 != obj) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.selfremediation.restrict.hintcard.RestrictHintCardPluginImplementation", "getHintCard");
                                                RestrictHintCardPluginImplementation restrictHintCardPluginImplementation = c182118ha.A0T;
                                                C02M.A05("RestrictHintCardPluginImplementation.getHintCard", 702099479);
                                                try {
                                                    FNA fna = FNA.A0U;
                                                    C273418w c273418wA00 = C273318u.A00(100604);
                                                    User user2 = restrictHintCardPluginImplementation.A08;
                                                    long jA09 = AbstractC93734aB.A09(user2.A17);
                                                    boolean zA04 = ((GLK) C273418w.A0D(restrictHintCardPluginImplementation.A03)).A04(jA09);
                                                    Context context7 = restrictHintCardPluginImplementation.A00;
                                                    String string4 = context7.getString(2132031811, user2.A0a.A03());
                                                    C24750yX.A0C(string4);
                                                    c182218hm = new C182218hm(null, null, null, A06(new A7q(c273418wA00, fna, restrictHintCardPluginImplementation, jA09), C18N.A0t(context7, zA04 ? 2132034491 : 2132034490), null, !zA04, false), null, string4, C18N.A0t(context7, AbstractC93754aD.A1Y(restrictHintCardPluginImplementation.A04) ? 2132031810 : 2132031809), C0RG.A00, null, 0.0f, 0.0f, 1048552, false, false, false);
                                                    C02M.A00(-2003155394);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } catch (Throwable th6) {
                                                    C02M.A00(1643925904);
                                                    throw th6;
                                                }
                                            } else {
                                                if (c182118ha.A0r == null) {
                                                    try {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A02("messaging.interop.hintcard.xacreadonly.XacReadOnlyImplementation");
                                                        try {
                                                            Boolean boolA0D4 = A0D(c182118ha, "com.facebook.messaging.interop.plugins.hintcard.InteropHintcardKillSwitch");
                                                            if (boolA0D4 != null) {
                                                                zBooleanValue = boolA0D4.booleanValue();
                                                            } else {
                                                                int i9 = C1Y5.A00;
                                                                int i10 = AbstractC182688im.A00;
                                                                if (i10 != i9 || (bool = AbstractC182688im.A01) == null) {
                                                                    if (AbstractC182688im.A01 == null || i10 != i9) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A03("messaging.interop.hintcard.InteropHintcardKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC182688im.A01 = C18P.A0b(C1CO.A08(), 2342164757362198664L);
                                                                                AbstractC182688im.A00 = i9;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            throw e5;
                                                                        }
                                                                    }
                                                                    zBooleanValue = AbstractC182688im.A01.booleanValue();
                                                                } else {
                                                                    zBooleanValue = bool.booleanValue();
                                                                }
                                                            }
                                                            if (zBooleanValue && (capabilities = c182118ha.A1P) != null && capabilities.A00(192)) {
                                                                c182118ha.A0H = new XacReadOnlyImplementation(c182118ha.A1D, c182118ha.A1B);
                                                                obj3 = C1Y5.A02;
                                                            } else {
                                                                obj3 = C1Y5.A03;
                                                            }
                                                            c182118ha.A0r = obj3;
                                                            C18P.A17(c1ye);
                                                        } catch (Exception e6) {
                                                            c182118ha.A0r = obj;
                                                            throw e6;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (c182118ha.A0r != obj) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.interop.hintcard.xacreadonly.XacReadOnlyImplementation", "getHintCard");
                                                    XacReadOnlyImplementation xacReadOnlyImplementation = c182118ha.A0H;
                                                    FbUserSession fbUserSession3 = xacReadOnlyImplementation.A01;
                                                    C273418w.A0G(xacReadOnlyImplementation.A02);
                                                    Context context8 = xacReadOnlyImplementation.A00;
                                                    C33331bj c33331bj = C5NW.A01;
                                                    int iCsH = C5NX.A00(context8).CsH(C0RG.A0a);
                                                    C29691Dwk c29691Dwk = new C29691Dwk(8, xacReadOnlyImplementation, fbUserSession3);
                                                    C1930999c c1930999c = new C1930999c();
                                                    c1930999c.A00 = iCsH;
                                                    c1930999c.A01 = c29691Dwk;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    SpannableString spannableString = new SpannableString((String) xacReadOnlyImplementation.A04.getValue());
                                                    Object[] objArr2 = {c1930999c, new StyleSpan(1)};
                                                    int length = spannableString.length();
                                                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, 2);
                                                    C24750yX.A0G(objArrCopyOf, 3);
                                                    for (Object obj25 : objArrCopyOf) {
                                                        spannableString.setSpan(obj25, 0, length, 33);
                                                    }
                                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                    spannableStringBuilder.append((CharSequence) xacReadOnlyImplementation.A03.getValue());
                                                    spannableStringBuilder.append((CharSequence) " ");
                                                    spannableStringBuilder.append((CharSequence) spannableString);
                                                    c182218hm = new C182218hm(null, null, null, null, null, null, spannableStringBuilder, C0RG.A0E, null, 0.0f, 0.0f, 1048557, false, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    if (c182118ha.A0p == null) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A02("messaging.groups.leavegroup.hintcard.LeaveGroupHintCardImplementation");
                                                        try {
                                                            try {
                                                                Boolean boolA0D5 = A0D(c182118ha, "com.facebook.messaging.groups.plugins.leavegroup.GroupsLeavegroupKillSwitch");
                                                                if (boolA0D5 != null) {
                                                                    zBooleanValue9 = boolA0D5.booleanValue();
                                                                } else {
                                                                    int i11 = C1Y5.A00;
                                                                    Boolean boolA002 = AbstractC182698in.A00(i11);
                                                                    zBooleanValue9 = boolA002 != null ? boolA002.booleanValue() : AbstractC182698in.A01(c1ye, atomicInteger, i11);
                                                                }
                                                                if (zBooleanValue9) {
                                                                    Context context9 = c182118ha.A1B;
                                                                    ThreadSummary threadSummary11 = c182118ha.A1G;
                                                                    FbUserSession fbUserSession4 = c182118ha.A1D;
                                                                    C24750yX.A0G(fbUserSession4, 2);
                                                                    if (threadSummary11 != null && !threadSummary11.A29) {
                                                                        boolean zA042 = C5T5.A04(threadSummary11, ((FbUserSessionImpl) fbUserSession4).A00);
                                                                        int size = threadSummary11.A1B.size();
                                                                        if (C2TH.A07(threadSummary11)) {
                                                                            C272118f.A01(68126);
                                                                            Long lA122 = AbstractC165607oQ.A12(threadSummary11.A0i);
                                                                            boolean zA1N = AnonymousClass001.A1N(size);
                                                                            CO7 co7 = CO7.A0Y;
                                                                            String str7 = ConstantsKt.CAMERA_ID_FRONT;
                                                                            Object obj26 = ConstantsKt.CAMERA_ID_FRONT;
                                                                            if (zA042) {
                                                                                obj26 = ConstantsKt.CAMERA_ID_BACK;
                                                                            }
                                                                            C03R c03rA17 = C18N.A17("is_viewer_participant", obj26);
                                                                            if (zA1N) {
                                                                                str7 = ConstantsKt.CAMERA_ID_BACK;
                                                                            }
                                                                            C22369AkV.A04(co7, lA122, null, null, C05A.A03(c03rA17, C18N.A17("is_group_thread_with_some_participants", str7), C18N.A17("channel_preview_enabled", ConstantsKt.CAMERA_ID_BACK)), 137, 2, 62, C22369AkV.A00());
                                                                        } else if (C2TH.A08(threadSummary11)) {
                                                                            C272118f.A01(100340);
                                                                            Long lA123 = AbstractC165607oQ.A12(threadSummary11.A0i);
                                                                            boolean zA1N2 = AnonymousClass001.A1N(size);
                                                                            String str8 = ConstantsKt.CAMERA_ID_FRONT;
                                                                            Object obj27 = ConstantsKt.CAMERA_ID_FRONT;
                                                                            if (zA042) {
                                                                                obj27 = ConstantsKt.CAMERA_ID_BACK;
                                                                            }
                                                                            C03R c03rA172 = C18N.A17("is_viewer_participant", obj27);
                                                                            if (zA1N2) {
                                                                                str8 = ConstantsKt.CAMERA_ID_BACK;
                                                                            }
                                                                            C30185ECc.A0A(fbUserSession4, lA123, null, null, C05A.A03(c03rA172, C18N.A17("is_group_thread_with_some_participants", str8), C18N.A17("channel_preview_enabled", ConstantsKt.CAMERA_ID_BACK)), 202, 1, 46, 13, 1);
                                                                        }
                                                                        ThreadKey threadKey12 = threadSummary11.A0i;
                                                                        if ((threadKey12.A1L() || threadKey12.A1P() || threadKey12.A17() || threadKey12.A18()) && !zA042) {
                                                                            c182118ha.A0F = new LeaveGroupHintCardImplementation(context9, threadSummary11);
                                                                            obj20 = C1Y5.A02;
                                                                        }
                                                                        c182118ha.A0p = obj20;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                }
                                                                obj20 = C1Y5.A03;
                                                                c182118ha.A0p = obj20;
                                                                C18P.A17(c1ye);
                                                            } catch (Exception e7) {
                                                                c182118ha.A0p = obj;
                                                                throw e7;
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            i = -1763805368;
                                                            C0CT.A00(j, i);
                                                            throw th;
                                                        }
                                                    }
                                                    if (c182118ha.A0p != obj) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.groups.leavegroup.hintcard.LeaveGroupHintCardImplementation", "getHintCard");
                                                        LeaveGroupHintCardImplementation leaveGroupHintCardImplementation = c182118ha.A0F;
                                                        AbstractC272018e.A05(82034);
                                                        Context context10 = leaveGroupHintCardImplementation.A00;
                                                        ThreadSummary threadSummary12 = leaveGroupHintCardImplementation.A01;
                                                        String string5 = context10.getString(C2TH.A04(threadSummary12) ? 2132034516 : 2132034518);
                                                        if (C2TH.A08(threadSummary12)) {
                                                            i4 = 2132034519;
                                                        } else {
                                                            i4 = 2132034517;
                                                            if (C2TH.A07(threadSummary12)) {
                                                                i4 = 2132034515;
                                                            }
                                                        }
                                                        c182218hm = new C182218hm(null, null, null, null, null, string5, context10.getString(i4), C0RG.A01, null, 0.0f, 0.0f, 1048556, false, false, false);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } else {
                                                        if (c182118ha.A11 == null) {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A02("messaging.wellbeing.selfremediation.cannotreply.hintcard.CannotReplyHintCardImplementation");
                                                            try {
                                                                try {
                                                                    Boolean boolA0D6 = A0D(c182118ha, "com.facebook.messaging.wellbeing.selfremediation.plugins.cannotreply.WellbeingSelfremediationCannotreplyKillSwitch");
                                                                    if (boolA0D6 != null) {
                                                                        zBooleanValue8 = boolA0D6.booleanValue();
                                                                    } else {
                                                                        int i12 = C1Y5.A00;
                                                                        int i13 = AbstractC182708io.A00;
                                                                        if (i13 != i12 || (bool15 = AbstractC182708io.A01) == null) {
                                                                            if (AbstractC182708io.A01 == null || i13 != i12) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A03("messaging.wellbeing.selfremediation.cannotreply.WellbeingSelfremediationCannotreplyKillSwitch");
                                                                                try {
                                                                                    try {
                                                                                        AbstractC182708io.A01 = true;
                                                                                        AbstractC182708io.A00 = i12;
                                                                                    } catch (Exception e8) {
                                                                                        throw e8;
                                                                                    }
                                                                                } finally {
                                                                                }
                                                                            }
                                                                            zBooleanValue8 = AbstractC182708io.A01.booleanValue();
                                                                        } else {
                                                                            zBooleanValue8 = bool15.booleanValue();
                                                                        }
                                                                    }
                                                                    if (zBooleanValue8) {
                                                                        Context context11 = c182118ha.A1B;
                                                                        ThreadSummary threadSummary13 = c182118ha.A1G;
                                                                        User user3 = c182118ha.A1O;
                                                                        FbUserSession fbUserSession5 = c182118ha.A1D;
                                                                        C24750yX.A0G(fbUserSession5, 3);
                                                                        if (((C182718ip) AbstractC272018e.A05(68297)).A00(threadSummary13, user3) != null) {
                                                                            c182118ha.A0S = A08(context11, c182118ha.A1C, fbUserSession5, threadSummary13, user3);
                                                                            obj19 = C1Y5.A02;
                                                                        }
                                                                        c182118ha.A11 = obj19;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                    obj19 = C1Y5.A03;
                                                                    c182118ha.A11 = obj19;
                                                                    C18P.A17(c1ye);
                                                                } catch (Exception e9) {
                                                                    c182118ha.A11 = obj;
                                                                    throw e9;
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        }
                                                        if (c182118ha.A11 != obj) {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A04("messaging.wellbeing.selfremediation.cannotreply.hintcard.CannotReplyHintCardImplementation", "getHintCard");
                                                            CannotReplyHintCardImplementation cannotReplyHintCardImplementation = c182118ha.A0S;
                                                            EnumC198489Zf enumC198489ZfA00 = ((C182718ip) C273418w.A0D(cannotReplyHintCardImplementation.A04)).A00(cannotReplyHintCardImplementation.A09, cannotReplyHintCardImplementation.A0A);
                                                            if (enumC198489ZfA00 == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            cannotReplyHintCardImplementation.A02 = enumC198489ZfA00;
                                                            String strA0g = null;
                                                            if (EnumC198489Zf.A06 == enumC198489ZfA00 || EnumC198489Zf.A08 == enumC198489ZfA00) {
                                                                context = cannotReplyHintCardImplementation.A00;
                                                                string3 = context.getString(2132029184);
                                                            } else {
                                                                context = cannotReplyHintCardImplementation.A00;
                                                                string3 = context.getString(2132035078, context.getResources().getString(2132026101));
                                                            }
                                                            C24750yX.A0C(string3);
                                                            String strA0t2 = C18N.A0t(context, 2132025894);
                                                            ThreadSummary threadSummary14 = cannotReplyHintCardImplementation.A09;
                                                            if (threadSummary14 != null) {
                                                                C273418w.A0G(cannotReplyHintCardImplementation.A07);
                                                                C23910BQn c23910BQnA06 = C2P5.A0G(threadSummary14) ? A06(C8r4.A00(cannotReplyHintCardImplementation, 38), strA0t2, null, true, false) : null;
                                                                A0U a0u = (A0U) C273418w.A0D(cannotReplyHintCardImplementation.A05);
                                                                EnumC198489Zf enumC198489Zf = cannotReplyHintCardImplementation.A02;
                                                                if (enumC198489Zf == null) {
                                                                    C24750yX.A0O("actorExperienceRestrictionType");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                ThreadKey threadKey13 = cannotReplyHintCardImplementation.A08;
                                                                if (threadKey13 != null) {
                                                                    lValueOf2 = Long.valueOf(threadKey13.A02);
                                                                    strA0g = C18O.A0g(threadKey13);
                                                                    String str9 = threadKey13.A1L() ? "messenger_group_thread_details" : "messenger_direct_thread_details";
                                                                    A0U.A00(enumC198489Zf, a0u, lValueOf2, strA0g, str9, 1);
                                                                    c182218hm = new C182218hm(null, null, null, c23910BQnA06, null, string3, null, C0RG.A0C, null, 0.0f, 0.0f, 1048554, false, false, false);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    lValueOf2 = null;
                                                                }
                                                                A0U.A00(enumC198489Zf, a0u, lValueOf2, strA0g, str9, 1);
                                                                c182218hm = new C182218hm(null, null, null, c23910BQnA06, null, string3, null, C0RG.A0C, null, 0.0f, 0.0f, 1048554, false, false, false);
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                }
                                                            }
                                                        } else {
                                                            if (c182118ha.A0t == null) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A02("messaging.nativepagereply.highmessagespersecond.hintcard.HMPSHintCardImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolA0D7 = A0D(c182118ha, "com.facebook.messaging.nativepagereply.plugins.highmessagespersecond.HMPSKillSwitch");
                                                                        if (boolA0D7 != null) {
                                                                            zA007 = boolA0D7.booleanValue();
                                                                        } else {
                                                                            int i14 = C1Y5.A00;
                                                                            zA007 = (AnonymousClass234.A00 != i14 || (bool14 = AnonymousClass234.A01) == null) ? AnonymousClass234.A00(c1ye, atomicInteger, i14) : bool14.booleanValue();
                                                                        }
                                                                        if (zA007) {
                                                                            Context context12 = c182118ha.A1B;
                                                                            ThreadSummary threadSummary15 = c182118ha.A1G;
                                                                            User user4 = c182118ha.A1O;
                                                                            FbUserSession fbUserSession6 = c182118ha.A1D;
                                                                            C24750yX.A0G(fbUserSession6, 3);
                                                                            if (((C182718ip) AbstractC272018e.A05(68297)).A00(threadSummary15, user4) == null && ((C58453TGs) C1C7.A02(null, fbUserSession6, 163929)).A01() == C0RG.A01) {
                                                                                c182118ha.A0J = new HMPSHintCardImplementation(fbUserSession6, context12);
                                                                                obj18 = C1Y5.A02;
                                                                            }
                                                                            c182118ha.A0t = obj18;
                                                                            C18P.A17(c1ye);
                                                                        }
                                                                        obj18 = C1Y5.A03;
                                                                        c182118ha.A0t = obj18;
                                                                        C18P.A17(c1ye);
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e10) {
                                                                    c182118ha.A0t = obj;
                                                                    throw e10;
                                                                }
                                                            }
                                                            if (c182118ha.A0t != obj) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.nativepagereply.highmessagespersecond.hintcard.HMPSHintCardImplementation", "getHintCard");
                                                                HMPSHintCardImplementation hMPSHintCardImplementation = c182118ha.A0J;
                                                                Context context13 = hMPSHintCardImplementation.A00;
                                                                C205829pb c205829pb = (C205829pb) C273318u.A05(context13, 69064);
                                                                FbUserSession fbUserSession7 = hMPSHintCardImplementation.A01;
                                                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_hint_card_impression");
                                                                if (c62112rgA0A.isSampled()) {
                                                                    C62112rg.A06(c62112rgA0A, C18M.A00(72));
                                                                    C62112rg.A03(new C9BN(), c62112rgA0A, fbUserSession7);
                                                                }
                                                                c182218hm = new C182218hm(null, null, null, A06(new A7j(hMPSHintCardImplementation, c205829pb, 9), C18N.A0t(context13, 2132023542), null, true, false), null, context13.getString(2132023538), null, C0RG.A0N, null, 0.0f, 0.0f, 1048554, false, false, false);
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                            } else {
                                                                if (c182118ha.A0q == null) {
                                                                    try {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A02("messaging.integrity.featurelimits.hintcard.MessengerOnlyAccountsHintCardImplementation");
                                                                        try {
                                                                            Boolean boolA0D8 = A0D(c182118ha, "com.facebook.messaging.integrity.plugins.featurelimits.IntegrityFeaturelimitsKillSwitch");
                                                                            if (boolA0D8 != null) {
                                                                                zBooleanValue2 = boolA0D8.booleanValue();
                                                                            } else {
                                                                                int i15 = C1Y5.A00;
                                                                                int i16 = AbstractC182728iq.A00;
                                                                                if (i16 != i15 || (bool2 = AbstractC182728iq.A01) == null) {
                                                                                    if (AbstractC182728iq.A01 == null || i16 != i15) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A03("messaging.integrity.featurelimits.IntegrityFeaturelimitsKillSwitch");
                                                                                        try {
                                                                                            try {
                                                                                                AbstractC182728iq.A01 = true;
                                                                                                AbstractC182728iq.A00 = i15;
                                                                                            } finally {
                                                                                            }
                                                                                        } catch (Exception e11) {
                                                                                            throw e11;
                                                                                        }
                                                                                    }
                                                                                    zBooleanValue2 = AbstractC182728iq.A01.booleanValue();
                                                                                } else {
                                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                                }
                                                                            }
                                                                            if (zBooleanValue2) {
                                                                                Context context14 = c182118ha.A1B;
                                                                                ThreadSummary threadSummary16 = c182118ha.A1G;
                                                                                if (threadSummary16 != null && !ThreadKey.A0v(threadSummary16.A0i) && ((C5TT) C273418w.A0D(((C4IH) C272118f.A01(67605)).A00)).A04("messenger_only_accounts_read_only_block")) {
                                                                                    c182118ha.A0G = new MessengerOnlyAccountsHintCardImplementation(c182118ha.A1D, context14);
                                                                                    obj4 = C1Y5.A02;
                                                                                }
                                                                                c182118ha.A0q = obj4;
                                                                                C18P.A17(c1ye);
                                                                            }
                                                                            obj4 = C1Y5.A03;
                                                                            c182118ha.A0q = obj4;
                                                                            C18P.A17(c1ye);
                                                                        } catch (Exception e12) {
                                                                            c182118ha.A0q = obj;
                                                                            throw e12;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (c182118ha.A0q != obj) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.integrity.featurelimits.hintcard.MessengerOnlyAccountsHintCardImplementation", "getHintCard");
                                                                    MessengerOnlyAccountsHintCardImplementation messengerOnlyAccountsHintCardImplementation = c182118ha.A0G;
                                                                    Context context15 = messengerOnlyAccountsHintCardImplementation.A00;
                                                                    c182218hm = new C182218hm(null, null, null, A06(C8r4.A00(messengerOnlyAccountsHintCardImplementation, 16), C18N.A0t(context15, 2132026266), null, true, false), null, context15.getString(2132026267), null, C0RG.A0u, null, 0.0f, 0.0f, 1048554, false, false, false);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    if (c182118ha.A0z == null) {
                                                                        try {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.quickpromotion.chatentity.composer.hintcard.privacy.PrivacyHintCardImplementation");
                                                                            try {
                                                                                Boolean boolA0D9 = A0D(c182118ha, "com.facebook.messaging.quickpromotion.chatentity.composer.plugins.hintcard.QuickpromotionChatentityComposerHintcardKillSwitch");
                                                                                if (boolA0D9 != null) {
                                                                                    zBooleanValue3 = boolA0D9.booleanValue();
                                                                                } else {
                                                                                    int i17 = C1Y5.A00;
                                                                                    int i18 = AbstractC182738ir.A00;
                                                                                    if (i18 != i17 || (bool3 = AbstractC182738ir.A01) == null) {
                                                                                        if (AbstractC182738ir.A01 == null || i18 != i17) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A03("messaging.quickpromotion.chatentity.composer.hintcard.QuickpromotionChatentityComposerHintcardKillSwitch");
                                                                                            try {
                                                                                                try {
                                                                                                    AbstractC182738ir.A01 = true;
                                                                                                    AbstractC182738ir.A00 = i17;
                                                                                                } finally {
                                                                                                }
                                                                                            } catch (Exception e13) {
                                                                                                throw e13;
                                                                                            }
                                                                                        }
                                                                                        zBooleanValue3 = AbstractC182738ir.A01.booleanValue();
                                                                                    } else {
                                                                                        zBooleanValue3 = bool3.booleanValue();
                                                                                    }
                                                                                }
                                                                                if (zBooleanValue3) {
                                                                                    Context context16 = c182118ha.A1B;
                                                                                    ThreadSummary threadSummary17 = c182118ha.A1G;
                                                                                    C272118f.A01(68133);
                                                                                    String strA0g2 = (threadSummary17 == null || (threadKey = threadSummary17.A0i) == null) ? null : C18O.A0g(threadKey);
                                                                                    if (C51682Qq.A00(strA0g2) && !C24750yX.areEqual(strA0g2, "272444046603812")) {
                                                                                        c182118ha.A0P = new PrivacyHintCardImplementation(context16);
                                                                                        obj5 = C1Y5.A02;
                                                                                    }
                                                                                    c182118ha.A0z = obj5;
                                                                                    C18P.A17(c1ye);
                                                                                }
                                                                                obj5 = C1Y5.A03;
                                                                                c182118ha.A0z = obj5;
                                                                                C18P.A17(c1ye);
                                                                            } catch (Exception e14) {
                                                                                c182118ha.A0z = obj;
                                                                                throw e14;
                                                                            }
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    if (c182118ha.A0z != obj) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.quickpromotion.chatentity.composer.hintcard.privacy.PrivacyHintCardImplementation", "getHintCard");
                                                                        SpannableString spannableString2 = new SpannableString(C18N.A0t(c182118ha.A0P.A00, 2132019969));
                                                                        c182218hm = new C182218hm(null, null, null, null, null, spannableString2.subSequence(0, spannableString2.length()), null, C0RG.A00, null, 0.0f, 0.0f, 1048558, false, false, false);
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else {
                                                                        if (c182118ha.A0l == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.cutover.defaulte2eecomposerblock.DefaultE2EEComposerBlockImplementation");
                                                                            try {
                                                                                try {
                                                                                    if (A0G(c182118ha, c1ye, atomicInteger)) {
                                                                                        Context context17 = c182118ha.A1B;
                                                                                        ThreadSummary threadSummary18 = c182118ha.A1G;
                                                                                        C60U c60u = c182118ha.A1J;
                                                                                        FbUserSession fbUserSession8 = c182118ha.A1D;
                                                                                        ThreadSummary threadSummary19 = threadSummary18;
                                                                                        if (C18N.A1V(C1DO.A07, C1CO.A0B(fbUserSession8, 3), 2342159457376021629L)) {
                                                                                            ThreadKey threadKey14 = null;
                                                                                            if (threadSummary18 == null) {
                                                                                                if (c60u != null) {
                                                                                                    threadSummary19 = c60u.A03;
                                                                                                    if (threadSummary19 != null) {
                                                                                                    }
                                                                                                } else {
                                                                                                    threadSummary19 = null;
                                                                                                }
                                                                                                if (threadKey14 != null) {
                                                                                                    C18960nH.A0F("DefaultE2EEComposerBlockImplementation", "threadSummary is null");
                                                                                                } else {
                                                                                                    ThreadKey threadKey15 = threadSummary19.A0i;
                                                                                                    if (ThreadKey.A0q(threadKey15) && threadKey15.A1T() && C2P5.A08(threadSummary19)) {
                                                                                                        c182118ha.A0B = A03(context17, fbUserSession8, threadSummary18, c182118ha.A1K, c182118ha.A1M, c182118ha.A1O);
                                                                                                        obj17 = C1Y5.A02;
                                                                                                    }
                                                                                                    c182118ha.A0l = obj17;
                                                                                                    C18P.A17(c1ye);
                                                                                                }
                                                                                            }
                                                                                            threadKey14 = threadSummary19.A0i;
                                                                                            if (threadKey14 != null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    obj17 = C1Y5.A03;
                                                                                    c182118ha.A0l = obj17;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e15) {
                                                                                    c182118ha.A0l = obj;
                                                                                    throw e15;
                                                                                }
                                                                            } catch (Throwable th13) {
                                                                                th = th13;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c182118ha.A0l != obj) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.cutover.defaulte2eecomposerblock.DefaultE2EEComposerBlockImplementation", "getHintCard");
                                                                            DefaultE2EEComposerBlockImplementation defaultE2EEComposerBlockImplementation = c182118ha.A0B;
                                                                            InterfaceC165037nE interfaceC165037nE = defaultE2EEComposerBlockImplementation.A03;
                                                                            if (interfaceC165037nE == null || (enumC28021BzBJI2 = interfaceC165037nE.BJI()) == null) {
                                                                                ThreadViewParams threadViewParams3 = defaultE2EEComposerBlockImplementation.A04;
                                                                                enumC28021BzBJI2 = threadViewParams3 != null ? threadViewParams3.A0E : EnumC28021Bz.A0t;
                                                                            }
                                                                            Context context18 = defaultE2EEComposerBlockImplementation.A00;
                                                                            String strA0t3 = C18N.A0t(context18, 2132021486);
                                                                            C271918d c271918dA002 = C271918d.A00(67786);
                                                                            C23910BQn c23910BQnA062 = A06(new A7j(defaultE2EEComposerBlockImplementation, enumC28021BzBJI2, 5), C18N.A0t(context18, 2132021485), null, true, false);
                                                                            C139736gO c139736gO = (C139736gO) c271918dA002.get();
                                                                            ThreadSummary threadSummary20 = defaultE2EEComposerBlockImplementation.A02;
                                                                            C139736gO.A07(c139736gO, threadSummary20 != null ? threadSummary20.A0i : null, null, enumC28021BzBJI2.toString());
                                                                            c182218hm = new C182218hm(null, null, null, c23910BQnA062, null, null, strA0t3, null, null, 0.0f, 0.0f, 1048569, false, false, false);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } else {
                                                                            if (c182118ha.A0m == null) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.cutover.dualthreadcutovercomposerblock.DualThreadCutoverComposerBlockImplementation");
                                                                                try {
                                                                                    try {
                                                                                        if (A0G(c182118ha, c1ye, atomicInteger) && (threadSummary2 = c182118ha.A1G) != null && (threadKey9 = threadSummary2.A0i) != null && threadKey9.A1T() && ThreadKey.A0q(threadKey9) && threadSummary2.A2M) {
                                                                                            c182118ha.A0C = A04(c182118ha.A1B, c182118ha.A1D, threadSummary2, c182118ha.A1K, c182118ha.A1M, c182118ha.A1O);
                                                                                            obj16 = C1Y5.A02;
                                                                                        } else {
                                                                                            obj16 = C1Y5.A03;
                                                                                        }
                                                                                        c182118ha.A0m = obj16;
                                                                                        C18P.A17(c1ye);
                                                                                    } catch (Exception e16) {
                                                                                        c182118ha.A0m = obj;
                                                                                        throw e16;
                                                                                    }
                                                                                } catch (Throwable th14) {
                                                                                    th = th14;
                                                                                    j = c1ye.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            if (c182118ha.A0m != obj) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.cutover.dualthreadcutovercomposerblock.DualThreadCutoverComposerBlockImplementation", "getHintCard");
                                                                                DualThreadCutoverComposerBlockImplementation dualThreadCutoverComposerBlockImplementation = c182118ha.A0C;
                                                                                InterfaceC165037nE interfaceC165037nE2 = dualThreadCutoverComposerBlockImplementation.A03;
                                                                                if (interfaceC165037nE2 == null || (enumC28021BzBJI = interfaceC165037nE2.BJI()) == null) {
                                                                                    ThreadViewParams threadViewParams4 = dualThreadCutoverComposerBlockImplementation.A04;
                                                                                    enumC28021BzBJI = threadViewParams4 != null ? threadViewParams4.A0E : EnumC28021Bz.A0y;
                                                                                }
                                                                                Context context19 = dualThreadCutoverComposerBlockImplementation.A00;
                                                                                String strA0t4 = C18N.A0t(context19, 2132021873);
                                                                                ThreadSummary threadSummary21 = dualThreadCutoverComposerBlockImplementation.A02;
                                                                                if (threadSummary21 == null || (threadKey8 = threadSummary21.A0i) == null || !threadKey8.A1W()) {
                                                                                    i3 = 2132021872;
                                                                                    String str10 = dualThreadCutoverComposerBlockImplementation.A06;
                                                                                    User user5 = dualThreadCutoverComposerBlockImplementation.A05;
                                                                                    if (user5 == null || (name2 = user5.A0a) == null || (strA03 = name2.A03()) == null) {
                                                                                        strA03 = "";
                                                                                    }
                                                                                    objArr = new Object[]{str10, strA03};
                                                                                } else {
                                                                                    i3 = 2132021875;
                                                                                    objArr = new Object[]{dualThreadCutoverComposerBlockImplementation.A06};
                                                                                }
                                                                                String string6 = context19.getString(i3, objArr);
                                                                                C24750yX.A0F(string6);
                                                                                C23910BQn c23910BQn = new C23910BQn(C8r4.A00(dualThreadCutoverComposerBlockImplementation, 12), EnumC94054aj.A02, C18N.A0t(context19, 2132021871), null, true, true);
                                                                                int iOrdinal4 = enumC28021BzBJI.ordinal();
                                                                                if (iOrdinal4 == 106 || iOrdinal4 == 107 || iOrdinal4 == 6 || iOrdinal4 == 113) {
                                                                                    c23910BQn = null;
                                                                                }
                                                                                if (threadSummary21 != null && (threadKey7 = threadSummary21.A0i) != null) {
                                                                                    C139736gO c139736gO2 = (C139736gO) AbstractC272018e.A05(67786);
                                                                                    Long l = threadSummary21.A1Z;
                                                                                    if (l == null || (strA15 = l.toString()) == null) {
                                                                                        strA15 = AbstractC93734aB.A15(threadKey7);
                                                                                    }
                                                                                    c139736gO2.A0F(threadKey7, strA15, enumC28021BzBJI.toString());
                                                                                }
                                                                                c182218hm = new C182218hm(null, null, null, c23910BQn, null, strA0t4, string6, null, null, 0.0f, 0.0f, 1048568, false, false, false);
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else {
                                                                                if (c182118ha.A17 == null) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A02("messaging.wellbeing.unknowncontact.scams.marketplace.hintcard.ScamMarketplaceHintCardImplementation");
                                                                                    try {
                                                                                        try {
                                                                                            Boolean boolA0D10 = A0D(c182118ha, "com.facebook.messaging.wellbeing.unknowncontact.scams.marketplace.plugins.WellbeingUnknowncontactScamsMarketplaceKillSwitch");
                                                                                            if (boolA0D10 != null) {
                                                                                                zBooleanValue7 = boolA0D10.booleanValue();
                                                                                            } else {
                                                                                                int i19 = C1Y5.A00;
                                                                                                int i20 = AbstractC182748is.A00;
                                                                                                if (i20 != i19 || (bool13 = AbstractC182748is.A01) == null) {
                                                                                                    if (AbstractC182748is.A01 == null || i20 != i19) {
                                                                                                        atomicInteger.getAndIncrement();
                                                                                                        c1ye.A03("messaging.wellbeing.unknowncontact.scams.marketplace.WellbeingUnknowncontactScamsMarketplaceKillSwitch");
                                                                                                        try {
                                                                                                            try {
                                                                                                                AbstractC182748is.A01 = true;
                                                                                                                AbstractC182748is.A00 = i19;
                                                                                                            } catch (Exception e17) {
                                                                                                                throw e17;
                                                                                                            }
                                                                                                        } finally {
                                                                                                        }
                                                                                                    }
                                                                                                    zBooleanValue7 = AbstractC182748is.A01.booleanValue();
                                                                                                } else {
                                                                                                    zBooleanValue7 = bool13.booleanValue();
                                                                                                }
                                                                                            }
                                                                                            if (zBooleanValue7) {
                                                                                                Context context20 = c182118ha.A1B;
                                                                                                FbUserSession fbUserSession9 = c182118ha.A1D;
                                                                                                ThreadSummary threadSummary22 = c182118ha.A1G;
                                                                                                C24750yX.A0G(fbUserSession9, 1);
                                                                                                if (AbstractC182758it.A00(fbUserSession9, (C50962Nh) C1C7.A02(null, fbUserSession9, 68548), threadSummary22 != null ? threadSummary22.A1Y : null) != null) {
                                                                                                    c182118ha.A0Y = A0C(context20, c182118ha.A1C, fbUserSession9, threadSummary22, c182118ha.A1L, c182118ha.A1N, c182118ha.A1Q);
                                                                                                    obj15 = C1Y5.A02;
                                                                                                }
                                                                                                c182118ha.A17 = obj15;
                                                                                                C18P.A17(c1ye);
                                                                                            }
                                                                                            obj15 = C1Y5.A03;
                                                                                            c182118ha.A17 = obj15;
                                                                                            C18P.A17(c1ye);
                                                                                        } catch (Exception e18) {
                                                                                            c182118ha.A17 = obj;
                                                                                            throw e18;
                                                                                        }
                                                                                    } catch (Throwable th15) {
                                                                                        th = th15;
                                                                                        j = c1ye.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i = -1763805368;
                                                                                        C0CT.A00(j, i);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (c182118ha.A17 != obj) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.wellbeing.unknowncontact.scams.marketplace.hintcard.ScamMarketplaceHintCardImplementation", "getHintCard");
                                                                                    ScamMarketplaceHintCardImplementation scamMarketplaceHintCardImplementation = c182118ha.A0Y;
                                                                                    String str11 = scamMarketplaceHintCardImplementation.A07;
                                                                                    if (!C24750yX.areEqual(str11, ScamMarketplaceHintCardImplementation.A08)) {
                                                                                        ScamMarketplaceHintCardImplementation.A08 = str11;
                                                                                    }
                                                                                    FbUserSession fbUserSession10 = scamMarketplaceHintCardImplementation.A02;
                                                                                    C50962Nh c50962Nh = (C50962Nh) AbstractC29061Hl.A06(fbUserSession10, 68548);
                                                                                    AbstractC272018e.A05(68547);
                                                                                    C182778iv c182778iv = new C182778iv(fbUserSession10);
                                                                                    ThreadSummary threadSummary23 = scamMarketplaceHintCardImplementation.A04;
                                                                                    C51012Nm c51012NmA00 = AbstractC182758it.A00(fbUserSession10, c50962Nh, (threadSummary23 == null || (threadKey6 = threadSummary23.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey6));
                                                                                    if (c51012NmA00 == null) {
                                                                                        c182218hm = null;
                                                                                    } else {
                                                                                        C135256Vv c135256Vv = (C135256Vv) C273418w.A0D(scamMarketplaceHintCardImplementation.A03);
                                                                                        Long l2 = threadSummary23 != null ? threadSummary23.A1Y : null;
                                                                                        C21j c21j = c51012NmA00.A04;
                                                                                        c135256Vv.A02(c21j, l2);
                                                                                        C0M4 c0m4 = ScamMarketplaceHintCardImplementation.A09.A00;
                                                                                        String strA012 = AbstractC210239zY.A01(fbUserSession10, (HT1) c0m4.get(), c21j);
                                                                                        C29T c29t = C29T.A0E;
                                                                                        C29V c29v = C29V.A09;
                                                                                        C29T c29t2 = C29T.A04;
                                                                                        C1931299f c1931299f = new C1931299f(scamMarketplaceHintCardImplementation, 2);
                                                                                        Context context21 = scamMarketplaceHintCardImplementation.A00;
                                                                                        C0DK c0dkA0H = AbstractC165637oT.A0H(context21);
                                                                                        c0dkA0H.A03(AbstractC210239zY.A00(scamMarketplaceHintCardImplementation.A02, (HT1) c0m4.get(), c21j));
                                                                                        c0dkA0H.A06(c1931299f, "[[learn-more]]", context21.getString(2132023200), 33);
                                                                                        c182218hm = new C182218hm(scamMarketplaceHintCardImplementation.A00.getDrawable(C01892.messenger_qps_messenger_warning_qp_36_alpha), new A7s(2, c51012NmA00, c182778iv, scamMarketplaceHintCardImplementation), c29v, C29V.A0B, c29t, c29t2, null, null, strA012, c0dkA0H.A00(), null, null, AbstractC165607oQ.A00(), 0.0f, false, false, true, true, false);
                                                                                    }
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                } else {
                                                                                    if (c182118ha.A0s == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.marketplace.marketplacefolder.hintcard.DisableMPThreadHintCardImplementation");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0D11 = A0D(c182118ha, "com.facebook.messaging.marketplace.plugins.marketplacefolder.MarketplaceDrawerFolderKillSwitch");
                                                                                                if (boolA0D11 != null) {
                                                                                                    zA006 = boolA0D11.booleanValue();
                                                                                                } else {
                                                                                                    int i21 = C1Y5.A00;
                                                                                                    zA006 = (AbstractC182798ix.A00 != i21 || (bool12 = AbstractC182798ix.A01) == null) ? AbstractC182798ix.A00(c1ye, atomicInteger, i21) : bool12.booleanValue();
                                                                                                }
                                                                                                if (zA006) {
                                                                                                    Context context22 = c182118ha.A1B;
                                                                                                    ThreadSummary threadSummary24 = c182118ha.A1G;
                                                                                                    Capabilities capabilities4 = c182118ha.A1P;
                                                                                                    FbUserSession fbUserSession11 = c182118ha.A1D;
                                                                                                    C24750yX.A0G(fbUserSession11, 3);
                                                                                                    if (threadSummary24 != null && AbstractC118605iD.A01(threadSummary24) && (capabilities4 == null || !capabilities4.A00(213))) {
                                                                                                        C1C7.A02(null, fbUserSession11, 16774);
                                                                                                        User userA0Y = C18P.A0Y();
                                                                                                        ImmutableList immutableListA06 = C2NJ.A06(threadSummary24.A1B, false);
                                                                                                        C24750yX.A0C(immutableListA06);
                                                                                                        Iterator<E> it4 = immutableListA06.iterator();
                                                                                                        do {
                                                                                                            next2 = null;
                                                                                                            if (!it4.hasNext()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            next2 = it4.next();
                                                                                                        } while (AbstractC18140lj.A0c(((ParticipantInfo) next2).A0G.f3830id, userA0Y.A0l.getId(), false));
                                                                                                        ParticipantInfo participantInfo5 = (ParticipantInfo) next2;
                                                                                                        if (participantInfo5 == null || participantInfo5.A0I.A00(88)) {
                                                                                                            c182118ha.A0I = new DisableMPThreadHintCardImplementation(context22);
                                                                                                            obj14 = C1Y5.A02;
                                                                                                        }
                                                                                                        c182118ha.A0s = obj14;
                                                                                                        C18P.A17(c1ye);
                                                                                                    }
                                                                                                }
                                                                                                obj14 = C1Y5.A03;
                                                                                                c182118ha.A0s = obj14;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e19) {
                                                                                                c182118ha.A0s = obj;
                                                                                                throw e19;
                                                                                            }
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c182118ha.A0s != obj) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.marketplace.marketplacefolder.hintcard.DisableMPThreadHintCardImplementation", "getHintCard");
                                                                                        Context context23 = c182118ha.A0I.A00;
                                                                                        c182218hm = new C182218hm(null, null, null, null, null, context23.getString(2132027047), context23.getString(2132027046), C0RG.A0F, null, 0.0f, 0.0f, 1048524, true, false, false);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                    } else {
                                                                                        if (c182118ha.A16 == null) {
                                                                                            try {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A02("messaging.wellbeing.unknowncontact.reachabilitycontrols.composerblock.hintcard.ComposerBlockHintCardImplementation");
                                                                                                try {
                                                                                                    Boolean boolA0D12 = A0D(c182118ha, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.plugins.composerblock.WellbeingUnknowncontactReachabilitycontrolsComposerblockKillSwitch");
                                                                                                    if (boolA0D12 != null) {
                                                                                                        zBooleanValue4 = boolA0D12.booleanValue();
                                                                                                    } else {
                                                                                                        int i22 = C1Y5.A00;
                                                                                                        int i23 = AbstractC182808iy.A00;
                                                                                                        if (i23 != i22 || (bool4 = AbstractC182808iy.A01) == null) {
                                                                                                            if (AbstractC182808iy.A01 == null || i23 != i22) {
                                                                                                                atomicInteger.getAndIncrement();
                                                                                                                c1ye.A03("messaging.wellbeing.unknowncontact.reachabilitycontrols.composerblock.WellbeingUnknowncontactReachabilitycontrolsComposerblockKillSwitch");
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        AbstractC182808iy.A01 = true;
                                                                                                                        AbstractC182808iy.A00 = i22;
                                                                                                                    } catch (Exception e20) {
                                                                                                                        throw e20;
                                                                                                                    }
                                                                                                                } finally {
                                                                                                                }
                                                                                                            }
                                                                                                            zBooleanValue4 = AbstractC182808iy.A01.booleanValue();
                                                                                                        } else {
                                                                                                            zBooleanValue4 = bool4.booleanValue();
                                                                                                        }
                                                                                                    }
                                                                                                    if (zBooleanValue4) {
                                                                                                        FbUserSession fbUserSession12 = c182118ha.A1D;
                                                                                                        ThreadSummary threadSummary25 = c182118ha.A1G;
                                                                                                        User user6 = c182118ha.A1O;
                                                                                                        C24750yX.A0G(fbUserSession12, 0);
                                                                                                        if (threadSummary25 != null && user6 != null && !ThreadKey.A0m(threadSummary25.A0i)) {
                                                                                                            ImmutableList immutableList7 = threadSummary25.A1B;
                                                                                                            if (immutableList7.size() == 2) {
                                                                                                                Iterator<E> it5 = immutableList7.iterator();
                                                                                                                while (true) {
                                                                                                                    if (!it5.hasNext()) {
                                                                                                                        next = null;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    next = it5.next();
                                                                                                                    if (C24750yX.areEqual(((ThreadParticipant) next).A05.A0G.f3830id, user6.A17)) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                                ThreadParticipant threadParticipant2 = (ThreadParticipant) next;
                                                                                                                AbstractC272018e.A05(68571);
                                                                                                                if (C6FZ.A00(threadParticipant2 != null ? threadParticipant2.A01() : null, true)) {
                                                                                                                    c182118ha.A0X = A0B(c182118ha.A1B, c182118ha.A1C, fbUserSession12, threadSummary25, user6, c182118ha.A1Q);
                                                                                                                    obj6 = C1Y5.A02;
                                                                                                                }
                                                                                                                c182118ha.A16 = obj6;
                                                                                                                C18P.A17(c1ye);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    obj6 = C1Y5.A03;
                                                                                                    c182118ha.A16 = obj6;
                                                                                                    C18P.A17(c1ye);
                                                                                                } catch (Exception e21) {
                                                                                                    c182118ha.A16 = obj;
                                                                                                    throw e21;
                                                                                                }
                                                                                            } catch (Throwable th17) {
                                                                                                th = th17;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        if (c182118ha.A16 != obj) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.wellbeing.unknowncontact.reachabilitycontrols.composerblock.hintcard.ComposerBlockHintCardImplementation", "getHintCard");
                                                                                            ComposerBlockHintCardImplementation composerBlockHintCardImplementation = c182118ha.A0X;
                                                                                            String str12 = composerBlockHintCardImplementation.A06;
                                                                                            C23910BQn c23910BQn2 = null;
                                                                                            if (!C24750yX.areEqual(str12, ComposerBlockHintCardImplementation.A07)) {
                                                                                                ComposerBlockHintCardImplementation.A07 = str12;
                                                                                                C206259qO c206259qO = (C206259qO) AbstractC29061Hl.A06(composerBlockHintCardImplementation.A02, 68381);
                                                                                                ThreadSummary threadSummary26 = composerBlockHintCardImplementation.A04;
                                                                                                Long lA0c = null;
                                                                                                if (threadSummary26 != null && (threadParticipantA022 = C2P5.A02(threadSummary26)) != null && (participantInfo3 = threadParticipantA022.A05) != null && (str4 = participantInfo3.A0G.f3830id) != null) {
                                                                                                    lA0c = C18O.A0c(str4);
                                                                                                }
                                                                                                C206259qO.A00(c206259qO, 11, lA0c);
                                                                                                A0U a0u2 = (A0U) C273418w.A0D(composerBlockHintCardImplementation.A03);
                                                                                                User user7 = composerBlockHintCardImplementation.A05;
                                                                                                EnumC198489Zf enumC198489ZfA002 = AbstractC210319zi.A00(user7 != null ? user7.A0e : null);
                                                                                                Long lA0c2 = (user7 == null || (str3 = user7.A17) == null) ? null : C18O.A0c(str3);
                                                                                                ThreadSummary threadSummary27 = composerBlockHintCardImplementation.A04;
                                                                                                A0U.A00(enumC198489ZfA002, a0u2, lA0c2, (threadSummary27 == null || (threadKey5 = threadSummary27.A0i) == null) ? null : threadKey5.toString(), "messenger_direct_thread_details", 1);
                                                                                            }
                                                                                            AbstractC272018e.A05(68571);
                                                                                            boolean zA1X = C18N.A1X(C1CO.A0B(composerBlockHintCardImplementation.A02, 0), 36323015163793122L);
                                                                                            User user8 = composerBlockHintCardImplementation.A05;
                                                                                            if (user8 == null || (c1cq2 = user8.A0e) == null) {
                                                                                                iOrdinal2 = -1;
                                                                                            } else {
                                                                                                iOrdinal2 = c1cq2.ordinal();
                                                                                                if (iOrdinal2 == 3) {
                                                                                                    string2 = composerBlockHintCardImplementation.A00.getString(2132031384, user8.A0a.firstName);
                                                                                                }
                                                                                                C24750yX.A0C(string2);
                                                                                                if (zA1X && user8 != null && (c1cq = user8.A0e) != null) {
                                                                                                    iOrdinal3 = c1cq.ordinal();
                                                                                                    if (iOrdinal3 != 3) {
                                                                                                        strA0t = C18N.A0t(composerBlockHintCardImplementation.A00, 2132031732);
                                                                                                        a7g = new A7g(composerBlockHintCardImplementation, 2);
                                                                                                    } else if (iOrdinal3 == 5) {
                                                                                                        strA0t = C18N.A0t(composerBlockHintCardImplementation.A00, 2132017965);
                                                                                                        a7g = new A7g(composerBlockHintCardImplementation, 0);
                                                                                                    } else if (iOrdinal3 == 4) {
                                                                                                        c23910BQn2 = A06(new A7g(composerBlockHintCardImplementation, 1), C18N.A0t(composerBlockHintCardImplementation.A00, 2132019762), null, true, false);
                                                                                                    }
                                                                                                    c23910BQn2 = new C23910BQn(a7g, EnumC94054aj.A02, strA0t, null, true, true);
                                                                                                }
                                                                                                c182218hm = new C182218hm(null, C29T.A04, null, c23910BQn2, null, string2, null, C0RG.A0G, null, 0.0f, 0.0f, 1048426, false, false, false);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                            }
                                                                                            string2 = composerBlockHintCardImplementation.A00.getString(iOrdinal2 != 1 ? 2132031383 : 2132020652);
                                                                                            C24750yX.A0C(string2);
                                                                                            if (zA1X) {
                                                                                                iOrdinal3 = c1cq.ordinal();
                                                                                                if (iOrdinal3 != 3) {
                                                                                                }
                                                                                                c23910BQn2 = new C23910BQn(a7g, EnumC94054aj.A02, strA0t, null, true, true);
                                                                                            }
                                                                                            c182218hm = new C182218hm(null, C29T.A04, null, c23910BQn2, null, string2, null, C0RG.A0G, null, 0.0f, 0.0f, 1048426, false, false, false);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                            }
                                                                                        } else {
                                                                                            if (c182118ha.A15 == null) {
                                                                                                try {
                                                                                                    atomicInteger.getAndIncrement();
                                                                                                    c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.mrlimit.composerblock.MrLimitComposerBlockBannerImplementation");
                                                                                                    try {
                                                                                                        Boolean boolA0D13 = A0D(c182118ha, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mrlimit.MrLimitKillSwitch");
                                                                                                        if (boolA0D13 != null) {
                                                                                                            zBooleanValue5 = boolA0D13.booleanValue();
                                                                                                        } else {
                                                                                                            int i24 = C1Y5.A00;
                                                                                                            int i25 = AbstractC182818iz.A00;
                                                                                                            if (i25 != i24 || (bool5 = AbstractC182818iz.A01) == null) {
                                                                                                                if (AbstractC182818iz.A01 == null || i25 != i24) {
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A03("messaging.wellbeing.unknowncontact.messagerequests.mrlimit.MrLimitKillSwitch");
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            AbstractC272018e.A05(68383);
                                                                                                                            AbstractC182818iz.A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A05(C18P.A0K()), 72339781980130183L));
                                                                                                                            AbstractC182818iz.A00 = i24;
                                                                                                                        } finally {
                                                                                                                        }
                                                                                                                    } catch (Exception e22) {
                                                                                                                        throw e22;
                                                                                                                    }
                                                                                                                }
                                                                                                                zBooleanValue5 = AbstractC182818iz.A01.booleanValue();
                                                                                                            } else {
                                                                                                                zBooleanValue5 = bool5.booleanValue();
                                                                                                            }
                                                                                                        }
                                                                                                        if (zBooleanValue5) {
                                                                                                            FbUserSession fbUserSession13 = c182118ha.A1D;
                                                                                                            Context context24 = c182118ha.A1B;
                                                                                                            ThreadSummary threadSummary28 = c182118ha.A1G;
                                                                                                            C24750yX.A0G(fbUserSession13, 0);
                                                                                                            C1079054s c1079054s = (C1079054s) AbstractC272018e.A05(68383);
                                                                                                            if (threadSummary28 != null && (c2m9 = threadSummary28.A0i.A06) != null && (((iOrdinal = c2m9.ordinal()) == 0 || iOrdinal == 9 || iOrdinal == 12) && (immutableList2 = threadSummary28.A1B) != null)) {
                                                                                                                C4GG c4ggA0e = C18N.A0e(immutableList2);
                                                                                                                while (c4ggA0e.hasNext()) {
                                                                                                                    ThreadParticipant threadParticipant3 = (ThreadParticipant) c4ggA0e.next();
                                                                                                                    if (!C24750yX.areEqual(threadParticipant3.A05.A0G.f3830id, threadSummary28.A1r) && threadParticipant3.A01() == C2LD.A0H) {
                                                                                                                        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72339781980130183L)) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            if (c1079054s.A00(threadSummary28)) {
                                                                                                                c182118ha.A0W = new MrLimitComposerBlockBannerImplementation(context24, fbUserSession13, threadSummary28, c182118ha.A1Q);
                                                                                                                obj7 = C1Y5.A02;
                                                                                                            }
                                                                                                            c182118ha.A15 = obj7;
                                                                                                            C18P.A17(c1ye);
                                                                                                        }
                                                                                                        obj7 = C1Y5.A03;
                                                                                                        c182118ha.A15 = obj7;
                                                                                                        C18P.A17(c1ye);
                                                                                                    } catch (Exception e23) {
                                                                                                        c182118ha.A15 = obj;
                                                                                                        throw e23;
                                                                                                    }
                                                                                                } catch (Throwable th18) {
                                                                                                    th = th18;
                                                                                                    j = c1ye.A00;
                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    i = -1763805368;
                                                                                                    C0CT.A00(j, i);
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                            if (c182118ha.A15 != obj) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.mrlimit.composerblock.MrLimitComposerBlockBannerImplementation", "getHintCard");
                                                                                                MrLimitComposerBlockBannerImplementation mrLimitComposerBlockBannerImplementation = c182118ha.A0W;
                                                                                                String str13 = mrLimitComposerBlockBannerImplementation.A06;
                                                                                                if (!C24750yX.areEqual(str13, MrLimitComposerBlockBannerImplementation.A07)) {
                                                                                                    MrLimitComposerBlockBannerImplementation.A07 = str13;
                                                                                                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(mrLimitComposerBlockBannerImplementation.A01, 68381);
                                                                                                    ThreadSummary threadSummary29 = mrLimitComposerBlockBannerImplementation.A05;
                                                                                                    Long lA0c3 = null;
                                                                                                    if (threadSummary29 != null) {
                                                                                                        threadParticipantA02 = C2P5.A02(threadSummary29);
                                                                                                        c2ldA01 = threadParticipantA02 != null ? threadParticipantA02.A01() : null;
                                                                                                        if (c2ldA01 != C2LD.A03) {
                                                                                                            C206259qO c206259qO2 = (C206259qO) c29931LmA0L.get();
                                                                                                            if (threadParticipantA02 != null && (participantInfo2 = threadParticipantA02.A05) != null && (str2 = participantInfo2.A0G.f3830id) != null) {
                                                                                                                lA0c3 = C18O.A0c(str2);
                                                                                                            }
                                                                                                            C206259qO.A00(c206259qO2, 10, lA0c3);
                                                                                                        }
                                                                                                        string = null;
                                                                                                        ThreadParticipant threadParticipantA023 = threadSummary29 == null ? C2P5.A02(threadSummary29) : null;
                                                                                                        A0U a0u3 = (A0U) C273418w.A0D(mrLimitComposerBlockBannerImplementation.A04);
                                                                                                        EnumC198489Zf enumC198489Zf2 = EnumC198489Zf.A0B;
                                                                                                        Long lA0c4 = (threadParticipantA023 != null || (participantInfo = threadParticipantA023.A05) == null || (str = participantInfo.A0G.f3830id) == null) ? null : C18O.A0c(str);
                                                                                                        if (threadSummary29 != null && (threadKey4 = threadSummary29.A0i) != null) {
                                                                                                            string = threadKey4.toString();
                                                                                                        }
                                                                                                        A0U.A00(enumC198489Zf2, a0u3, lA0c4, string, "messenger_direct_thread_details", 1);
                                                                                                    } else {
                                                                                                        threadParticipantA02 = null;
                                                                                                    }
                                                                                                    if (c2ldA01 != C2LD.A03) {
                                                                                                    }
                                                                                                    string = null;
                                                                                                    if (threadSummary29 == null) {
                                                                                                    }
                                                                                                    A0U a0u32 = (A0U) C273418w.A0D(mrLimitComposerBlockBannerImplementation.A04);
                                                                                                    EnumC198489Zf enumC198489Zf22 = EnumC198489Zf.A0B;
                                                                                                    if (threadParticipantA023 != null) {
                                                                                                        if (threadSummary29 != null) {
                                                                                                            string = threadKey4.toString();
                                                                                                        }
                                                                                                        A0U.A00(enumC198489Zf22, a0u32, lA0c4, string, "messenger_direct_thread_details", 1);
                                                                                                    }
                                                                                                }
                                                                                                C1079054s c1079054s2 = (C1079054s) AbstractC272018e.A05(68383);
                                                                                                C0M4 c0m42 = mrLimitComposerBlockBannerImplementation.A03.A00;
                                                                                                String string7 = ((HT1) c0m42.get()).getString(2132025917);
                                                                                                C29T c29t3 = C29T.A03;
                                                                                                C29V c29v2 = C29V.A09;
                                                                                                C29T c29t4 = C29T.A04;
                                                                                                if (c1079054s2.A00(mrLimitComposerBlockBannerImplementation.A05)) {
                                                                                                    FbUserSession fbUserSession14 = mrLimitComposerBlockBannerImplementation.A01;
                                                                                                    Context context25 = mrLimitComposerBlockBannerImplementation.A00;
                                                                                                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(mrLimitComposerBlockBannerImplementation.A02);
                                                                                                    HT1 ht1 = (HT1) c0m42.get();
                                                                                                    C24750yX.A0J(migColorSchemeA0o, ht1);
                                                                                                    String strA0k = AbstractC93744aC.A0k(ht1, 2132018636);
                                                                                                    EFW efwA0p = AbstractC165627oS.A0p();
                                                                                                    C0DK c0dk = new C0DK(ht1);
                                                                                                    c0dk.A05(migColorSchemeA0o, 33);
                                                                                                    c0dk.A03(ht1.getString(2132018634));
                                                                                                    c0dk.A01();
                                                                                                    charSequenceA0k = AbstractC165637oT.A0F(c0dk, efwA0p.A00(context25, new A7j(fbUserSession14, context25, 4), C29V.A07, migColorSchemeA0o, C0RG.A00, ht1.getString(2132018635)), strA0k);
                                                                                                } else {
                                                                                                    charSequenceA0k = AbstractC93744aC.A0k((HT1) c0m42.get(), 2132025916);
                                                                                                }
                                                                                                c182218hm = new C182218hm(null, C94U.A00, c29v2, C29V.A0B, c29t3, c29t4, null, null, string7, charSequenceA0k, null, null, AbstractC165607oQ.A00(), 0.0f, true, false, false, false, false);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                            } else {
                                                                                                if (c182118ha.A13 == null) {
                                                                                                    atomicInteger.getAndIncrement();
                                                                                                    c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.abovecomposer.InviteModelAboveComposerBannerImplementation");
                                                                                                    try {
                                                                                                        try {
                                                                                                            Boolean boolA0D14 = A0D(c182118ha, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.WellbeingUnknowncontactMessagerequestsInvitemodelKillSwitch");
                                                                                                            if (boolA0D14 != null) {
                                                                                                                zA005 = boolA0D14.booleanValue();
                                                                                                            } else {
                                                                                                                int i26 = C1Y5.A00;
                                                                                                                zA005 = (AbstractC180358dw.A00 != i26 || (bool11 = AbstractC180358dw.A01) == null) ? AbstractC180358dw.A00(c1ye, atomicInteger, i26) : bool11.booleanValue();
                                                                                                            }
                                                                                                            if (zA005) {
                                                                                                                ThreadSummary threadSummary30 = c182118ha.A1G;
                                                                                                                C24750yX.A0G(c182118ha.A1D, 1);
                                                                                                                AbstractC272018e.A05(68380);
                                                                                                                if (threadSummary30 != null && C141176j1.A01(threadSummary30)) {
                                                                                                                    ThreadParticipant threadParticipantA024 = C2P5.A02(threadSummary30);
                                                                                                                    if (C18P.A1O()) {
                                                                                                                        if ((threadParticipantA024 != null ? threadParticipantA024.A01() : null) == C2LD.A01) {
                                                                                                                            c182118ha.A0U = new InviteModelAboveComposerBannerImplementation(c182118ha.A1B);
                                                                                                                            obj13 = C1Y5.A02;
                                                                                                                        }
                                                                                                                    } else if (C141176j1.A00(threadParticipantA024) && (((capabilities2 = threadSummary30.A13) == null || !capabilities2.A00(21)) && threadParticipantA024 != null)) {
                                                                                                                        if (C18N.A1V(C1DO.A09, C1CO.A03(), 72339781981113235L) && threadParticipantA024.A01() == C2LD.A06) {
                                                                                                                            c182118ha.A0U = new InviteModelAboveComposerBannerImplementation(c182118ha.A1B);
                                                                                                                            obj13 = C1Y5.A02;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    c182118ha.A13 = obj13;
                                                                                                                    C18P.A17(c1ye);
                                                                                                                }
                                                                                                            }
                                                                                                            obj13 = C1Y5.A03;
                                                                                                            c182118ha.A13 = obj13;
                                                                                                            C18P.A17(c1ye);
                                                                                                        } catch (Throwable th19) {
                                                                                                            th = th19;
                                                                                                            j = c1ye.A00;
                                                                                                            if (!Systrace.A0F(j)) {
                                                                                                                throw th;
                                                                                                            }
                                                                                                            i = -1763805368;
                                                                                                            C0CT.A00(j, i);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } catch (Exception e24) {
                                                                                                        c182118ha.A13 = obj;
                                                                                                        throw e24;
                                                                                                    }
                                                                                                }
                                                                                                if (c182118ha.A13 != obj) {
                                                                                                    atomicInteger.getAndIncrement();
                                                                                                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.abovecomposer.InviteModelAboveComposerBannerImplementation", "getHintCard");
                                                                                                    c182218hm = new C182218hm(null, null, C29T.A04, null, null, null, c182118ha.A0U.A00.getString(2132025908), null, null, AbstractC165607oQ.A00(), 0.0f, 1031069, false, false, false);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (c182118ha.A14 == null) {
                                                                                                        atomicInteger.getAndIncrement();
                                                                                                        c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.composerblock.InviteModeComposerBlockBannerImplementation");
                                                                                                        try {
                                                                                                            try {
                                                                                                                Boolean boolA0D15 = A0D(c182118ha, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.WellbeingUnknowncontactMessagerequestsInvitemodelKillSwitch");
                                                                                                                if (boolA0D15 != null) {
                                                                                                                    zA004 = boolA0D15.booleanValue();
                                                                                                                } else {
                                                                                                                    int i27 = C1Y5.A00;
                                                                                                                    zA004 = (AbstractC180358dw.A00 != i27 || (bool10 = AbstractC180358dw.A01) == null) ? AbstractC180358dw.A00(c1ye, atomicInteger, i27) : bool10.booleanValue();
                                                                                                                }
                                                                                                                if (zA004) {
                                                                                                                    Context context26 = c182118ha.A1B;
                                                                                                                    ThreadSummary threadSummary31 = c182118ha.A1G;
                                                                                                                    FbUserSession fbUserSession15 = c182118ha.A1D;
                                                                                                                    C24750yX.A0G(fbUserSession15, 2);
                                                                                                                    if (((C141176j1) AbstractC272018e.A05(68380)).A02(fbUserSession15, threadSummary31)) {
                                                                                                                        c182118ha.A0V = A0A(context26, fbUserSession15, threadSummary31);
                                                                                                                        obj12 = C1Y5.A02;
                                                                                                                    }
                                                                                                                    c182118ha.A14 = obj12;
                                                                                                                    C18P.A17(c1ye);
                                                                                                                }
                                                                                                                obj12 = C1Y5.A03;
                                                                                                                c182118ha.A14 = obj12;
                                                                                                                C18P.A17(c1ye);
                                                                                                            } catch (Exception e25) {
                                                                                                                c182118ha.A14 = obj;
                                                                                                                throw e25;
                                                                                                            }
                                                                                                        } catch (Throwable th20) {
                                                                                                            th = th20;
                                                                                                            j = c1ye.A00;
                                                                                                            if (!Systrace.A0F(j)) {
                                                                                                                throw th;
                                                                                                            }
                                                                                                            i = -1763805368;
                                                                                                            C0CT.A00(j, i);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                    if (c182118ha.A14 != obj) {
                                                                                                        atomicInteger.getAndIncrement();
                                                                                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.composerblock.InviteModeComposerBlockBannerImplementation", "getHintCard");
                                                                                                        final InviteModeComposerBlockBannerImplementation inviteModeComposerBlockBannerImplementation = c182118ha.A0V;
                                                                                                        C21049A0a c21049A0a = (C21049A0a) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A05);
                                                                                                        final FbUserSession fbUserSession16 = inviteModeComposerBlockBannerImplementation.A01;
                                                                                                        ThreadSummary threadSummary32 = inviteModeComposerBlockBannerImplementation.A06;
                                                                                                        String string8 = null;
                                                                                                        if (threadSummary32 == null || (threadKey3 = threadSummary32.A0i) == null) {
                                                                                                            lValueOf = null;
                                                                                                            if (threadSummary32 != null) {
                                                                                                            }
                                                                                                            C21049A0a.A00(EnumC198489Zf.A0C, c21049A0a, lValueOf, string8);
                                                                                                            zA03 = ((C141176j1) AbstractC272018e.A05(68380)).A03(threadSummary32);
                                                                                                            if (zA03) {
                                                                                                                C1722382p.A00((C1722382p) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A03)).markerEnd(421082877, (short) 2);
                                                                                                            }
                                                                                                            String string9 = ((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04)).getString(zA03 ? 2132018637 : 2132025910);
                                                                                                            C29T c29t5 = C29T.A0E;
                                                                                                            C29V c29v3 = C29V.A09;
                                                                                                            C29T c29t6 = C29T.A02;
                                                                                                            String strA0k2 = AbstractC93744aC.A0k((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04), zA03 ? 2132018634 : 2132025909);
                                                                                                            String strA0k3 = AbstractC93744aC.A0k((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04), 2132023200);
                                                                                                            C0DK c0dk2 = new C0DK((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04));
                                                                                                            AbstractC165617oR.A15(c0dk2, strA0k2, AbstractC165627oS.A0o(inviteModeComposerBlockBannerImplementation.A02), 33);
                                                                                                            c182218hm = new C182218hm(null, C94U.A00, c29v3, C29V.A0B, c29t5, c29t6, null, null, string9, AbstractC165637oT.A0F(c0dk2, new ClickableSpan() { // from class: X.99h
                                                                                                                @Override // android.text.style.ClickableSpan
                                                                                                                public void onClick(View view) {
                                                                                                                    AbstractC165627oS.A0c().A02(inviteModeComposerBlockBannerImplementation.A00, AbstractC93734aB.A0G(zA03 ? "https://www.messenger.com/help/1423542538801707" : AbstractC93724aA.A00(1200)), fbUserSession16);
                                                                                                                }

                                                                                                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                                                                                                public void updateDrawState(TextPaint textPaint) {
                                                                                                                    C24750yX.A0G(textPaint, 0);
                                                                                                                    super.updateDrawState(textPaint);
                                                                                                                    textPaint.setUnderlineText(false);
                                                                                                                    textPaint.setTypeface(Typeface.defaultFromStyle(1));
                                                                                                                }
                                                                                                            }, strA0k3), null, null, AbstractC165607oQ.A00(), 0.0f, true, false, false, false, false);
                                                                                                            j2 = c1ye.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                                C0CT.A00(j2, 820237276);
                                                                                                            }
                                                                                                        } else {
                                                                                                            lValueOf = Long.valueOf(threadKey3.A02);
                                                                                                        }
                                                                                                        ThreadKey threadKey16 = threadSummary32.A0i;
                                                                                                        if (threadKey16 != null) {
                                                                                                            string8 = threadKey16.toString();
                                                                                                        }
                                                                                                        C21049A0a.A00(EnumC198489Zf.A0C, c21049A0a, lValueOf, string8);
                                                                                                        zA03 = ((C141176j1) AbstractC272018e.A05(68380)).A03(threadSummary32);
                                                                                                        if (zA03) {
                                                                                                        }
                                                                                                        String string92 = ((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04)).getString(zA03 ? 2132018637 : 2132025910);
                                                                                                        C29T c29t52 = C29T.A0E;
                                                                                                        C29V c29v32 = C29V.A09;
                                                                                                        C29T c29t62 = C29T.A02;
                                                                                                        String strA0k22 = AbstractC93744aC.A0k((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04), zA03 ? 2132018634 : 2132025909);
                                                                                                        String strA0k32 = AbstractC93744aC.A0k((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04), 2132023200);
                                                                                                        C0DK c0dk22 = new C0DK((HT1) C273418w.A0D(inviteModeComposerBlockBannerImplementation.A04));
                                                                                                        AbstractC165617oR.A15(c0dk22, strA0k22, AbstractC165627oS.A0o(inviteModeComposerBlockBannerImplementation.A02), 33);
                                                                                                        c182218hm = new C182218hm(null, C94U.A00, c29v32, C29V.A0B, c29t52, c29t62, null, null, string92, AbstractC165637oT.A0F(c0dk22, new ClickableSpan() { // from class: X.99h
                                                                                                            @Override // android.text.style.ClickableSpan
                                                                                                            public void onClick(View view) {
                                                                                                                AbstractC165627oS.A0c().A02(inviteModeComposerBlockBannerImplementation.A00, AbstractC93734aB.A0G(zA03 ? "https://www.messenger.com/help/1423542538801707" : AbstractC93724aA.A00(1200)), fbUserSession16);
                                                                                                            }

                                                                                                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                                                                                            public void updateDrawState(TextPaint textPaint) {
                                                                                                                C24750yX.A0G(textPaint, 0);
                                                                                                                super.updateDrawState(textPaint);
                                                                                                                textPaint.setUnderlineText(false);
                                                                                                                textPaint.setTypeface(Typeface.defaultFromStyle(1));
                                                                                                            }
                                                                                                        }, strA0k32), null, null, AbstractC165607oQ.A00(), 0.0f, true, false, false, false, false);
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (c182118ha.A0a == null) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A02("messaging.business.marketingmessaging.byoslegacycomposer.BYOSLegacyHintComposerImplementation");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (A0D(c182118ha, "com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch") == null && (AbstractC1282562d.A00 != (i2 = C1Y5.A00) || AbstractC1282562d.A01 == null)) {
                                                                                                                        AbstractC1282562d.A00(c1ye, atomicInteger, i2);
                                                                                                                    }
                                                                                                                    c182118ha.A0a = obj;
                                                                                                                    C18P.A17(c1ye);
                                                                                                                } catch (Exception e26) {
                                                                                                                    c182118ha.A0a = obj;
                                                                                                                    throw e26;
                                                                                                                }
                                                                                                            } catch (Throwable th21) {
                                                                                                                th = th21;
                                                                                                                j = c1ye.A00;
                                                                                                                if (!Systrace.A0F(j)) {
                                                                                                                    throw th;
                                                                                                                }
                                                                                                                i = -1763805368;
                                                                                                                C0CT.A00(j, i);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                        if (c182118ha.A0a != obj) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A04("messaging.business.marketingmessaging.byoslegacycomposer.BYOSLegacyHintComposerImplementation", "getHintCard");
                                                                                                            C272118f.A01(65574);
                                                                                                            throw AnonymousClass001.A0R("threadSummary");
                                                                                                        }
                                                                                                        if (c182118ha.A0c == null) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A02("messaging.business.marketingmessaging.hintcard.MMBYOSComposerBlockHintCardImplementation");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    Boolean boolA0D16 = A0D(c182118ha, "com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch");
                                                                                                                    if (boolA0D16 != null) {
                                                                                                                        zA003 = boolA0D16.booleanValue();
                                                                                                                    } else {
                                                                                                                        int i28 = C1Y5.A00;
                                                                                                                        zA003 = (AbstractC1282562d.A00 != i28 || (bool9 = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicInteger, i28) : bool9.booleanValue();
                                                                                                                    }
                                                                                                                    if (zA003) {
                                                                                                                        Context context27 = c182118ha.A1B;
                                                                                                                        FbUserSession fbUserSession17 = c182118ha.A1D;
                                                                                                                        ThreadSummary threadSummary33 = c182118ha.A1G;
                                                                                                                        C135196Vp c135196Vp2 = c182118ha.A1L;
                                                                                                                        C60Y c60y2 = c182118ha.A1I;
                                                                                                                        boolean zA1X2 = AbstractC165627oS.A1X(1, context27, fbUserSession17);
                                                                                                                        if (c135196Vp2 != null && threadSummary33 != null && C18N.A1X(C1CO.A08(), 36324711675746121L)) {
                                                                                                                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession17;
                                                                                                                            String str14 = fbUserSessionImpl.A00;
                                                                                                                            if (c60y2 != null && (messagesCollection3 = c60y2.A01) != null && (immutableList4 = messagesCollection3.A01) != null) {
                                                                                                                                List<Message> listA0m = AbstractC12100Xa.A0m(immutableList4);
                                                                                                                                if (!(listA0m instanceof Collection) || !listA0m.isEmpty()) {
                                                                                                                                    for (Message message2 : listA0m) {
                                                                                                                                        if (message2.A04() == C2A9.A0N) {
                                                                                                                                            ParticipantInfo participantInfo6 = message2.A0L;
                                                                                                                                            if (C24750yX.areEqual(participantInfo6 != null ? participantInfo6.A0G.f3830id : null, str14)) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            String strA152 = AbstractC93734aB.A15(threadSummary33.A0i);
                                                                                                                            if (!C24750yX.areEqual(strA152, C8V1.A00)) {
                                                                                                                                C8sM c8sM = new C8sM(c135196Vp2, 3);
                                                                                                                                C273418w c273418w = C8V2.A02;
                                                                                                                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                                                                                                graphQlQueryParamSetA0U.A06("viewer_id", fbUserSessionImpl.A02);
                                                                                                                                graphQlQueryParamSetA0U.A06("other_participant_id", strA152);
                                                                                                                                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C8V3.class, null, "GetShouldShowBYOSComposerBannerQuery", null, "fbandroid", null, -2073738830, zA1X2 ? 1 : 0, 3979215630L, 3979215630L, zA1X2, true));
                                                                                                                                c84793wtA0F.A0B(C8V2.A00);
                                                                                                                                c84793wtA0F.A0C(C8V2.A01);
                                                                                                                                c84793wtA0F.A00 = C1CL.A02(fbUserSession17);
                                                                                                                                C85303yD c85303yDA03 = C1O9.A02(fbUserSession17).A03(c84793wtA0F);
                                                                                                                                C8V1.A00 = strA152;
                                                                                                                                C1E6.A0D(c8sM, c85303yDA03);
                                                                                                                            }
                                                                                                                            if (C8V1.A01) {
                                                                                                                                c182118ha.A02 = A01(context27, fbUserSession17, c182118ha.A1O);
                                                                                                                                obj11 = C1Y5.A02;
                                                                                                                            }
                                                                                                                            c182118ha.A0c = obj11;
                                                                                                                            C18P.A17(c1ye);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    obj11 = C1Y5.A03;
                                                                                                                    c182118ha.A0c = obj11;
                                                                                                                    C18P.A17(c1ye);
                                                                                                                } catch (Throwable th22) {
                                                                                                                    th = th22;
                                                                                                                    j = c1ye.A00;
                                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                    i = -1763805368;
                                                                                                                    C0CT.A00(j, i);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } catch (Exception e27) {
                                                                                                                c182118ha.A0c = obj;
                                                                                                                throw e27;
                                                                                                            }
                                                                                                        }
                                                                                                        if (c182118ha.A0c != obj) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A04("messaging.business.marketingmessaging.hintcard.MMBYOSComposerBlockHintCardImplementation", "getHintCard");
                                                                                                            MMBYOSComposerBlockHintCardImplementation mMBYOSComposerBlockHintCardImplementation = c182118ha.A02;
                                                                                                            Context context28 = mMBYOSComposerBlockHintCardImplementation.A00;
                                                                                                            Resources resources = context28.getResources();
                                                                                                            User user9 = mMBYOSComposerBlockHintCardImplementation.A03;
                                                                                                            String string10 = resources.getString(2132026892, (user9 == null || (name = user9.A0a) == null) ? null : name.A03());
                                                                                                            C24750yX.A0C(string10);
                                                                                                            String strA0k4 = AbstractC93744aC.A0k(context28.getResources(), 2132026891);
                                                                                                            C273418w c273418wA002 = C273318u.A00(101283);
                                                                                                            C0DK c0dkA0H2 = AbstractC165637oT.A0H(context28);
                                                                                                            AbstractC165617oR.A15(c0dkA0H2, string10, AbstractC165627oS.A0o(mMBYOSComposerBlockHintCardImplementation.A02), 18);
                                                                                                            c0dkA0H2.A06(new C1931599i(c273418wA002, mMBYOSComposerBlockHintCardImplementation, 0), AbstractC44809L6o.A00(37), strA0k4, 18);
                                                                                                            c182218hm = new C182218hm(null, null, null, null, null, c0dkA0H2.A00(), null, C0RG.A0I, null, 0.0f, 0.0f, 1048526, false, false, false);
                                                                                                            j2 = c1ye.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                                C0CT.A00(j2, 820237276);
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (c182118ha.A0b == null) {
                                                                                                                atomicInteger.getAndIncrement();
                                                                                                                c1ye.A02("messaging.business.marketingmessaging.ctmoptin.hintcard.MMCTMComposerDefaultOptInHintCardImplementation");
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        Boolean boolA0D17 = A0D(c182118ha, "com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch");
                                                                                                                        if (boolA0D17 != null) {
                                                                                                                            zA002 = boolA0D17.booleanValue();
                                                                                                                        } else {
                                                                                                                            int i29 = C1Y5.A00;
                                                                                                                            zA002 = (AbstractC1282562d.A00 != i29 || (bool8 = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicInteger, i29) : bool8.booleanValue();
                                                                                                                        }
                                                                                                                        if (zA002) {
                                                                                                                            C60U c60u2 = c182118ha.A1J;
                                                                                                                            FbUserSession fbUserSession18 = c182118ha.A1D;
                                                                                                                            ThreadSummary threadSummary34 = c182118ha.A1G;
                                                                                                                            C135196Vp c135196Vp3 = c182118ha.A1L;
                                                                                                                            C60Y c60y3 = c182118ha.A1I;
                                                                                                                            C24750yX.A0G(fbUserSession18, 1);
                                                                                                                            if (threadSummary34 != null && (threadKey2 = threadSummary34.A0i) != null && c135196Vp3 != null && !threadKey2.A1H() && C18N.A1X(C1CO.A08(), 36325643683846826L)) {
                                                                                                                                if (c60y3 != null && (messagesCollection2 = c60y3.A01) != null && (immutableList3 = messagesCollection2.A01) != null) {
                                                                                                                                    List<Message> listA0m2 = AbstractC12100Xa.A0m(immutableList3);
                                                                                                                                    String str15 = ((FbUserSessionImpl) fbUserSession18).A00;
                                                                                                                                    if (!(listA0m2 instanceof Collection) || !listA0m2.isEmpty()) {
                                                                                                                                        for (Message message3 : listA0m2) {
                                                                                                                                            if (message3.A04() == C2A9.A0N) {
                                                                                                                                                ParticipantInfo participantInfo7 = message3.A0L;
                                                                                                                                                if (C24750yX.areEqual(participantInfo7 != null ? participantInfo7.A0G.f3830id : null, str15)) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (c60u2 == null || (c33901cz2 = c60u2.A06) == null || (enumC182828j0 = (EnumC182828j0) c33901cz2.A02("mm_ctm_default_opt_in_hint_card_eligiblity", null)) == null || enumC182828j0 == EnumC182828j0.NONE) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                c182118ha.A01 = A00(c182118ha.A1B, c182118ha.A1C, fbUserSession18, c182118ha.A1F, threadSummary34, c60u2, c182118ha.A1N);
                                                                                                                                obj10 = C1Y5.A02;
                                                                                                                                c182118ha.A0b = obj10;
                                                                                                                                C18P.A17(c1ye);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        obj10 = C1Y5.A03;
                                                                                                                        c182118ha.A0b = obj10;
                                                                                                                        C18P.A17(c1ye);
                                                                                                                    } catch (Throwable th23) {
                                                                                                                        th = th23;
                                                                                                                        j = c1ye.A00;
                                                                                                                        if (!Systrace.A0F(j)) {
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                        i = -1763805368;
                                                                                                                        C0CT.A00(j, i);
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                } catch (Exception e28) {
                                                                                                                    c182118ha.A0b = obj;
                                                                                                                    throw e28;
                                                                                                                }
                                                                                                            }
                                                                                                            if (c182118ha.A0b != obj) {
                                                                                                                atomicInteger.getAndIncrement();
                                                                                                                c1ye.A04("messaging.business.marketingmessaging.ctmoptin.hintcard.MMCTMComposerDefaultOptInHintCardImplementation", "getHintCard");
                                                                                                                MMCTMComposerDefaultOptInHintCardImplementation mMCTMComposerDefaultOptInHintCardImplementation = c182118ha.A01;
                                                                                                                Context context29 = mMCTMComposerDefaultOptInHintCardImplementation.A00;
                                                                                                                CharSequence charSequenceA0k2 = AbstractC93744aC.A0k(context29.getResources(), 2132026894);
                                                                                                                String strA0k5 = AbstractC93744aC.A0k(context29.getResources(), 2132026893);
                                                                                                                CharSequence charSequenceA0k3 = AbstractC93744aC.A0k(context29.getResources(), 2132026895);
                                                                                                                C60U c60u3 = mMCTMComposerDefaultOptInHintCardImplementation.A06;
                                                                                                                EnumC182828j0 enumC182828j02 = (c60u3 == null || (c33901cz = c60u3.A06) == null) ? null : (EnumC182828j0) c33901cz.A02("mm_ctm_default_opt_in_hint_card_eligiblity", null);
                                                                                                                if (enumC182828j02 == EnumC182828j0.POST_OPT_OUT) {
                                                                                                                    charSequenceA0k2 = charSequenceA0k3;
                                                                                                                }
                                                                                                                C0DK c0dk3 = new C0DK(C18N.A0F(context29), new SpannableStringBuilder());
                                                                                                                c0dk3.A03(charSequenceA0k2);
                                                                                                                Object foregroundColorSpan = new ForegroundColorSpan(mMCTMComposerDefaultOptInHintCardImplementation.A07.AwF());
                                                                                                                StyleSpan styleSpan = new StyleSpan(1);
                                                                                                                Object c188498ua = mMCTMComposerDefaultOptInHintCardImplementation.A05 != null ? new C188498ua(enumC182828j02, mMCTMComposerDefaultOptInHintCardImplementation, 0) : null;
                                                                                                                c0dk3.A03("\u00a0");
                                                                                                                c0dk3.A05(foregroundColorSpan, 18);
                                                                                                                c0dk3.A05(c188498ua, 18);
                                                                                                                AbstractC165617oR.A15(c0dk3, strA0k5, styleSpan, 18);
                                                                                                                c0dk3.A01();
                                                                                                                c0dk3.A01();
                                                                                                                c182218hm = new C182218hm(null, C29T.A04, null, null, null, c0dk3.A00(), null, C0RG.A0K, null, 0.0f, 0.0f, 1048398, false, false, false);
                                                                                                                j2 = c1ye.A00;
                                                                                                                if (Systrace.A0F(j2)) {
                                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (c182118ha.A0k == null) {
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    String strA00 = AbstractC93724aA.A00(1035);
                                                                                                                    c1ye.A02("messaging.creatormessaging.threadview.holdouthintcard.CreatorMessagingHoldoutHintCardImplementation");
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            Boolean boolA0D18 = A0D(c182118ha, strA00);
                                                                                                                            if (boolA0D18 != null) {
                                                                                                                                zA00 = boolA0D18.booleanValue();
                                                                                                                            } else {
                                                                                                                                int i30 = C1Y5.A00;
                                                                                                                                zA00 = (AbstractC182838j1.A00 != i30 || (bool7 = AbstractC182838j1.A01) == null) ? AbstractC182838j1.A00(c1ye, atomicInteger, i30) : bool7.booleanValue();
                                                                                                                            }
                                                                                                                            if (zA00 && (threadSummary = c182118ha.A1G) != null) {
                                                                                                                                ThreadParticipant threadParticipantA025 = C2P5.A02(threadSummary);
                                                                                                                                if ((threadParticipantA025 != null ? threadParticipantA025.A01() : null) == C2LD.A04) {
                                                                                                                                    c182118ha.A0A = new CreatorMessagingHoldoutHintCardImplementation(c182118ha.A1B);
                                                                                                                                    obj9 = C1Y5.A02;
                                                                                                                                }
                                                                                                                                c182118ha.A0k = obj9;
                                                                                                                                C18P.A17(c1ye);
                                                                                                                            }
                                                                                                                            obj9 = C1Y5.A03;
                                                                                                                            c182118ha.A0k = obj9;
                                                                                                                            C18P.A17(c1ye);
                                                                                                                        } catch (Exception e29) {
                                                                                                                            c182118ha.A0k = obj;
                                                                                                                            throw e29;
                                                                                                                        }
                                                                                                                    } catch (Throwable th24) {
                                                                                                                        th = th24;
                                                                                                                        j = c1ye.A00;
                                                                                                                        if (!Systrace.A0F(j)) {
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                        i = -1763805368;
                                                                                                                        C0CT.A00(j, i);
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (c182118ha.A0k != obj) {
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.creatormessaging.threadview.holdouthintcard.CreatorMessagingHoldoutHintCardImplementation", "getHintCard");
                                                                                                                    Context context30 = c182118ha.A0A.A00;
                                                                                                                    c182218hm = new C182218hm(null, null, null, null, null, context30.getString(2132018622), context30.getString(2132018621), C0RG.A0L, null, 0.0f, 0.0f, 1048556, false, false, false);
                                                                                                                    j2 = c1ye.A00;
                                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    if (c182118ha.A10 == null) {
                                                                                                                        try {
                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                            c1ye.A02("messaging.wellbeing.facialrecognition.messagerestriction.composer.facerechintcard.FaceRecFeatureLimitHintCardImplementation");
                                                                                                                            try {
                                                                                                                                Boolean boolA0D19 = A0D(c182118ha, "com.facebook.messaging.wellbeing.facialrecognition.messagerestriction.plugins.composer.WellbeingFacialrecognitionMessagerestrictionComposerKillSwitch");
                                                                                                                                if (boolA0D19 != null) {
                                                                                                                                    zBooleanValue6 = boolA0D19.booleanValue();
                                                                                                                                } else {
                                                                                                                                    int i31 = C1Y5.A00;
                                                                                                                                    int i32 = AbstractC182848j2.A00;
                                                                                                                                    if (i32 != i31 || (bool6 = AbstractC182848j2.A01) == null) {
                                                                                                                                        if (AbstractC182848j2.A01 == null || i32 != i31) {
                                                                                                                                            atomicInteger.getAndIncrement();
                                                                                                                                            c1ye.A03("messaging.wellbeing.facialrecognition.messagerestriction.composer.WellbeingFacialrecognitionMessagerestrictionComposerKillSwitch");
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    AbstractC182848j2.A01 = true;
                                                                                                                                                    AbstractC182848j2.A00 = i31;
                                                                                                                                                } finally {
                                                                                                                                                }
                                                                                                                                            } catch (Exception e30) {
                                                                                                                                                throw e30;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        zBooleanValue6 = AbstractC182848j2.A01.booleanValue();
                                                                                                                                    } else {
                                                                                                                                        zBooleanValue6 = bool6.booleanValue();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (zBooleanValue6) {
                                                                                                                                    FbUserSession fbUserSession19 = c182118ha.A1D;
                                                                                                                                    C24750yX.A0G(fbUserSession19, 0);
                                                                                                                                    C141476jd c141476jd = (C141476jd) AbstractC272018e.A05(68347);
                                                                                                                                    if (C18N.A1X(C273418w.A09(c141476jd.A00), 36325987282410361L) && C141476jd.A00(fbUserSession19, c141476jd)) {
                                                                                                                                        c182118ha.A0R = new FaceRecFeatureLimitHintCardImplementation(fbUserSession19, c182118ha.A1B);
                                                                                                                                        obj8 = C1Y5.A02;
                                                                                                                                    } else {
                                                                                                                                        obj8 = C1Y5.A03;
                                                                                                                                    }
                                                                                                                                    c182118ha.A10 = obj8;
                                                                                                                                    C18P.A17(c1ye);
                                                                                                                                }
                                                                                                                            } catch (Exception e31) {
                                                                                                                                c182118ha.A10 = obj;
                                                                                                                                throw e31;
                                                                                                                            }
                                                                                                                        } finally {
                                                                                                                            th = th;
                                                                                                                            j = c1ye.A00;
                                                                                                                            if (!Systrace.A0F(j)) {
                                                                                                                            }
                                                                                                                            i = -1763805368;
                                                                                                                            C0CT.A00(j, i);
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (c182118ha.A10 == obj) {
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                    atomicInteger.getAndIncrement();
                                                                                                                    c1ye.A04("messaging.wellbeing.facialrecognition.messagerestriction.composer.facerechintcard.FaceRecFeatureLimitHintCardImplementation", "getHintCard");
                                                                                                                    FaceRecFeatureLimitHintCardImplementation faceRecFeatureLimitHintCardImplementation = c182118ha.A0R;
                                                                                                                    Context context31 = faceRecFeatureLimitHintCardImplementation.A00;
                                                                                                                    String string11 = context31.getString(2132027061);
                                                                                                                    FbUserSession fbUserSession20 = faceRecFeatureLimitHintCardImplementation.A01;
                                                                                                                    Context context32 = faceRecFeatureLimitHintCardImplementation.A00;
                                                                                                                    MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context32, 66203);
                                                                                                                    String strA0t5 = C18N.A0t(context32, 2132027060);
                                                                                                                    String strA0t6 = C18N.A0t(context32, 2132027057);
                                                                                                                    AbstractC272018e.A05(68345);
                                                                                                                    String strA0k6 = C18O.A0k(C1CO.A08(), 36888937236006723L);
                                                                                                                    C0DK c0dkA0H3 = AbstractC165637oT.A0H(context32);
                                                                                                                    AbstractC165617oR.A15(c0dkA0H3, strA0t5, migColorScheme, 33);
                                                                                                                    c182218hm = new C182218hm(null, null, null, A06(C8r4.A00(faceRecFeatureLimitHintCardImplementation, 37), C18N.A0t(context31, 2132027058), null, true, false), null, string11, AbstractC165637oT.A0F(c0dkA0H3, AbstractC165627oS.A0p().A01(context32, new A89(fbUserSession20, faceRecFeatureLimitHintCardImplementation, strA0k6, 3), migColorScheme, C0RG.A00), strA0t6), C0RG.A0M, null, 0.0f, 0.0f, 1048552, false, false, false);
                                                                                                                    j2 = c1ye.A00;
                                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                                        C0CT.A00(j2, 820237276);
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
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return c182218hm;
                        } catch (Exception e32) {
                            throw e32;
                        }
                    } catch (Throwable th25) {
                        th = th25;
                        if (!zA0F) {
                            throw th;
                        }
                        i = 820237276;
                    }
                } catch (Exception e33) {
                    c182118ha.A0f = obj;
                    throw e33;
                }
            } catch (Throwable th26) {
                th = th26;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public static CannotReplyHintCardImplementation A08(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        C18O.A1N(context, 1, c0x0);
        CannotReplyHintCardImplementation cannotReplyHintCardImplementation = new CannotReplyHintCardImplementation();
        cannotReplyHintCardImplementation.A00 = context;
        cannotReplyHintCardImplementation.A09 = threadSummary;
        cannotReplyHintCardImplementation.A0A = user;
        cannotReplyHintCardImplementation.A03 = fbUserSession;
        cannotReplyHintCardImplementation.A01 = c0x0;
        cannotReplyHintCardImplementation.A04 = C273318u.A00(68297);
        cannotReplyHintCardImplementation.A06 = C273318u.A01(context, 82766);
        cannotReplyHintCardImplementation.A07 = C273318u.A00(67550);
        cannotReplyHintCardImplementation.A05 = C273318u.A00(68298);
        cannotReplyHintCardImplementation.A0B = C18P.A0i();
        cannotReplyHintCardImplementation.A08 = threadSummary != null ? threadSummary.A0i : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cannotReplyHintCardImplementation;
    }

    public static RestrictHintCardPluginImplementation A09(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, C135196Vp c135196Vp, User user) {
        C18Q.A0W(context, fbUserSession, c0x0);
        RestrictHintCardPluginImplementation restrictHintCardPluginImplementation = new RestrictHintCardPluginImplementation();
        restrictHintCardPluginImplementation.A00 = context;
        restrictHintCardPluginImplementation.A02 = fbUserSession;
        restrictHintCardPluginImplementation.A01 = c0x0;
        restrictHintCardPluginImplementation.A06 = threadSummary;
        if (user == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        restrictHintCardPluginImplementation.A08 = user;
        if (c135196Vp == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        restrictHintCardPluginImplementation.A07 = c135196Vp;
        restrictHintCardPluginImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 100639);
        restrictHintCardPluginImplementation.A04 = C273518x.A00(67656);
        restrictHintCardPluginImplementation.A05 = C273318u.A00(101073);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return restrictHintCardPluginImplementation;
    }

    public static InviteModeComposerBlockBannerImplementation A0A(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 1);
        InviteModeComposerBlockBannerImplementation inviteModeComposerBlockBannerImplementation = new InviteModeComposerBlockBannerImplementation();
        inviteModeComposerBlockBannerImplementation.A00 = context;
        inviteModeComposerBlockBannerImplementation.A06 = threadSummary;
        inviteModeComposerBlockBannerImplementation.A01 = fbUserSession;
        inviteModeComposerBlockBannerImplementation.A04 = AbstractC165607oQ.A0N();
        inviteModeComposerBlockBannerImplementation.A02 = C273318u.A01(context, 66203);
        inviteModeComposerBlockBannerImplementation.A05 = C273318u.A00(69491);
        inviteModeComposerBlockBannerImplementation.A03 = C273518x.A00(68486);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inviteModeComposerBlockBannerImplementation;
    }

    public static ComposerBlockHintCardImplementation A0B(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, String str) {
        C24750yX.A0G(context, 1);
        AbstractC93754aD.A1M(str, c0x0);
        ComposerBlockHintCardImplementation composerBlockHintCardImplementation = new ComposerBlockHintCardImplementation();
        composerBlockHintCardImplementation.A00 = context;
        composerBlockHintCardImplementation.A05 = user;
        composerBlockHintCardImplementation.A02 = fbUserSession;
        composerBlockHintCardImplementation.A04 = threadSummary;
        composerBlockHintCardImplementation.A06 = str;
        composerBlockHintCardImplementation.A01 = c0x0;
        composerBlockHintCardImplementation.A03 = C273318u.A00(68298);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return composerBlockHintCardImplementation;
    }

    public static ScamMarketplaceHintCardImplementation A0C(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, C135196Vp c135196Vp, MigColorScheme migColorScheme, String str) {
        C18P.A1I(context, migColorScheme);
        C18O.A1P(c0x0, 6, str);
        ScamMarketplaceHintCardImplementation scamMarketplaceHintCardImplementation = new ScamMarketplaceHintCardImplementation();
        scamMarketplaceHintCardImplementation.A00 = context;
        scamMarketplaceHintCardImplementation.A06 = migColorScheme;
        scamMarketplaceHintCardImplementation.A02 = fbUserSession;
        scamMarketplaceHintCardImplementation.A04 = threadSummary;
        scamMarketplaceHintCardImplementation.A05 = c135196Vp;
        scamMarketplaceHintCardImplementation.A01 = c0x0;
        scamMarketplaceHintCardImplementation.A07 = str;
        scamMarketplaceHintCardImplementation.A03 = C273318u.A00(69316);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return scamMarketplaceHintCardImplementation;
    }

    public static Boolean A0D(C182118ha c182118ha, String str) {
        return c182118ha.A1E.BZU(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092 A[Catch: Exception -> 0x0097, all -> 0x009d, TryCatch #1 {Exception -> 0x0097, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0045, B:20:0x005b, B:22:0x0073, B:24:0x0086, B:28:0x0094, B:26:0x0091, B:27:0x0092, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:44:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C182118ha c182118ha) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c182118ha.A19 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c182118ha.A1H;
            c1ye.A02("messaging.communitymessaging.chatcaptain.chatcaptaincomposernux.ChatCaptainComposerNuxImplementation");
            try {
                try {
                    Boolean boolBZU = c182118ha.A1E.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180978fL.A00 != i || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c182118ha.A1B;
                        ThreadSummary threadSummary = c182118ha.A1G;
                        FbUserSession fbUserSession = c182118ha.A1D;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 2);
                        if (threadSummary != null) {
                            C271918d c271918d = new C271918d(67838);
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                            if (!fbUserSessionImpl.A04) {
                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                                C28051Cd c28051Cd = C1DM.A5F;
                                String str = fbUserSessionImpl.A02;
                                C4JC c4jcA06 = C1DM.A0b.A06(str);
                                C24750yX.A0C(c4jcA06);
                                if (fbSharedPreferences.Atr((C28051Cd) c4jcA06, 0) >= 3 || !((C182198hj) c271918d.get()).A00(fbUserSession, threadSummary, new UserKey(EnumC27841Bf.FACEBOOK, str))) {
                                    obj = C1Y5.A03;
                                } else {
                                    c182118ha.A18 = new ChatCaptainComposerNuxImplementation(context);
                                    obj = C1Y5.A02;
                                }
                                c182118ha.A19 = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c182118ha.A19 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c182118ha.A19 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074 A[Catch: Exception -> 0x0098, all -> 0x009e, TryCatch #1 {Exception -> 0x0098, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:26:0x0077, B:28:0x0081, B:29:0x008e, B:25:0x0074, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:33:0x0094, B:34:0x0097), top: B:49:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(C182118ha c182118ha) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c182118ha.A1A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c182118ha.A1H;
            c1ye.A02("messaging.wellbeing.enforcementfairness.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation");
            try {
                try {
                    Boolean boolBZU = c182118ha.A1E.BZU("com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.WellbeingEnforcementfairnessHintcardKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC182208hk.A00;
                        if (i2 != i || (bool = AbstractC182208hk.A01) == null) {
                            if (AbstractC182208hk.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.enforcementfairness.hintcard.WellbeingEnforcementfairnessHintcardKillSwitch");
                                try {
                                    try {
                                        AbstractC182208hk.A01 = true;
                                        AbstractC182208hk.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC182208hk.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c182118ha.A1D;
                        ThreadSummary threadSummary = c182118ha.A1G;
                        List list = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                        C4IH c4ih = (C4IH) C272118f.A01(67605);
                        if (((C5TT) c4ih.A00.A00.get()).A04("messenger_only_accounts_read_only_block") || threadSummary == null || !c4ih.A03(C5T5.A02(threadSummary))) {
                            obj = C1Y5.A03;
                        } else {
                            c182118ha.A0Q = new ReadOnlyFeatureLimitHintCardImplementation(c182118ha.A1B, fbUserSession, threadSummary, c182118ha.A1Q);
                            obj = C1Y5.A02;
                        }
                        c182118ha.A1A = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c182118ha.A1A = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c182118ha.A1A != C1Y5.A03;
    }

    public static boolean A0G(C182118ha c182118ha, C1YE c1ye, AtomicInteger atomicInteger) {
        int i;
        Boolean boolBZU = c182118ha.A1E.BZU("com.facebook.messaging.cutover.plugins.CutoverKillSwitch");
        return (boolBZU == null && (boolBZU = AbstractC182668ik.A00((i = C1Y5.A00))) == null) ? AbstractC182668ik.A01(c1ye, atomicInteger, i) : boolBZU.booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f3, code lost:
    
        if (java.lang.Boolean.valueOf(r2) != null) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0445 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x046c A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0481 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x049e A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04a7 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04b0 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04b8 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04c3 A[Catch: Exception -> 0x1074, all -> 0x1076, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0708 A[Catch: Exception -> 0x075f, all -> 0x0763, TryCatch #4 {Exception -> 0x075f, blocks: (B:312:0x066e, B:314:0x0674, B:322:0x068e, B:324:0x069b, B:326:0x069f, B:328:0x06a5, B:331:0x06ad, B:334:0x06c3, B:336:0x06c7, B:341:0x06d4, B:345:0x06dc, B:347:0x06f2, B:349:0x0702, B:351:0x0708, B:353:0x0719, B:365:0x0756, B:366:0x075a, B:355:0x0730, B:359:0x073b, B:361:0x0741, B:368:0x075e, B:315:0x0679, B:317:0x067f, B:319:0x0683, B:320:0x0688), top: B:751:0x066e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x085a A[Catch: Exception -> 0x1074, all -> 0x1076, TRY_ENTER, TryCatch #3 {Exception -> 0x1074, blocks: (B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068), top: B:753:0x00ac, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae A[Catch: all -> 0x108b, TRY_LEAVE, TryCatch #15 {all -> 0x108b, blocks: (B:3:0x0010, B:5:0x0015, B:41:0x00a5, B:38:0x009b, B:743:0x1082, B:744:0x1085, B:42:0x00a8, B:44:0x00ae, B:68:0x0156, B:731:0x105e, B:740:0x1077, B:71:0x0160, B:73:0x0164, B:107:0x01f1, B:104:0x01e7, B:108:0x01f4, B:110:0x01f8, B:729:0x1056, B:115:0x028a, B:117:0x028e, B:153:0x0329, B:150:0x031f, B:154:0x032c, B:156:0x0330, B:158:0x0393, B:161:0x039d, B:163:0x03a1, B:194:0x041c, B:191:0x0412, B:195:0x041f, B:197:0x0423, B:240:0x0519, B:243:0x0523, B:245:0x0527, B:301:0x060e, B:298:0x0604, B:302:0x0611, B:304:0x0615, B:306:0x0656, B:309:0x0660, B:311:0x0664, B:376:0x076e, B:373:0x0764, B:377:0x0771, B:379:0x0775, B:418:0x08a6, B:421:0x08b0, B:423:0x08b6, B:425:0x08e7, B:428:0x08f1, B:430:0x08f5, B:454:0x095d, B:451:0x0953, B:455:0x0960, B:457:0x0964, B:461:0x09dd, B:464:0x09e7, B:466:0x09eb, B:502:0x0a61, B:499:0x0a57, B:503:0x0a64, B:505:0x0a68, B:507:0x0a95, B:510:0x0a9f, B:512:0x0aa3, B:543:0x0b2d, B:540:0x0b23, B:544:0x0b30, B:546:0x0b34, B:572:0x0bd7, B:575:0x0be1, B:577:0x0be7, B:602:0x0d3b, B:605:0x0d45, B:607:0x0d49, B:630:0x0da3, B:627:0x0d99, B:631:0x0da6, B:633:0x0daa, B:642:0x0e52, B:645:0x0e5c, B:647:0x0e60, B:678:0x0f0f, B:675:0x0f02, B:679:0x0f12, B:681:0x0f16, B:726:0x104d, B:513:0x0aab, B:515:0x0ab1, B:517:0x0abf, B:520:0x0ac4, B:522:0x0acd, B:528:0x0ada, B:530:0x0ade, B:532:0x0ae2, B:534:0x0af8, B:535:0x0b1b, B:524:0x0ad3, B:537:0x0b1f, B:538:0x0b21, B:312:0x066e, B:314:0x0674, B:322:0x068e, B:324:0x069b, B:326:0x069f, B:328:0x06a5, B:331:0x06ad, B:334:0x06c3, B:336:0x06c7, B:341:0x06d4, B:345:0x06dc, B:347:0x06f2, B:349:0x0702, B:351:0x0708, B:353:0x0719, B:365:0x0756, B:366:0x075a, B:355:0x0730, B:359:0x073b, B:361:0x0741, B:368:0x075e, B:315:0x0679, B:317:0x067f, B:319:0x0683, B:320:0x0688, B:370:0x0760, B:371:0x0762, B:74:0x016e, B:76:0x0174, B:84:0x018f, B:86:0x0193, B:88:0x019b, B:90:0x01a1, B:92:0x01a9, B:94:0x01ad, B:96:0x01b5, B:98:0x01bd, B:99:0x01df, B:77:0x0179, B:79:0x0181, B:80:0x0186, B:101:0x01e3, B:102:0x01e5, B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:738:0x1075, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068, B:648:0x0e68, B:650:0x0e70, B:655:0x0e83, B:657:0x0e87, B:659:0x0e8f, B:661:0x0e95, B:663:0x0e9b, B:665:0x0ea1, B:667:0x0eb0, B:669:0x0ebf, B:670:0x0efa, B:672:0x0efe, B:673:0x0f00, B:246:0x0531, B:248:0x0537, B:256:0x0551, B:258:0x055c, B:260:0x0562, B:263:0x056a, B:266:0x0580, B:268:0x0584, B:273:0x0591, B:277:0x0599, B:279:0x05af, B:282:0x05c3, B:286:0x05d1, B:288:0x05d7, B:290:0x05e8, B:291:0x05fa, B:293:0x05fe, B:249:0x053c, B:251:0x0542, B:253:0x0546, B:254:0x054b, B:295:0x0600, B:296:0x0602, B:164:0x03ab, B:166:0x03b1, B:174:0x03cb, B:176:0x03d3, B:178:0x03d7, B:179:0x03df, B:181:0x03e9, B:185:0x0406, B:186:0x040a, B:167:0x03b6, B:169:0x03bc, B:171:0x03c0, B:172:0x03c5, B:188:0x040e, B:189:0x0410, B:431:0x08ff, B:433:0x0905, B:443:0x0922, B:445:0x0930, B:446:0x094b, B:434:0x090a, B:436:0x0910, B:438:0x0914, B:439:0x0919, B:448:0x094f, B:449:0x0951, B:467:0x09f5, B:469:0x09fb, B:477:0x0a15, B:483:0x0a25, B:484:0x0a29, B:487:0x0a31, B:488:0x0a35, B:490:0x0a3b, B:493:0x0a4b, B:494:0x0a4f, B:470:0x0a00, B:472:0x0a06, B:474:0x0a0a, B:475:0x0a0f, B:496:0x0a53, B:497:0x0a55, B:608:0x0d51, B:610:0x0d59, B:612:0x0d5f, B:614:0x0d63, B:616:0x0d69, B:618:0x0d75, B:621:0x0d8d, B:622:0x0d91, B:624:0x0d95, B:625:0x0d97, B:6:0x001f, B:8:0x0025, B:22:0x005a, B:24:0x005e, B:26:0x0066, B:28:0x008a, B:27:0x0088, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:20:0x0052, B:17:0x003f, B:19:0x004f, B:32:0x0090, B:33:0x0093, B:35:0x0095, B:36:0x0099, B:118:0x0298, B:120:0x029e, B:128:0x02b8, B:131:0x02d6, B:133:0x02da, B:135:0x02e4, B:141:0x02f7, B:144:0x0313, B:145:0x0317, B:136:0x02e9, B:138:0x02ed, B:121:0x02a3, B:123:0x02a9, B:125:0x02ad, B:126:0x02b2, B:147:0x031b, B:148:0x031d), top: B:768:0x0010, inners: #0, #1, #2, #7, #10, #12, #21, #22, #24, #26, #27, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0e81  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0160 A[Catch: all -> 0x108b, TryCatch #15 {all -> 0x108b, blocks: (B:3:0x0010, B:5:0x0015, B:41:0x00a5, B:38:0x009b, B:743:0x1082, B:744:0x1085, B:42:0x00a8, B:44:0x00ae, B:68:0x0156, B:731:0x105e, B:740:0x1077, B:71:0x0160, B:73:0x0164, B:107:0x01f1, B:104:0x01e7, B:108:0x01f4, B:110:0x01f8, B:729:0x1056, B:115:0x028a, B:117:0x028e, B:153:0x0329, B:150:0x031f, B:154:0x032c, B:156:0x0330, B:158:0x0393, B:161:0x039d, B:163:0x03a1, B:194:0x041c, B:191:0x0412, B:195:0x041f, B:197:0x0423, B:240:0x0519, B:243:0x0523, B:245:0x0527, B:301:0x060e, B:298:0x0604, B:302:0x0611, B:304:0x0615, B:306:0x0656, B:309:0x0660, B:311:0x0664, B:376:0x076e, B:373:0x0764, B:377:0x0771, B:379:0x0775, B:418:0x08a6, B:421:0x08b0, B:423:0x08b6, B:425:0x08e7, B:428:0x08f1, B:430:0x08f5, B:454:0x095d, B:451:0x0953, B:455:0x0960, B:457:0x0964, B:461:0x09dd, B:464:0x09e7, B:466:0x09eb, B:502:0x0a61, B:499:0x0a57, B:503:0x0a64, B:505:0x0a68, B:507:0x0a95, B:510:0x0a9f, B:512:0x0aa3, B:543:0x0b2d, B:540:0x0b23, B:544:0x0b30, B:546:0x0b34, B:572:0x0bd7, B:575:0x0be1, B:577:0x0be7, B:602:0x0d3b, B:605:0x0d45, B:607:0x0d49, B:630:0x0da3, B:627:0x0d99, B:631:0x0da6, B:633:0x0daa, B:642:0x0e52, B:645:0x0e5c, B:647:0x0e60, B:678:0x0f0f, B:675:0x0f02, B:679:0x0f12, B:681:0x0f16, B:726:0x104d, B:513:0x0aab, B:515:0x0ab1, B:517:0x0abf, B:520:0x0ac4, B:522:0x0acd, B:528:0x0ada, B:530:0x0ade, B:532:0x0ae2, B:534:0x0af8, B:535:0x0b1b, B:524:0x0ad3, B:537:0x0b1f, B:538:0x0b21, B:312:0x066e, B:314:0x0674, B:322:0x068e, B:324:0x069b, B:326:0x069f, B:328:0x06a5, B:331:0x06ad, B:334:0x06c3, B:336:0x06c7, B:341:0x06d4, B:345:0x06dc, B:347:0x06f2, B:349:0x0702, B:351:0x0708, B:353:0x0719, B:365:0x0756, B:366:0x075a, B:355:0x0730, B:359:0x073b, B:361:0x0741, B:368:0x075e, B:315:0x0679, B:317:0x067f, B:319:0x0683, B:320:0x0688, B:370:0x0760, B:371:0x0762, B:74:0x016e, B:76:0x0174, B:84:0x018f, B:86:0x0193, B:88:0x019b, B:90:0x01a1, B:92:0x01a9, B:94:0x01ad, B:96:0x01b5, B:98:0x01bd, B:99:0x01df, B:77:0x0179, B:79:0x0181, B:80:0x0186, B:101:0x01e3, B:102:0x01e5, B:45:0x00b6, B:47:0x00bf, B:49:0x00c3, B:53:0x00d2, B:55:0x00e3, B:58:0x00f0, B:60:0x00f7, B:62:0x00fb, B:63:0x0106, B:66:0x0115, B:67:0x013d, B:736:0x1073, B:738:0x1075, B:111:0x0200, B:113:0x0220, B:114:0x0260, B:157:0x0338, B:198:0x042b, B:200:0x0433, B:202:0x043d, B:203:0x0441, B:205:0x0445, B:206:0x0449, B:208:0x046c, B:209:0x0473, B:217:0x0496, B:219:0x049e, B:222:0x04a7, B:225:0x04b0, B:226:0x04b4, B:228:0x04b8, B:231:0x04c3, B:233:0x04cc, B:236:0x04ee, B:239:0x04fc, B:210:0x0481, B:305:0x061d, B:380:0x077d, B:382:0x078d, B:385:0x0798, B:387:0x07a9, B:389:0x07bb, B:390:0x07c1, B:392:0x07c7, B:393:0x07c9, B:395:0x07cf, B:396:0x07d1, B:398:0x080c, B:399:0x080e, B:407:0x0821, B:408:0x083a, B:411:0x085a, B:413:0x0867, B:414:0x0871, B:415:0x0892, B:424:0x08be, B:458:0x096c, B:460:0x09a9, B:735:0x106d, B:506:0x0a70, B:547:0x0b3c, B:549:0x0b4b, B:556:0x0b5b, B:570:0x0bb8, B:559:0x0b66, B:561:0x0b73, B:563:0x0b77, B:565:0x0b81, B:567:0x0b87, B:568:0x0b8d, B:571:0x0bd2, B:569:0x0b92, B:551:0x0b51, B:553:0x0b55, B:555:0x0b59, B:578:0x0bef, B:581:0x0c1b, B:583:0x0c53, B:584:0x0c74, B:592:0x0cd0, B:594:0x0cdd, B:596:0x0ce3, B:600:0x0d0f, B:601:0x0d1c, B:599:0x0cfa, B:587:0x0c8b, B:589:0x0c9d, B:590:0x0cbf, B:634:0x0db2, B:637:0x0dcc, B:639:0x0df3, B:640:0x0e01, B:641:0x0e1f, B:682:0x0f1e, B:684:0x0f24, B:686:0x0f28, B:687:0x0f39, B:689:0x0f41, B:691:0x0f45, B:693:0x0f49, B:695:0x0f57, B:697:0x0f5b, B:698:0x0f5f, B:700:0x0f65, B:702:0x0f70, B:704:0x0f74, B:706:0x0f78, B:711:0x0f87, B:713:0x0fd0, B:714:0x0fd4, B:716:0x0fdf, B:717:0x0fe3, B:719:0x1002, B:721:0x1008, B:722:0x100a, B:723:0x1046, B:734:0x1068, B:648:0x0e68, B:650:0x0e70, B:655:0x0e83, B:657:0x0e87, B:659:0x0e8f, B:661:0x0e95, B:663:0x0e9b, B:665:0x0ea1, B:667:0x0eb0, B:669:0x0ebf, B:670:0x0efa, B:672:0x0efe, B:673:0x0f00, B:246:0x0531, B:248:0x0537, B:256:0x0551, B:258:0x055c, B:260:0x0562, B:263:0x056a, B:266:0x0580, B:268:0x0584, B:273:0x0591, B:277:0x0599, B:279:0x05af, B:282:0x05c3, B:286:0x05d1, B:288:0x05d7, B:290:0x05e8, B:291:0x05fa, B:293:0x05fe, B:249:0x053c, B:251:0x0542, B:253:0x0546, B:254:0x054b, B:295:0x0600, B:296:0x0602, B:164:0x03ab, B:166:0x03b1, B:174:0x03cb, B:176:0x03d3, B:178:0x03d7, B:179:0x03df, B:181:0x03e9, B:185:0x0406, B:186:0x040a, B:167:0x03b6, B:169:0x03bc, B:171:0x03c0, B:172:0x03c5, B:188:0x040e, B:189:0x0410, B:431:0x08ff, B:433:0x0905, B:443:0x0922, B:445:0x0930, B:446:0x094b, B:434:0x090a, B:436:0x0910, B:438:0x0914, B:439:0x0919, B:448:0x094f, B:449:0x0951, B:467:0x09f5, B:469:0x09fb, B:477:0x0a15, B:483:0x0a25, B:484:0x0a29, B:487:0x0a31, B:488:0x0a35, B:490:0x0a3b, B:493:0x0a4b, B:494:0x0a4f, B:470:0x0a00, B:472:0x0a06, B:474:0x0a0a, B:475:0x0a0f, B:496:0x0a53, B:497:0x0a55, B:608:0x0d51, B:610:0x0d59, B:612:0x0d5f, B:614:0x0d63, B:616:0x0d69, B:618:0x0d75, B:621:0x0d8d, B:622:0x0d91, B:624:0x0d95, B:625:0x0d97, B:6:0x001f, B:8:0x0025, B:22:0x005a, B:24:0x005e, B:26:0x0066, B:28:0x008a, B:27:0x0088, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:20:0x0052, B:17:0x003f, B:19:0x004f, B:32:0x0090, B:33:0x0093, B:35:0x0095, B:36:0x0099, B:118:0x0298, B:120:0x029e, B:128:0x02b8, B:131:0x02d6, B:133:0x02da, B:135:0x02e4, B:141:0x02f7, B:144:0x0313, B:145:0x0317, B:136:0x02e9, B:138:0x02ed, B:121:0x02a3, B:123:0x02a9, B:125:0x02ad, B:126:0x02b2, B:147:0x031b, B:148:0x031d), top: B:768:0x0010, inners: #0, #1, #2, #7, #10, #12, #21, #22, #24, #26, #27, #29 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C182218hm A0H() {
        long j;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ThreadSummary threadSummary;
        int i;
        Object obj2;
        Object obj3;
        SecretString secretString;
        String str;
        C182218hm c182218hm;
        long j2;
        ImmutableList immutableList;
        Object next;
        ParticipantInfo participantInfo;
        ThreadKey threadKey;
        Object obj4;
        Capabilities capabilities;
        ParticipantInfo participantInfoA00;
        String str2;
        CharSequence charSequenceA00;
        Object obj5;
        ThreadKey threadKey2;
        Context context;
        String string;
        String strA0t;
        View.OnClickListener a7j;
        ThreadViewParams threadViewParams;
        EnumC28021Bz enumC28021BzBJI;
        C23910BQn c23910BQn;
        Object obj6;
        EnumC28021Bz enumC28021BzBJI2;
        boolean zA00;
        Boolean bool2;
        Object obj7;
        boolean zA002;
        Boolean bool3;
        Object obj8;
        String string2;
        int i2;
        String str3;
        String str4;
        String str5;
        boolean zA003;
        Boolean bool4;
        Object obj9;
        boolean z;
        boolean z2;
        ThreadParticipant threadParticipantA01;
        ThreadKey threadKey3;
        boolean zA004;
        Boolean bool5;
        Object obj10;
        boolean z3;
        boolean z4;
        ThreadParticipant threadParticipantA012;
        ThreadKey threadKey4;
        Object objA01;
        Long lValueOf;
        Long lA0j;
        boolean zA005;
        Boolean bool6;
        Object obj11;
        C33901cz c33901cz;
        boolean zA006;
        Boolean bool7;
        Object obj12;
        boolean zBooleanValue2;
        Boolean bool8;
        boolean zBooleanValue3;
        Object obj13;
        ThreadSummary threadSummary2;
        Capabilities capabilities2;
        boolean z5;
        Context context2;
        String string3;
        boolean zA0F;
        String str6;
        Capabilities capabilities3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A1H;
        c1ye.A05("messaging.threadview.hintcard.HintCardInterfaceSpec", "getHintCard");
        try {
            if (this.A0o != null) {
                obj2 = this.A0o;
                obj3 = C1Y5.A03;
                if (obj2 == obj3) {
                }
                return c182218hm;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.groups.groupchatupgradedtocommunity.groupchatpausedandupgradedtocommunityhintcard.GroupChatPausedAndUpgradedToCommunityHintCardImplementation");
                try {
                    Boolean boolA0D = A0D(this, "com.facebook.messaging.groups.plugins.groupchatupgradedtocommunity.GroupsGroupchatupgradedtocommunityKillSwitch");
                    if (boolA0D != null) {
                        zBooleanValue = boolA0D.booleanValue();
                    } else {
                        int i3 = C1Y5.A00;
                        int i4 = AbstractC182138hc.A00;
                        if (i4 != i3 || (bool = AbstractC182138hc.A01) == null) {
                            if (AbstractC182138hc.A01 == null || i4 != i3) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.groups.groupchatupgradedtocommunity.GroupsGroupchatupgradedtocommunityKillSwitch");
                                try {
                                    try {
                                        AbstractC182138hc.A01 = true;
                                        AbstractC182138hc.A00 = i3;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC182138hc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue && (threadSummary = this.A1G) != null && threadSummary.BJ7() == C2MT.A05) {
                        Context context3 = this.A1B;
                        MigColorScheme migColorScheme = this.A1N;
                        FbUserSession fbUserSession = this.A1D;
                        C135196Vp c135196Vp = this.A1L;
                        AbstractC93764aE.A0k(1, context3, migColorScheme, fbUserSession);
                        GroupChatPausedAndUpgradedToCommunityHintCardImplementation groupChatPausedAndUpgradedToCommunityHintCardImplementation = new GroupChatPausedAndUpgradedToCommunityHintCardImplementation();
                        groupChatPausedAndUpgradedToCommunityHintCardImplementation.A00 = context3;
                        groupChatPausedAndUpgradedToCommunityHintCardImplementation.A02 = threadSummary;
                        groupChatPausedAndUpgradedToCommunityHintCardImplementation.A04 = migColorScheme;
                        groupChatPausedAndUpgradedToCommunityHintCardImplementation.A01 = fbUserSession;
                        groupChatPausedAndUpgradedToCommunityHintCardImplementation.A03 = c135196Vp;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0E = groupChatPausedAndUpgradedToCommunityHintCardImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0o = obj;
                    C18P.A17(c1ye);
                    obj2 = this.A0o;
                    obj3 = C1Y5.A03;
                    try {
                        try {
                            try {
                                if (obj2 == obj3) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.groups.groupchatupgradedtocommunity.groupchatpausedandupgradedtocommunityhintcard.GroupChatPausedAndUpgradedToCommunityHintCardImplementation", "getHintCard");
                                    GroupChatPausedAndUpgradedToCommunityHintCardImplementation groupChatPausedAndUpgradedToCommunityHintCardImplementation2 = this.A0E;
                                    ThreadSummary threadSummary3 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A02;
                                    if (threadSummary3 == null || (capabilities3 = threadSummary3.A13) == null) {
                                        z5 = false;
                                        context2 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A00;
                                        C24750yX.A0G(context2, 1);
                                        String strA0t2 = C18N.A0t(context2, z5 ? 2132023285 : 2132023286);
                                        string3 = null;
                                        if (!z5 && (str6 = AbstractC198839aU.A00) != null) {
                                            string3 = context2.getString(2132023287, str6);
                                        }
                                        C23910BQn c23910BQnA06 = A06(new A7e(groupChatPausedAndUpgradedToCommunityHintCardImplementation2, z5), strA0t2, null, true, !z5);
                                        if (!z5 && threadSummary3 != null) {
                                            FbUserSession fbUserSession2 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A01;
                                            C135196Vp c135196Vp2 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A03;
                                            C24750yX.A0G(fbUserSession2, 2);
                                            ((C52742Wq) AbstractC93734aB.A0L(fbUserSession2, 65699).get()).A00(new C22442Alh(3, context2, new C8sM(c135196Vp2, 5), fbUserSession2), threadSummary3.A0i.A04);
                                        }
                                        c182218hm = new C182218hm(null, null, null, c23910BQnA06, null, string3, null, C0RG.A08, null, 0.0f, 0.0f, 1048552, false, false, false);
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        z5 = true;
                                        if (capabilities3.A00(249)) {
                                            C272118f.A01(82554);
                                            if (C18N.A1X(C1CO.A0A(groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A01), 36324179100718455L)) {
                                            }
                                            context2 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A00;
                                            C24750yX.A0G(context2, 1);
                                            String strA0t22 = C18N.A0t(context2, z5 ? 2132023285 : 2132023286);
                                            string3 = null;
                                            if (!z5) {
                                                string3 = context2.getString(2132023287, str6);
                                            }
                                            C23910BQn c23910BQnA062 = A06(new A7e(groupChatPausedAndUpgradedToCommunityHintCardImplementation2, z5), strA0t22, null, true, !z5);
                                            if (!z5) {
                                                FbUserSession fbUserSession22 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A01;
                                                C135196Vp c135196Vp22 = groupChatPausedAndUpgradedToCommunityHintCardImplementation2.A03;
                                                C24750yX.A0G(fbUserSession22, 2);
                                                ((C52742Wq) AbstractC93734aB.A0L(fbUserSession22, 65699).get()).A00(new C22442Alh(3, context2, new C8sM(c135196Vp22, 5), fbUserSession22), threadSummary3.A0i.A04);
                                            }
                                            c182218hm = new C182218hm(null, null, null, c23910BQnA062, null, string3, null, C0RG.A08, null, 0.0f, 0.0f, 1048552, false, false, false);
                                        }
                                    }
                                } else {
                                    if (this.A0i == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A02("messaging.communitymessaging.pausechat.pausedgroupthreadhintcard.PausedGroupThreadHintCardImplementation");
                                        try {
                                            try {
                                                Boolean boolA0D2 = A0D(this, "com.facebook.messaging.communitymessaging.plugins.pausechat.CommunitymessagingPausechatKillSwitch");
                                                if (boolA0D2 != null) {
                                                    zBooleanValue3 = boolA0D2.booleanValue();
                                                } else {
                                                    int i5 = C1Y5.A00;
                                                    Boolean boolA00 = AbstractC182148hd.A00(i5);
                                                    zBooleanValue3 = boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicIntegerA15, i5);
                                                }
                                                if (!zBooleanValue3 || (threadSummary2 = this.A1G) == null || (!(ThreadKey.A0a(threadSummary2.A0i) || C2TH.A04(threadSummary2)) || ((threadSummary2.Adv() != C2MO.A07 && ((capabilities2 = threadSummary2.A13) == null || !capabilities2.A00(202))) || threadSummary2.BJ7() != C2MT.A04))) {
                                                    obj13 = obj3;
                                                } else {
                                                    Context context4 = this.A1B;
                                                    FbUserSession fbUserSession3 = this.A1D;
                                                    C18O.A1L(context4, 1, fbUserSession3);
                                                    PausedGroupThreadHintCardImplementation pausedGroupThreadHintCardImplementation = new PausedGroupThreadHintCardImplementation();
                                                    pausedGroupThreadHintCardImplementation.A00 = context4;
                                                    pausedGroupThreadHintCardImplementation.A03 = threadSummary2;
                                                    pausedGroupThreadHintCardImplementation.A01 = fbUserSession3;
                                                    pausedGroupThreadHintCardImplementation.A02 = C273318u.A00(67832);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A08 = pausedGroupThreadHintCardImplementation;
                                                    obj13 = C1Y5.A02;
                                                }
                                                this.A0i = obj13;
                                                C18P.A17(c1ye);
                                            } catch (Exception e2) {
                                                this.A0i = obj3;
                                                throw e2;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (this.A0i != obj3) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.pausechat.pausedgroupthreadhintcard.PausedGroupThreadHintCardImplementation", "getHintCard");
                                        PausedGroupThreadHintCardImplementation pausedGroupThreadHintCardImplementation2 = this.A08;
                                        C182188hi c182188hi = (C182188hi) C273418w.A0D(pausedGroupThreadHintCardImplementation2.A02);
                                        FbUserSession fbUserSession4 = pausedGroupThreadHintCardImplementation2.A01;
                                        Context context5 = pausedGroupThreadHintCardImplementation2.A00;
                                        ThreadSummary threadSummary4 = pausedGroupThreadHintCardImplementation2.A03;
                                        boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession4, context5);
                                        boolean zA007 = C182188hi.A00(c182188hi.A01(fbUserSession4, threadSummary4));
                                        Context context6 = pausedGroupThreadHintCardImplementation2.A00;
                                        c182218hm = zA007 ? new C182218hm(null, null, null, new C23910BQn(C8r4.A00(pausedGroupThreadHintCardImplementation2, 9), EnumC94054aj.A02, C18N.A0t(context6, 2132030121), null, true, true), null, context6.getString(2132030123), context6.getString(2132030122), null, null, 0.0f, 0.0f, 1048536, true, zA1X, zA1X) : new C182218hm(null, null, null, null, null, context6.getString(2132030127), context6.getString(2132030126), null, null, 0.0f, 0.0f, 1048536, true, zA1X, zA1X);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        if (this.A0Z == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A02("messaging.business.agent.biim.hintcard.AiAgentComposerBlockHintCardImplementation");
                                            try {
                                                try {
                                                    Boolean boolA0D3 = A0D(this, "com.facebook.messaging.business.agent.plugins.biim.BusinessAgentBiimKillSwitch");
                                                    if (boolA0D3 != null) {
                                                        zA006 = boolA0D3.booleanValue();
                                                    } else {
                                                        int i6 = C1Y5.A00;
                                                        zA006 = (AbstractC182158he.A00 != i6 || (bool7 = AbstractC182158he.A01) == null) ? AbstractC182158he.A00(c1ye, atomicIntegerA15, i6) : bool7.booleanValue();
                                                    }
                                                    if (zA006) {
                                                        C60U c60u = this.A1J;
                                                        C24750yX.A0G(this.A1D, 1);
                                                        C272118f.A01(67830);
                                                        if (C18N.A1X(C1CO.A08(), 36322207709809327L) && c60u != null) {
                                                            C33901cz c33901cz2 = c60u.A06;
                                                            if (c33901cz2 == null || (bool8 = (Boolean) c33901cz2.A02("BUSINESS_AI_BOT_THREAD_HANDLED", null)) == null) {
                                                                ThreadSummary threadSummary5 = c60u.A03;
                                                                if (threadSummary5 != null) {
                                                                    zBooleanValue2 = threadSummary5.A2I;
                                                                }
                                                            } else {
                                                                zBooleanValue2 = bool8.booleanValue();
                                                            }
                                                            if (zBooleanValue2) {
                                                                Context context7 = this.A1B;
                                                                MigColorScheme migColorScheme2 = this.A1N;
                                                                C0X0 c0x0 = this.A1C;
                                                                AbstractC165637oT.A11(1, context7, migColorScheme2, c0x0);
                                                                AiAgentComposerBlockHintCardImplementation aiAgentComposerBlockHintCardImplementation = new AiAgentComposerBlockHintCardImplementation();
                                                                aiAgentComposerBlockHintCardImplementation.A00 = context7;
                                                                aiAgentComposerBlockHintCardImplementation.A03 = migColorScheme2;
                                                                aiAgentComposerBlockHintCardImplementation.A02 = c60u;
                                                                aiAgentComposerBlockHintCardImplementation.A01 = c0x0;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                this.A00 = aiAgentComposerBlockHintCardImplementation;
                                                                obj12 = C1Y5.A02;
                                                            }
                                                            this.A0Z = obj12;
                                                            C18P.A17(c1ye);
                                                        }
                                                    }
                                                    obj12 = obj3;
                                                    this.A0Z = obj12;
                                                    C18P.A17(c1ye);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                this.A0Z = obj3;
                                                throw e3;
                                            }
                                        }
                                        if (this.A0Z != obj3) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.agent.biim.hintcard.AiAgentComposerBlockHintCardImplementation", "getHintCard");
                                            AiAgentComposerBlockHintCardImplementation aiAgentComposerBlockHintCardImplementation2 = this.A00;
                                            Context context8 = aiAgentComposerBlockHintCardImplementation2.A00;
                                            String strA0t3 = C18N.A0t(context8, 2132023555);
                                            String strA0t4 = C18N.A0t(context8, 2132023553);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                            spannableStringBuilder.append((CharSequence) strA0t3);
                                            spannableStringBuilder.append((CharSequence) "\n");
                                            EFW efwA0p = AbstractC165627oS.A0p();
                                            int length = spannableStringBuilder.length();
                                            spannableStringBuilder.append((CharSequence) strA0t4);
                                            spannableStringBuilder.setSpan(efwA0p.A01(context8, new ViewOnClickListenerC27912DEl(aiAgentComposerBlockHintCardImplementation2, 1), aiAgentComposerBlockHintCardImplementation2.A03, C0RG.A00), length, spannableStringBuilder.length(), 33);
                                            c182218hm = new C182218hm(null, null, null, null, null, spannableStringBuilder, null, C0RG.A0D, null, 0.0f, 0.0f, 1048558, false, false, false);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (this.A0h == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A02("messaging.communitymessaging.participation.participationcomposer.ParticipationComposerImplementation");
                                                try {
                                                    try {
                                                        Boolean boolA0D4 = A0D(this, "com.facebook.messaging.communitymessaging.plugins.participation.CommunitymessagingParticipationKillSwitch");
                                                        if (boolA0D4 != null) {
                                                            zA005 = boolA0D4.booleanValue();
                                                        } else {
                                                            int i7 = C1Y5.A00;
                                                            zA005 = (AbstractC141446ja.A00 != i7 || (bool6 = AbstractC141446ja.A01) == null) ? AbstractC141446ja.A00(c1ye, atomicIntegerA15, i7) : bool6.booleanValue();
                                                        }
                                                        if (zA005) {
                                                            Context context9 = this.A1B;
                                                            ThreadSummary threadSummary6 = this.A1G;
                                                            C60Y c60y = this.A1I;
                                                            Integer numA00 = AbstractC182178hg.A00((c60y == null || (c33901cz = c60y.A05) == null) ? null : (Integer) c33901cz.A02("groupParticipationStatus", null));
                                                            ParticipationComposerImplementation.A04 = numA00;
                                                            if (numA00 != C0RG.A00) {
                                                                C0X0 c0x02 = this.A1C;
                                                                FbUserSession fbUserSession5 = this.A1D;
                                                                AbstractC93764aE.A0k(1, context9, c0x02, fbUserSession5);
                                                                ParticipationComposerImplementation participationComposerImplementation = new ParticipationComposerImplementation();
                                                                participationComposerImplementation.A00 = context9;
                                                                participationComposerImplementation.A03 = threadSummary6;
                                                                participationComposerImplementation.A01 = c0x02;
                                                                participationComposerImplementation.A02 = fbUserSession5;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                this.A07 = participationComposerImplementation;
                                                                obj11 = C1Y5.A02;
                                                            }
                                                            this.A0h = obj11;
                                                            C18P.A17(c1ye);
                                                        }
                                                        obj11 = obj3;
                                                        this.A0h = obj11;
                                                        C18P.A17(c1ye);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e4) {
                                                    this.A0h = obj3;
                                                    throw e4;
                                                }
                                            }
                                            if (this.A0h != obj3) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.participation.participationcomposer.ParticipationComposerImplementation", "getHintCard");
                                                ParticipationComposerImplementation participationComposerImplementation2 = this.A07;
                                                ThreadSummary threadSummary7 = participationComposerImplementation2.A03;
                                                if (threadSummary7 != null) {
                                                    lValueOf = Long.valueOf(threadSummary7.A06);
                                                    ThreadKey threadKey5 = threadSummary7.A0g;
                                                    if (threadKey5 != null) {
                                                        lA0j = AbstractC165617oR.A0j(threadKey5);
                                                    }
                                                    ThreadKey threadKey6 = threadSummary7.A0i;
                                                    Long lA0j2 = threadKey6 == null ? AbstractC165617oR.A0j(threadKey6) : null;
                                                    C273418w c273418wA00 = C273318u.A00(131714);
                                                    FbUserSession fbUserSession6 = participationComposerImplementation2.A02;
                                                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession6, 65699);
                                                    C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession6, 67855);
                                                    C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                                                    Integer num = ParticipationComposerImplementation.A04;
                                                    Integer num2 = C0RG.A01;
                                                    Context context10 = participationComposerImplementation2.A00;
                                                    String string4 = num == num2 ? context10.getString(2132035325) : context10.getString(2132035322);
                                                    C24750yX.A0F(string4);
                                                    C23910BQn c23910BQnA063 = A06(new A80(c273418wA00, c273418wA02, c273418wA022, c22724AqUA0a, participationComposerImplementation2, lA0j2, lValueOf, lA0j), string4, null, true, C18O.A1W(ParticipationComposerImplementation.A04, num2));
                                                    String string5 = lA0j != null ? lA0j.toString() : null;
                                                    String string6 = lValueOf != null ? lValueOf.toString() : null;
                                                    String string7 = lA0j2 != null ? lA0j2.toString() : null;
                                                    Integer num3 = ParticipationComposerImplementation.A04;
                                                    c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, string5, string6, string7, null, null, num3 == num2 ? AbstractC22351AkC.A00(185) : "pending_review_bottom_sheet", num3 == num2 ? AbstractC22351AkC.A00(714) : "pending_review_bottom_sheet_rendered", null, null, null));
                                                    c182218hm = new C182218hm(null, C29T.A0E, null, c23910BQnA063, null, context10.getString(ParticipationComposerImplementation.A04 == num2 ? 2132035327 : 2132035323), context10.getString(ParticipationComposerImplementation.A04 == num2 ? 2132035324 : 2132035321), C0RG.A0C, null, 0.0f, 0.0f, 1048392, true, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    lValueOf = null;
                                                }
                                                lA0j = null;
                                                if (threadSummary7 != null) {
                                                    ThreadKey threadKey62 = threadSummary7.A0i;
                                                    if (threadKey62 == null) {
                                                    }
                                                    C273418w c273418wA002 = C273318u.A00(131714);
                                                    FbUserSession fbUserSession62 = participationComposerImplementation2.A02;
                                                    C273418w c273418wA023 = AbstractC29061Hl.A02(fbUserSession62, 65699);
                                                    C273418w c273418wA0222 = AbstractC29061Hl.A02(fbUserSession62, 67855);
                                                    C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                                                    Integer num4 = ParticipationComposerImplementation.A04;
                                                    Integer num22 = C0RG.A01;
                                                    Context context102 = participationComposerImplementation2.A00;
                                                    if (num4 == num22) {
                                                    }
                                                    C24750yX.A0F(string4);
                                                    C23910BQn c23910BQnA0632 = A06(new A80(c273418wA002, c273418wA023, c273418wA0222, c22724AqUA0a2, participationComposerImplementation2, lA0j2, lValueOf, lA0j), string4, null, true, C18O.A1W(ParticipationComposerImplementation.A04, num22));
                                                    if (lA0j != null) {
                                                    }
                                                    if (lValueOf != null) {
                                                    }
                                                    if (lA0j2 != null) {
                                                    }
                                                    Integer num32 = ParticipationComposerImplementation.A04;
                                                    c22724AqUA0a2.A02(new CommunityMessagingLoggerModel(null, null, string5, string6, string7, null, null, num32 == num22 ? AbstractC22351AkC.A00(185) : "pending_review_bottom_sheet", num32 == num22 ? AbstractC22351AkC.A00(714) : "pending_review_bottom_sheet_rendered", null, null, null));
                                                    c182218hm = new C182218hm(null, C29T.A0E, null, c23910BQnA0632, null, context102.getString(ParticipationComposerImplementation.A04 == num22 ? 2132035327 : 2132035323), context102.getString(ParticipationComposerImplementation.A04 == num22 ? 2132035324 : 2132035321), C0RG.A0C, null, 0.0f, 0.0f, 1048392, true, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                                C273418w c273418wA0022 = C273318u.A00(131714);
                                                FbUserSession fbUserSession622 = participationComposerImplementation2.A02;
                                                C273418w c273418wA0232 = AbstractC29061Hl.A02(fbUserSession622, 65699);
                                                C273418w c273418wA02222 = AbstractC29061Hl.A02(fbUserSession622, 67855);
                                                C22724AqU c22724AqUA0a22 = AbstractC165627oS.A0a();
                                                Integer num42 = ParticipationComposerImplementation.A04;
                                                Integer num222 = C0RG.A01;
                                                Context context1022 = participationComposerImplementation2.A00;
                                                if (num42 == num222) {
                                                }
                                                C24750yX.A0F(string4);
                                                C23910BQn c23910BQnA06322 = A06(new A80(c273418wA0022, c273418wA0232, c273418wA02222, c22724AqUA0a22, participationComposerImplementation2, lA0j2, lValueOf, lA0j), string4, null, true, C18O.A1W(ParticipationComposerImplementation.A04, num222));
                                                if (lA0j != null) {
                                                }
                                                if (lValueOf != null) {
                                                }
                                                if (lA0j2 != null) {
                                                }
                                                Integer num322 = ParticipationComposerImplementation.A04;
                                                c22724AqUA0a22.A02(new CommunityMessagingLoggerModel(null, null, string5, string6, string7, null, null, num322 == num222 ? AbstractC22351AkC.A00(185) : "pending_review_bottom_sheet", num322 == num222 ? AbstractC22351AkC.A00(714) : "pending_review_bottom_sheet_rendered", null, null, null));
                                                c182218hm = new C182218hm(null, C29T.A0E, null, c23910BQnA06322, null, context1022.getString(ParticipationComposerImplementation.A04 == num222 ? 2132035327 : 2132035323), context1022.getString(ParticipationComposerImplementation.A04 == num222 ? 2132035324 : 2132035321), C0RG.A0C, null, 0.0f, 0.0f, 1048392, true, false, false);
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } else {
                                                if (this.A0d == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A02("messaging.channels.pause.adminpausedchannelhintcard.AdminPausedChannelHintCardImplementation");
                                                    try {
                                                        try {
                                                            Boolean boolA0D5 = A0D(this, "com.facebook.messaging.channels.plugins.pause.ChannelsPauseKillSwitch");
                                                            if (boolA0D5 != null) {
                                                                zA004 = boolA0D5.booleanValue();
                                                            } else {
                                                                int i8 = C1Y5.A00;
                                                                zA004 = (C2Ua.A00 != i8 || (bool5 = C2Ua.A01) == null) ? C2Ua.A00(c1ye, atomicIntegerA15, i8) : bool5.booleanValue();
                                                            }
                                                            if (zA004) {
                                                                Context context11 = this.A1B;
                                                                ThreadSummary threadSummary8 = this.A1G;
                                                                FbUserSession fbUserSession7 = this.A1D;
                                                                AbstractC93754aD.A1K(context11, fbUserSession7);
                                                                if (threadSummary8 != null) {
                                                                    if (C2P5.A0B(threadSummary8)) {
                                                                        z3 = true;
                                                                        if (AbstractC52392Tx.A02(threadSummary8)) {
                                                                        }
                                                                        z4 = true;
                                                                        threadParticipantA012 = ((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession7, threadSummary8);
                                                                        if (!C182188hi.A00(threadParticipantA012) && (threadParticipantA012 == null || !threadParticipantA012.A0G)) {
                                                                            z4 = false;
                                                                        }
                                                                        threadKey4 = threadSummary8.A0i;
                                                                        if (threadKey4.A17() || (!z3 && (threadSummary8.A2W || !z4))) {
                                                                            AbstractC272018e.A05(67868);
                                                                            C271918d c271918dA00 = C271918d.A00(67867);
                                                                            if (C52952Xu.A00(threadSummary8) && C18O.A1Y(((G6M) c271918dA00.get()).A00(threadSummary8), true)) {
                                                                                objA01 = C272118f.A01(69492);
                                                                                if (!((C34189GBq) objA01).A01(threadSummary8)) {
                                                                                    if (objA01 == null) {
                                                                                        C272118f.A01(69492);
                                                                                    }
                                                                                    if (ThreadKey.A0a(threadKey4)) {
                                                                                        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36319720924003877L)) {
                                                                                        }
                                                                                        this.A0d = obj10;
                                                                                        C18P.A17(c1ye);
                                                                                    }
                                                                                }
                                                                                AdminPausedChannelHintCardImplementation adminPausedChannelHintCardImplementation = new AdminPausedChannelHintCardImplementation();
                                                                                adminPausedChannelHintCardImplementation.A00 = context11;
                                                                                adminPausedChannelHintCardImplementation.A02 = threadSummary8;
                                                                                adminPausedChannelHintCardImplementation.A01 = fbUserSession7;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                this.A03 = adminPausedChannelHintCardImplementation;
                                                                                obj10 = C1Y5.A02;
                                                                                this.A0d = obj10;
                                                                                C18P.A17(c1ye);
                                                                            }
                                                                        }
                                                                    }
                                                                    z3 = false;
                                                                    z4 = true;
                                                                    threadParticipantA012 = ((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession7, threadSummary8);
                                                                    if (!C182188hi.A00(threadParticipantA012)) {
                                                                        z4 = false;
                                                                    }
                                                                    threadKey4 = threadSummary8.A0i;
                                                                    if (threadKey4.A17()) {
                                                                    }
                                                                    AbstractC272018e.A05(67868);
                                                                    C271918d c271918dA002 = C271918d.A00(67867);
                                                                    if (C52952Xu.A00(threadSummary8)) {
                                                                        objA01 = C272118f.A01(69492);
                                                                        if (!((C34189GBq) objA01).A01(threadSummary8)) {
                                                                        }
                                                                        AdminPausedChannelHintCardImplementation adminPausedChannelHintCardImplementation2 = new AdminPausedChannelHintCardImplementation();
                                                                        adminPausedChannelHintCardImplementation2.A00 = context11;
                                                                        adminPausedChannelHintCardImplementation2.A02 = threadSummary8;
                                                                        adminPausedChannelHintCardImplementation2.A01 = fbUserSession7;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        this.A03 = adminPausedChannelHintCardImplementation2;
                                                                        obj10 = C1Y5.A02;
                                                                        this.A0d = obj10;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                }
                                                            }
                                                            obj10 = obj3;
                                                            this.A0d = obj10;
                                                            C18P.A17(c1ye);
                                                        } catch (Exception e5) {
                                                            this.A0d = obj3;
                                                            throw e5;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (this.A0d != obj3) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.channels.pause.adminpausedchannelhintcard.AdminPausedChannelHintCardImplementation", "getHintCard");
                                                    AdminPausedChannelHintCardImplementation adminPausedChannelHintCardImplementation3 = this.A03;
                                                    c182218hm = new C182218hm(null, null, null, new C23910BQn(C8r4.A00(adminPausedChannelHintCardImplementation3, 8), EnumC94054aj.A02, C18N.A0t(adminPausedChannelHintCardImplementation3.A00, 2132030136), null, true, true), null, null, null, null, null, 0.0f, 0.0f, 1048536, true, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    if (this.A0e == null) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A02("messaging.channels.pause.memberpausedchannelhintcard.MemberPausedChannelHintCardImplementation");
                                                        try {
                                                            try {
                                                                Boolean boolA0D6 = A0D(this, "com.facebook.messaging.channels.plugins.pause.ChannelsPauseKillSwitch");
                                                                if (boolA0D6 != null) {
                                                                    zA003 = boolA0D6.booleanValue();
                                                                } else {
                                                                    int i9 = C1Y5.A00;
                                                                    zA003 = (C2Ua.A00 != i9 || (bool4 = C2Ua.A01) == null) ? C2Ua.A00(c1ye, atomicIntegerA15, i9) : bool4.booleanValue();
                                                                }
                                                                if (zA003) {
                                                                    Context context12 = this.A1B;
                                                                    ThreadSummary threadSummary9 = this.A1G;
                                                                    FbUserSession fbUserSession8 = this.A1D;
                                                                    int iA04 = AbstractC93754aD.A04(context12, fbUserSession8, 0);
                                                                    if (threadSummary9 != null && threadSummary9.A13 != null) {
                                                                        if (C2P5.A0B(threadSummary9)) {
                                                                            z = true;
                                                                            if (AbstractC52392Tx.A02(threadSummary9)) {
                                                                            }
                                                                            z2 = true;
                                                                            threadParticipantA01 = ((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession8, threadSummary9);
                                                                            if (!C182188hi.A00(threadParticipantA01) && (threadParticipantA01 == null || !threadParticipantA01.A0G)) {
                                                                                z2 = false;
                                                                            }
                                                                            threadKey3 = threadSummary9.A0i;
                                                                            if (threadKey3.A17() || (!z && (threadSummary9.A2W || !z2))) {
                                                                                AbstractC272018e.A05(67868);
                                                                                C271918d c271918dA003 = C271918d.A00(67867);
                                                                                if (C52952Xu.A00(threadSummary9) && C18O.A1Y(((G6M) c271918dA003.get()).A00(threadSummary9), false)) {
                                                                                    if (C2TH.A04(threadSummary9)) {
                                                                                        if (!C18N.A1V(C1DO.A0A, AbstractC165637oT.A0d(), 36318990781004578L)) {
                                                                                        }
                                                                                        MigColorScheme migColorScheme3 = this.A1N;
                                                                                        C24750yX.A0G(migColorScheme3, iA04);
                                                                                        MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation = new MemberPausedChannelHintCardImplementation();
                                                                                        memberPausedChannelHintCardImplementation.A00 = context12;
                                                                                        memberPausedChannelHintCardImplementation.A03 = migColorScheme3;
                                                                                        memberPausedChannelHintCardImplementation.A02 = threadSummary9;
                                                                                        memberPausedChannelHintCardImplementation.A01 = fbUserSession8;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        this.A04 = memberPausedChannelHintCardImplementation;
                                                                                        obj9 = C1Y5.A02;
                                                                                        this.A0e = obj9;
                                                                                        C18P.A17(c1ye);
                                                                                    }
                                                                                    Object objA012 = C272118f.A01(69492);
                                                                                    if (!ThreadKey.A0i(threadKey3)) {
                                                                                        if (objA012 == null) {
                                                                                            C272118f.A01(69492);
                                                                                        }
                                                                                        if (ThreadKey.A0a(threadKey3)) {
                                                                                            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36319720924003877L)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    MigColorScheme migColorScheme32 = this.A1N;
                                                                                    C24750yX.A0G(migColorScheme32, iA04);
                                                                                    MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation2 = new MemberPausedChannelHintCardImplementation();
                                                                                    memberPausedChannelHintCardImplementation2.A00 = context12;
                                                                                    memberPausedChannelHintCardImplementation2.A03 = migColorScheme32;
                                                                                    memberPausedChannelHintCardImplementation2.A02 = threadSummary9;
                                                                                    memberPausedChannelHintCardImplementation2.A01 = fbUserSession8;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    this.A04 = memberPausedChannelHintCardImplementation2;
                                                                                    obj9 = C1Y5.A02;
                                                                                    this.A0e = obj9;
                                                                                    C18P.A17(c1ye);
                                                                                }
                                                                            }
                                                                        }
                                                                        z = false;
                                                                        z2 = true;
                                                                        threadParticipantA01 = ((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession8, threadSummary9);
                                                                        if (!C182188hi.A00(threadParticipantA01)) {
                                                                            z2 = false;
                                                                        }
                                                                        threadKey3 = threadSummary9.A0i;
                                                                        if (threadKey3.A17()) {
                                                                        }
                                                                        AbstractC272018e.A05(67868);
                                                                        C271918d c271918dA0032 = C271918d.A00(67867);
                                                                        if (C52952Xu.A00(threadSummary9)) {
                                                                            if (C2TH.A04(threadSummary9)) {
                                                                            }
                                                                            Object objA0122 = C272118f.A01(69492);
                                                                            if (!ThreadKey.A0i(threadKey3)) {
                                                                            }
                                                                            MigColorScheme migColorScheme322 = this.A1N;
                                                                            C24750yX.A0G(migColorScheme322, iA04);
                                                                            MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation22 = new MemberPausedChannelHintCardImplementation();
                                                                            memberPausedChannelHintCardImplementation22.A00 = context12;
                                                                            memberPausedChannelHintCardImplementation22.A03 = migColorScheme322;
                                                                            memberPausedChannelHintCardImplementation22.A02 = threadSummary9;
                                                                            memberPausedChannelHintCardImplementation22.A01 = fbUserSession8;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A04 = memberPausedChannelHintCardImplementation22;
                                                                            obj9 = C1Y5.A02;
                                                                            this.A0e = obj9;
                                                                            C18P.A17(c1ye);
                                                                        }
                                                                    }
                                                                }
                                                                obj9 = obj3;
                                                                this.A0e = obj9;
                                                                C18P.A17(c1ye);
                                                            } catch (Exception e6) {
                                                                this.A0e = obj3;
                                                                throw e6;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            i = -1763805368;
                                                            C0CT.A00(j, i);
                                                            throw th;
                                                        }
                                                    }
                                                    if (this.A0e != obj3) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.channels.pause.memberpausedchannelhintcard.MemberPausedChannelHintCardImplementation", "getHintCard");
                                                        MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation3 = this.A04;
                                                        MemberPausedChannelHintCardImplementation.A00(memberPausedChannelHintCardImplementation3);
                                                        ThreadSummary threadSummary10 = memberPausedChannelHintCardImplementation3.A02;
                                                        C2MO c2moAdv = threadSummary10.Adv();
                                                        if (c2moAdv == null || !c2moAdv.equals(C2MO.A08)) {
                                                            MemberPausedChannelHintCardImplementation.A00(memberPausedChannelHintCardImplementation3);
                                                            boolean zA0a = ThreadKey.A0a(threadSummary10.A0i);
                                                            Context context13 = memberPausedChannelHintCardImplementation3.A00;
                                                            if (zA0a) {
                                                                string2 = context13.getString(2132030140);
                                                                i2 = 2132030141;
                                                            } else {
                                                                string2 = context13.getString(2132030137);
                                                                i2 = 2132030142;
                                                                if (C2TH.A07(threadSummary10)) {
                                                                    i2 = 2132030135;
                                                                }
                                                            }
                                                            c182218hm = new C182218hm(null, null, null, null, null, string2, context13.getString(i2), null, null, 0.0f, 0.0f, 1048540, true, false, false);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } else {
                                                            C272118f.A01(82554);
                                                            if (C18N.A1X(C1CO.A08(), 36326313698679844L)) {
                                                                MemberPausedChannelHintCardImplementation.A00(memberPausedChannelHintCardImplementation3);
                                                                C23910BQn c23910BQn2 = null;
                                                                CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata = (CcDeprecationComposerBlockMetadata) threadSummary10.B06().A00(CcDeprecationComposerBlockMetadata.A06);
                                                                if (ccDeprecationComposerBlockMetadata != null) {
                                                                    str3 = ccDeprecationComposerBlockMetadata.A00;
                                                                    str4 = ccDeprecationComposerBlockMetadata.A01;
                                                                    str5 = ccDeprecationComposerBlockMetadata.A04;
                                                                } else {
                                                                    str3 = null;
                                                                    str4 = null;
                                                                    str5 = null;
                                                                }
                                                                String strValueOf = String.valueOf(str5);
                                                                String strValueOf2 = String.valueOf(ccDeprecationComposerBlockMetadata != null ? ccDeprecationComposerBlockMetadata.A02 : null);
                                                                String strValueOf3 = String.valueOf(ccDeprecationComposerBlockMetadata != null ? ccDeprecationComposerBlockMetadata.A03 : null);
                                                                EFW efwA0p2 = AbstractC165627oS.A0p();
                                                                Context context14 = memberPausedChannelHintCardImplementation3.A00;
                                                                AbstractC30254EFd abstractC30254EFdA01 = efwA0p2.A01(context14, new A7k(strValueOf3, memberPausedChannelHintCardImplementation3, 2), memberPausedChannelHintCardImplementation3.A03, C0RG.A00);
                                                                C0DK c0dkA0H = AbstractC165637oT.A0H(context14);
                                                                c0dkA0H.A03(context14.getString(2132021574, strValueOf));
                                                                c0dkA0H.A06(abstractC30254EFdA01, AbstractC22351AkC.A00(430), strValueOf2, 33);
                                                                SpannableString spannableStringA00 = c0dkA0H.A00();
                                                                String str7 = ccDeprecationComposerBlockMetadata != null ? ccDeprecationComposerBlockMetadata.A05 : null;
                                                                SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringA00);
                                                                if (str3 != null && str4 != null) {
                                                                    c23910BQn2 = new C23910BQn(new A7k(str4, memberPausedChannelHintCardImplementation3, 3), EnumC94054aj.A02, str3, null, true, true);
                                                                }
                                                                c182218hm = new C182218hm(null, null, null, c23910BQn2, null, str7, spannableStringValueOf, null, null, 0.0f, 0.0f, 1048536, true, false, false);
                                                            }
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                            }
                                                        }
                                                    } else if (A0E(this)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.communitymessaging.chatcaptain.chatcaptaincomposernux.ChatCaptainComposerNuxImplementation", "getHintCard");
                                                        c182218hm = new C182218hm(null, null, null, null, null, this.A18.A00.getString(2132019960), null, C0RG.A09, null, 0.0f, 0.0f, 917454, false, false, true);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } else {
                                                        if (this.A0g == null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A02("messaging.communitymessaging.pages.hintcard.PagesAPPlusHintCardPluginImplementation");
                                                            try {
                                                                try {
                                                                    Boolean boolA0D7 = A0D(this, "com.facebook.messaging.communitymessaging.plugins.pages.CommunitymessagingPagesKillSwitch");
                                                                    if (boolA0D7 != null) {
                                                                        zA002 = boolA0D7.booleanValue();
                                                                    } else {
                                                                        int i10 = C1Y5.A00;
                                                                        zA002 = (AbstractC141456jb.A00 != i10 || (bool3 = AbstractC141456jb.A01) == null) ? AbstractC141456jb.A00(c1ye, atomicIntegerA15, i10) : bool3.booleanValue();
                                                                    }
                                                                    if (zA002) {
                                                                        FbUserSession fbUserSession9 = this.A1D;
                                                                        ThreadSummary threadSummary11 = this.A1G;
                                                                        C24750yX.A0G(fbUserSession9, 0);
                                                                        if (AbstractC209759yW.A00(fbUserSession9, threadSummary11)) {
                                                                            Context context15 = this.A1B;
                                                                            MigColorScheme migColorScheme4 = this.A1N;
                                                                            C0X0 c0x03 = this.A1C;
                                                                            AbstractC93764aE.A0j(1, context15, migColorScheme4, c0x03);
                                                                            PagesAPPlusHintCardPluginImplementation pagesAPPlusHintCardPluginImplementation = new PagesAPPlusHintCardPluginImplementation();
                                                                            pagesAPPlusHintCardPluginImplementation.A00 = context15;
                                                                            pagesAPPlusHintCardPluginImplementation.A02 = migColorScheme4;
                                                                            pagesAPPlusHintCardPluginImplementation.A01 = c0x03;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A06 = pagesAPPlusHintCardPluginImplementation;
                                                                            obj8 = C1Y5.A02;
                                                                        }
                                                                        this.A0g = obj8;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                    obj8 = obj3;
                                                                    this.A0g = obj8;
                                                                    C18P.A17(c1ye);
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    j = c1ye.A00;
                                                                    if (!Systrace.A0F(j)) {
                                                                        throw th;
                                                                    }
                                                                    i = -1763805368;
                                                                    C0CT.A00(j, i);
                                                                    throw th;
                                                                }
                                                            } catch (Exception e7) {
                                                                this.A0g = obj3;
                                                                throw e7;
                                                            }
                                                        }
                                                        if (this.A0g != obj3) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.communitymessaging.pages.hintcard.PagesAPPlusHintCardPluginImplementation", "getHintCard");
                                                            PagesAPPlusHintCardPluginImplementation pagesAPPlusHintCardPluginImplementation2 = this.A06;
                                                            Context context16 = pagesAPPlusHintCardPluginImplementation2.A00;
                                                            String strA0t5 = C18N.A0t(context16, 2132030062);
                                                            String string8 = context16.getString(2132030061, strA0t5);
                                                            C24750yX.A0C(string8);
                                                            C1931299f c1931299f = new C1931299f(pagesAPPlusHintCardPluginImplementation2, 0);
                                                            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(pagesAPPlusHintCardPluginImplementation2.A02.AwF());
                                                            TypefaceSpan typefaceSpan = new TypefaceSpan(Typeface.create(Typeface.DEFAULT, 600, false));
                                                            int iA08 = AbstractC18130li.A08(string8, strA0t5, 0, false);
                                                            if (iA08 < 0) {
                                                                throw AnonymousClass001.A0P("Could not find learn more link in String");
                                                            }
                                                            int length2 = strA0t5.length() + iA08;
                                                            SpannableString spannableString = new SpannableString(string8);
                                                            spannableString.setSpan(c1931299f, iA08, length2, 17);
                                                            spannableString.setSpan(foregroundColorSpan, iA08, length2, 17);
                                                            spannableString.setSpan(typefaceSpan, iA08, length2, 17);
                                                            c182218hm = new C182218hm(null, null, null, null, null, null, spannableString, C0RG.A1O, null, 0.0f, 0.0f, 1048557, false, false, false);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } else {
                                                            if (this.A0j == null) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A02("messaging.communitymessaging.takedowns.disabledthreadcomposer.DisabledThreadComposerImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolA0D8 = A0D(this, "com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                                                                        if (boolA0D8 != null) {
                                                                            zA00 = boolA0D8.booleanValue();
                                                                        } else {
                                                                            int i11 = C1Y5.A00;
                                                                            zA00 = (C2TE.A00 != i11 || (bool2 = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicIntegerA15, i11) : bool2.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            Context context17 = this.A1B;
                                                                            ThreadSummary threadSummary12 = this.A1G;
                                                                            if (!AbstractC52392Tx.A02(threadSummary12)) {
                                                                                if (!AbstractC181978hM.A01(threadSummary12 != null ? threadSummary12.B06() : null)) {
                                                                                    if (AbstractC181978hM.A00(threadSummary12 != null ? threadSummary12.B06() : null)) {
                                                                                    }
                                                                                    this.A0j = obj7;
                                                                                    C18P.A17(c1ye);
                                                                                }
                                                                            }
                                                                            C24750yX.A0G(context17, 1);
                                                                            DisabledThreadComposerImplementation disabledThreadComposerImplementation = new DisabledThreadComposerImplementation();
                                                                            disabledThreadComposerImplementation.A00 = context17;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A09 = disabledThreadComposerImplementation;
                                                                            obj7 = C1Y5.A02;
                                                                            this.A0j = obj7;
                                                                            C18P.A17(c1ye);
                                                                        }
                                                                        obj7 = obj3;
                                                                        this.A0j = obj7;
                                                                        C18P.A17(c1ye);
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e8) {
                                                                    this.A0j = obj3;
                                                                    throw e8;
                                                                }
                                                            }
                                                            if (this.A0j != obj3) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.communitymessaging.takedowns.disabledthreadcomposer.DisabledThreadComposerImplementation", "getHintCard");
                                                                c182218hm = new C182218hm(null, null, null, null, null, null, this.A09.A00.getString(2132021677), C0RG.A0C, null, 0.0f, 0.0f, 1048557, false, false, false);
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                            } else {
                                                                if (this.A0n == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A02("messaging.cutover.readonlycomposerblock.ReadOnlyThreadComposerBlockImplementation");
                                                                    try {
                                                                        try {
                                                                            if (A0G(this, c1ye, atomicIntegerA15)) {
                                                                                Context context18 = this.A1B;
                                                                                InterfaceC165037nE interfaceC165037nE = this.A1K;
                                                                                ThreadSummary threadSummary13 = this.A1G;
                                                                                FbUserSession fbUserSession10 = this.A1D;
                                                                                C24750yX.A0G(fbUserSession10, 3);
                                                                                if (threadSummary13 == null || !threadSummary13.A2M) {
                                                                                    C271918d c271918dA004 = C271918d.A00(68485);
                                                                                    if (interfaceC165037nE == null || (enumC28021BzBJI2 = interfaceC165037nE.BJI()) == null) {
                                                                                        enumC28021BzBJI2 = EnumC28021Bz.A1r;
                                                                                    }
                                                                                    if (threadSummary13 != null && threadSummary13.A2L) {
                                                                                        if (enumC28021BzBJI2 == EnumC28021Bz.A2W) {
                                                                                            c271918dA004.get();
                                                                                            if (!C18N.A1V(C1DO.A07, C1CO.A08(), 36316448161016948L)) {
                                                                                            }
                                                                                            this.A0n = obj6;
                                                                                            C18P.A17(c1ye);
                                                                                        }
                                                                                        User user = this.A1O;
                                                                                        String str8 = this.A1Q;
                                                                                        ThreadViewParams threadViewParams2 = this.A1M;
                                                                                        C18O.A1N(context18, 1, str8);
                                                                                        ReadOnlyThreadComposerBlockImplementation readOnlyThreadComposerBlockImplementation = new ReadOnlyThreadComposerBlockImplementation();
                                                                                        readOnlyThreadComposerBlockImplementation.A00 = context18;
                                                                                        readOnlyThreadComposerBlockImplementation.A05 = user;
                                                                                        readOnlyThreadComposerBlockImplementation.A03 = interfaceC165037nE;
                                                                                        readOnlyThreadComposerBlockImplementation.A02 = threadSummary13;
                                                                                        readOnlyThreadComposerBlockImplementation.A06 = str8;
                                                                                        readOnlyThreadComposerBlockImplementation.A01 = fbUserSession10;
                                                                                        readOnlyThreadComposerBlockImplementation.A04 = threadViewParams2;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        this.A0D = readOnlyThreadComposerBlockImplementation;
                                                                                        obj6 = C1Y5.A02;
                                                                                        this.A0n = obj6;
                                                                                        C18P.A17(c1ye);
                                                                                    }
                                                                                }
                                                                            }
                                                                            obj6 = obj3;
                                                                            this.A0n = obj6;
                                                                            C18P.A17(c1ye);
                                                                        } catch (Exception e9) {
                                                                            this.A0n = obj3;
                                                                            throw e9;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (this.A0n != obj3) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.cutover.readonlycomposerblock.ReadOnlyThreadComposerBlockImplementation", "getHintCard");
                                                                    ReadOnlyThreadComposerBlockImplementation readOnlyThreadComposerBlockImplementation2 = this.A0D;
                                                                    Context context19 = readOnlyThreadComposerBlockImplementation2.A00;
                                                                    String strA0t6 = C18N.A0t(context19, 2132031409);
                                                                    InterfaceC165037nE interfaceC165037nE2 = readOnlyThreadComposerBlockImplementation2.A03;
                                                                    if ((interfaceC165037nE2 == null || (enumC28021BzBJI = interfaceC165037nE2.BJI()) == null) && ((threadViewParams = readOnlyThreadComposerBlockImplementation2.A04) == null || (enumC28021BzBJI = threadViewParams.A0E) == null)) {
                                                                        enumC28021BzBJI = EnumC28021Bz.A0r;
                                                                    }
                                                                    ThreadKey threadKey7 = null;
                                                                    if (enumC28021BzBJI.ordinal() == 115) {
                                                                        c23910BQn = null;
                                                                    } else {
                                                                        C139736gO c139736gO = (C139736gO) AbstractC272018e.A05(67786);
                                                                        ThreadSummary threadSummary14 = readOnlyThreadComposerBlockImplementation2.A02;
                                                                        if (threadSummary14 != null && (threadKey7 = threadSummary14.A0i) != null) {
                                                                            String str9 = ReadOnlyThreadComposerBlockImplementation.A07;
                                                                            String str10 = readOnlyThreadComposerBlockImplementation2.A06;
                                                                            if (!C24750yX.areEqual(str9, str10)) {
                                                                                C139736gO.A06(c139736gO, threadKey7, AbstractC31971Xk.A00(context19) ? EnumC28021Bz.A0Y.toString() : enumC28021BzBJI.toString(), null);
                                                                                ReadOnlyThreadComposerBlockImplementation.A07 = str10;
                                                                            }
                                                                        }
                                                                        c23910BQn = new C23910BQn(new GaF(0, enumC28021BzBJI, threadKey7, c139736gO, readOnlyThreadComposerBlockImplementation2), EnumC94054aj.A02, C18N.A0t(context19, 2132031410), null, true, true);
                                                                    }
                                                                    c182218hm = new C182218hm(null, null, null, c23910BQn, null, null, strA0t6, C0RG.A15, null, 0.0f, 0.0f, 1048553, false, false, false);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else if (A0F(this)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.wellbeing.enforcementfairness.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation", "getHintCard");
                                                                    ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = this.A0Q;
                                                                    List listA00 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, EnumC79923nS.A04);
                                                                    C0M4 c0m4 = readOnlyFeatureLimitHintCardImplementation.A06.A00;
                                                                    C4IH c4ih = (C4IH) c0m4.get();
                                                                    FbUserSession fbUserSession11 = readOnlyFeatureLimitHintCardImplementation.A01;
                                                                    ThreadSummary threadSummary15 = readOnlyFeatureLimitHintCardImplementation.A0A;
                                                                    boolean zA04 = c4ih.A04(C5T5.A02(threadSummary15));
                                                                    int i12 = R.plurals._name_removed__res_0x7f1200f1;
                                                                    int i13 = R.plurals._name_removed__res_0x7f1200f2;
                                                                    if (zA04) {
                                                                        i12 = R.plurals._name_removed__res_0x7f120080;
                                                                        i13 = R.plurals._name_removed__res_0x7f120081;
                                                                    }
                                                                    BigInteger bigIntegerSubtract = ((C4IH) c0m4.get()).A02(fbUserSession11, C5T5.A02(threadSummary15)).subtract(new BigInteger(String.valueOf(((C182788iw) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A04)).now())));
                                                                    BigInteger bigIntegerValueOf = BigInteger.valueOf(82800000L);
                                                                    C24750yX.A0C(bigIntegerValueOf);
                                                                    if (bigIntegerSubtract.compareTo(bigIntegerValueOf) < 0) {
                                                                        int iCeil = (int) Math.ceil(bigIntegerSubtract.doubleValue() / 3600000.0d);
                                                                        context = readOnlyFeatureLimitHintCardImplementation.A00;
                                                                        string = context.getResources().getQuantityString(i13, iCeil, Integer.valueOf(iCeil));
                                                                    } else {
                                                                        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(86400000000L);
                                                                        C24750yX.A0C(bigIntegerValueOf2);
                                                                        if (bigIntegerSubtract.compareTo(bigIntegerValueOf2) < 0) {
                                                                            int iCeil2 = (int) Math.ceil(bigIntegerSubtract.doubleValue() / 8.64E7d);
                                                                            context = readOnlyFeatureLimitHintCardImplementation.A00;
                                                                            string = context.getResources().getQuantityString(i12, iCeil2, Integer.valueOf(iCeil2));
                                                                        } else {
                                                                            context = readOnlyFeatureLimitHintCardImplementation.A00;
                                                                            string = context.getResources().getString(2132025960);
                                                                        }
                                                                    }
                                                                    C24750yX.A0F(string);
                                                                    String string9 = context.getString(((C4IH) c0m4.get()).A04(C5T5.A02(threadSummary15)) ? 2132025962 : 2132031413);
                                                                    C24750yX.A0F(string9);
                                                                    if (ReadOnlyFeatureLimitHintCardImplementation.A03(listA00) || ReadOnlyFeatureLimitHintCardImplementation.A02(readOnlyFeatureLimitHintCardImplementation, listA00)) {
                                                                        List listA002 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, EnumC79923nS.A05);
                                                                        strA0t = C18N.A0t(context, 2132029661);
                                                                        a7j = new A7j(readOnlyFeatureLimitHintCardImplementation, listA002, 13);
                                                                    } else {
                                                                        strA0t = context.getString(((C4IH) c0m4.get()).A04(C5T5.A02(threadSummary15)) ? 2132025961 : 2132031411);
                                                                        C24750yX.A0F(strA0t);
                                                                        a7j = C8r4.A00(readOnlyFeatureLimitHintCardImplementation, 36);
                                                                    }
                                                                    c182218hm = new C182218hm(null, null, null, A06(a7j, strA0t, null, true, false), null, string, string9, C0RG.A0A, null, 0.0f, 0.0f, 1048520, true, false, false);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    if (this.A0x == null) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A02("messaging.publicchats.threadview.messageaspagehintcard.MessageAsPageHintCardImplementation");
                                                                        try {
                                                                            try {
                                                                                if (AbstractC165647oU.A1O(this.A1E, c1ye, atomicIntegerA15)) {
                                                                                    Context context20 = this.A1B;
                                                                                    ThreadSummary threadSummary16 = this.A1G;
                                                                                    if (threadSummary16 != null && (threadKey2 = threadSummary16.A0i) != null && threadKey2.A1J()) {
                                                                                        AbstractC272018e.A05(100163);
                                                                                        if (C113355Tl.A01(threadSummary16)) {
                                                                                            C24750yX.A0G(context20, 1);
                                                                                            MessageAsPageHintCardImplementation messageAsPageHintCardImplementation = new MessageAsPageHintCardImplementation();
                                                                                            messageAsPageHintCardImplementation.A00 = context20;
                                                                                            messageAsPageHintCardImplementation.A02 = threadSummary16;
                                                                                            messageAsPageHintCardImplementation.A01 = C18N.A0L();
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            this.A0N = messageAsPageHintCardImplementation;
                                                                                            obj5 = C1Y5.A02;
                                                                                        }
                                                                                        this.A0x = obj5;
                                                                                        C18P.A17(c1ye);
                                                                                    }
                                                                                }
                                                                                obj5 = obj3;
                                                                                this.A0x = obj5;
                                                                                C18P.A17(c1ye);
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e10) {
                                                                            this.A0x = obj3;
                                                                            throw e10;
                                                                        }
                                                                    }
                                                                    if (this.A0x != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.publicchats.threadview.messageaspagehintcard.MessageAsPageHintCardImplementation", "getHintCard");
                                                                        MessageAsPageHintCardImplementation messageAsPageHintCardImplementation2 = this.A0N;
                                                                        C271918d c271918dA005 = C271918d.A00(100163);
                                                                        ThreadSummary threadSummary17 = messageAsPageHintCardImplementation2.A02;
                                                                        if (((C113355Tl) c271918dA005.get()).A05(threadSummary17)) {
                                                                            boolean zAc7 = C273418w.A0B(messageAsPageHintCardImplementation2.A01).Ac7(C1DM.A1I, true);
                                                                            ImmutableList immutableList2 = threadSummary17.A1B;
                                                                            C24750yX.A0C(immutableList2);
                                                                            String str11 = ((ThreadParticipant) AbstractC12100Xa.A0U(AbstractC68863Dj.A00(immutableList2))).A05.A0A.A00;
                                                                            Context context21 = messageAsPageHintCardImplementation2.A00;
                                                                            if (zAc7) {
                                                                                String string10 = context21.getString(2132034225, str11);
                                                                                C24750yX.A0C(string10);
                                                                                C0DK c0dkA0H2 = AbstractC165637oT.A0H(context21);
                                                                                c0dkA0H2.A03(string10);
                                                                                c0dkA0H2.A06(new URLSpan(AbstractC22351AkC.A00(63)), "[[community_standards]]", context21.getString(2132034223), 33);
                                                                                charSequenceA00 = c0dkA0H2.A00();
                                                                            } else {
                                                                                charSequenceA00 = context21.getString(2132034224, str11);
                                                                                C24750yX.A0C(charSequenceA00);
                                                                            }
                                                                            c182218hm = new C182218hm(null, C29T.A02, null, null, null, charSequenceA00, null, null, null, 0.0f, 0.0f, 1048414, false, false, false);
                                                                        } else {
                                                                            c182218hm = null;
                                                                        }
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else {
                                                                        if (this.A0w == null) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A02("messaging.publicchats.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation");
                                                                            try {
                                                                                try {
                                                                                    if (AbstractC165647oU.A1O(this.A1E, c1ye, atomicIntegerA15)) {
                                                                                        FbUserSession fbUserSession12 = this.A1D;
                                                                                        ThreadSummary threadSummary18 = this.A1G;
                                                                                        C24750yX.A0G(fbUserSession12, 0);
                                                                                        if (!C2TH.A06(threadSummary18) || threadSummary18 == null || (capabilities = threadSummary18.A13) == null || !capabilities.A00(254) || (participantInfoA00 = AbstractC202889jq.A00(threadSummary18)) == null || (str2 = participantInfoA00.A0A.A00) == null || str2.length() == 0 || !((C209339xO) C272118f.A01(69438)).A01() || !C18N.A1X(AbstractC165637oT.A0d(), 36318990787951449L)) {
                                                                                            obj4 = obj3;
                                                                                        } else {
                                                                                            Context context22 = this.A1B;
                                                                                            MigColorScheme migColorScheme5 = this.A1N;
                                                                                            C0X0 c0x04 = this.A1C;
                                                                                            C135196Vp c135196Vp3 = this.A1L;
                                                                                            AbstractC93764aE.A0k(1, context22, migColorScheme5, c0x04);
                                                                                            JoinAsPageForJoinedChannelHintCardImplementation joinAsPageForJoinedChannelHintCardImplementation = new JoinAsPageForJoinedChannelHintCardImplementation();
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A00 = context22;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A06 = threadSummary18;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A08 = migColorScheme5;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A01 = c0x04;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A07 = c135196Vp3;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A02 = fbUserSession12;
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A03 = C273518x.A00(68126);
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A05 = C273518x.A00(69438);
                                                                                            joinAsPageForJoinedChannelHintCardImplementation.A04 = C273318u.A00(66265);
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            this.A0M = joinAsPageForJoinedChannelHintCardImplementation;
                                                                                            obj4 = C1Y5.A02;
                                                                                        }
                                                                                        this.A0w = obj4;
                                                                                        C18P.A17(c1ye);
                                                                                    }
                                                                                } catch (Exception e11) {
                                                                                    this.A0w = obj3;
                                                                                    throw e11;
                                                                                }
                                                                            } finally {
                                                                                th = th;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (this.A0w == obj3) {
                                                                            return A07(this, c1ye, obj3, atomicIntegerA15);
                                                                        }
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.publicchats.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation", "getHintCard");
                                                                        JoinAsPageForJoinedChannelHintCardImplementation joinAsPageForJoinedChannelHintCardImplementation2 = this.A0M;
                                                                        ThreadSummary threadSummary19 = joinAsPageForJoinedChannelHintCardImplementation2.A06;
                                                                        if (threadSummary19 != null && (threadKey = threadSummary19.A0i) != null) {
                                                                            ((C118315hS) C273418w.A0D(joinAsPageForJoinedChannelHintCardImplementation2.A03)).A0I(C0RG.A0Y, threadKey.A0w(), true);
                                                                        }
                                                                        ParticipantInfo participantInfoA002 = AbstractC202889jq.A00(joinAsPageForJoinedChannelHintCardImplementation2.A06);
                                                                        if (participantInfoA002 == null || (secretString = participantInfoA002.A0A) == null || (str = secretString.A00) == null) {
                                                                            throw AnonymousClass001.A0O();
                                                                        }
                                                                        C22727AqX c22727AqX = C22727AqX.A00;
                                                                        FbUserSession fbUserSession13 = joinAsPageForJoinedChannelHintCardImplementation2.A02;
                                                                        Context context23 = joinAsPageForJoinedChannelHintCardImplementation2.A00;
                                                                        MigColorScheme migColorScheme6 = joinAsPageForJoinedChannelHintCardImplementation2.A08;
                                                                        ThreadSummary threadSummary20 = joinAsPageForJoinedChannelHintCardImplementation2.A06;
                                                                        boolean z6 = false;
                                                                        if (threadSummary20 != null && (immutableList = threadSummary20.A1B) != null) {
                                                                            Iterator<E> it = immutableList.iterator();
                                                                            while (true) {
                                                                                if (!it.hasNext()) {
                                                                                    next = null;
                                                                                    break;
                                                                                }
                                                                                next = it.next();
                                                                                if (((ThreadParticipant) next).A0F) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                            ThreadParticipant threadParticipant = (ThreadParticipant) next;
                                                                            if (threadParticipant != null && (participantInfo = threadParticipant.A05) != null && participantInfo.A0I.A00(23)) {
                                                                                z6 = true;
                                                                            }
                                                                        }
                                                                        SpannableString spannableStringA01 = c22727AqX.A01(context23, fbUserSession13, migColorScheme6, "[creator_name]", str, null, 2132024522, z6, false);
                                                                        Context context24 = joinAsPageForJoinedChannelHintCardImplementation2.A00;
                                                                        C0DK c0dkA0H3 = AbstractC165637oT.A0H(context24);
                                                                        c0dkA0H3.A03(spannableStringA01);
                                                                        String strA0t7 = C18N.A0t(context24, 2132024526);
                                                                        c0dkA0H3.A07(AbstractC22351AkC.A00(124), strA0t7);
                                                                        c0dkA0H3.A07(AbstractC93724aA.A00(923), ((User) C273418w.A0D(joinAsPageForJoinedChannelHintCardImplementation2.A04)).A0a.displayName);
                                                                        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(c0dkA0H3.A00());
                                                                        String string11 = spannableStringBuilderA0A.toString();
                                                                        int length3 = (string11 != null ? string11.length() : 0) - strA0t7.length();
                                                                        String string12 = spannableStringBuilderA0A.toString();
                                                                        spannableStringBuilderA0A.setSpan(new C1931299f(joinAsPageForJoinedChannelHintCardImplementation2, 1), length3, string12 != null ? string12.length() : 0, 33);
                                                                        Integer num5 = C0RG.A0J;
                                                                        String strA0t8 = C18N.A0t(joinAsPageForJoinedChannelHintCardImplementation2.A00, 2132024527);
                                                                        C8r4 c8r4A00 = C8r4.A00(joinAsPageForJoinedChannelHintCardImplementation2, 23);
                                                                        C135196Vp c135196Vp4 = joinAsPageForJoinedChannelHintCardImplementation2.A07;
                                                                        c182218hm = new C182218hm(null, null, null, new C23910BQn(c8r4A00, (c135196Vp4 == null || !c135196Vp4.A00.A00) ? EnumC94054aj.A02 : EnumC94054aj.A03, strA0t8, null, true, true), A06(C8r4.A00(joinAsPageForJoinedChannelHintCardImplementation2, 24), C18N.A0t(joinAsPageForJoinedChannelHintCardImplementation2.A00, 2132024521), null, true, false), spannableStringBuilderA0A, null, num5, null, 0.0f, AbstractC165607oQ.A00(), 1043938, false, true, false);
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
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
                                return c182218hm;
                            } catch (Throwable th10) {
                                throw th10;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e12) {
                        throw e12;
                    }
                } catch (Exception e13) {
                    this.A0o = C1Y5.A03;
                    throw e13;
                }
            } catch (Throwable th12) {
                th = th12;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
