package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.appointments.plugins.xmactas.disclosurecta.ServicesBookingLiabilityDisclosureAdminMessageCta;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.plugins.businessinitiatedcalling.admintextfrommissedcallsdontallowcalls.DontAllowCallsTextUpdateBusinessCallingPermissionHandler;
import com.facebook.messaging.business.plugins.businessinitiatedcalling.admintextupdatepermission.BicAdminTextUpdatePermissionXMAHandler;
import com.facebook.messaging.business.plugins.ctmadcontext.adminmessagecta.AdContextAdminMessageCta;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.CTMOptInImplementation;
import com.facebook.messaging.business.plugins.p2bdifferentiation.adminmessagecta.P2BPrivacyDisclosureAdminMessageCta;
import com.facebook.messaging.business.plugins.usercontrols.p2busercontrols.P2bUserControlsImplementation;
import com.facebook.messaging.channels.plugins.pause.adminpausedchannelhintcard.AdminPausedChannelHintCardImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausedgroupthreadhintcard.PausedGroupThreadHintCardImplementation;
import com.facebook.messaging.customthreads.plugins.core.theme.adminmessagecta.ChangeThemeAdminMessageCta;
import com.facebook.messaging.cutover.plugins.dualthreadcutovercomposerblock.DualThreadCutoverComposerBlockImplementation;
import com.facebook.messaging.games.plugins.cta.subscribebot.SubscribeBotCtaImplementation;
import com.facebook.messaging.games.plugins.cta.unsubscribebot.UnsubscribeBotCtaImplementation;
import com.facebook.messaging.integrity.plugins.featurelimits.hintcard.MessengerOnlyAccountsHintCardImplementation;
import com.facebook.messaging.leadoutcomes.plugins.automarkaslead.adminmessagecta.AutoMarkAsLeadAdminMessageCta;
import com.facebook.messaging.leadoutcomes.plugins.leadforms.optoutadmintext.LeadFormOptOutAdminMessageCta;
import com.facebook.messaging.magicwords.plugins.production.adminmessagecta.MagicWordsAdminMessageCta;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.publicchats.plugins.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.rtc.incall.impl.actionbar.LeaveCallScreenButton;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.incall.impl.widgets.CallStatusView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.plugins.adminmessagecta.SharedAlbumAdminMessageCta;
import com.facebook.messaging.sharedalbum.plugins.renameadmincta.SharedAlbumRenameAdminCta;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.facialrecognition.messagerestriction.plugins.composer.facerechintcard.FaceRecFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.cannotreply.hintcard.CannotReplyHintCardImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerEvent;
import com.facebook.xapp.messaging.message.click.logging.event.ShareButtonClickedEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet.SafetyInterventionBottomSheetFragment;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.8r4 */
/* loaded from: classes5.dex */
public final class C8r4 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f468$t;
    public final Object A00;

    @NeverInline
    public C8r4(Object obj, int i) {
        this.f468$t = i;
        this.A00 = obj;
    }

    public static C8r4 A00(Object obj, int i) {
        return new C8r4(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x09a3  */
    /* JADX WARN: Type inference failed for: r1v127, types: [com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerEvent] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        int iA05;
        int i;
        User user;
        int i2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        String str;
        Long lValueOf;
        Long lValueOf2;
        ThreadSummary threadSummary;
        switch (this.f468$t) {
            case 0:
                iA05 = C0DX.A05(-1297405169);
                ServicesBookingLiabilityDisclosureAdminMessageCta servicesBookingLiabilityDisclosureAdminMessageCta = (ServicesBookingLiabilityDisclosureAdminMessageCta) this.A00;
                AbstractC76803hP.A06().A0A(servicesBookingLiabilityDisclosureAdminMessageCta.A00, servicesBookingLiabilityDisclosureAdminMessageCta.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, AbstractC165607oQ.A0D("com.bloks.www.biim.appointment.legal_disclaimer").A00(), 40, 75);
                i = -1268146092;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(990193112);
                C171117yn c171117yn = ((C171067yi) this.A00).A00;
                if (c171117yn != null) {
                    c171117yn.A00.A09(null);
                }
                i = 825400031;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(1757406844);
                DontAllowCallsTextUpdateBusinessCallingPermissionHandler dontAllowCallsTextUpdateBusinessCallingPermissionHandler = (DontAllowCallsTextUpdateBusinessCallingPermissionHandler) this.A00;
                FbUserSession fbUserSession = dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A01;
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 67180);
                long jA0w = dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A03.A0w();
                long jA01 = AbstractC76803hP.A01(fbUserSession);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59011Tgi(0, jA0w, jA01, mailboxFeature, mailboxFutureImplA04), false);
                i = 2123771848;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-750385561);
                BicAdminTextUpdatePermissionXMAHandler bicAdminTextUpdatePermissionXMAHandler = (BicAdminTextUpdatePermissionXMAHandler) this.A00;
                FbUserSession fbUserSession2 = bicAdminTextUpdatePermissionXMAHandler.A02;
                Context context = bicAdminTextUpdatePermissionXMAHandler.A00;
                LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession2);
                String strA0g = C18O.A0g(bicAdminTextUpdatePermissionXMAHandler.A04);
                String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                mapA0w.put("bic_permission_change_action_type", bicAdminTextUpdatePermissionXMAHandler.A03.A02);
                mapA0w.put("page_id", strA0g);
                bitSetA1D.set(0);
                mapA0w.put("user_id", str2);
                bitSetA1D.set(1);
                if (bitSetA1D.nextClearBit(0) < 2) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                AbstractC165637oT.A0s(null, "com.bloks.www.ctx.gbg.bic_update_permission_async_controller", mapA0w, mapA0w2).A00(context, lAoA00);
                i = -1423507386;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1803448943);
                AdContextAdminMessageCta adContextAdminMessageCta = (AdContextAdminMessageCta) this.A00;
                FbUserSession fbUserSession3 = adContextAdminMessageCta.A00;
                C94T c94t = adContextAdminMessageCta.A02;
                ThreadKey threadKey3 = adContextAdminMessageCta.A04;
                Integer num = adContextAdminMessageCta.A03.A01;
                if (num != null) {
                    ((C2S9) C1C7.A05(fbUserSession3, 65705)).A00(new C190858yi(0, fbUserSession3, threadKey3, c94t), num.intValue());
                }
                i = -1536699362;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-572524323);
                CTMOptInImplementation cTMOptInImplementation = (CTMOptInImplementation) this.A00;
                FbUserSession fbUserSession4 = cTMOptInImplementation.A02;
                Context context2 = cTMOptInImplementation.A00;
                ThreadSummary threadSummary2 = cTMOptInImplementation.A05;
                if (threadSummary2 != null) {
                    HVy hVy = NotificationMessageManageParam.CREATOR;
                    NotificationMessageManageParam notificationMessageManageParam = new NotificationMessageManageParam(null, FiL.A00(C0RG.A01));
                    C6UH c6uh = (C6UH) C273418w.A0D(cTMOptInImplementation.A03);
                    ThreadKey threadKey4 = threadSummary2.A0i;
                    C24750yX.A0C(threadKey4);
                    c6uh.A00(context2, cTMOptInImplementation.A01, fbUserSession4, notificationMessageManageParam, threadKey4, threadSummary2, AnonymousClass001.A0K(), null);
                }
                i = -1328634489;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(-915882171);
                P2BPrivacyDisclosureAdminMessageCta p2BPrivacyDisclosureAdminMessageCta = (P2BPrivacyDisclosureAdminMessageCta) this.A00;
                ((C208309uk) AbstractC272018e.A05(67857)).A00(p2BPrivacyDisclosureAdminMessageCta.A00, p2BPrivacyDisclosureAdminMessageCta.A01, p2BPrivacyDisclosureAdminMessageCta.A02, "ADMIN_TEXT");
                i = 514446200;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(2065365252);
                P2bUserControlsImplementation p2bUserControlsImplementation = (P2bUserControlsImplementation) this.A00;
                ThreadKey threadKey5 = p2bUserControlsImplementation.A04;
                if (ThreadKey.A0q(threadKey5)) {
                    Context context3 = p2bUserControlsImplementation.A00;
                    ((C2BR) C273318u.A05(context3, 66826)).A00(context3, p2bUserControlsImplementation.A02, AbstractC93744aC.A0P(threadKey5.A0w())).A01(new C21188ABs(p2bUserControlsImplementation, 0));
                }
                i = 782674456;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1373484795);
                AdminPausedChannelHintCardImplementation adminPausedChannelHintCardImplementation = (AdminPausedChannelHintCardImplementation) this.A00;
                FbUserSession fbUserSession5 = adminPausedChannelHintCardImplementation.A01;
                ThreadSummary threadSummary3 = adminPausedChannelHintCardImplementation.A02;
                if (threadSummary3 != null) {
                    AbstractC272018e.A05(100439);
                    Context context4 = adminPausedChannelHintCardImplementation.A00;
                    new C34384GKz(context4, "thread_view").A02(context4, fbUserSession5, threadSummary3);
                    ThreadKey threadKey6 = threadSummary3.A0i;
                    if (threadKey6.A17()) {
                        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(threadSummary3.A0g), String.valueOf(threadSummary3.A06), threadKey6.toString(), null, "resume_chat_button", "thread_view", "resume_chat_initiated", null, null, null));
                    }
                    if (C2TH.A08(threadSummary3)) {
                        ((C30185ECc) C272118f.A01(100340)).A0K(fbUserSession5, "messenger", "thread_view", threadKey6.A04);
                    }
                }
                i = 362710292;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(1868563583);
                PausedGroupThreadHintCardImplementation pausedGroupThreadHintCardImplementation = (PausedGroupThreadHintCardImplementation) this.A00;
                C27800D4x c27800D4x = (C27800D4x) AbstractC272018e.A05(83051);
                FbUserSession fbUserSession6 = pausedGroupThreadHintCardImplementation.A01;
                ThreadSummary threadSummary4 = pausedGroupThreadHintCardImplementation.A03;
                c27800D4x.A01(pausedGroupThreadHintCardImplementation.A00, fbUserSession6, String.valueOf(threadSummary4 != null ? Long.valueOf(threadSummary4.A06) : null));
                i = -1089196081;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(7156215);
                ((C137276c1) this.A00).A01();
                i = -1583057921;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-863977198);
                ChangeThemeAdminMessageCta changeThemeAdminMessageCta = (ChangeThemeAdminMessageCta) this.A00;
                GSY gsy = (GSY) C273418w.A0D(changeThemeAdminMessageCta.A02);
                ThreadKey threadKey7 = changeThemeAdminMessageCta.A06;
                gsy.A06(threadKey7, "admin_msg");
                C273418w.A0G(changeThemeAdminMessageCta.A03);
                C0X0 c0x0 = changeThemeAdminMessageCta.A00;
                InterfaceC187048r6 interfaceC187048r6 = changeThemeAdminMessageCta.A04;
                C157397Zw.A00(c0x0, EnumC680338f.A03, threadKey7, interfaceC187048r6.AiP(), interfaceC187048r6.B0P(), interfaceC187048r6.BIk(), "admin_msg");
                i = -2120752221;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(-1490720361);
                DualThreadCutoverComposerBlockImplementation dualThreadCutoverComposerBlockImplementation = (DualThreadCutoverComposerBlockImplementation) this.A00;
                ThreadSummary threadSummary5 = dualThreadCutoverComposerBlockImplementation.A02;
                if (threadSummary5 == null || threadSummary5.A1B == null || (user = dualThreadCutoverComposerBlockImplementation.A05) == null) {
                    C18960nH.A0E("DualThreadCutoverComposerBlockImplementation", "threadSummary?.participants is null");
                    i = 1161938787;
                } else {
                    ((AdvancedCryptoThreadOpener) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 82943)).A04(dualThreadCutoverComposerBlockImplementation.A00, EnumC28021Bz.A0r, user);
                    i = 291885958;
                }
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-1861989307);
                SubscribeBotCtaImplementation subscribeBotCtaImplementation = (SubscribeBotCtaImplementation) this.A00;
                ((C9T5) C273418w.A0D(subscribeBotCtaImplementation.A02)).A00(0, subscribeBotCtaImplementation.A04.A02);
                i = -1341582765;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(1689576819);
                UnsubscribeBotCtaImplementation unsubscribeBotCtaImplementation = (UnsubscribeBotCtaImplementation) this.A00;
                ((C9T5) AbstractC29061Hl.A06(unsubscribeBotCtaImplementation.A00, 67111)).A00(1, unsubscribeBotCtaImplementation.A02.A02);
                i = 1397712057;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(-2117680624);
                ((InterfaceC165037nE) this.A00).CgB(1012);
                i = 1151050912;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-734027720);
                GTB gtb = (GTB) AbstractC272018e.A05(101283);
                MessengerOnlyAccountsHintCardImplementation messengerOnlyAccountsHintCardImplementation = (MessengerOnlyAccountsHintCardImplementation) this.A00;
                gtb.A0B(messengerOnlyAccountsHintCardImplementation.A00, AbstractC93734aB.A0H("https://www.messenger.com/messenger_only/migration/terms_updated/"), messengerOnlyAccountsHintCardImplementation.A01);
                i = -361763672;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(-743502345);
                AutoMarkAsLeadAdminMessageCta autoMarkAsLeadAdminMessageCta = (AutoMarkAsLeadAdminMessageCta) this.A00;
                ((C41H) C273418w.A0D(autoMarkAsLeadAdminMessageCta.A03)).A00(autoMarkAsLeadAdminMessageCta.A00, autoMarkAsLeadAdminMessageCta.A01, autoMarkAsLeadAdminMessageCta.A05, "auto_mark_as_lead_xmat_cta");
                i = 1673450036;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(266737122);
                LeadFormOptOutAdminMessageCta leadFormOptOutAdminMessageCta = (LeadFormOptOutAdminMessageCta) this.A00;
                String str3 = ((FbUserSessionImpl) leadFormOptOutAdminMessageCta.A01).A00;
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.biim.lead_forms.settings");
                n3iA0D.A02("page_id", str3);
                n3iA0D.A02("referrer_ui_component", "admin_text_cta");
                c44827L7jA06.A0B(leadFormOptOutAdminMessageCta.A00, n3iA0D.A00());
                i = 415926872;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(671837240);
                MagicWordsAdminMessageCta magicWordsAdminMessageCta = (MagicWordsAdminMessageCta) this.A00;
                C24750yX.A0F(view);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    ThreadKey threadKey8 = magicWordsAdminMessageCta.A04;
                    AbstractC26433CdO.A00(interfaceC875145mA00, threadKey8, "admin text");
                    ((C190488y4) C273418w.A0D(magicWordsAdminMessageCta.A02)).A04(magicWordsAdminMessageCta.A01, threadKey8, "admin text");
                }
                i = 305034758;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(1795665933);
                C1726284j c1726284j = (C1726284j) this.A00;
                C4H5 c4h5 = c1726284j.A03;
                InterfaceC875945w interfaceC875945w = c1726284j.A04;
                InterfaceC164647mX interfaceC164647mX = c1726284j.A06;
                C24750yX.A0G(interfaceC164647mX, 0);
                String strA00 = null;
                if (interfaceC164647mX instanceof C5WZ) {
                    Iterator it = ((C5WZ) interfaceC164647mX).A01.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((Photo) next).A0K) {
                                if (next != null) {
                                    i2 = 54;
                                }
                            }
                        }
                    }
                    NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(C51R.A5s, "forward_gutter");
                    C24750yX.A0G(navigationTriggerA00, 1);
                    ForwardMessageEvent forwardMessageEvent = new ForwardMessageEvent();
                    forwardMessageEvent.A01 = interfaceC164647mX;
                    forwardMessageEvent.A00 = navigationTriggerA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (strA00 != null) {
                        forwardMessageEvent = new ZeroAwareComposerEvent(forwardMessageEvent, strA00, strA00.equals("messenger_video_placeholder") ? 2132035710 : 2132035708);
                    }
                    c4h5.ARf(forwardMessageEvent);
                    ShareButtonClickedEvent shareButtonClickedEvent = new ShareButtonClickedEvent();
                    shareButtonClickedEvent.A00 = interfaceC164647mX;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC875945w.Cjl(shareButtonClickedEvent);
                    i = -1483109357;
                } else {
                    if (interfaceC164647mX instanceof C113945We) {
                        i2 = 606;
                    } else {
                        if (interfaceC164647mX instanceof C6BT) {
                            i2 = 252;
                        }
                        NavigationTrigger navigationTriggerA002 = NavigationTrigger.A00(C51R.A5s, "forward_gutter");
                        C24750yX.A0G(navigationTriggerA002, 1);
                        ForwardMessageEvent forwardMessageEvent2 = new ForwardMessageEvent();
                        forwardMessageEvent2.A01 = interfaceC164647mX;
                        forwardMessageEvent2.A00 = navigationTriggerA002;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (strA00 != null) {
                        }
                        c4h5.ARf(forwardMessageEvent2);
                        ShareButtonClickedEvent shareButtonClickedEvent2 = new ShareButtonClickedEvent();
                        shareButtonClickedEvent2.A00 = interfaceC164647mX;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC875945w.Cjl(shareButtonClickedEvent2);
                        i = -1483109357;
                    }
                    strA00 = C18M.A00(i2);
                    NavigationTrigger navigationTriggerA0022 = NavigationTrigger.A00(C51R.A5s, "forward_gutter");
                    C24750yX.A0G(navigationTriggerA0022, 1);
                    ForwardMessageEvent forwardMessageEvent22 = new ForwardMessageEvent();
                    forwardMessageEvent22.A01 = interfaceC164647mX;
                    forwardMessageEvent22.A00 = navigationTriggerA0022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (strA00 != null) {
                    }
                    c4h5.ARf(forwardMessageEvent22);
                    ShareButtonClickedEvent shareButtonClickedEvent22 = new ShareButtonClickedEvent();
                    shareButtonClickedEvent22.A00 = interfaceC164647mX;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC875945w.Cjl(shareButtonClickedEvent22);
                    i = -1483109357;
                }
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(1441660010);
                EA0 ea0 = ((C145706r8) this.A00).A0B;
                C24750yX.A0F(view);
                ea0.BsJ(view, null, 32);
                i = 1575828497;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(-358955320);
                C166747ql c166747ql = (C166747ql) this.A00;
                InterfaceC22272Ais.A00.A00(c166747ql.A00, c166747ql.A01, C0RG.A01, C0RG.A0Y, C18O.A0k(AbstractC165617oR.A0Q(c166747ql.A02), 72905862964707835L));
                i = -1116791820;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-742894201);
                JoinAsPageForJoinedChannelHintCardImplementation joinAsPageForJoinedChannelHintCardImplementation = (JoinAsPageForJoinedChannelHintCardImplementation) this.A00;
                C135196Vp c135196Vp = joinAsPageForJoinedChannelHintCardImplementation.A07;
                if (c135196Vp != null) {
                    c135196Vp.A00.A00 = true;
                    c135196Vp.A00();
                }
                ThreadSummary threadSummary6 = joinAsPageForJoinedChannelHintCardImplementation.A06;
                if (threadSummary6 != null && (threadKey = threadSummary6.A0i) != null) {
                    long jA0w2 = threadKey.A0w();
                    ((C209339xO) C273418w.A0D(joinAsPageForJoinedChannelHintCardImplementation.A05)).A00(joinAsPageForJoinedChannelHintCardImplementation.A02, new C187208rO(joinAsPageForJoinedChannelHintCardImplementation, 24), "THREAD_VIEW_MESSAGE_AS_PAGE_BUTTON", jA0w2);
                    ((C118315hS) C273418w.A0D(joinAsPageForJoinedChannelHintCardImplementation.A03)).A0H(C0RG.A0Y, jA0w2, true);
                }
                i = 122555024;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(-1271527448);
                JoinAsPageForJoinedChannelHintCardImplementation joinAsPageForJoinedChannelHintCardImplementation2 = (JoinAsPageForJoinedChannelHintCardImplementation) this.A00;
                ThreadSummary threadSummary7 = joinAsPageForJoinedChannelHintCardImplementation2.A06;
                if (threadSummary7 != null && (threadKey2 = threadSummary7.A0i) != null) {
                    long jA0w3 = threadKey2.A0w();
                    C273418w.A0G(joinAsPageForJoinedChannelHintCardImplementation2.A03);
                    C24750yX.A0G(joinAsPageForJoinedChannelHintCardImplementation2.A02, 0);
                    C22369AkV.A08(Long.valueOf(jA0w3), C18O.A0x("already_joined_as_member", ConstantsKt.CAMERA_ID_BACK), 330, 30, C22369AkV.A00());
                }
                C18N.A1I(C273418w.A0A(((C209339xO) C273418w.A0D(joinAsPageForJoinedChannelHintCardImplementation2.A05)).A02), C1DM.A1C, true);
                C135196Vp c135196Vp2 = joinAsPageForJoinedChannelHintCardImplementation2.A07;
                if (c135196Vp2 != null) {
                    c135196Vp2.A00();
                }
                i = 549294717;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(252936054);
                MessageReactionsOverlayFragment.A0B((MessageReactionsOverlayFragment) this.A00, true);
                i = 1143124989;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(691985333);
                C176188Kh c176188Kh = (C176188Kh) ((LeaveCallScreenButton) this.A00).A02.getValue();
                if (C8r3.A0T(c176188Kh)) {
                    int i3 = ((C190018xF) C8r3.A0O(c176188Kh)).A00;
                    if (i3 == 1) {
                        ((C201479hG) C273418w.A0D(c176188Kh.A03)).A01(c176188Kh.A00, ((AbstractC191338zW) c176188Kh).A00, C9UX.A00);
                        AbstractC165627oS.A0m(c176188Kh.A02).BfP("BACK_TO_THREAD");
                    } else if (i3 == 2) {
                        AbstractC165627oS.A0m(c176188Kh.A02).BfP("BACK_TO_INBOX");
                        ((C201479hG) C273418w.A0D(c176188Kh.A03)).A00();
                    } else if (i3 == 3) {
                        Activity activity = ((C8QY) C273418w.A0D(((C201479hG) C273418w.A0D(c176188Kh.A03)).A01)).A00;
                        if (activity == null) {
                            str = "callActivity";
                            break;
                        } else {
                            activity.onBackPressed();
                        }
                    }
                }
                i = 677197733;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-993317725);
                C8GI.A0A((ActiveCallControls) this.A00);
                i = -973700632;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-369640029);
                C8GI.A0A((ActiveCallControls) this.A00);
                i = 1664562648;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(1811631301);
                ((C8GI) ((ActiveCallControls) this.A00).A12.getValue()).A0g("TAP_ELLIPSIS");
                i = -1811283057;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(1181446347);
                ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                Class[] clsArr = CoordinatorLayout.A0M;
                C176168Kf c176168KfA0k = AbstractC165607oQ.A0k(activeDrawerContainer.A0H);
                C176168Kf.A00(c176168KfA0k).CrG();
                C176168Kf.A00(c176168KfA0k).DAQ(2);
                i = 1632379034;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(1764093613);
                C176138Kc c176138Kc = (C176138Kc) C18N.A0q(((CallStatusView) this.A00).A0O);
                C80023nd c80023ndA0M = C8r3.A0M(c176138Kc);
                C24750yX.A0G(c80023ndA0M, 0);
                C189528wK c189528wKA00 = (C189528wK) c80023ndA0M.A00(C189528wK.class);
                if (c189528wKA00 == null) {
                    c189528wKA00 = C189528wK.A00();
                }
                if (c189528wKA00.A00 == C93O.A03) {
                    AbstractC165627oS.A0v(c176138Kc.A08).A0j(C0RG.A01, "call_status_view");
                } else {
                    Activity activityA0B = AbstractC165637oT.A0B();
                    if (activityA0B != null) {
                        ((C186188pa) AbstractC272018e.A05(135)).A0C(activityA0B).AHf(new C42658KGc(c176138Kc, 1), new String[]{"android.permission.CAMERA"});
                    }
                }
                i = -1502930030;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-107969736);
                SharedAlbumAdminMessageCta sharedAlbumAdminMessageCta = (SharedAlbumAdminMessageCta) this.A00;
                C24750yX.A0F(view);
                AdminMessageCta adminMessageCta = sharedAlbumAdminMessageCta.A05;
                C8Y9 c8y9 = adminMessageCta.A00;
                if (c8y9 == null || !(!c8y9.A00.isNull("target_id"))) {
                    Integer num2 = adminMessageCta.A01;
                    if (num2 != null) {
                        C24750yX.A0F(((C2S9) AbstractC29061Hl.A06(sharedAlbumAdminMessageCta.A02, 65705)).A00(new C187208rO(sharedAlbumAdminMessageCta, 30), num2.intValue()));
                    }
                } else {
                    C22470AmA c22470AmA = (C22470AmA) C273418w.A0D(sharedAlbumAdminMessageCta.A03);
                    ThreadKey threadKey9 = sharedAlbumAdminMessageCta.A06;
                    JSONObject jSONObject = c8y9.A00;
                    c22470AmA.A09(threadKey9, jSONObject.optLong("target_id"));
                    C273418w.A0E(sharedAlbumAdminMessageCta.A04).execute(new ASU(new SharedAlbumArgs(threadKey9, C0RG.A01, c8y9.A0A("target_title"), jSONObject.optLong("target_id")), sharedAlbumAdminMessageCta));
                }
                i = -1080751261;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(1399347836);
                SharedAlbumRenameAdminCta sharedAlbumRenameAdminCta = (SharedAlbumRenameAdminCta) this.A00;
                C24750yX.A0F(view);
                AdminMessageCta adminMessageCta2 = sharedAlbumRenameAdminCta.A04;
                C8Y9 c8y92 = adminMessageCta2.A00;
                if (c8y92 == null || !(!c8y92.A00.isNull("target_id"))) {
                    Integer num3 = adminMessageCta2.A01;
                    if (num3 != null) {
                        ((C2S9) AbstractC29061Hl.A06(sharedAlbumRenameAdminCta.A01, 65705)).A00(new C187678sK(view, sharedAlbumRenameAdminCta, 17), num3.intValue());
                    }
                } else {
                    long jOptLong = c8y92.A00.optLong("target_id");
                    String strA0A = c8y92.A0A("target_title");
                    ThreadKey threadKey10 = sharedAlbumRenameAdminCta.A05;
                    SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey10, C0RG.A01, strA0A, jOptLong);
                    ((C22470AmA) C273418w.A0D(sharedAlbumRenameAdminCta.A02)).A0A(threadKey10, jOptLong);
                    C27612Cya c27612Cya = new C27612Cya(view, sharedAlbumArgs);
                    String str4 = sharedAlbumArgs.A03;
                    if (str4 != null) {
                        C273418w.A0E(sharedAlbumRenameAdminCta.A03).execute(new RunnableC21638AUk(view, sharedAlbumRenameAdminCta, c27612Cya, str4));
                    }
                }
                i = -181301618;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(-2057719373);
                ((QPJ) this.A00).A01();
                i = 178056468;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(1283673444);
                ((QPJ) this.A00).A00();
                i = 821626346;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(691350658);
                ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) this.A00;
                List list = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                A11 a11 = (A11) ((C207469sz) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A05)).A02.get(readOnlyFeatureLimitHintCardImplementation.A0B);
                if (a11 != null && A11.A00(a11) && a11.A00) {
                    AbstractC93744aC.A0O(a11.A04.A01).flowMarkPoint(a11.A01, "fl_cb_cta_tapped");
                }
                String strA0g2 = null;
                AbstractC42681u7.A02(null, null, new C22689App(readOnlyFeatureLimitHintCardImplementation, null, 5), AbstractC93754aD.A10(), 3);
                A0U a0u = (A0U) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A02);
                EnumC198489Zf enumC198489Zf = EnumC198489Zf.A02;
                ThreadKey threadKey11 = readOnlyFeatureLimitHintCardImplementation.A0A.A0i;
                if (threadKey11 != null) {
                    lValueOf = Long.valueOf(threadKey11.A02);
                    strA0g2 = C18O.A0g(threadKey11);
                    String str5 = threadKey11.A1L() ? "messenger_group_thread_details" : "messenger_direct_thread_details";
                    A0U.A00(enumC198489Zf, a0u, lValueOf, strA0g2, str5, 2);
                    i = 586268461;
                    C0DX.A0B(i, iA05);
                    return;
                }
                lValueOf = null;
                A0U.A00(enumC198489Zf, a0u, lValueOf, strA0g2, str5, 2);
                i = 586268461;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(-395419352);
                AbstractC272018e.A05(68346);
                FaceRecFeatureLimitHintCardImplementation faceRecFeatureLimitHintCardImplementation = (FaceRecFeatureLimitHintCardImplementation) this.A00;
                C9z5.A00(faceRecFeatureLimitHintCardImplementation.A01, faceRecFeatureLimitHintCardImplementation.A00);
                i = -1357443778;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-1588145635);
                CannotReplyHintCardImplementation cannotReplyHintCardImplementation = (CannotReplyHintCardImplementation) this.A00;
                A0U a0u2 = (A0U) C273418w.A0D(cannotReplyHintCardImplementation.A05);
                EnumC198489Zf enumC198489Zf2 = cannotReplyHintCardImplementation.A02;
                String strA0g3 = null;
                if (enumC198489Zf2 == null) {
                    str = "actorExperienceRestrictionType";
                    break;
                } else {
                    ThreadKey threadKey12 = cannotReplyHintCardImplementation.A08;
                    if (threadKey12 != null) {
                        lValueOf2 = Long.valueOf(threadKey12.A02);
                        strA0g3 = C18O.A0g(threadKey12);
                        String str6 = threadKey12.A1L() ? "messenger_group_thread_details" : "messenger_direct_thread_details";
                        A0U.A00(enumC198489Zf2, a0u2, lValueOf2, strA0g3, str6, 3);
                        CZQ czq = (CZQ) C273418w.A0D(cannotReplyHintCardImplementation.A06);
                        threadSummary = cannotReplyHintCardImplementation.A09;
                        if (threadSummary != null) {
                            throw AnonymousClass001.A0O();
                        }
                        czq.A01(cannotReplyHintCardImplementation.A00, cannotReplyHintCardImplementation.A01, cannotReplyHintCardImplementation.A03, threadSummary, "thread", cannotReplyHintCardImplementation.A0B);
                        i = 1980238308;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    lValueOf2 = null;
                    A0U.A00(enumC198489Zf2, a0u2, lValueOf2, strA0g3, str6, 3);
                    CZQ czq2 = (CZQ) C273418w.A0D(cannotReplyHintCardImplementation.A06);
                    threadSummary = cannotReplyHintCardImplementation.A09;
                    if (threadSummary != null) {
                    }
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(1586286337);
                EnumC78313kS enumC78313kS = EnumC78313kS.A08;
                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                AbstractC78323kT.A00(enumC78313kS, null, c80113nmA00 != null ? c80113nmA00.A04 : null, null, null);
                C185058n6 c185058n6 = (C185058n6) this.A00;
                C185128nE c185128nE = (C185128nE) C273418w.A0D(c185058n6.A0A);
                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A04, "room_status_bar_banner_tap");
                if (c62112rgA00.isSampled()) {
                    C9BV c9bv = new C9BV();
                    String strA002 = C185128nE.A01(c185128nE).A00();
                    if (strA002 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC165647oU.A0z(c9bv, c62112rgA00, C185128nE.A02(c9bv, c185128nE, strA002));
                }
                C176238Kr c176238Kr = (C176238Kr) c185058n6.A0D.getValue();
                ((AnonymousClass463) C273418w.A0D(c176238Kr.A09)).A0K(c176238Kr.A04, false, AnonymousClass993.A03.sourceName);
                i = 1024684080;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = AbstractC165627oS.A09(view, 1546788256);
                MsgrCallControlsView.A01(view, (MsgrCallControlsView) this.A00);
                i = -1845218401;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = AbstractC165627oS.A09(view, -853153799);
                MsgrCallControlsView.A01(view, (MsgrCallControlsView) this.A00);
                i = 1342033680;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-1643481764);
                SafetyInterventionBottomSheetFragment safetyInterventionBottomSheetFragment = (SafetyInterventionBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C9AG c9ag = safetyInterventionBottomSheetFragment.A01;
                str = "initialBottomSheetViewModel";
                if (c9ag != null) {
                    c9ag.A01.onClick(view);
                    C9AG c9ag2 = safetyInterventionBottomSheetFragment.A01;
                    if (c9ag2 != null) {
                        if (c9ag2.A0G) {
                            safetyInterventionBottomSheetFragment.A0z();
                        }
                        i = 565821846;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                break;
            default:
                iA05 = C0DX.A05(1505080014);
                SafetyInterventionBottomSheetFragment safetyInterventionBottomSheetFragment2 = (SafetyInterventionBottomSheetFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C9AG c9ag3 = safetyInterventionBottomSheetFragment2.A01;
                str = "initialBottomSheetViewModel";
                if (c9ag3 != null) {
                    c9ag3.A02.onClick(view);
                    C9AG c9ag4 = safetyInterventionBottomSheetFragment2.A01;
                    if (c9ag4 != null) {
                        if (c9ag4.A0H) {
                            safetyInterventionBottomSheetFragment2.A0z();
                        }
                        i = -271867714;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
