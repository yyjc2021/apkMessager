package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageRTCDisableCallingWarningBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsQpBottomSheetFragment;
import com.facebook.messaging.creatormessaging.nux.creator.bottomsheet.MessageInitiationNuxBottomsheet;
import com.facebook.messaging.creatormessaging.nux.receiver.bottomsheet.CreatorMessagingRequestNuxBottomsheet;
import com.facebook.messaging.internalprefs.fxpf.FXPFDebugActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.publicchats.broadcastchats.threaddetails.biimredirectbottomsheet.ChannelHeaderBiimRedirectBottomSheet;
import com.facebook.messaging.publicchats.messageaspage.components.JoinAsPageForUnjoinedChannelBottomsheet;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityNuxFragment;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.header.RosterSheetHeaderView;
import com.facebook.messaging.rtc.incall.impl.countdown.RtcGroupCountdownOverlay;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListHeader;
import com.facebook.messaging.rtc.incall.impl.expression.sidebar.SidebarView;
import com.facebook.messaging.rtc.incall.impl.incoming.IncomingCallButtonsView;
import com.facebook.messaging.rtc.incall.impl.widgets.EndedCallButtonsView;
import com.facebook.messaging.rtc.incall.impl.widgets.overflow.ParticipantOverflowPill;
import com.facebook.messaging.rtc.incall.impl.widgets.useractions.creating.UserActionsDialogFragment;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.groupescalation.GroupEscalationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.friction.bottomsheet.ForwardFrictionBottomSheetFragment;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.grid.gen.GridModel;
import com.facebook.rtc.views.common.CountdownView;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.generatedstickers.bottomsheet.GeneratedStickerBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.audio.voicetranscription.nux.VoiceTranscriptionNuxFragment;
import com.facebook.xapp.messaging.composer.audio.event.RequestPlaybackPause;
import com.facebook.xapp.messaging.composer.audio.event.RequestPlaybackPlay;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A8B implements View.OnClickListener {

    /* renamed from: $t */
    public final int f739$t;
    public final Object A00;

    @NeverInline
    public A8B(Object obj, int i) {
        this.f739$t = i;
        this.A00 = obj;
    }

    public static A8B A00(Object obj, int i) {
        return new A8B(obj, i);
    }

    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new A8B(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:663:0x0924  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws JSONException {
        int iA05;
        int i;
        String str;
        String strName;
        EnumC28021Bz enumC28021Bz;
        ThreadKey threadKey;
        AbstractC91244Nt abstractC91244NtA02;
        List list;
        CallModel callModelA01;
        List list2;
        CallModel callModelA012;
        String strA0r;
        C1928998d c1928998d;
        GridApi gridApiAqb;
        CallApi callApiAZD;
        C9ZR c9zr;
        switch (this.f739$t) {
            case 0:
                iA05 = C0DX.A05(-1789854229);
                Fragment fragment = (Fragment) this.A00;
                if (Settings.Global.getInt(fragment.requireContext().getContentResolver(), "development_settings_enabled", 0) != 0) {
                    fragment.startActivity(AnonymousClass001.A08("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"));
                } else {
                    AbstractC165607oQ.A1G(fragment.requireContext(), "Developer menu not enabled!", 0);
                }
                i = -36321380;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-156421212);
                C25178Brj c25178Brj = (C25178Brj) this.A00;
                long j = C25178Brj.A08;
                View.OnClickListener onClickListener = c25178Brj.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                i = 1009764288;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-2073277083);
                C1924195i.A01(C1BN.A02(), (C1924195i) this.A00);
                i = -1565604994;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(670986070);
                C1924195i c1924195i = (C1924195i) this.A00;
                Integer num = c1924195i.A0C;
                C24750yX.A0G(num, 0);
                c1924195i.A0C = C0RG.A00(3)[(num.intValue() + 1) % C0RG.A00(3).length];
                C48c c48cA0A = C273418w.A0A(c1924195i.A0I);
                c48cA0A.Ck6(C1DM.A5C, C8tH.A00(c1924195i.A0C));
                c48cA0A.commit();
                C1924195i.A09(c1924195i);
                C1924195i.A0A(c1924195i);
                i = -803495120;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(977617417);
                C206079q2 c206079q2 = ((C193579Bp) this.A00).A00;
                if (c206079q2 != null) {
                    C8G2 c8g2 = c206079q2.A00;
                    C41961JsW c41961JsW = (C41961JsW) C273418w.A0D(c8g2.A0i);
                    Context contextRequireContext = c8g2.requireContext();
                    JU8 ju8 = new JU8();
                    ju8.A04 = AbstractC76793hO.A00(65);
                    ju8.A07 = "messenger_avatar_post_call_mimicry";
                    c41961JsW.A03(contextRequireContext, new JYF(ju8));
                    C0M4 c0m4 = c8g2.A0h.A00;
                    C21064A0u c21064A0u = (C21064A0u) c0m4.get();
                    FbUserSession fbUserSession = c8g2.A08;
                    str = "fbUserSession";
                    if (fbUserSession != null) {
                        C21064A0u.A00(fbUserSession, c21064A0u, "avatar_end_call_upsell_tried", "call_end_promo");
                        C21064A0u c21064A0u2 = (C21064A0u) c0m4.get();
                        FbUserSession fbUserSession2 = c8g2.A08;
                        if (fbUserSession2 != null) {
                            String str2 = c8g2.A0w;
                            String str3 = c8g2.A0z;
                            AbstractC93764aE.A13(fbUserSession2, str2, str3);
                            C21064A0u.A00(fbUserSession2, c21064A0u2, str2, str3);
                            C8G2.A02(c8g2);
                            C8G2.A03(c8g2);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = -782665840;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(1996594612);
                C206079q2 c206079q22 = ((C193579Bp) this.A00).A00;
                if (c206079q22 != null) {
                    C8G2 c8g22 = c206079q22.A00;
                    C0M4 c0m42 = c8g22.A0h.A00;
                    C21064A0u c21064A0u3 = (C21064A0u) c0m42.get();
                    FbUserSession fbUserSession3 = c8g22.A08;
                    str = "fbUserSession";
                    if (fbUserSession3 != null) {
                        C21064A0u.A00(fbUserSession3, c21064A0u3, "avatar_end_call_upsell_dismissed", "call_end_promo");
                        C21064A0u c21064A0u4 = (C21064A0u) c0m42.get();
                        FbUserSession fbUserSession4 = c8g22.A08;
                        if (fbUserSession4 != null) {
                            String str4 = c8g22.A0x;
                            String str5 = c8g22.A0z;
                            AbstractC93764aE.A13(fbUserSession4, str4, str5);
                            C21064A0u.A00(fbUserSession4, c21064A0u4, str4, str5);
                            C8G2.A02(c8g22);
                            C8G2.A03(c8g22);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = 333983229;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-540332525);
                ((PageRTCDisableCallingWarningBottomSheet) this.A00).A1e();
                i = -497471596;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                C0DX.A05(1402195286);
                throw AnonymousClass001.A0R("messageListCoreBindings");
            case 8:
                iA05 = C0DX.A05(-95672361);
                SidechatsQpBottomSheetFragment sidechatsQpBottomSheetFragment = (SidechatsQpBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                SidechatsQpBottomSheetFragment sidechatsQpBottomSheetFragment2 = sidechatsQpBottomSheetFragment.A03.A00;
                sidechatsQpBottomSheetFragment2.A0z();
                A0O a0o = sidechatsQpBottomSheetFragment2.A02;
                if (a0o == null) {
                    str = "falcoLogger";
                } else {
                    FbUserSession fbUserSession5 = sidechatsQpBottomSheetFragment2.fbUserSession;
                    long j2 = sidechatsQpBottomSheetFragment2.A00;
                    CL9 cl9 = sidechatsQpBottomSheetFragment2.A01;
                    if (cl9 != null) {
                        String str6 = cl9.parentSurface;
                        AbstractC93754aD.A1K(fbUserSession5, str6);
                        A0O.A00(a0o).A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j2), null, "got_it", "sidechat_video_nux", AbstractC22351AkC.A00(140), str6, null, null));
                        i = 1654305986;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "entryPoint";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 9:
                iA05 = C0DX.A05(2106977776);
                MessageInitiationNuxBottomsheet messageInitiationNuxBottomsheet = (MessageInitiationNuxBottomsheet) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C134926Uo c134926Uo = (C134926Uo) C273418w.A0D(messageInitiationNuxBottomsheet.A00);
                Integer num2 = C0RG.A0u;
                Integer num3 = C0RG.A0Y;
                C24750yX.A0I(num2, num3);
                C134926Uo.A00(EnumC198479Ze.A05, FNf.TAP, c134926Uo, null, AbstractC1722482q.A00(num2), C7VU.A00(num3), null, null);
                messageInitiationNuxBottomsheet.A0z();
                i = 870475290;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-250215067);
                CreatorMessagingRequestNuxBottomsheet creatorMessagingRequestNuxBottomsheet = (CreatorMessagingRequestNuxBottomsheet) this.A00;
                CreatorMessagingRequestNuxBottomsheet.A06(creatorMessagingRequestNuxBottomsheet, C0RG.A0u);
                creatorMessagingRequestNuxBottomsheet.A0z();
                i = -17051851;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-968480809);
                AbstractC93754aD.A0c(((C9KG) this.A00).A01.A00.A02).A0B(FbInjector.A00(), AbstractC93744aC.A04(AnonymousClass001.A08("android.intent.action.VIEW"), "fb-messenger-secure://encrypted_backup/irb_progress_bottom_sheet"));
                i = 1080872726;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(320663223);
                ((C196249Mt) this.A00).A00.CQA();
                i = -1528083241;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-1834748734);
                ((InterfaceC165037nE) this.A00).CgB(1012);
                i = 419012164;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(1402599330);
                DialogC39082Ift dialogC39082Ift = ((C1722782t) this.A00).A00;
                if (dialogC39082Ift == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(-297638993, iA05);
                    throw illegalStateExceptionA0O;
                }
                dialogC39082Ift.cancel();
                i = 1124125020;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-1451936213);
                FXPFDebugActivity fXPFDebugActivity = (FXPFDebugActivity) this.A00;
                C21485AOn c21485AOn = new C21485AOn(fXPFDebugActivity);
                Bundle bundleA00 = AbstractC204489n7.A00.A00("MESSENGER_INTERNAL_SETTINGS");
                C37754Hwu c37754Hwu = new C37754Hwu();
                c37754Hwu.setArguments(bundleA00);
                c37754Hwu.A01 = c21485AOn;
                AbstractC165637oT.A15(c37754Hwu, fXPFDebugActivity.A00);
                i = -1526538098;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(450435987);
                FXPFDebugActivity fXPFDebugActivity2 = (FXPFDebugActivity) this.A00;
                Bundle bundleA002 = AbstractC204479n6.A00.A00();
                C37754Hwu c37754Hwu2 = new C37754Hwu();
                c37754Hwu2.setArguments(bundleA002);
                AbstractC165637oT.A15(c37754Hwu2, fXPFDebugActivity2.A00);
                i = 1931256729;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1790550710);
                FXPFDebugActivity fXPFDebugActivity3 = (FXPFDebugActivity) this.A00;
                fXPFDebugActivity3.startActivity(AbstractC47193Me1.A00(fXPFDebugActivity3.A00, "app_settings", null, null));
                i = -1102560966;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(411684176);
                ((XMALinearLayout) this.A00).A0G(new C209359xQ(null, null, AbstractC93724aA.A00(215)));
                i = 665139919;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1636100519);
                C8tZ c8tZ = (C8tZ) this.A00;
                C4H5 c4h5 = c8tZ.A00;
                AbstractC165637oT.A1N(c4h5, c8tZ.A01);
                c4h5.ARf(C72U.A00(new C70K(new C157867al()), false));
                i = -562012526;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(863473651);
                ThreadActionSystemBanner threadActionSystemBanner = (ThreadActionSystemBanner) this.A00;
                C182928jD c182928jD = (C182928jD) C273418w.A0D(threadActionSystemBanner.A02);
                ThreadKey threadKey2 = threadActionSystemBanner.A04;
                C182928jD.A00(EnumC182938jE.CLICK, EnumC182948jF.QP, c182928jD, String.valueOf(threadKey2.A05), AbstractC93734aB.A15(threadKey2));
                ((C41H) C273418w.A0D(threadActionSystemBanner.A03)).A00(threadActionSystemBanner.A00, threadActionSystemBanner.A05.Api().getChildFragmentManager(), threadKey2, "qp");
                i = 1472997816;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(27875697);
                ((C9KK) this.A00).A02.invoke();
                i = -108315304;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(340814214);
                ((C09Z) this.A00).A0z();
                i = 716233152;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(662260026);
                ChannelHeaderBiimRedirectBottomSheet channelHeaderBiimRedirectBottomSheet = (ChannelHeaderBiimRedirectBottomSheet) this.A00;
                C202849jm c202849jm = ChannelHeaderBiimRedirectBottomSheet.A06;
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(channelHeaderBiimRedirectBottomSheet, 66203);
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(channelHeaderBiimRedirectBottomSheet, 65552));
                C273418w.A0G(channelHeaderBiimRedirectBottomSheet.A02);
                Context contextRequireContext2 = channelHeaderBiimRedirectBottomSheet.requireContext();
                C24750yX.A0I(contextRequireContext2, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext2, migColorScheme);
                c23061AwO.A0P(channelHeaderBiimRedirectBottomSheet.getString(2132035263));
                String str7 = ((User) C273418w.A0D(channelHeaderBiimRedirectBottomSheet.A05)).A0a.displayName;
                if (str7 == null) {
                    str7 = "";
                }
                c23061AwO.A0J(channelHeaderBiimRedirectBottomSheet.getString(2132035260, str7));
                c23061AwO.A0G(new A6e(fbUserSessionA08, channelHeaderBiimRedirectBottomSheet, 3), channelHeaderBiimRedirectBottomSheet.getString(2132035262));
                c23061AwO.A0F(A6q.A00, channelHeaderBiimRedirectBottomSheet.getString(2132035261));
                c23061AwO.A0L().show();
                i = -422126770;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(-428595748);
                ((C09Z) this.A00).A0z();
                i = -333673077;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(1347837017);
                JoinAsPageForUnjoinedChannelBottomsheet joinAsPageForUnjoinedChannelBottomsheet = (JoinAsPageForUnjoinedChannelBottomsheet) this.A00;
                C202879jp c202879jp = JoinAsPageForUnjoinedChannelBottomsheet.A06;
                ((C118315hS) C273418w.A0D(joinAsPageForUnjoinedChannelBottomsheet.A04)).A0H(C0RG.A0Y, joinAsPageForUnjoinedChannelBottomsheet.A00, false);
                ((C209339xO) C273418w.A0D(joinAsPageForUnjoinedChannelBottomsheet.A05)).A00(C18P.A0L(joinAsPageForUnjoinedChannelBottomsheet), new C187208rO(joinAsPageForUnjoinedChannelBottomsheet, 23), "THREAD_VIEW_MESSAGE_AS_PAGE_BUTTON", joinAsPageForUnjoinedChannelBottomsheet.A00);
                i = 514391999;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-557450091);
                JoinAsPageForUnjoinedChannelBottomsheet joinAsPageForUnjoinedChannelBottomsheet2 = (JoinAsPageForUnjoinedChannelBottomsheet) this.A00;
                C202879jp c202879jp2 = JoinAsPageForUnjoinedChannelBottomsheet.A06;
                C273418w.A0G(joinAsPageForUnjoinedChannelBottomsheet2.A04);
                FbUserSession fbUserSession6 = joinAsPageForUnjoinedChannelBottomsheet2.fbUserSession;
                long j3 = joinAsPageForUnjoinedChannelBottomsheet2.A00;
                C24750yX.A0G(fbUserSession6, 0);
                C22369AkV.A08(Long.valueOf(j3), C18O.A0x("already_joined_as_member", ConstantsKt.CAMERA_ID_FRONT), 330, 30, C22369AkV.A00());
                joinAsPageForUnjoinedChannelBottomsheet2.A10();
                i = 1982627930;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(822394242);
                ((C09Z) this.A00).A0z();
                i = -1100468905;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-765381222);
                PublicChannelsThreadPreviewHintCardImplementation.A02((PublicChannelsThreadPreviewHintCardImplementation) this.A00);
                i = -121944036;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(633359617);
                PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = (PublicChannelsThreadPreviewHintCardImplementation) this.A00;
                ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
                Long lA12 = null;
                if (C2TH.A08(threadSummary)) {
                    C273418w.A0G(publicChannelsThreadPreviewHintCardImplementation.A03);
                    FbUserSession fbUserSession7 = publicChannelsThreadPreviewHintCardImplementation.A01;
                    String strA01 = PublicChannelsThreadPreviewHintCardImplementation.A01(publicChannelsThreadPreviewHintCardImplementation);
                    boolean zA03 = PublicChannelsThreadPreviewHintCardImplementation.A03(publicChannelsThreadPreviewHintCardImplementation);
                    C24750yX.A0G(fbUserSession7, 0);
                    C30185ECc.A0C(fbUserSession7, null, AbstractC93754aD.A0y("entry_point", strA01, C18N.A17("request_approval", String.valueOf(zA03))), 92, 20, 13);
                } else {
                    C118315hS c118315hS = (C118315hS) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A02);
                    FbUserSession fbUserSession8 = publicChannelsThreadPreviewHintCardImplementation.A01;
                    if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                        lA12 = AbstractC165607oQ.A12(threadKey);
                    }
                    String strA012 = PublicChannelsThreadPreviewHintCardImplementation.A01(publicChannelsThreadPreviewHintCardImplementation);
                    CO7 co7 = CO7.A0Y;
                    ThreadViewParams threadViewParams = publicChannelsThreadPreviewHintCardImplementation.A0C;
                    if (threadViewParams == null || (enumC28021Bz = threadViewParams.A0E) == null || (strName = enumC28021Bz.name()) == null) {
                        strName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    }
                    c118315hS.A0C(co7, fbUserSession8, lA12, strA012, strName);
                }
                C135196Vp c135196Vp = publicChannelsThreadPreviewHintCardImplementation.A0B;
                if (c135196Vp != null) {
                    c135196Vp.A00.A00 = true;
                    c135196Vp.A00();
                }
                PublicChannelsThreadPreviewHintCardImplementation.A02(publicChannelsThreadPreviewHintCardImplementation);
                i = 201486399;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(338817740);
                PollsDiscoverabilityNuxFragment pollsDiscoverabilityNuxFragment = (PollsDiscoverabilityNuxFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey3 = pollsDiscoverabilityNuxFragment.A00;
                if (threadKey3 == null) {
                    str = "threadKey";
                } else {
                    InterfaceC165037nE interfaceC165037nE = pollsDiscoverabilityNuxFragment.A01;
                    if (interfaceC165037nE != null) {
                        interfaceC165037nE.Cfe(GPQ.A01(threadKey3, new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKey3, null, null, null, false)));
                        pollsDiscoverabilityNuxFragment.A10();
                        i = -631186132;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "coreBindings";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 31:
                iA05 = C0DX.A05(-26588931);
                ((C8GI) ((ActiveCallControls) this.A00).A12.getValue()).A0g("TAP_ROOM_NAME");
                i = -855366403;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-1979422460);
                C197349Rh c197349Rh = ((RosterSheetHeaderView) this.A00).A00;
                if (C8r3.A0S(c197349Rh)) {
                    C273318u.A05(c197349Rh.A00, 66974);
                    Object objA0N = C8r3.A0N(c197349Rh);
                    C24750yX.A0K(objA0N, "null cannot be cast to non-null type android.view.View");
                    FbUserSession fbUserSession9 = c197349Rh.A01;
                    AbstractC165627oS.A0j(c197349Rh.A07).A0I();
                    GFX.A00((View) objA0N, fbUserSession9);
                }
                i = -542357510;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-1188899765);
                C176308Kz c176308Kz = (C176308Kz) ((AbstractC197339Rg) this.A00);
                if (C8r3.A0S(c176308Kz)) {
                    C208259uf c208259ufA00 = C176308Kz.A00(c176308Kz);
                    c208259ufA00.A0J = false;
                    C186868qk.A00(c208259ufA00, c176308Kz);
                }
                i = 2005914184;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(258590804);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                List listA07 = C8R2.A07(AbstractC186988qx.A01(AbstractC165627oS.A0t(anonymousClass473)));
                C8MN c8mn = (C8MN) AbstractC29061Hl.A06(anonymousClass473, 66074);
                InterfaceC22335Ajw interfaceC22335AjwDCe = ((InterfaceC22124Ag8) ((C8oM) AbstractC272018e.A05(66519)).A01.getValue()).DCe();
                long jBKY = interfaceC22335AjwDCe.BKY();
                interfaceC22335AjwDCe.AHB("remote_mute_requested");
                ImmutableSet immutableSetA02 = ImmutableSet.A02(listA07);
                C24750yX.A0C(immutableSetA02);
                c8mn.A05(immutableSetA02, Long.valueOf(jBKY));
                C8JM c8jm = (C8JM) AbstractC29061Hl.A06(anonymousClass473, 68187);
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Event: %s. Surface: %s.", "mute_all", "roster_sheet_drawer");
                C24750yX.A0C(strLocaleSafe);
                C8JM.A0A(c8jm, "roster_sheet_drawer", "mute_all", null, strLocaleSafe);
                i = -319240034;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(865332319);
                C191348zX c191348zX = (C191348zX) this.A00;
                int i2 = c191348zX.A04 == null ? 3 : 0;
                DrawerBehavior drawerBehavior = c191348zX.A05;
                if (drawerBehavior.A02 != 4) {
                    i2 = 4;
                }
                drawerBehavior.A05(i2);
                i = 204191028;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(1954195220);
                RtcGroupCountdownOverlay rtcGroupCountdownOverlay = (RtcGroupCountdownOverlay) this.A00;
                CountdownView countdownView = rtcGroupCountdownOverlay.A0B;
                if (countdownView != null && countdownView.A06) {
                    ImageButton imageButton = rtcGroupCountdownOverlay.A01;
                    if (imageButton != null) {
                        imageButton.setEnabled(false);
                    }
                    ((C191188zH) ((InterfaceC22288Aj8) rtcGroupCountdownOverlay.A03.get())).BfP("COUNTDOWN_CALL_CANCELLED");
                    CountdownView countdownView2 = rtcGroupCountdownOverlay.A0B;
                    if (countdownView2 != null) {
                        countdownView2.A06 = false;
                        ValueAnimator valueAnimator = countdownView2.A01;
                        C24750yX.A0F(valueAnimator);
                        valueAnimator.getAnimatedFraction();
                        ValueAnimator valueAnimator2 = countdownView2.A01;
                        C24750yX.A0F(valueAnimator2);
                        valueAnimator2.cancel();
                    }
                    C1921393t c1921393t = rtcGroupCountdownOverlay.A06;
                    if (c1921393t != null) {
                        AbstractC165627oS.A0v(((C1921193q) c1921393t.A00.A02.getValue()).A02).A0c();
                    }
                }
                i = -2112889547;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(-2063018621);
                C197969Vs c197969Vs = (C197969Vs) this.A00;
                C176298Ky c176298Ky = (C176298Ky) c197969Vs.A06.getValue();
                View view2 = c197969Vs.A00;
                if (view2 == null) {
                    str = "lockIcon";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                boolean zA1N = AnonymousClass001.A1N(view2.getVisibility());
                String str8 = c176298Ky.A06;
                if (str8 == null) {
                    throw AnonymousClass001.A0P("participantId == null");
                }
                C8MC c8mcAkI = AbstractC165617oR.A0V(c176298Ky.A04).AkI();
                if (c8mcAkI != null) {
                    C80023nd c80023ndA0M = C8r3.A0M(c176298Ky);
                    String str9 = c8mcAkI.A03.A03;
                    C24750yX.A0C(str9);
                    if (C8JG.A01(c80023ndA0M, str9)) {
                        AbstractC165627oS.A0k(c176298Ky.A03).Cyf(1);
                    } else {
                        AbstractC165627oS.A0v(c176298Ky.A02).A0p(str8, zA1N);
                    }
                    i = 295274081;
                }
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(510546551);
                C208749vw c208749vw = ((AnonymousClass994) this.A00).A02;
                if (c208749vw != null) {
                    c208749vw.A00();
                }
                i = -186680209;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-249111711);
                C208889wJ c208889wJ = ((C193629Bu) this.A00).A05;
                if (c208889wJ != null) {
                    c208889wJ.A00();
                }
                i = 355639446;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(-1275463268);
                C197329Rf c197329Rf = ((C193629Bu) this.A00).A02;
                if (c197329Rf != null && (abstractC91244NtA02 = ((C8GN) C273418w.A0D(c197329Rf.A07)).A02(((AbstractC191338zW) c197329Rf).A01)) != null) {
                    ((AnonymousClass463) C273418w.A0D(c197329Rf.A05)).A0F(c197329Rf.A01, c197329Rf.A02, abstractC91244NtA02);
                }
                i = 1868265712;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(-1863123191);
                C193629Bu c193629Bu = (C193629Bu) this.A00;
                C201229gi c201229gi = c193629Bu.A03;
                if (c201229gi != null) {
                    c201229gi.A00();
                }
                A5t.A00("VOICEMAIL_CANCEL_BUTTON_CLICKED");
                C208889wJ c208889wJ2 = c193629Bu.A05;
                if (c208889wJ2 != null) {
                    c208889wJ2.A00();
                }
                i = 1913476814;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-1501220448);
                C193629Bu c193629Bu2 = (C193629Bu) this.A00;
                C201229gi c201229gi2 = c193629Bu2.A03;
                if (c201229gi2 != null) {
                    c201229gi2.A00();
                }
                A5t.A00("VOICEMAIL_CANCEL_BUTTON_CLICKED");
                C208889wJ c208889wJ3 = c193629Bu2.A05;
                if (c208889wJ3 != null) {
                    c208889wJ3.A00();
                }
                i = 1703671017;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(1414193509);
                C193629Bu c193629Bu3 = (C193629Bu) this.A00;
                C197329Rf c197329Rf2 = c193629Bu3.A02;
                if (c197329Rf2 != null) {
                    C208889wJ c208889wJ4 = c193629Bu3.A05;
                    C0X0 c0x0 = c193629Bu3.mFragmentManager;
                    C24750yX.A0C(c0x0);
                    AbstractC165627oS.A0l(c197329Rf2.A08).BfP("QUICK_FOLLOW_UP");
                    if (c208889wJ4 != null) {
                        C8G2.A02(c208889wJ4.A01);
                    }
                    C80113nm c80113nm = ((AbstractC191338zW) c197329Rf2).A00;
                    AbstractC186988qx abstractC186988qx = AbstractC165607oQ.A0u(c80113nm).A00;
                    if (abstractC186988qx == null || (callModelA01 = C8QN.A01(abstractC186988qx)) == null || (list = callModelA01.remoteParticipants) == null) {
                        list = C17700kr.A00;
                    }
                    boolean zA1W = AbstractC165627oS.A1W(list.size(), 1);
                    new D4Y(c197329Rf2.A01, c0x0, c197329Rf2.A02, AbstractC165627oS.A0o(c197329Rf2.A06), c80113nm).A01(new C22431AlV(17, c208889wJ4, c197329Rf2, zA1W), new C22400Al0(19, c197329Rf2, c208889wJ4, zA1W), true);
                }
                i = -1260938451;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-123634266);
                C206069q1 c206069q1 = ((C193599Br) this.A00).A03;
                if (c206069q1 != null) {
                    C8G2 c8g23 = c206069q1.A00;
                    C8GH c8gh = c8g23.A0E;
                    if (c8gh != null) {
                        if (((C8LI) C273418w.A0D(c8gh.A0c)).A04()) {
                            C8GH.A02(c8gh);
                            C8r3.A0M(c8gh).A00(CallModel.class);
                        }
                        C8G2.A02(c8g23);
                        C8G2.A03(c8g23);
                    }
                    AbstractC165607oQ.A1C();
                    throw C0RU.createAndThrow();
                }
                i = 413445026;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(1093347966);
                new C14530dk().Bd4(((C41681s6) this.A00).A0C, AbstractC93734aB.A0H(AbstractC22351AkC.A00(7)));
                i = -1922035250;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(2008833568);
                C193599Br c193599Br = (C193599Br) this.A00;
                View view3 = c193599Br.A02;
                if (view3 == null) {
                    i = -514337747;
                } else {
                    Set set = c193599Br.A0A;
                    if (set.isEmpty() || c193599Br.A07) {
                        i = 169821416;
                    } else {
                        C205549p2 c205549p2 = (C205549p2) C273418w.A0D(c193599Br.A09);
                        String str10 = c193599Br.A04;
                        String str11 = (String) c193599Br.A0B.getValue();
                        Long lA0g = AbstractC18180ln.A0g(c193599Br.A05);
                        List listA0m = AbstractC12100Xa.A0m(set);
                        boolean zA0V = C24750yX.A0V(str10, str11);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205549p2.A00), "page_rtc_reported_outcomes_survey_submit");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("page_id", str10);
                            c62112rgA0A.A7f("local_call_id", str11);
                            c62112rgA0A.A6X("peer_id", lA0g);
                            c62112rgA0A.A7u("survey_selected_options", listA0m);
                            c62112rgA0A.Beo();
                        }
                        ((TextView) view3.findViewById(R.id._name_removed__res_0x7f0b126d)).setText(2132034001);
                        view3.findViewById(R.id._name_removed__res_0x7f0b1881).setVisibility(4);
                        C206069q1 c206069q12 = c193599Br.A03;
                        if (c206069q12 != null) {
                            C8G2.A04(c206069q12.A00);
                        }
                        c193599Br.A07 = zA0V;
                        i = -1775001825;
                    }
                }
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(595856105);
                C8Km c8Km = (C8Km) ((ExpressionListHeader) this.A00).A08.getValue();
                C8Km.A01(AbstractC165627oS.A0h(((C91K) C273418w.A0D(c8Km.A07)).A03).A0D(), c8Km, C0RG.A00);
                C8Km.A02(c8Km);
                i = 947431408;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(1527859623);
                SidebarView sidebarView = (SidebarView) this.A00;
                ((TFE) sidebarView.A0M.getValue()).A00();
                ((C197389Rl) sidebarView.A0O.getValue()).A0d(C0RG.A00);
                i = 1018765229;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(-1013574834);
                IncomingCallButtonsView incomingCallButtonsView = (IncomingCallButtonsView) this.A00;
                C1928197v c1928197v = incomingCallButtonsView.A00;
                if (c1928197v != null) {
                    c1928197v.A01(incomingCallButtonsView.A01);
                }
                i = -1899745085;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(1839524604);
                C1928197v c1928197v2 = ((IncomingCallButtonsView) this.A00).A00;
                if (c1928197v2 != null) {
                    c1928197v2.A00();
                }
                i = -1351928596;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(32350022);
                C1928197v c1928197v3 = ((IncomingCallButtonsView) this.A00).A00;
                if (c1928197v3 != null) {
                    C1927997q c1927997q = c1928197v3.A00;
                    C176148Kd c176148Kd = (C176148Kd) c1927997q.A09.getValue();
                    if (c176148Kd == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C0X0 c0x02 = c1927997q.mFragmentManager;
                    C24750yX.A0C(c0x02);
                    MigColorScheme migColorScheme2 = (MigColorScheme) c1927997q.A08.getValue();
                    C80113nm c80113nmA02 = AbstractC79973nY.A02(C8J1.A02(c1927997q));
                    C24750yX.A0H(migColorScheme2, 1, c80113nmA02);
                    D4Y d4y = new D4Y(c176148Kd.A00, c0x02, c176148Kd.A01, migColorScheme2, c80113nmA02);
                    AbstractC186988qx abstractC186988qx2 = C8r3.A0M(c176148Kd).A00;
                    if (abstractC186988qx2 == null || (callModelA012 = C8QN.A01(abstractC186988qx2)) == null || (list2 = callModelA012.remoteParticipants) == null) {
                        list2 = C17700kr.A00;
                    }
                    boolean z = list2.size() > 1;
                    d4y.A01(new C22430AlU(14, c176148Kd, z), new C22409Al9(10, c176148Kd, z), false);
                }
                i = 1859137226;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA05 = C0DX.A05(1358130515);
                EndedCallButtonsView endedCallButtonsView = (EndedCallButtonsView) this.A00;
                C98Y c98y = endedCallButtonsView.A00;
                if (c98y != null && (c1928998d = c98y.A00.A00) != null) {
                    C8G2 c8g24 = c1928998d.A00;
                    C8G2.A02(c8g24);
                    C8G2.A03(c8g24);
                }
                String strA013 = C8J1.A01(endedCallButtonsView);
                AbstractC191478zr abstractC191478zr = (AbstractC191478zr) AbstractC165627oS.A0q(strA013).A00(AbstractC191478zr.class);
                ThreadKey threadKey4 = abstractC191478zr != null ? abstractC191478zr.A00 : null;
                A2P a2p = (A2P) C273418w.A0D(endedCallButtonsView.A04);
                String strA0r2 = threadKey4 != null ? AbstractC165617oR.A0r(threadKey4.A02) : null;
                String str12 = "";
                if (strA0r2 == null) {
                    strA0r2 = "";
                }
                if (threadKey4 != null && (strA0r = AbstractC165617oR.A0r(threadKey4.A05)) != null) {
                    str12 = strA0r;
                }
                a2p.A03(strA0r2, strA013, str12);
                i = -805459875;
                C0DX.A0B(i, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(-1686654527);
                InterfaceC21972AdV interfaceC21972AdV = ((ParticipantOverflowPill) this.A00).A02;
                if (interfaceC21972AdV != null) {
                    interfaceC21972AdV.CK6();
                }
                i = -404506991;
                C0DX.A0B(i, iA05);
                return;
            case 54:
                iA05 = C0DX.A05(1335247134);
                i = 716542580;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(-1964407472);
                C190448xy c190448xy = (C190448xy) this.A00;
                C53F c53f = C190448xy.A0T;
                C273418w.A0G(c190448xy.A0K);
                C176128Kb c176128Kb = (C176128Kb) c190448xy.A0P.getValue();
                if (C8r3.A0S(c176128Kb)) {
                    if (((C8HQ) C176128Kb.A02(c176128Kb)).A02 == 2) {
                        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(c176128Kb.A0U));
                        C8Pz.A00(c8Pz).A04(c8Pz.A04, "tap_to_go_back_to_grid", "SCREEN_SHARING");
                        C176128Kb.A02(c176128Kb).Cyf(1);
                    } else if (((C8HQ) C176128Kb.A02(c176128Kb)).A02 == 1) {
                        UserKey userKey = c176128Kb.A0f.A06;
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c176128Kb.A0G);
                        if (userKey != null) {
                            c0m4A0I.get();
                            C03S.A01(C18N.A17("user_id", userKey.f3830id));
                            GridModel gridModel = (GridModel) AbstractC186988qx.A04(GridModel.CONVERTER, AbstractC165637oT.A0k(c176128Kb.A0R));
                            C8MU c8mu = ((C8RG) C273418w.A0D(c176128Kb.A0Q)).A00;
                            if (c8mu != null && (gridApiAqb = c8mu.A02.Aqb()) != null && gridModel != null) {
                                String str13 = userKey.f3830id;
                                C24750yX.A0C(str13);
                                Collection collection = gridModel.explicitlyPinnedPeerIds;
                                if (collection == null) {
                                    collection = C17700kr.A00;
                                }
                                Iterator it = collection.iterator();
                                boolean z2 = false;
                                while (it.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it);
                                    if (C24750yX.areEqual(strA0h, str13)) {
                                        z2 = true;
                                    } else {
                                        gridApiAqb.performPinningAction(strA0h, 1);
                                    }
                                }
                                if (!z2) {
                                    gridApiAqb.performPinningAction(str13, 0);
                                }
                            }
                            C8BY c8byA0v = AbstractC165627oS.A0v(c176128Kb.A0A);
                            String str14 = userKey.f3830id;
                            C24750yX.A0C(str14);
                            c8byA0v.A0p(str14, true);
                            C8Pz c8Pz2 = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(c176128Kb.A0U));
                            C8Pz.A00(c8Pz2).A04(c8Pz2.A04, "tap_expand_button", "SCREEN_SHARING");
                            C176128Kb.A02(c176128Kb).Cyf(2);
                        }
                    }
                }
                i = -1644434210;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-1107739337);
                C190448xy c190448xy2 = (C190448xy) this.A00;
                C53F c53f2 = C190448xy.A0T;
                C176128Kb c176128Kb2 = (C176128Kb) c190448xy2.A0P.getValue();
                if (C8r3.A0S(c176128Kb2)) {
                    C98E c98e = c176128Kb2.A0f;
                    if (c98e.A06 != null) {
                        C200239dl c200239dl = (C200239dl) c176128Kb2.A0n.getValue();
                        UserKey userKey2 = c98e.A06;
                        if (userKey2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C98H c98h = c176128Kb2.A0e;
                        C24750yX.A0G(c98h, 1);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable(AbstractC36434HSp.A00(382), userKey2);
                        UserActionsDialogFragment userActionsDialogFragment = new UserActionsDialogFragment();
                        userActionsDialogFragment.setArguments(bundleA0G);
                        c200239dl.A02 = userActionsDialogFragment;
                        userActionsDialogFragment.A09 = new ADQ(c98h);
                        C8QY c8qy = (C8QY) C273418w.A0D(c200239dl.A01);
                        UserActionsDialogFragment userActionsDialogFragment2 = c200239dl.A02;
                        if (userActionsDialogFragment2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c8qy.A00(userActionsDialogFragment2, "user_actions_tag");
                    }
                }
                i = -606522120;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-1730485596);
                ((Function0) this.A00).invoke();
                i = -1130290728;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(-1602799624);
                GroupEscalationImplementation groupEscalationImplementation = (GroupEscalationImplementation) this.A00;
                AbstractC165637oT.A0n().A04(AbstractC165627oS.A0l(groupEscalationImplementation.A02).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_NOTIFICATION_TAPPED", "CALL_UI");
                C8JU c8ju = (C8JU) C273418w.A0D(groupEscalationImplementation.A03);
                UserKey userKey3 = c8ju.A00;
                if (userKey3 != null) {
                    c8ju.A0E.add(userKey3);
                }
                c8ju.A02(true);
                i = -33364097;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(1388354494);
                LowBatteryNotificationImplementation lowBatteryNotificationImplementation = (LowBatteryNotificationImplementation) this.A00;
                ((C191188zH) AbstractC165627oS.A0m(lowBatteryNotificationImplementation.A06)).BhY("LOW_BATTERY_NOTIFICATION_TURN_CAMERA_OFF", null, false);
                AbstractC165627oS.A0v(((C8GQ) C273418w.A0D(lowBatteryNotificationImplementation.A02)).A00).A0j(C0RG.A0C, "LowBatteryNotificationImplementation");
                i = 238239718;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(1787871191);
                ModeratorControlsImplementation moderatorControlsImplementation = (ModeratorControlsImplementation) this.A00;
                AbstractC165627oS.A0v(moderatorControlsImplementation.A01).A07.A02(false);
                if (AbstractC165637oT.A0m(moderatorControlsImplementation.A03).A0Q) {
                    C8JM c8jm2 = (C8JM) C273418w.A0D(moderatorControlsImplementation.A09);
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("Event: %s. Surface: %s. Unmute from Notification", "mute_tap", "notification");
                    C24750yX.A0C(strLocaleSafe2);
                    C8JM.A0A(c8jm2, "notification", "self_unmute_on_notification", null, strLocaleSafe2);
                } else {
                    AbstractC165627oS.A0m(moderatorControlsImplementation.A07).BhY("TOGGLE_MUTE", ImmutableMap.m424of((Object) "moderator_controls_surface", (Object) "NOTIFICATION"), false);
                }
                i = -856146555;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(-1204669217);
                RaiseHandImplementation raiseHandImplementation = (RaiseHandImplementation) this.A00;
                ((C209419xX) C273418w.A0D(raiseHandImplementation.A02)).A01(C0RG.A0j);
                ((C190238xc) C273418w.A0D(raiseHandImplementation.A03)).A03(false);
                i = 538467630;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(1152313787);
                C197369Rj c197369Rj = (C197369Rj) ((C197609Tn) this.A00).A0B.getValue();
                C8GT c8gt = (C8GT) C273418w.A0D(c197369Rj.A0A);
                String str15 = ((AbstractC191338zW) c197369Rj).A01;
                if (c8gt.A05(str15)) {
                    ((InterfaceC22282Aj2) C273418w.A0D(c197369Rj.A09)).BhC("self_view");
                    ((C8GT) C273418w.A0D(c197369Rj.A0A)).A04(str15, C0RG.A01);
                }
                i = -881972589;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(1104966377);
                ((A5X) ((C193609Bs) this.A00).A05.getValue()).A03();
                i = -1597620510;
                C0DX.A0B(i, iA05);
                return;
            case 64:
                iA05 = C0DX.A05(1701137379);
                A5X a5x = (A5X) ((C193609Bs) this.A00).A05.getValue();
                C9RW c9rw = new C9RW();
                c9rw.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A5X.A02(a5x, c9rw);
                C9HS c9hs = a5x.A09;
                String str16 = c9hs.A00;
                String str17 = c9hs.A01;
                C24750yX.A0H(str16, 1, str17);
                AbstractC78323kT.A00(EnumC78313kS.A1H, null, str16, null, C18O.A0x("ongoing_local_call_id", str17));
                InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str16);
                if (interfaceC186928qqA0U != null && (callApiAZD = interfaceC186928qqA0U.AZD()) != null) {
                    callApiAZD.end(0, "decline_multi_call_fullscreen_action", true);
                }
                i = 891874172;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(19146492);
                View.OnClickListener onClickListener2 = (View.OnClickListener) this.A00;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                i = 171759399;
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(2091367528);
                View.OnClickListener onClickListener3 = (View.OnClickListener) this.A00;
                if (onClickListener3 != null) {
                    onClickListener3.onClick(view);
                }
                i = 899182045;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(2144636420);
                C195859Lg c195859Lg = (C195859Lg) this.A00;
                ThreadKey threadKey5 = c195859Lg.A03;
                if (threadKey5 != null) {
                    SidechatsGenericNuxFragment.A04.A00(c195859Lg.A00, CL9.A05, threadKey5);
                    A0O a0o2 = (A0O) C272118f.A01(69537);
                    FbUserSession fbUserSession10 = c195859Lg.A01;
                    long jA0w = threadKey5.A0w();
                    C24750yX.A0G(fbUserSession10, 0);
                    A0O.A00(a0o2).A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(jA0w), null, "question", "sidechat_mustache_link", "contextual_upsell_mustache", "thread_view", null, null));
                }
                i = 1435692492;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(-1372077290);
                ForwardFrictionBottomSheetFragment forwardFrictionBottomSheetFragment = ((C31927Evt) this.A00).A01.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C200689fd c200689fd = forwardFrictionBottomSheetFragment.A02;
                if (c200689fd != null) {
                    C273418w.A0G(c200689fd.A04);
                    FbUserSession fbUserSession11 = c200689fd.A03;
                    C9ZE c9ze = c200689fd.A01;
                    String str18 = c200689fd.A07;
                    EnumC140696i7 enumC140696i7 = c200689fd.A02;
                    C24750yX.A0G(fbUserSession11, 0);
                    AbstractC165647oU.A0y(c9ze, enumC140696i7, C18O.A0A(AbstractC93754aD.A0K(), "mwb_inform_treatment_intervention_share"), str18, 174);
                    InterfaceC22005Ae2 interfaceC22005Ae2 = c200689fd.A06;
                    if (interfaceC22005Ae2 != null) {
                        interfaceC22005Ae2.CU8();
                    }
                    c200689fd.A08 = false;
                    ForwardFrictionBottomSheetFragment forwardFrictionBottomSheetFragment2 = c200689fd.A05;
                    if (forwardFrictionBottomSheetFragment2 != null) {
                        forwardFrictionBottomSheetFragment2.A0z();
                    }
                    i = 1284577000;
                    C0DX.A0B(i, iA05);
                    return;
                }
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            case 69:
                iA05 = C0DX.A05(543623267);
                ((Function0) this.A00).invoke();
                i = -90914021;
                C0DX.A0B(i, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(2120246961);
                ((C9L4) this.A00).A03.invoke();
                i = -1434331166;
                C0DX.A0B(i, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(-1189058691);
                C206339qZ c206339qZ = ((C9LR) this.A00).A02;
                if (c206339qZ != null) {
                    GeneratedStickerBottomSheetDialogFragment generatedStickerBottomSheetDialogFragment = c206339qZ.A00;
                    generatedStickerBottomSheetDialogFragment.A10();
                    CHG chg5 = MigBottomSheetDialogFragment.A00;
                    InterfaceC22025AeN interfaceC22025AeN = generatedStickerBottomSheetDialogFragment.A00;
                    if (interfaceC22025AeN != null) {
                        interfaceC22025AeN.C7Z();
                    }
                }
                i = 1191845613;
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(-331321911);
                VoiceTranscriptionNuxFragment voiceTranscriptionNuxFragment = (VoiceTranscriptionNuxFragment) this.A00;
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                voiceTranscriptionNuxFragment.A01 = true;
                voiceTranscriptionNuxFragment.A0z();
                i = 1368498213;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(-164116791);
                VoiceTranscriptionNuxFragment voiceTranscriptionNuxFragment2 = (VoiceTranscriptionNuxFragment) this.A00;
                CHG chg7 = MigBottomSheetDialogFragment.A00;
                voiceTranscriptionNuxFragment2.A01 = true;
                voiceTranscriptionNuxFragment2.A0z();
                i = 89462041;
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA05 = C0DX.A05(116875728);
                A2I a2i = (A2I) this.A00;
                EnumC139026fD enumC139026fD = a2i.A04;
                EnumC139026fD enumC139026fD2 = EnumC139026fD.A03;
                C207779tY c207779tY = a2i.A03;
                if (enumC139026fD == enumC139026fD2) {
                    if (c207779tY != null) {
                        C41681s6 c41681s6 = c207779tY.A00;
                        InterfaceC22236AiG interfaceC22236AiG = c207779tY.A01;
                        C137236bs c137236bs = c207779tY.A03;
                        C209579xs c209579xs = c207779tY.A02;
                        interfaceC22236AiG.CJP();
                        if (c137236bs != null) {
                            AbstractC167517se.A02(c137236bs, RequestPlaybackPause.A03);
                        }
                        EnumC139026fD enumC139026fD3 = EnumC139026fD.A04;
                        C9Q6.A06(c41681s6, c209579xs, enumC139026fD3);
                        C9Q6.A06(c41681s6, c209579xs, enumC139026fD3);
                    }
                } else if (c207779tY != null) {
                    C41681s6 c41681s62 = c207779tY.A00;
                    InterfaceC22236AiG interfaceC22236AiG2 = c207779tY.A01;
                    C137236bs c137236bs2 = c207779tY.A03;
                    C209579xs c209579xs2 = c207779tY.A02;
                    interfaceC22236AiG2.CKK();
                    if (c137236bs2 != null) {
                        AbstractC167517se.A02(c137236bs2, RequestPlaybackPlay.A03);
                    }
                    C9Q6.A06(c41681s62, c209579xs2, enumC139026fD2);
                    C9Q6.A06(c41681s62, c209579xs2, enumC139026fD2);
                }
                i = -959443911;
                C0DX.A0B(i, iA05);
                return;
            case 75:
                iA05 = C0DX.A05(-1105602881);
                AbstractC272018e.A05(68575);
                C207789tZ c207789tZ = (C207789tZ) this.A00;
                InterfaceC90084Ig interfaceC90084Ig = c207789tZ.A01;
                ThreadKey threadKey6 = c207789tZ.A00;
                String str19 = c207789tZ.A02;
                C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
                if (c0x0BjJ != null) {
                    C157627aL.A00(c0x0BjJ, threadKey6, str19);
                }
                i = -628938802;
                C0DX.A0B(i, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(-447910869);
                ((C9LV) this.A00).A04.invoke();
                i = 1003929348;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(571183085);
                C8tG c8tG = (C8tG) this.A00;
                C28051Cd c28051Cd = C8tG.A0X;
                Integer num4 = c8tG.A0E;
                C24750yX.A0G(num4, 0);
                c8tG.A0E = C0RG.A00(3)[(num4.intValue() + 1) % C0RG.A00(3).length];
                C48c c48cA0A2 = C273418w.A0A(c8tG.A0M);
                c48cA0A2.Ck6(C8tG.A0X, C8tH.A00(c8tG.A0E));
                c48cA0A2.commit();
                InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
                if (interfaceC21908AcS != null) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(AbstractC187088rA.A02(interfaceC21908AcS));
                    Uri uri = ((C6BT) ((C131016Ek) interfaceC21908AcS).A00).A01;
                    long j4 = (long) ((seconds * c8tG.A00) / 100.0f);
                    InterfaceC22258Aie interfaceC22258Aie = c8tG.A04;
                    if (interfaceC22258Aie != null) {
                        int iIntValue = c8tG.A0E.intValue();
                        if (iIntValue == 0) {
                            c9zr = C9ZR.SPEED_1X;
                        } else if (iIntValue == 1) {
                            c9zr = C9ZR.SPEED_1_5X;
                        } else {
                            if (iIntValue != 2) {
                                throw C18N.A16();
                            }
                            c9zr = C9ZR.SPEED_2X;
                        }
                        interfaceC22258Aie.BgX(uri, AbstractC77253iK.A00(c8tG.A01), c9zr, j4, seconds);
                    }
                }
                C8tG.A02(c8tG);
                i = -883923266;
                C0DX.A0B(i, iA05);
                return;
        }
    }
}
