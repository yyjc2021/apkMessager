package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.plugins.xma.memu.MEmuOnboardingCtaHandler;
import com.facebook.messaging.appointments.plugins.xmactas.confirmcta.ServicesBookingConfirmCtaHandler;
import com.facebook.messaging.appointments.plugins.xmactas.requestappointment.RequestAppointmentCtaHandler;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.business.accountlink.plugins.implementations.accountlink.AccountLinkCTAHandler;
import com.facebook.messaging.business.ads.plugins.core.ctahandler.CTXBusinessWhatsAppShareCtaHandler;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.viewcatalogctahandler.ViewCatalogCtaHandler;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.customerfeedback.plugins.implementations.ctahandler.MsysCustomerFeedbackCTAHandler;
import com.facebook.messaging.business.customerinformation.plugins.implementations.ctahandler.CustomerInformationXmaCtaHandler;
import com.facebook.messaging.business.informationidentify.plugins.implementations.ctahandler.MsysInformationIdentifyCTAHandler;
import com.facebook.messaging.communitymessaging.mccoreevents.plugins.xmactas.viewmceventctahandler.ViewMessengerCommunityEventOrcaXmaCtaHandlerImpl;
import com.facebook.messaging.communitymessaging.polls.plugins.planningactions.xma.xmactas.impl.PollDetailsPlanningActionsCtaHandlerImplementation;
import com.facebook.messaging.events.plugins.xma.xmactas.eventrsvpctahandler.EventRsvpCtaHandlerImplementation;
import com.facebook.messaging.events.plugins.xma.xmactas.vieweventctahandler.LegacyViewEventCtaHandlerImplementation;
import com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.messagectahandler.ShareContactMessageCtaHandler;
import com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler;
import com.facebook.messaging.leadgen.plugins.xmactas.filledinthreadformssuccess.FilledInThreadFormSuccessCtaHandler;
import com.facebook.messaging.leadgen.plugins.xmactas.fillinthreadforms.FillInThreadFormCtaHandler;
import com.facebook.messaging.livelocation.plugins.core.xmactahandler.LocationSharingCtaHandler;
import com.facebook.messaging.marketplace.plugins.xma.callfunction.MarketplaceXmaCallFunctionHandler;
import com.facebook.messaging.memories.plugins.receiver.ctahandler.MemoryCtaHandler;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.webhook.IgnoreForWebhookPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.WebhookPlatformPostbackMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.plugins.core.cta.MontageXmaCtaHandler;
import com.facebook.messaging.pageoffers.plugins.core.buynowcta.OffersBuyNowCtaHandler;
import com.facebook.messaging.payments.p2m.qrscanner.QRScannerFragment;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.plugins.core.xmabuttoncta.PollingXmaButtonCtaHandler;
import com.facebook.messaging.polling.plugins.core.xmacardcta.PollingXmaCardCtaHandler;
import com.facebook.messaging.publicchats.plugins.ctahandler.jointointeract.ChannelsJoinToInteractCtaHandler;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.plugins.ctahandler.addyours.SharedAlbumXmaAddYoursCtaHandler;
import com.facebook.messaging.sharedalbum.plugins.ctahandler.openviewer.SharedAlbumXmaOpenViewerCtaHandler;
import com.facebook.messaging.support.plugins.cta.smagpostback.SMAGPostbackCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.botfeedback.SendBotFeedbackCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.opennative.OpenNativeCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.postback.PostbackCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupaudio.GroupAudioRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.groupvideo.GroupVideoRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.rtccallhours.RtcCallHoursCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.url.UrlCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.url.p072ui.ActionContentBlobActivity;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.attachreceipt.P2mAttachReceiptXmaHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.consumerinboxorderhistory.P2mConsumerInboxOrderHistoryXmaHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.informationalmessagebottomsheet.P2mInformationalMessageBottomSheetXmaHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.offsitebanktransfer.P2mOffsiteBankTransferXmaHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.onlinepayment.P2mOnlinePaymentXMAHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.paymentondelivery.P2mPaymentOnDeliveryXMAHandler;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.scantopay.P2MScanToPayXMAHandler;
import com.facebook.payments.p2p.messenger.plugins.payment.xmactahandler.paymentdetails.P2pPaymentDetailsXmaHandler;
import com.facebook.payments.p2p.messenger.plugins.payment.xmactahandler.receivemoney.P2pReceiveMoneyXmaHandler;
import com.facebook.payments.p2p.messenger.plugins.payment.xmactahandler.requestpay.P2pRequestPayXmaHandler;
import com.facebook.payments.p2p.messenger.plugins.payment.xmactahandler.verifyinfo.P2pVerifyInfoXmaHandler;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.8jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183208jj {
    public final C183218jk A00;

    public C183208jj(C183218jk c183218jk) {
        this.A00 = c183218jk;
    }

    public static CallToAction A00(HT4 ht4, C77873ja c77873ja, String str) {
        c77873ja.A00(str);
        c77873ja.A01(ht4.A0t(-1190436537));
        c77873ja.A07 = C3jX.A0D;
        c77873ja.A0I = ht4.A0q();
        return new CallToAction(c77873ja);
    }

    public static C183208jj A01(Context context, FbUserSession fbUserSession) {
        return new C183208jj((C183218jk) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_cta_GenericXmaCtaHandlerSpec", "All", new Object[]{fbUserSession, context}));
    }

    public static String A02(HT4 ht4) {
        return ht4.A0t(-815576439);
    }

    public static String A03(Object obj) {
        return ((C118285hP) obj).A0t(-1151218932);
    }

    public static String A04(Object obj) {
        return ((C118285hP) obj).A0t(-815576439);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x057d A[Catch: Exception -> 0x0631, all -> 0x0633, TryCatch #7 {Exception -> 0x0631, blocks: (B:102:0x0340, B:104:0x0380, B:106:0x0386, B:108:0x038c, B:109:0x0393, B:114:0x03b4, B:116:0x03bf, B:122:0x03d8, B:124:0x03de, B:127:0x03e8, B:130:0x03f9, B:132:0x03ff, B:134:0x0403, B:135:0x0407, B:137:0x0413, B:139:0x0424, B:140:0x0452, B:149:0x0493, B:152:0x04c4, B:154:0x04df, B:157:0x04e5, B:159:0x04ed, B:161:0x04fb, B:164:0x0509, B:166:0x0511, B:169:0x0520, B:171:0x0528, B:173:0x0537, B:175:0x053d, B:176:0x0551, B:177:0x056c, B:178:0x057d, B:118:0x03c7, B:120:0x03d0, B:180:0x0584, B:182:0x05aa, B:185:0x05d0, B:186:0x05de, B:188:0x05e4, B:190:0x05ed, B:193:0x0624, B:191:0x05ff, B:192:0x0613), top: B:788:0x0340, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0584 A[Catch: Exception -> 0x0631, all -> 0x0633, TryCatch #7 {Exception -> 0x0631, blocks: (B:102:0x0340, B:104:0x0380, B:106:0x0386, B:108:0x038c, B:109:0x0393, B:114:0x03b4, B:116:0x03bf, B:122:0x03d8, B:124:0x03de, B:127:0x03e8, B:130:0x03f9, B:132:0x03ff, B:134:0x0403, B:135:0x0407, B:137:0x0413, B:139:0x0424, B:140:0x0452, B:149:0x0493, B:152:0x04c4, B:154:0x04df, B:157:0x04e5, B:159:0x04ed, B:161:0x04fb, B:164:0x0509, B:166:0x0511, B:169:0x0520, B:171:0x0528, B:173:0x0537, B:175:0x053d, B:176:0x0551, B:177:0x056c, B:178:0x057d, B:118:0x03c7, B:120:0x03d0, B:180:0x0584, B:182:0x05aa, B:185:0x05d0, B:186:0x05de, B:188:0x05e4, B:190:0x05ed, B:193:0x0624, B:191:0x05ff, B:192:0x0613), top: B:788:0x0340, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0cd2 A[Catch: JSONException -> 0x0cdf, Exception -> 0x0cf0, all -> 0x0cf2, TRY_LEAVE, TryCatch #0 {Exception -> 0x0cf0, blocks: (B:26:0x00eb, B:32:0x0108, B:38:0x0125, B:40:0x012f, B:46:0x0183, B:48:0x018d, B:54:0x01e1, B:60:0x01fe, B:66:0x021b, B:68:0x0240, B:69:0x0243, B:71:0x0270, B:72:0x0278, B:74:0x027e, B:75:0x028c, B:76:0x02bc, B:77:0x02c0, B:86:0x02e0, B:88:0x02e4, B:90:0x02ea, B:92:0x02ee, B:94:0x02f4, B:96:0x0323, B:355:0x09ee, B:357:0x09f2, B:359:0x09fd, B:361:0x0a01, B:362:0x0a07, B:365:0x0a40, B:371:0x0a5b, B:373:0x0a5f, B:375:0x0a65, B:381:0x0a8a, B:383:0x0a8e, B:385:0x0a94, B:391:0x0ab9, B:393:0x0abd, B:395:0x0ac3, B:412:0x0b3b, B:414:0x0b3f, B:416:0x0b45, B:423:0x0b6c, B:425:0x0b72, B:426:0x0b8a, B:449:0x0c3f, B:451:0x0c45, B:452:0x0c76, B:460:0x0ca5, B:462:0x0cab, B:464:0x0cb5, B:466:0x0cbb, B:468:0x0cc1, B:473:0x0cd2, B:469:0x0cc6, B:471:0x0ccc, B:474:0x0cdf), top: B:777:0x00db, outer: #8 }] */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.3ws, X.9Db] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(View view, FbUserSession fbUserSession, C183228jl c183228jl, InterfaceC22303AjQ interfaceC22303AjQ, Message message, C8YU c8yu, ThreadKey threadKey, C1YE c1ye, InterfaceC187018r0 interfaceC187018r0, C183258jo c183258jo, String str, String str2, AtomicInteger atomicInteger) {
        long j;
        String strA0n;
        ExecutorService executorService;
        Runnable runnableC21555ARf;
        long j2;
        String strA0n2;
        Integer numValueOf;
        String strA0g;
        String strA03;
        String strA032;
        C62112rg c62112rgA0A;
        String strA033;
        Runnable runnableC21632AUe;
        String strA04;
        Intent intentA08;
        C070909i c070909iA0M;
        Context context;
        String strA034;
        String string;
        String strA035;
        String strA036;
        String strA037;
        String strA042;
        String strA043;
        String strA044;
        String strA045;
        String strA0t;
        C118285hP c118285hP;
        String strA0t2;
        String strA02;
        Long lA0g;
        String strA0t3;
        Handler handlerA09;
        Runnable runnableC50079OBr;
        C118285hP c118285hP2;
        String strA0t4;
        String strA046;
        String strA047;
        String strA038;
        String strA0t5;
        String str3;
        boolean zA0F;
        String strA0t6;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        String str4;
        String str5;
        AbstractC38141kx abstractC38141kxA0G;
        try {
            try {
                try {
                    if (!str.equals("xma_postback") || !C183228jl.A0k(c183228jl)) {
                        try {
                            try {
                                if (str.equals("xma_rtc_ended_audio") && C183228jl.A0l(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.endedaudio.EndedAudioRtcCtaHandler", "invoke");
                                    c183228jl.A0X.A00(view, interfaceC22303AjQ, message, str2);
                                } else if (str.equals("xma_rtc_ended_video") && C183228jl.A0m(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.endedvideo.EndedVideoRtcCtaHandler", "invoke");
                                    c183228jl.A0Y.A00(view, interfaceC22303AjQ, message, str2);
                                } else if (str.equals("xma_rtc_audio") && C183228jl.A0n(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.groupaudio.GroupAudioRtcCtaHandler", "invoke");
                                    GroupAudioRtcCtaHandler groupAudioRtcCtaHandler = c183228jl.A0Z;
                                    C24750yX.A0G(str2, 2);
                                    ThreadKey threadKey2 = message.A0V;
                                    if (threadKey2 != null) {
                                        Context contextA0B = AbstractC93734aB.A0B(view);
                                        SettableFuture settableFutureA0f = C18N.A0f();
                                        AbstractC165637oT.A0Z(threadKey2, AbstractC272018e.A07(contextA0B, 99300)).A02(new C21182ABm(settableFutureA0f, 2));
                                        C1E6.A05(settableFutureA0f).A00(new AVV(view, interfaceC22303AjQ, message, threadKey2, groupAudioRtcCtaHandler, settableFutureA0f, str2), (ExecutorService) C272118f.A01(16421));
                                    }
                                } else if (str.equals("xma_rtc_video") && C183228jl.A0o(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.groupvideo.GroupVideoRtcCtaHandler", "invoke");
                                    GroupVideoRtcCtaHandler groupVideoRtcCtaHandler = c183228jl.A0a;
                                    C24750yX.A0G(str2, 2);
                                    ThreadKey threadKey3 = message.A0V;
                                    if (threadKey3 != null) {
                                        Context contextA0B2 = AbstractC93734aB.A0B(view);
                                        SettableFuture settableFutureA0f2 = C18N.A0f();
                                        AbstractC165637oT.A0Z(threadKey3, AbstractC272018e.A07(contextA0B2, 99300)).A02(new C21182ABm(settableFutureA0f2, 3));
                                        C1E6.A05(settableFutureA0f2).A00(new AVM(view, interfaceC22303AjQ, message, groupVideoRtcCtaHandler, settableFutureA0f2, str2), (ExecutorService) C272118f.A01(16421));
                                    }
                                } else if (str.equals("xma_rtc_missed_audio") && C183228jl.A0p(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.missedaudio.MissedAudioRtcCtaHandler", "invoke");
                                    c183228jl.A0b.A00(view, interfaceC22303AjQ, message, str2);
                                } else if (str.equals("xma_rtc_missed_video") && C183228jl.A0q(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.missedvideo.MissedVideoRtcCtaHandler", "invoke");
                                    c183228jl.A0c.A00(view, interfaceC22303AjQ, message, str2);
                                } else if (str.equals("rtc_call_hours") && C183228jl.A0r(c183228jl)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.rtc.rtccallhours.RtcCallHoursCtaHandler", "invoke");
                                    RtcCallHoursCtaHandler rtcCallHoursCtaHandler = c183228jl.A0d;
                                    TimeZone timeZone = Calendar.getInstance().getTimeZone();
                                    Context context2 = view.getContext();
                                    String str6 = ((FbUserSessionImpl) rtcCallHoursCtaHandler.A00).A00;
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "missed_call_xma_call_hours_click");
                                    if (c62112rgA0A2.isSampled()) {
                                        AbstractC165617oR.A12(c62112rgA0A2, str6);
                                    }
                                    Map mapA0D = C05A.A0D(C18N.A17("client_provided_page_id", str6), C18N.A17("client_time_zone", timeZone.getID()), C18N.A17("jump_to_time_zone_picker", null));
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                                        throw AbstractC165607oQ.A0z();
                                    }
                                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                                    while (itA10.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21114A8v.A00);
                                    }
                                    C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.screen_query.PageCallHoursScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
                                    C24750yX.A0F(context2);
                                    HYA hyaA00 = AbstractC40364JBh.A00(context2, null, true);
                                    LFO lfo = new LFO(null, null, null, null, null, false);
                                    C24750yX.A0G(context2, 0);
                                    c48944Ndo.A01(context2, lfo, hyaA00);
                                } else {
                                    if (!str.equals("xma_file_url") || !C183228jl.A0i(c183228jl)) {
                                        if (str.equals("xma_web_url") && C183228jl.A0s(c183228jl)) {
                                            try {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.xma.template.core.cta.url.UrlCtaHandler", "invoke");
                                                try {
                                                    UrlCtaHandler urlCtaHandler = c183228jl.A0e;
                                                    Context context3 = c183228jl.A2F;
                                                    C24750yX.A0G(context3, 0);
                                                    C24750yX.A0G(str2, 3);
                                                    C271818c c271818cA00 = C271818c.A00(100027);
                                                    C271818c c271818cA002 = C271818c.A00(114698);
                                                    C6XU c6xu = (C6XU) C1C7.A02(null, fbUserSession, 68134);
                                                    String str7 = message.A1f;
                                                    ThreadKey threadKey4 = message.A0V;
                                                    c6xu.A02(threadKey4, str7);
                                                    ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A05(str7, null);
                                                    InterfaceC22304AjR interfaceC22304AjR = message.A09;
                                                    ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A02(threadKey4, str7, "xma_web_url", (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) ? 0 : c118275hOA0y.getIntValue(1208616083), false, false);
                                                    if (interfaceC187018r0 != null) {
                                                        if (interfaceC22303AjQ != null) {
                                                            C118285hP c118285hP3 = (C118285hP) interfaceC22303AjQ;
                                                            String strA17 = AbstractC165607oQ.A17(c118285hP3);
                                                            if ((strA17 == null || strA17.equals("")) && ((strA0t6 = c118285hP3.A0t(-1190436537)) == null || strA0t6.equals(""))) {
                                                                ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A04(str7, "open_url_using_model");
                                                                ((GLN) C273418w.A0D(urlCtaHandler.A01)).A03(interfaceC22303AjQ);
                                                                C118285hP c118285hP4 = (C118285hP) interfaceC22303AjQ;
                                                                String strA0t7 = c118285hP4.A0t(-1151218932);
                                                                if (strA0t7 != null) {
                                                                    Intent intentPutExtra = new Intent(context3, (Class<?>) ActionContentBlobActivity.class).putExtra("action_url", c118285hP4.A0t(1852205030)).putExtra(AbstractC93724aA.A00(62), strA0t7);
                                                                    C24750yX.A0C(intentPutExtra);
                                                                    boolean zA09 = AbstractC10200Or.A09(context3, intentPutExtra);
                                                                    ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A03(C0RG.A1O, str7, zA09 ? null : "fail_launch_activity_using_action_content_blob", zA09);
                                                                } else {
                                                                    String strA0t8 = c118285hP4.A0t(1852205030);
                                                                    if (strA0t8 == null && (strA0t8 = c118285hP4.A0t(-1190436537)) == null) {
                                                                        ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A03(null, str7, "no_url_in_model", false);
                                                                        str3 = "No URL in model to open";
                                                                        C18960nH.A0E("UrlCtaHandler", str3);
                                                                    } else {
                                                                        ((C140926iV) c271818cA00.get()).A0K(context3, AbstractC93734aB.A0F(strA0t8), fbUserSession, message, EnumC93794aH.A1V);
                                                                    }
                                                                }
                                                            } else {
                                                                String strA172 = AbstractC165607oQ.A17(c118285hP3);
                                                                if (strA172 == null && (strA172 = c118285hP3.A0t(-1190436537)) == null) {
                                                                    strA172 = null;
                                                                }
                                                                if (C18N.A1X(C1CO.A08(), 36322482588044187L) && threadKey4 != null && ThreadKey.A0q(threadKey4)) {
                                                                    ParticipantInfo participantInfo = message.A0L;
                                                                    if (!C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, String.valueOf(threadKey4.A05))) {
                                                                        C273418w.A0G(urlCtaHandler.A02);
                                                                        if (!C51682Qq.A00(String.valueOf(threadKey4.A04))) {
                                                                            C119775kl c119775kl = (C119775kl) C1C7.A02(null, fbUserSession, 67841);
                                                                            c119775kl.A01();
                                                                            AbstractC165617oR.A0L(urlCtaHandler.A04).A00(context3, fbUserSession, AbstractC93744aC.A0P(threadKey4.A02)).A02(new AC2(fbUserSession, c119775kl, threadKey4, strA172));
                                                                        }
                                                                    }
                                                                }
                                                                C77873ja c77873ja = new C77873ja();
                                                                c77873ja.A00(strA17);
                                                                String strA0t9 = c118285hP3.A0t(-1190436537);
                                                                c77873ja.A01(strA0t9);
                                                                c77873ja.A07 = C3jX.A0H;
                                                                c77873ja.A0I = c118285hP3.A0q();
                                                                c77873ja.A0C = c118285hP3.A0t(-1151218932);
                                                                int intValue = c118285hP3.getIntValue(743861074);
                                                                c77873ja.A0A = new MessengerWebViewParams(null, null, intValue != 1 ? intValue != 2 ? 1.0d : 0.85d : 0.5d, false, false, false, false, false, false, false);
                                                                CallToAction callToAction = new CallToAction(c77873ja);
                                                                ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A04(str7, "open_url_by_call_to_action");
                                                                String strA022 = A02(c118285hP3);
                                                                if (strA022 == null) {
                                                                    strA022 = ConstantsKt.CAMERA_ID_FRONT;
                                                                }
                                                                Bundle bundleA01 = C6ZO.A09.A01(callToAction, strA022, EnumC32459FLb.A0N.dbValue, ((C30851Pw) c271818cA002.get()).A03());
                                                                if (threadKey4 != null) {
                                                                    C18150lk c18150lk = C0l9.A00;
                                                                    if (strA17 == null) {
                                                                        strA17 = "";
                                                                    }
                                                                    if (!c18150lk.A05(context3, threadKey4, strA17, "UrlCtaHandler_actionUrl") || !AbstractC165637oT.A1Z((C34421GQn) C273418w.A0D(urlCtaHandler.A03), str7)) {
                                                                        if (strA0t9 == null) {
                                                                            strA0t9 = "";
                                                                        }
                                                                        if (c18150lk.A05(context3, threadKey4, strA0t9, "UrlCtaHandler_nativeUrl") && AbstractC165637oT.A1Z((C34421GQn) C273418w.A0D(urlCtaHandler.A03), str7)) {
                                                                        }
                                                                        if (urlCtaHandler.A06.A03() || !C18N.A1X(C1CO.A08(), 36310632780792778L)) {
                                                                            InterfaceC187018r0.A00(bundleA01, view, null, interfaceC187018r0);
                                                                        } else {
                                                                            FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context3);
                                                                            if (fragmentActivityA0K != null) {
                                                                                C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                                                                                C24750yX.A0C(c0x0BH4);
                                                                                ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A04(str7, "open_call_to_action_url_by_zero_rating");
                                                                                try {
                                                                                    AbstractC93754aD.A0I(urlCtaHandler.A05).post(new AVW(bundleA01, view, c0x0BH4, fbUserSession, message, interfaceC187018r0, urlCtaHandler));
                                                                                } catch (RuntimeException unused) {
                                                                                    ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A03(null, str7, "fail_show_zbd_interstitial", false);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    AbstractC165607oQ.A1D(context3, 2132034929, 1);
                                                                } else if (urlCtaHandler.A06.A03()) {
                                                                    InterfaceC187018r0.A00(bundleA01, view, null, interfaceC187018r0);
                                                                }
                                                            }
                                                            if (zA0F) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        }
                                                        ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A03(null, str7, "no_extra_or_model_data_to_open_url", false);
                                                        str3 = "No extra or model data found to open URL";
                                                        C18960nH.A0E("UrlCtaHandler", str3);
                                                    } else {
                                                        if (interfaceC22303AjQ == null) {
                                                            ((C34421GQn) C273418w.A0D(urlCtaHandler.A03)).A03(null, str7, "no_extra_or_model_data_to_open_url", false);
                                                            str3 = "No extra or model data found to open URL";
                                                        }
                                                        C18960nH.A0E("UrlCtaHandler", str3);
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } else if (str.equals("xma_p2m_checkout") && C183228jl.A0v(c183228jl)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("payments.p2m.messenger.payment.ctahandler.checkout.P2mCheckoutXmaHandler", "invoke");
                                            Context context4 = c183228jl.A0h.A00;
                                            C24750yX.A0G(context4, 0);
                                            if (interfaceC22303AjQ != null && (strA0t5 = ((C118285hP) interfaceC22303AjQ).A0t(-1190436537)) != null && strA0t5.length() != 0) {
                                                Uri uriA0F = AbstractC93734aB.A0F(strA0t5);
                                                if (AbstractC33464Fq3.A00(uriA0F)) {
                                                    String queryParameter = uriA0F.getQueryParameter("order_id");
                                                    String queryParameter2 = uriA0F.getQueryParameter(AbstractC44809L6o.A00(68));
                                                    if (queryParameter2 == null || queryParameter2.length() == 0) {
                                                        queryParameter2 = uriA0F.getQueryParameter("thread_key");
                                                    }
                                                    if (queryParameter != null && queryParameter.length() != 0 && queryParameter2 != null && queryParameter2.length() != 0) {
                                                        C95914eP.A06().A00(context4, queryParameter, queryParameter2);
                                                    }
                                                }
                                            }
                                        } else if (str.equals("xma_p2m_informational_message_bottom_sheet") && C183228jl.A0x(c183228jl)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("payments.p2m.messenger.payment.ctahandler.informationalmessagebottomsheet.P2mInformationalMessageBottomSheetXmaHandler", "invoke");
                                            P2mInformationalMessageBottomSheetXmaHandler p2mInformationalMessageBottomSheetXmaHandler = c183228jl.A0j;
                                            if (interfaceC22303AjQ != null && (strA038 = A03(interfaceC22303AjQ)) != null) {
                                                C5I5 c5i5 = C5I4.A03;
                                                C47R[] c47rArr = C31742Erh.A04;
                                                C31742Erh c31742Erh = (C31742Erh) c5i5.A00(strA038, C36161HHa.A00);
                                                if (c31742Erh != null) {
                                                    if (AbstractC165637oT.A1V()) {
                                                        P2mInformationalMessageBottomSheetXmaHandler.A00(view, p2mInformationalMessageBottomSheetXmaHandler.A01, c31742Erh, p2mInformationalMessageBottomSheetXmaHandler);
                                                    } else {
                                                        handlerA09 = AnonymousClass001.A09();
                                                        runnableC50079OBr = new AU9(view, c31742Erh, p2mInformationalMessageBottomSheetXmaHandler);
                                                        handlerA09.post(runnableC50079OBr);
                                                    }
                                                }
                                            }
                                        } else if (str.equals("xma_p2m_payment_details") && C183228jl.A10(c183228jl)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("payments.p2m.messenger.payment.ctahandler.paymentdetails.P2mPaymentDetailsXmaHandler", "invoke");
                                            Context contextA0B3 = AbstractC93734aB.A0B(view);
                                            if (interfaceC22303AjQ != null && (strA047 = A04(interfaceC22303AjQ)) != null) {
                                                HXU.A00(contextA0B3);
                                                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                                                mapA0w.put("order_id", Long.valueOf(Long.parseLong(strA047)));
                                                bitSetA1D.set(0);
                                                if (bitSetA1D.nextClearBit(0) < 1) {
                                                    throw AnonymousClass001.A0P("Missing Required Props");
                                                }
                                                HashMap mapA01 = C3K5.A01(mapA0w);
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                                mapA0w4.putAll(mapA0w3);
                                                L7Y.A02(contextA0B3, c49946O5fA0M, "com.bloks.www.p2m.order.details", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                                            }
                                        } else if (str.equals("xma_p2m_offsite_bank_transfer") && C183228jl.A0y(c183228jl)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("payments.p2m.messenger.payment.ctahandler.offsitebanktransfer.P2mOffsiteBankTransferXmaHandler", "invoke");
                                            P2mOffsiteBankTransferXmaHandler p2mOffsiteBankTransferXmaHandler = c183228jl.A0k;
                                            Uri.Builder builderBuildUpon = C0C4.A04("fb-messenger://messaging_commerce/offsite_bank_transfer/").buildUpon();
                                            if (interfaceC22303AjQ != null) {
                                                C118285hP c118285hP5 = (C118285hP) interfaceC22303AjQ;
                                                String strA023 = A02(c118285hP5);
                                                if (strA023 != null) {
                                                    builderBuildUpon.appendQueryParameter("invoice_id", strA023);
                                                }
                                                String strA0t10 = c118285hP5.A0t(-1184643414);
                                                if (strA0t10 != null) {
                                                    builderBuildUpon.appendQueryParameter("page_id", strA0t10);
                                                }
                                            }
                                            C140926iV c140926iV = (C140926iV) C273418w.A0D(p2mOffsiteBankTransferXmaHandler.A02);
                                            FbUserSession fbUserSession2 = p2mOffsiteBankTransferXmaHandler.A01;
                                            Context context5 = p2mOffsiteBankTransferXmaHandler.A00;
                                            Uri uriBuild = builderBuildUpon.build();
                                            C24750yX.A0C(uriBuild);
                                            c140926iV.A0K(context5, uriBuild, fbUserSession2, message, EnumC93794aH.A1V);
                                        } else if (str.equals("xma_p2m_attach_receipt") && C183228jl.A0t(c183228jl)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("payments.p2m.messenger.payment.ctahandler.attachreceipt.P2mAttachReceiptXmaHandler", "invoke");
                                            P2mAttachReceiptXmaHandler p2mAttachReceiptXmaHandler = c183228jl.A0f;
                                            Uri.Builder builderBuildUpon2 = C0C4.A04("fb-messenger://messaging_commerce/attach_receipt/").buildUpon();
                                            if (interfaceC22303AjQ != null) {
                                                C118285hP c118285hP6 = (C118285hP) interfaceC22303AjQ;
                                                String strA024 = A02(c118285hP6);
                                                if (strA024 != null) {
                                                    builderBuildUpon2.appendQueryParameter("invoice_id", strA024);
                                                }
                                                String strA0t11 = c118285hP6.A0t(-1184643414);
                                                if (strA0t11 != null) {
                                                    builderBuildUpon2.appendQueryParameter("page_id", strA0t11);
                                                }
                                            }
                                            C140926iV c140926iV2 = (C140926iV) C273418w.A0D(p2mAttachReceiptXmaHandler.A02);
                                            FbUserSession fbUserSession3 = p2mAttachReceiptXmaHandler.A01;
                                            Context context6 = p2mAttachReceiptXmaHandler.A00;
                                            Uri uriBuild2 = builderBuildUpon2.build();
                                            C24750yX.A0C(uriBuild2);
                                            c140926iV2.A0K(context6, uriBuild2, fbUserSession3, message, EnumC93794aH.A1V);
                                        } else {
                                            if (str.equals("xma_consumer_inbox_order_history") && C183228jl.A0w(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2m.messenger.payment.ctahandler.consumerinboxorderhistory.P2mConsumerInboxOrderHistoryXmaHandler", "invoke");
                                                P2mConsumerInboxOrderHistoryXmaHandler p2mConsumerInboxOrderHistoryXmaHandler = c183228jl.A0i;
                                                intentA08 = new Intent().setData(C0C4.A04(AbstractC76793hO.A00(472)).buildUpon().build()).addFlags(268435456).addFlags(Constants.LOAD_RESULT_PGO).addCategory(AbstractC93724aA.A00(293));
                                                C24750yX.A0C(intentA08);
                                                c070909iA0M = ((C06I) C272118f.A01(3)).A06();
                                                context = p2mConsumerInboxOrderHistoryXmaHandler.A00;
                                            } else if (str.equals("xma_p2m_pod_payment") && C183228jl.A11(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2m.messenger.payment.ctahandler.paymentondelivery.P2mPaymentOnDeliveryXMAHandler", "invoke");
                                                P2mPaymentOnDeliveryXMAHandler p2mPaymentOnDeliveryXMAHandler = c183228jl.A0m;
                                                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.p2m.order.details");
                                                n3iA0D.A03 = "p2m_order_details";
                                                if (interfaceC22303AjQ != null && (strA046 = A04(interfaceC22303AjQ)) != null) {
                                                    n3iA0D.A02("order_id", strA046);
                                                }
                                                n3iA0D.A02(AbstractC93724aA.A00(437), "payment_on_delivery");
                                                AbstractC165607oQ.A1F(p2mPaymentOnDeliveryXMAHandler.A00, (C44827L7j) C273418w.A0D(p2mPaymentOnDeliveryXMAHandler.A02), n3iA0D);
                                            } else if (str.equals("xma_p2m_online_payment") && C183228jl.A0z(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2m.messenger.payment.ctahandler.onlinepayment.P2mOnlinePaymentXMAHandler", "invoke");
                                                P2mOnlinePaymentXMAHandler p2mOnlinePaymentXMAHandler = c183228jl.A0l;
                                                if (interfaceC22303AjQ != null && (strA0t4 = (c118285hP2 = (C118285hP) interfaceC22303AjQ).A0t(-1151218932)) != null) {
                                                    C5I5 c5i52 = C5I4.A03;
                                                    C47R[] c47rArr2 = C31764EsE.A01;
                                                    C31764EsE c31764EsE = (C31764EsE) c5i52.A00(strA0t4, C36162HHb.A00);
                                                    if (c31764EsE != null) {
                                                        N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.p2m.order.details");
                                                        n3iA0D2.A03 = "p2m_order_details";
                                                        String strA025 = A02(c118285hP2);
                                                        if (strA025 != null) {
                                                            n3iA0D2.A02("order_id", strA025);
                                                        }
                                                        Map map = c31764EsE.A00;
                                                        if (map != null) {
                                                            n3iA0D2.A06.put("extra_data", map);
                                                        }
                                                        AbstractC165607oQ.A1F(p2mOnlinePaymentXMAHandler.A00, (C44827L7j) C273418w.A0D(p2mOnlinePaymentXMAHandler.A02), n3iA0D2);
                                                    }
                                                }
                                            } else if (str.equals("xma_p2m_async_controller") && C183228jl.A0u(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2m.messenger.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler", "invoke");
                                                P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler = c183228jl.A0g;
                                                if (!p2mBloksAsyncControllerXmaHandler.A04) {
                                                    p2mBloksAsyncControllerXmaHandler.A04 = true;
                                                    if (interfaceC22303AjQ != null && (strA0t2 = (c118285hP = (C118285hP) interfaceC22303AjQ).A0t(-1151218932)) != null) {
                                                        C5I5 c5i53 = C5I4.A03;
                                                        C47R[] c47rArr3 = C31741Erg.A03;
                                                        C31741Erg c31741Erg = (C31741Erg) c5i53.A00(strA0t2, HHZ.A00);
                                                        if (c31741Erg != null && (strA02 = A02(c118285hP)) != null && (lA0g = AbstractC18180ln.A0g(strA02)) != null) {
                                                            FbUserSession fbUserSession4 = p2mBloksAsyncControllerXmaHandler.A02;
                                                            Context context7 = p2mBloksAsyncControllerXmaHandler.A00;
                                                            LAo lAoA00 = AbstractC44889LAi.A00(context7, fbUserSession4);
                                                            C21472AOa c21472AOa = new C21472AOa(p2mBloksAsyncControllerXmaHandler);
                                                            HashMap mapA0w5 = AnonymousClass001.A0w();
                                                            HashMap mapA0w6 = AnonymousClass001.A0w();
                                                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
                                                            mapA0w5.put("target_id", lA0g);
                                                            mapA0w5.put("action_type", c31741Erg.A00);
                                                            bitSetA1D2.set(0);
                                                            mapA0w5.put("entry_point", c31741Erg.A01);
                                                            Map map2 = c31741Erg.A02;
                                                            if (map2 != null && !map2.isEmpty()) {
                                                                mapA0w5.put("extra_data", map2);
                                                            }
                                                            if (bitSetA1D2.nextClearBit(0) < 1) {
                                                                throw AnonymousClass001.A0P("Missing Required Props");
                                                            }
                                                            AbstractC165637oT.A0s(c21472AOa, AbstractC76793hO.A00(60), mapA0w5, mapA0w6).A00(context7, lAoA00);
                                                            if (map2 == null || (strA0t3 = AnonymousClass001.A0c("progress_dialog_text", map2)) == null) {
                                                                strA0t3 = C18N.A0t(context7, 2132023201);
                                                            }
                                                            handlerA09 = AnonymousClass001.A09();
                                                            runnableC50079OBr = new RunnableC50079OBr(p2mBloksAsyncControllerXmaHandler, strA0t3);
                                                            handlerA09.post(runnableC50079OBr);
                                                        }
                                                    }
                                                }
                                            } else if (str.equals("xma_p2m_scan_to_pay") && C183228jl.A12(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2m.messenger.payment.ctahandler.scantopay.P2MScanToPayXMAHandler", "invoke");
                                                P2MScanToPayXMAHandler p2MScanToPayXMAHandler = c183228jl.A0n;
                                                if (interfaceC22303AjQ != null && (strA0t = ((C118285hP) interfaceC22303AjQ).A0t(-1184643414)) != null) {
                                                    ThreadKey threadKey5 = message.A0V;
                                                    Long lValueOf = threadKey5 != null ? Long.valueOf(threadKey5.A05) : null;
                                                    Map mapA0x = C18O.A0x("page_id", strA0t);
                                                    ((C48662NFe) C273418w.A0D(p2MScanToPayXMAHandler.A00)).A01(null, MKV.QR_SCAN_XMA, FOL.A02, MKQ.SCAN_TO_PAY, EnumC46657MKj.A01, fbUserSession, C18O.A0c(strA0t), lValueOf, null, null, C05A.A0E());
                                                    C6HV c6hv = C6HV.A0b;
                                                    QRScannerFragment qRScannerFragment = new QRScannerFragment();
                                                    qRScannerFragment.A01 = c6hv;
                                                    qRScannerFragment.A02 = mapA0x;
                                                    if (interfaceC187018r0 != null) {
                                                        interfaceC187018r0.CfV(view, qRScannerFragment);
                                                    }
                                                }
                                            } else if (str.equals("xma_p2p_payment_details") && C183228jl.A13(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.payment.xmactahandler.paymentdetails.P2pPaymentDetailsXmaHandler", "invoke");
                                                P2pPaymentDetailsXmaHandler p2pPaymentDetailsXmaHandler = c183228jl.A0o;
                                                if (interfaceC22303AjQ != null && (strA045 = A04(interfaceC22303AjQ)) != null) {
                                                    A06(view, p2pPaymentDetailsXmaHandler.A00, (C140926iV) C273418w.A0D(p2pPaymentDetailsXmaHandler.A01), message, strA045);
                                                }
                                            } else if (str.equals("xma_p2p_payment_details_receive_money") && C183228jl.A14(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.payment.xmactahandler.receivemoney.P2pReceiveMoneyXmaHandler", "invoke");
                                                P2pReceiveMoneyXmaHandler p2pReceiveMoneyXmaHandler = c183228jl.A0p;
                                                if (interfaceC22303AjQ != null && (strA044 = A04(interfaceC22303AjQ)) != null) {
                                                    A06(view, p2pReceiveMoneyXmaHandler.A00, (C140926iV) C273418w.A0D(p2pReceiveMoneyXmaHandler.A01), message, strA044);
                                                }
                                            } else if (str.equals("xma_p2p_request_pay") && C183228jl.A15(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.payment.xmactahandler.requestpay.P2pRequestPayXmaHandler", "invoke");
                                                P2pRequestPayXmaHandler p2pRequestPayXmaHandler = c183228jl.A0q;
                                                if (interfaceC22303AjQ != null && (strA043 = A04(interfaceC22303AjQ)) != null) {
                                                    A06(view, p2pRequestPayXmaHandler.A00, (C140926iV) C273418w.A0D(p2pRequestPayXmaHandler.A01), message, strA043);
                                                }
                                            } else if (str.equals("xma_p2p_shared_payment_details") && C183228jl.A16(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.payment.xmactahandler.sharedpayments.P2pSharedPaymentsDetailsXmaHandler", "invoke");
                                                if (interfaceC22303AjQ == null) {
                                                    throw AnonymousClass001.A0P("model must not be null");
                                                }
                                                String strA048 = A04(interfaceC22303AjQ);
                                                if (strA048 == null) {
                                                    throw AnonymousClass001.A0P("targetId must not be null");
                                                }
                                                N3I n3iA0D3 = AbstractC165607oQ.A0D("com.bloks.www.p2p.payments.transaction.detail");
                                                n3iA0D3.A02("entry_point", LBH.A0W.mValue);
                                                n3iA0D3.A02(AbstractC93724aA.A00(481), strA048);
                                                AbstractC165607oQ.A1F(AbstractC93734aB.A0B(view), AbstractC76803hP.A06(), n3iA0D3);
                                            } else if (str.equals("xma_p2p_verify_info") && C183228jl.A17(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.payment.xmactahandler.verifyinfo.P2pVerifyInfoXmaHandler", "invoke");
                                                P2pVerifyInfoXmaHandler p2pVerifyInfoXmaHandler = c183228jl.A0r;
                                                if (interfaceC22303AjQ != null && (strA042 = A04(interfaceC22303AjQ)) != null) {
                                                    A06(view, p2pVerifyInfoXmaHandler.A00, (C140926iV) C273418w.A0D(p2pVerifyInfoXmaHandler.A01), message, strA042);
                                                }
                                            } else if (str.equals("xma_referral_accept") && C183228jl.A18(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.acceptreferral.AcceptReferralCtaHandler", "invoke");
                                                if (interfaceC22303AjQ != null && (strA037 = A03(interfaceC22303AjQ)) != null) {
                                                    try {
                                                        N6F.A01(AbstractC93734aB.A0B(view), C18N.A18(strA037).getString("referral_id"), LBH.A05.mValue, true, true);
                                                    } catch (JSONException unused2) {
                                                        C18P.A0O().DBI("P2PReferralException", AbstractC10760Rg.A0Z("Unable to parse JSON string from Accept Referral XMA", strA037));
                                                    }
                                                }
                                            } else if (str.equals("xma_fb_shops_referral_detail") && C183228jl.A19(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.fbshopsseedetails.FBShopReferralSeeDetailsCtaHandler", "invoke");
                                                if (interfaceC22303AjQ != null && (strA036 = A03(interfaceC22303AjQ)) != null) {
                                                    try {
                                                        String string2 = C18N.A18(strA036).getString("referral_id");
                                                        AnonymousClass066.A00(message);
                                                        ParticipantInfo participantInfo2 = message.A0L;
                                                        AnonymousClass066.A00(participantInfo2);
                                                        String str8 = participantInfo2.A0G.f3830id;
                                                        AnonymousClass066.A00(str8);
                                                        AbstractC47325MgD.A00(view.getContext(), string2, str8);
                                                    } catch (JSONException unused3) {
                                                        C18O.A0D().DBI("FBShopsReferralException", AbstractC10760Rg.A0Z("Unable to parse JSON string from XMA", strA036));
                                                    }
                                                }
                                            } else if (str.equals("xma_referral_invite_friends") && C183228jl.A1A(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.invitefriends.InviteFriendsCtaHandler", "invoke");
                                                String str9 = LBH.A05.mValue;
                                                String strA0e = C18O.A0e();
                                                Context contextA0B4 = AbstractC93734aB.A0B(view);
                                                N3I n3iA0D4 = AbstractC165607oQ.A0D("com.bloks.www.p2p.payment.referral_share_sheet");
                                                n3iA0D4.A02("entry_point", str9);
                                                n3iA0D4.A02("session_id", strA0e);
                                                AbstractC165607oQ.A1F(contextA0B4, AbstractC76803hP.A06(), n3iA0D4);
                                            } else if (str.equals("xma_referral_see_details") && C183228jl.A1B(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.seedetails.SeeDetailsCtaHandler", "invoke");
                                                if (interfaceC22303AjQ != null && (strA035 = A03(interfaceC22303AjQ)) != null) {
                                                    try {
                                                        String string3 = C18N.A18(strA035).getString("incentive_transaction_id");
                                                        C24750yX.A0F(string3);
                                                        Context context8 = view.getContext();
                                                        C24750yX.A0G(string3, 1);
                                                        Intent intentA082 = AnonymousClass001.A08("android.intent.action.VIEW");
                                                        intentA082.setData(C0C4.A04(AbstractC10760Rg.A0Z("fb-messenger://payments/receipt?product_id=", string3)));
                                                        C18O.A0M().A0B(context8, intentA082);
                                                    } catch (JSONException unused4) {
                                                        C18P.A0O().DBI("P2PReferralException", AbstractC10760Rg.A0Z("Unable to parse JSON string from XMA", strA035));
                                                    }
                                                }
                                            } else if (str.equals("xma_referral_see_terms") && C183228jl.A1C(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.seeterms.SeeTermsCtaHandler", "invoke");
                                                if (interfaceC22303AjQ != null && (strA034 = A03(interfaceC22303AjQ)) != null) {
                                                    try {
                                                        JSONObject jSONObjectA18 = C18N.A18(strA034);
                                                        if (jSONObjectA18.has("is_sender")) {
                                                            if (jSONObjectA18.getBoolean("is_sender")) {
                                                                if (jSONObjectA18.has("sender_reward_id")) {
                                                                    string = jSONObjectA18.getString("sender_reward_id");
                                                                    if (string != null) {
                                                                        N6F.A00(AbstractC93734aB.A0B(view), string, LBH.A05.mValue);
                                                                    }
                                                                }
                                                            } else if (jSONObjectA18.has("receiver_reward_id")) {
                                                                string = jSONObjectA18.getString("receiver_reward_id");
                                                                if (string != null) {
                                                                }
                                                            }
                                                        }
                                                    } catch (JSONException unused5) {
                                                        C18P.A0O().DBI("P2PReferralException", AbstractC10760Rg.A0Z("Unable to parse JSON string from XMA", strA034));
                                                    }
                                                }
                                            } else if (str.equals("xma_referral_send_money") && C183228jl.A1D(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("payments.p2p.messenger.referral.ctahandler.sendmoney.SendMoneyCtaHandler", "invoke");
                                                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                                                intentA08.setData(C0C4.A04(AbstractC10760Rg.A0Z("fb-messenger://payments/new?source=referral_h1_2021", LBH.A05.mValue)));
                                                c070909iA0M = C18O.A0M();
                                                context = view.getContext();
                                            } else if (str.equals("xma_view_messenger_catalog") && C183228jl.A0C(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.viewcatalogctahandler.ViewCatalogCtaHandler", "invoke");
                                                try {
                                                    try {
                                                        ViewCatalogCtaHandler viewCatalogCtaHandler = c183228jl.A06;
                                                        HXU.A00(viewCatalogCtaHandler.A00);
                                                        String strA173 = interfaceC22303AjQ != null ? AbstractC165607oQ.A17((C118285hP) interfaceC22303AjQ) : null;
                                                        if (strA173 == null) {
                                                            strA173 = "";
                                                        }
                                                        Uri uriA0F2 = AbstractC93734aB.A0F(strA173);
                                                        String queryParameter3 = uriA0F2.getQueryParameter("referrer");
                                                        if (queryParameter3 == null) {
                                                            queryParameter3 = "catalog_xma";
                                                        }
                                                        String strA00 = ECE.A00(81);
                                                        String queryParameter4 = uriA0F2.getQueryParameter(strA00);
                                                        String str10 = queryParameter4 != null ? queryParameter4 : "";
                                                        C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                                                        if (interfaceC22303AjQ != null && (strA04 = A04(interfaceC22303AjQ)) != null) {
                                                            A0N.A00((A0N) C273418w.A0D(viewCatalogCtaHandler.A02), "entrypoint_click", Long.parseLong(strA04));
                                                            C183598kV c183598kV = (C183598kV) C1C7.A02(null, fbUserSession, 67361);
                                                            C183598kV.A01(c183598kV, new C29673DwS(c183598kV, 15));
                                                            Context context9 = view.getContext();
                                                            HashMap mapA0w7 = AnonymousClass001.A0w();
                                                            HashMap mapA0w8 = AnonymousClass001.A0w();
                                                            HashMap mapA0w9 = AnonymousClass001.A0w();
                                                            BitSet bitSetA1D3 = AbstractC93734aB.A1D(1);
                                                            mapA0w7.put("page_id", strA04);
                                                            bitSetA1D3.set(0);
                                                            mapA0w7.put("referrer", queryParameter3);
                                                            mapA0w7.put(strA00, str10);
                                                            AbstractC204349mt.A00(context9, c49946O5f, bitSetA1D3, mapA0w9, mapA0w8, mapA0w7);
                                                        }
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    C0CT.A00(j, 820237276);
                                                    throw th;
                                                }
                                            } else if (str.equals("xma_rtc_new_audio_default") && C183228jl.A0B(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.bizrtc.xmactas.pageaudiocall.PageAudioCallCTAHandler", "invoke");
                                                C273418w c273418wA00 = C273318u.A00(82849);
                                                C1CI c1ciA0N = AbstractC165627oS.A0N();
                                                if (C18N.A1X(C1CO.A08(), 36313570534956415L)) {
                                                    String strA039 = interfaceC22303AjQ != null ? A03(interfaceC22303AjQ) : null;
                                                    C03G c03g = new C03G();
                                                    Gson gson = new Gson();
                                                    if (strA039 == null) {
                                                        strA039 = "{}";
                                                    }
                                                    Map map3 = (Map) gson.A06(strA039, Map.class);
                                                    C03G c03g2 = new C03G();
                                                    C24750yX.A0F(map3);
                                                    if (map3.containsKey("expiration_date")) {
                                                        c03g2.element = "page_call_prompt_xma";
                                                        Object obj = map3.get("expiration_date");
                                                        c03g.element = obj instanceof Double ? obj : null;
                                                    } else {
                                                        c03g2.element = "page_incoming_missed_admin_message";
                                                    }
                                                    runnableC21632AUe = new AVJ(view, fbUserSession, c273418wA00, message, c03g2, c03g);
                                                } else {
                                                    runnableC21632AUe = new RunnableC21632AUe(view, fbUserSession, c273418wA00, message);
                                                }
                                                c1ciA0N.A06(runnableC21632AUe);
                                            } else if (str.equals("xma_account_link") && C183228jl.A08(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.accountlink.implementations.accountlink.AccountLinkCTAHandler", "invoke");
                                                AccountLinkCTAHandler accountLinkCTAHandler = c183228jl.A04;
                                                String strValueOf = String.valueOf(interfaceC22303AjQ != null ? Integer.valueOf(((C118285hP) interfaceC22303AjQ).getIntValue(-1350568534)) : null);
                                                ThreadKey threadKey6 = message.A0V;
                                                String strValueOf2 = String.valueOf(threadKey6 != null ? Long.valueOf(threadKey6.A02) : null);
                                                if (strValueOf.length() != 0 && !strValueOf.equals(StrictModeDI.empty) && strValueOf2.length() != 0 && !strValueOf2.equals(StrictModeDI.empty)) {
                                                    C200479eX c200479eX = (C200479eX) C273418w.A0D(accountLinkCTAHandler.A02);
                                                    String str11 = message.A1f;
                                                    G35 g35 = new G35(fbUserSession, accountLinkCTAHandler, strValueOf2, strValueOf);
                                                    C273418w.A0C(c200479eX.A03).markerStart(508626044);
                                                    ?? r4 = new C84803wu() { // from class: X.9Db
                                                    };
                                                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strValueOf, "cta_id");
                                                    C06T.A00(c06tA0Q, str11, "message_id");
                                                    GraphQlQueryParamSet.A00(c06tA0Q, r4.A00, "input");
                                                    C273418w.A07(c200479eX.A01).A06(new AV4(fbUserSession, r4, g35, c200479eX, strValueOf));
                                                }
                                            } else if (str.equals("xma_event_rsvp") && C183228jl.A0J(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.events.xma.xmactas.eventrsvpctahandler.EventRsvpCtaHandlerImplementation", "invoke");
                                                EventRsvpCtaHandlerImplementation eventRsvpCtaHandlerImplementation = c183228jl.A0C;
                                                InterfaceC22304AjR interfaceC22304AjR2 = message.A09;
                                                String strA0m = interfaceC22304AjR2 != null ? ((C6GM) interfaceC22304AjR2).A0m() : null;
                                                ThreadKey threadKey7 = message.A0V;
                                                Long lA0j = threadKey7 != null ? AbstractC165617oR.A0j(threadKey7) : null;
                                                if (strA0m != null && lA0j != null && interfaceC187018r0 != null) {
                                                    C209359xQ c209359xQ = new C209359xQ(null, null, "xma_action_open_event_rsvp_bottom_sheet");
                                                    c209359xQ.A00.putParcelable("extra_event_rsvp_extension_params", AbstractC26320CbT.A00(AbstractC165627oS.A0o(eventRsvpCtaHandlerImplementation.A02), "thread_view", "xma", null, Long.parseLong(strA0m), lA0j.longValue()));
                                                    ((ExecutorService) C273418w.A0D(eventRsvpCtaHandlerImplementation.A04)).execute(new RunnableC21606ATe(view, c209359xQ, interfaceC187018r0));
                                                    ((C27438Cv6) C273418w.A0D(eventRsvpCtaHandlerImplementation.A03)).A00(strA0m, "xma", "thread_view", null);
                                                }
                                            } else if (str.equals("fill_in_thread_form") && C183228jl.A0O(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.leadgen.xmactas.fillinthreadforms.FillInThreadFormCtaHandler", "invoke");
                                                FillInThreadFormCtaHandler fillInThreadFormCtaHandler = c183228jl.A0H;
                                                if (interfaceC22303AjQ != null && (strA033 = A03(interfaceC22303AjQ)) != null) {
                                                    C194899He c194899He = (C194899He) C5IA.A00(C50373OPj.A00, C5I4.A03).A00(strA033, HHM.A00);
                                                    if (c194899He != null) {
                                                        N3I n3iA0D5 = AbstractC165607oQ.A0D("com.bloks.www.lbo.bo.in_thread_form");
                                                        String str12 = c194899He.A00;
                                                        n3iA0D5.A02("in_thread_form_id", str12);
                                                        n3iA0D5.A02("ad_id_associated_with_thread", c194899He.A01);
                                                        n3iA0D5.A02("referrer_ui_component", "messenger_buyer_xma_cta");
                                                        ThreadKey threadKey8 = message.A0V;
                                                        String strValueOf3 = String.valueOf(threadKey8 != null ? Long.valueOf(threadKey8.A02) : null);
                                                        if (str12 == null) {
                                                            str12 = "";
                                                        }
                                                        AbstractC165607oQ.A1F(AbstractC93734aB.A0B(view), (C44827L7j) C273418w.A0D(fillInThreadFormCtaHandler.A02), n3iA0D5);
                                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "open_new_in_thread_form_xma_click");
                                                        if (c62112rgA0A.isSampled()) {
                                                            c62112rgA0A.A7f("page_id", strValueOf3);
                                                            c62112rgA0A.A7f("form_id", str12);
                                                            c62112rgA0A.A7f("form_send_source", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                                                            c62112rgA0A.Beo();
                                                        }
                                                    }
                                                }
                                            } else if (str.equals("filled_in_thread_form_successfully") && C183228jl.A0N(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.leadgen.xmactas.filledinthreadformssuccess.FilledInThreadFormSuccessCtaHandler", "invoke");
                                                FilledInThreadFormSuccessCtaHandler filledInThreadFormSuccessCtaHandler = c183228jl.A0G;
                                                if (interfaceC22303AjQ != null && (strA032 = A03(interfaceC22303AjQ)) != null) {
                                                    C194909Hf c194909Hf = (C194909Hf) C5IA.A00(OPi.A00, C5I4.A03).A00(strA032, HHL.A00);
                                                    if (c194909Hf != null) {
                                                        N3I n3iA0D6 = AbstractC165607oQ.A0D("com.bloks.www.lbo.bo.in_thread_form.filled_form");
                                                        String str13 = c194909Hf.A00;
                                                        n3iA0D6.A02("in_thread_form_id", str13);
                                                        n3iA0D6.A02("filled_in_thread_form_response_id", c194909Hf.A01);
                                                        n3iA0D6.A02("ad_id_associated_with_thread", c194909Hf.A02);
                                                        ThreadKey threadKey9 = message.A0V;
                                                        String strValueOf4 = String.valueOf(threadKey9 != null ? Long.valueOf(threadKey9.A02) : null);
                                                        if (str13 == null) {
                                                            str13 = "";
                                                        }
                                                        AbstractC165607oQ.A1F(AbstractC93734aB.A0B(view), (C44827L7j) C273418w.A0D(filledInThreadFormSuccessCtaHandler.A02), n3iA0D6);
                                                        c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "open_submitted_in_thread_form_xma_click");
                                                        if (c62112rgA0A.isSampled()) {
                                                            c62112rgA0A.A7f("page_id", strValueOf4);
                                                            c62112rgA0A.A7f("form_id", str13);
                                                            c62112rgA0A.A7f("form_send_source", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                                                            c62112rgA0A.Beo();
                                                        }
                                                    }
                                                }
                                            } else if (str.equals("xma_workplace_chat_bot_submit_feedback") && C183228jl.A0h(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.xma.template.core.cta.botfeedback.SendBotFeedbackCtaHandler", "invoke");
                                                SendBotFeedbackCtaHandler sendBotFeedbackCtaHandler = c183228jl.A0U;
                                                if (interfaceC22303AjQ != null && (strA03 = A03(interfaceC22303AjQ)) != null) {
                                                    C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA03, AbstractC93724aA.A00(62));
                                                    C1OB c1obA02 = C1O9.A02(C18P.A0K());
                                                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                    GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "data");
                                                    C273418w.A0J(sendBotFeedbackCtaHandler.A02, new C8sM(sendBotFeedbackCtaHandler, 10), c1obA02.A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GN.class, "WorkplaceChatBotSubmitFeedback", null, "data", "fbandroid", 2056863028, 384, 527107022L, 527107022L, false, true))));
                                                }
                                            } else if (str.equals("xma_shared_album_viewer") && C183228jl.A0d(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.sharedalbum.ctahandler.openviewer.SharedAlbumXmaOpenViewerCtaHandler", "invoke");
                                                SharedAlbumXmaOpenViewerCtaHandler sharedAlbumXmaOpenViewerCtaHandler = c183228jl.A0R;
                                                String strA049 = interfaceC22303AjQ != null ? A04(interfaceC22303AjQ) : null;
                                                ThreadKey threadKey10 = message.A0V;
                                                String strA0q = interfaceC22303AjQ != null ? ((C118285hP) interfaceC22303AjQ).A0q() : null;
                                                if (interfaceC187018r0 == null || strA049 == null || threadKey10 == null || strA0q == null) {
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("CTA missing metadata ");
                                                    sbA0k.append(AnonymousClass001.A1T(interfaceC187018r0));
                                                    sbA0k.append(' ');
                                                    sbA0k.append(AnonymousClass001.A1T(strA049));
                                                    sbA0k.append(' ');
                                                    sbA0k.append(AnonymousClass001.A1T(threadKey10));
                                                    sbA0k.append(' ');
                                                    sbA0k.append(strA0q == null);
                                                    C18960nH.A0G("SharedAlbumXmaOpenViewerCtaHandler", sbA0k.toString());
                                                } else {
                                                    Bundle bundleA0G = C18N.A0G();
                                                    bundleA0G.putParcelable("extra_shared_album_args", new SharedAlbumArgs(threadKey10, C0RG.A01, strA0q, Long.parseLong(strA049)));
                                                    C22470AmA.A08(threadKey10, (C22470AmA) C273418w.A0D(sharedAlbumXmaOpenViewerCtaHandler.A02), "click", "photo_pile", Long.parseLong(strA049));
                                                    C209359xQ c209359xQ2 = new C209359xQ(bundleA0G, null, "xma_action_open_shared_album_viewer");
                                                    executorService = (ExecutorService) C273418w.A0D(sharedAlbumXmaOpenViewerCtaHandler.A03);
                                                    runnableC21555ARf = new AU0(view, c209359xQ2, interfaceC187018r0);
                                                    executorService.execute(runnableC21555ARf);
                                                }
                                            } else if (str.equals("xma_shared_album_add_yours") && C183228jl.A0c(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.sharedalbum.ctahandler.addyours.SharedAlbumXmaAddYoursCtaHandler", "invoke");
                                                SharedAlbumXmaAddYoursCtaHandler sharedAlbumXmaAddYoursCtaHandler = c183228jl.A0Q;
                                                String strA0410 = interfaceC22303AjQ != null ? A04(interfaceC22303AjQ) : null;
                                                ThreadKey threadKey11 = message.A0V;
                                                String strA0q2 = interfaceC22303AjQ != null ? ((C118285hP) interfaceC22303AjQ).A0q() : null;
                                                if (interfaceC187018r0 == null || strA0410 == null || threadKey11 == null || strA0q2 == null) {
                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                    sbA0k2.append("CTA missing metadata ");
                                                    sbA0k2.append(AnonymousClass001.A1T(interfaceC187018r0));
                                                    sbA0k2.append(' ');
                                                    sbA0k2.append(AnonymousClass001.A1T(strA0410));
                                                    sbA0k2.append(' ');
                                                    sbA0k2.append(AnonymousClass001.A1T(threadKey11));
                                                    sbA0k2.append(' ');
                                                    sbA0k2.append(strA0q2 == null);
                                                    C18960nH.A0G("SharedAlbumXmaAddYoursCtaHandler", sbA0k2.toString());
                                                } else {
                                                    Bundle bundleA0G2 = C18N.A0G();
                                                    bundleA0G2.putParcelable("extra_shared_album_args", new SharedAlbumArgs(threadKey11, C0RG.A01, strA0q2, Long.parseLong(strA0410)));
                                                    C209359xQ c209359xQ3 = new C209359xQ(bundleA0G2, null, "xma_action_open_shared_album_media_tray");
                                                    C22470AmA.A08(threadKey11, (C22470AmA) C273418w.A0D(sharedAlbumXmaAddYoursCtaHandler.A02), "click", "button_add", Long.parseLong(strA0410));
                                                    executorService = (ExecutorService) C273418w.A0D(sharedAlbumXmaAddYoursCtaHandler.A03);
                                                    runnableC21555ARf = new RunnableC21627ATz(view, c209359xQ3, interfaceC187018r0);
                                                    executorService.execute(runnableC21555ARf);
                                                }
                                            } else if (str.equals("xma_poll_details_planning_actions_button") && C183228jl.A0I(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.polls.planningactions.xma.xmactas.impl.PollDetailsPlanningActionsCtaHandlerImplementation", "invoke");
                                                PollDetailsPlanningActionsCtaHandlerImplementation pollDetailsPlanningActionsCtaHandlerImplementation = c183228jl.A0B;
                                                if (interfaceC187018r0 != null) {
                                                    C209359xQ c209359xQ4 = new C209359xQ(null, null, "xma_action_open_poll_details_planning_actions_menu");
                                                    String strA0411 = interfaceC22303AjQ != null ? A04(interfaceC22303AjQ) : null;
                                                    c209359xQ4.A00.putString("extra_polling_details_planning_actions_menu_poll_id", strA0411);
                                                    ((ExecutorService) C273418w.A0D(pollDetailsPlanningActionsCtaHandlerImplementation.A02)).execute(new ATZ(view, c209359xQ4, interfaceC187018r0));
                                                    TTy tTy = (TTy) C273418w.A0D(pollDetailsPlanningActionsCtaHandlerImplementation.A01);
                                                    FbUserSession fbUserSession5 = pollDetailsPlanningActionsCtaHandlerImplementation.A00;
                                                    ThreadKey threadKey12 = message.A0V;
                                                    C24750yX.A0G(fbUserSession5, 0);
                                                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "tap_poll_menu");
                                                    if (c62112rgA0A3.isSampled()) {
                                                        C193499Bb c193499Bb = new C193499Bb();
                                                        if (threadKey12 == null || (strA0g = C18O.A0g(threadKey12)) == null) {
                                                            strA0g = "-1";
                                                        }
                                                        c193499Bb.A07("thread_id", TTy.A00(tTy, strA0g));
                                                        c193499Bb.A01(AbstractC77253iK.A00(threadKey12), "thread_type");
                                                        if (strA0411 != null) {
                                                            c193499Bb.A07(AbstractC56223RyW.A00(42), strA0411);
                                                        }
                                                        c62112rgA0A3.A7h(c193499Bb, "poll");
                                                        c62112rgA0A3.Beo();
                                                    }
                                                }
                                            } else if (str.equals("memory_viewer") && C183228jl.A0U(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.memories.receiver.ctahandler.MemoryCtaHandler", "invoke");
                                                MemoryCtaHandler memoryCtaHandler = c183228jl.A0K;
                                                if (interfaceC22303AjQ == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                if (interfaceC187018r0 != null) {
                                                    C118285hP c118285hP7 = (C118285hP) interfaceC22303AjQ;
                                                    CallToAction callToActionA00 = A00(c118285hP7, new C77873ja(), AbstractC165607oQ.A17(c118285hP7));
                                                    C6ZP c6zp = C6ZO.A09;
                                                    String strA026 = A02(c118285hP7);
                                                    if (strA026 == null) {
                                                        strA026 = ConstantsKt.CAMERA_ID_FRONT;
                                                    }
                                                    InterfaceC187018r0.A00(c6zp.A01(callToActionA00, strA026, EnumC32459FLb.A0N.dbValue, ((C30851Pw) C273418w.A0D(memoryCtaHandler.A02)).A03()), view, null, interfaceC187018r0);
                                                    C24750yX.A0C(view.getContext());
                                                    C120065lK c120065lK = (C120065lK) AbstractC272018e.A05(69108);
                                                    String str14 = message.A1f;
                                                    ThreadKey threadKey13 = message.A0V;
                                                    if (threadKey13 != null) {
                                                        strA0n2 = AbstractC93744aC.A0n(threadKey13);
                                                        numValueOf = Integer.valueOf(ThreadKey.A00(threadKey13.A06));
                                                    } else {
                                                        strA0n2 = null;
                                                        numValueOf = null;
                                                    }
                                                    AbstractC22555Ana.A01(c120065lK.A00, null, numValueOf != null ? C18N.A0l(numValueOf.intValue()) : null, str14, strA0n2, 3L, 9L);
                                                } else {
                                                    C18960nH.A0E("MemoryCtaHandler", "Cannot process memory url");
                                                    AbstractC165607oQ.A1D(view.getContext(), 2132023212, 1);
                                                }
                                            } else if (str.equals("xma_unjoined_broadcast_channel") && C183228jl.A0b(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.publicchats.ctahandler.jointointeract.ChannelsJoinToInteractCtaHandler", "invoke");
                                                try {
                                                    try {
                                                        c183228jl.A0P.A00(view, c8yu, threadKey, interfaceC187018r0);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        C0CT.A00(j, 820237276);
                                                        throw th;
                                                    }
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            } else if (str.equals("xma_memu_onboarding") && C183228jl.A01(c183228jl)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.aibot.xma.memu.MEmuOnboardingCtaHandler", "invoke");
                                                MEmuOnboardingCtaHandler mEmuOnboardingCtaHandler = c183228jl.A01;
                                                C27799D4w c27799D4w = (C27799D4w) AbstractC272018e.A05(69313);
                                                ThreadKey threadKey14 = message.A0V;
                                                if (threadKey14 == null || (strA0n = AbstractC93744aC.A0n(threadKey14)) == null) {
                                                    strA0n = "";
                                                }
                                                c27799D4w.A01(threadKey14, strA0n);
                                                executorService = (ExecutorService) C273418w.A0D(mEmuOnboardingCtaHandler.A01);
                                                runnableC21555ARf = new RunnableC21555ARf(view, interfaceC187018r0);
                                                executorService.execute(runnableC21555ARf);
                                            }
                                            c070909iA0M.A0B(context, intentA08);
                                        }
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.template.core.cta.file.FileCtaHandler", "invoke");
                                    if (interfaceC22303AjQ != null && c183258jo != null && (str4 = c183258jo.A02) != null && str4.length() != 0 && (str5 = c183258jo.A01) != null && str5.length() != 0) {
                                        C118285hP c118285hP8 = (C118285hP) interfaceC22303AjQ;
                                        OtherAttachmentData otherAttachmentData = new OtherAttachmentData(null, 0, str4, str5, c118285hP8.A0t(-673417101), c118285hP8.A0t(-1690722221), "*/*");
                                        C209359xQ c209359xQ5 = new C209359xQ(null, null, "xma_action_open_download_dialog");
                                        c209359xQ5.A00.putParcelable("extra_other_attachment_data", otherAttachmentData);
                                        if (interfaceC187018r0 != null) {
                                            interfaceC187018r0.Ch1(view, c209359xQ5);
                                        }
                                    }
                                }
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            } finally {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e4) {
                            throw e4;
                        }
                    }
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.xma.template.core.cta.postback.PostbackCtaHandler", "invoke");
                    PostbackCtaHandler postbackCtaHandler = c183228jl.A0W;
                    if (interfaceC22303AjQ != null) {
                        ((GLN) C273418w.A0D(postbackCtaHandler.A02)).A03(interfaceC22303AjQ);
                        C118285hP c118285hP9 = (C118285hP) interfaceC22303AjQ;
                        String strA027 = A02(c118285hP9);
                        if (strA027 == null) {
                            String strA0t12 = c118285hP9.A0t(-500227283);
                            strA027 = null;
                            if (strA0t12 != null && (abstractC38141kxA0G = C37991kY.A00().A0F(strA0t12).A0G("postback")) != null) {
                                strA027 = AbstractC93744aC.A0q(abstractC38141kxA0G, "cta_id", null);
                            }
                        }
                        WebhookPlatformPostbackMetadata webhookPlatformPostbackMetadata = new WebhookPlatformPostbackMetadata(strA027, null, null, null, null, message.A1f, false, true);
                        C273418w.A0G(postbackCtaHandler.A04);
                        String strA0j = AbstractC93744aC.A0j();
                        C5QF c5qf = new C5QF();
                        c5qf.A0V = message.A0V;
                        c5qf.A1q = strA0j;
                        c5qf.A1g = strA0j;
                        C5QF.A00(c5qf, c118285hP9.A0q());
                        c5qf.A05(C2A9.A0M);
                        IgnoreForWebhookPlatformMetadata ignoreForWebhookPlatformMetadata = new IgnoreForWebhookPlatformMetadata();
                        ignoreForWebhookPlatformMetadata.A00 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5qf.A0L(AbstractC126755xw.A03(webhookPlatformPostbackMetadata, ignoreForWebhookPlatformMetadata));
                        String strA0t13 = c118285hP9.A0t(-500227283);
                        if (strA0t13 != null) {
                            c5qf.A1s = strA0t13;
                        }
                        FbUserSession fbUserSession6 = postbackCtaHandler.A01;
                        C5QQ c5qq = (C5QQ) AbstractC29061Hl.A06(fbUserSession6, 49653);
                        Message messageA0g = AbstractC93734aB.A0g(c5qf);
                        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("MESSENGER_PLATFORM_POSTBACK");
                        C5QV c5qv = C5QV.A17;
                        C273418w.A0G(postbackCtaHandler.A03);
                        c5qq.A0P(c5qv, messageA0g, navigationTriggerA03, "MESSENGER_PLATFORM_POSTBACK", C35571gD.A00(fbUserSession6));
                    }
                    j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Exception e5) {
                throw e5;
            }
        } finally {
            c1ye.A00();
        }
    }

    public static void A06(View view, FbUserSession fbUserSession, C140926iV c140926iV, Message message, String str) throws NumberFormatException {
        Context context = view.getContext();
        C24750yX.A0C(context);
        Uri uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("fb-messenger://payments/receipt?product_id=", str));
        C24750yX.A0C(uriA04);
        c140926iV.A0K(context, uriA04, fbUserSession, message, EnumC93794aH.A1V);
    }

    /* JADX WARN: Removed duplicated region for block: B:547:0x0e88  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(View view, final FbUserSession fbUserSession, InterfaceC22303AjQ interfaceC22303AjQ, Message message, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0, C183258jo c183258jo, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834, String str, String str2) {
        long j;
        String strA02;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        String str3;
        String strA04;
        String strA042;
        String strA043;
        final String strA044;
        long j2;
        String strA045;
        C118285hP c118285hP;
        String strA022;
        String strA046;
        String strA047;
        String strA048;
        InterfaceC22121Ag3 interfaceC22121Ag32;
        String strA049;
        String strA0410;
        String strA0411;
        String strA0412;
        String strA0413;
        ThreadKey threadKey2;
        InterfaceC22305AjS interfaceC22305AjS;
        C118275hO c118275hOAzx;
        String strA0414;
        ThreadKey threadKey3;
        InterfaceC22305AjS interfaceC22305AjS2;
        C118275hO c118275hOAzx2;
        boolean zA0F;
        String strA0415;
        ThreadKey threadKey4;
        C118285hP c118285hP2;
        String strA0t;
        String strA023;
        boolean z;
        MailboxFutureImpl mailboxFutureImplA04;
        C118285hP c118285hP3;
        String strA024;
        C118285hP c118285hP4;
        String strA025;
        C118265hN c118265hNBG02;
        C118275hO c118275hOA0y2;
        C118285hP c118285hPA0y;
        String strA026;
        Long lA0g;
        String strA17;
        C118265hN c118265hNBG03;
        C118275hO c118275hOA0y3;
        C118285hP c118285hPA0y2;
        MsysInformationIdentifyCTAHandler msysInformationIdentifyCTAHandler;
        String strA0t2;
        long j3;
        Double d;
        C183228jl c183228jl = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c183228jl.A2H;
        c1ye.A05("messaging.xma.template.cta.GenericXmaCtaHandlerSpec", "invoke");
        try {
            try {
                try {
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
            if (!str.equals("rtc_call_summary") || !C183228jl.A0A(c183228jl)) {
                if (str.equals("xma_feedback_send") && C183228jl.A0D(c183228jl)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.customerfeedback.implementations.ctahandler.MsysCustomerFeedbackCTAHandler", "invoke");
                    MsysCustomerFeedbackCTAHandler msysCustomerFeedbackCTAHandler = c183228jl.A07;
                    C24750yX.A0C(view.getContext());
                    C9Su c9Su = new C9Su((C4GJ) C1C7.A02(null, fbUserSession, 16585));
                    if (interfaceC22303AjQ != null) {
                        long intValue = ((C118285hP) interfaceC22303AjQ).getIntValue(-1350568534);
                        C22442Alh c22442Alh = new C22442Alh(2, interfaceC22303AjQ, msysCustomerFeedbackCTAHandler, view);
                        z = false;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9Su.mMailboxApiHandleMetaProvider.ARm(0);
                        mailboxFutureImplA04 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22442Alh);
                        if (!interfaceExecutorC879147rARm.CtE(new Rz1(4, intValue, c9Su, mailboxFutureImplA04))) {
                            mailboxFutureImplA04.cancel(z);
                        }
                    }
                } else {
                    try {
                        try {
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                        if (str.equals("xma_customer_information") && C183228jl.A0E(c183228jl)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.customerinformation.implementations.ctahandler.CustomerInformationXmaCtaHandler", "invoke");
                            CustomerInformationXmaCtaHandler customerInformationXmaCtaHandler = c183228jl.A08;
                            if (interfaceC22303AjQ == null || (strA0t2 = ((C118285hP) interfaceC22303AjQ).A0t(-673417101)) == null) {
                                strA0t2 = "";
                            }
                            N3I n3iA0D = AbstractC165607oQ.A0D(AbstractC76793hO.A00(407));
                            n3iA0D.A02("form_id", strA0t2);
                            ((C44827L7j) C273418w.A0D(customerInformationXmaCtaHandler.A01)).A0B(AbstractC93734aB.A0B(view), n3iA0D.A00());
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(393));
                            if (c62112rgA0A.isSampled()) {
                                long j4 = 0;
                                ThreadKey threadKey5 = message.A0V;
                                if (threadKey5 != null) {
                                    j3 = threadKey5.A05;
                                    j4 = threadKey5.A02;
                                } else {
                                    j3 = 0;
                                }
                                AbstractC93744aC.A1A(c62112rgA0A, j4);
                                c62112rgA0A.A6X("consumer_id", Long.valueOf(j3));
                                c62112rgA0A.A7f("event_type", "xma_click");
                                c62112rgA0A.A7f("form_id", strA0t2);
                                c62112rgA0A.Beo();
                            }
                        } else {
                            if (str.equals("xma_biz_inbox_form_send") && C183228jl.A0F(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.informationidentify.implementations.businessinboxform.MsysBizInboxFormCTAHandler", "invoke");
                                msysInformationIdentifyCTAHandler = new MsysInformationIdentifyCTAHandler();
                            } else if (str.equals("xma_direct_send") && C183228jl.A0G(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.informationidentify.implementations.ctahandler.MsysInformationIdentifyCTAHandler", "invoke");
                                msysInformationIdentifyCTAHandler = c183228jl.A09;
                            } else if (str.equals("xma_view_event") && C183228jl.A0K(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.events.xma.xmactas.vieweventctahandler.LegacyViewEventCtaHandlerImplementation", "invoke");
                                LegacyViewEventCtaHandlerImplementation legacyViewEventCtaHandlerImplementation = c183228jl.A0D;
                                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                                if ((interfaceC22304AjR == null || (c118265hNBG03 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y3 = c118265hNBG03.A0y()) == null || (c118285hPA0y2 = c118275hOA0y3.A0y()) == null || (strA17 = AbstractC165607oQ.A17(c118285hPA0y2)) == null) && (interfaceC22303AjQ == null || (strA17 = AbstractC165607oQ.A17((C118285hP) interfaceC22303AjQ)) == null)) {
                                    C18960nH.A0G("LegacyViewEventCtaHandlerImplementation", "actionURL is absent");
                                } else {
                                    ((C140926iV) C272118f.A01(100027)).A0K(legacyViewEventCtaHandlerImplementation.A00, AbstractC93734aB.A0F(strA17), legacyViewEventCtaHandlerImplementation.A01, message, EnumC93794aH.A0c);
                                }
                            } else if (str.equals("xma_view_messenger_community_event") && C183228jl.A0H(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.mccoreevents.xmactas.viewmceventctahandler.ViewMessengerCommunityEventOrcaXmaCtaHandlerImpl", "invoke");
                                ViewMessengerCommunityEventOrcaXmaCtaHandlerImpl viewMessengerCommunityEventOrcaXmaCtaHandlerImpl = c183228jl.A0A;
                                InterfaceC22304AjR interfaceC22304AjR2 = message.A09;
                                if (interfaceC22304AjR2 == null || (c118265hNBG02 = interfaceC22304AjR2.BG0()) == null || (c118275hOA0y2 = c118265hNBG02.A0y()) == null || (c118285hPA0y = c118275hOA0y2.A0y()) == null || (strA026 = A02(c118285hPA0y)) == null || (lA0g = AbstractC18180ln.A0g(strA026)) == null) {
                                    C18960nH.A0G("ViewMessengerCommunityEventOrcaXmaCtaHandlerImpl", "CTA1 target_id is missing valid event id");
                                } else {
                                    ((C21081A4q) C272118f.A01(67852)).A03(viewMessengerCommunityEventOrcaXmaCtaHandlerImpl.A00, C0RG.A01, lA0g.longValue());
                                }
                            } else if (str.equals("contact_sharing_message") && C183228jl.A0L(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.sharecontact.xmactahandler.messagectahandler.ShareContactMessageCtaHandler", "invoke");
                                ShareContactMessageCtaHandler shareContactMessageCtaHandler = c183228jl.A0E;
                                ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A00(shareContactMessageCtaHandler.A01, "contact_share_message", interfaceC22303AjQ != null ? A04(interfaceC22303AjQ) : null);
                                ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A02("cta_clicked", AnonymousClass000.A00(179));
                                ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A03("contact_share_cta_message_on_enter", null);
                                if (interfaceC22303AjQ == null || (strA025 = A02((c118285hP4 = (C118285hP) interfaceC22303AjQ))) == null) {
                                    ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A05("contact_share_message", "Invalid model target id");
                                    ((C181108fd) C273418w.A0D(shareContactMessageCtaHandler.A05)).A03("contact_share_cta_message_failed", null);
                                } else {
                                    ((C200979gA) C273418w.A0D(shareContactMessageCtaHandler.A04)).A00(shareContactMessageCtaHandler.A01, shareContactMessageCtaHandler.A06, C18N.A0a(strA025), c118285hP4.A0t(-1151218932));
                                }
                            } else if (str.equals("contact_sharing_profile") && C183228jl.A0M(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler", "invoke");
                                ShareContactViewProfileCtaHandler shareContactViewProfileCtaHandler = c183228jl.A0F;
                                if (interfaceC22303AjQ != null && (strA024 = A02((c118285hP3 = (C118285hP) interfaceC22303AjQ))) != null) {
                                    ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A00(shareContactViewProfileCtaHandler.A01, "contact_share_view_profile", strA024);
                                    ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A03("contact_share_cta_profile_on_enter", null);
                                    ((C181108fd) C273418w.A0D(shareContactViewProfileCtaHandler.A04)).A02("cta_clicked", "Profile");
                                    ((C200979gA) C273418w.A0D(shareContactViewProfileCtaHandler.A03)).A00(shareContactViewProfileCtaHandler.A01, shareContactViewProfileCtaHandler.A07, C18N.A0a(strA024), c118285hP3.A0t(-1151218932));
                                }
                            } else if (str.equals("xma_live_location_sharing") && C183228jl.A0S(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.livelocation.core.xmactahandler.LocationSharingCtaHandler", "invoke");
                                LocationSharingCtaHandler locationSharingCtaHandler = c183228jl.A0I;
                                if (interfaceC187018r0 == null) {
                                    C18960nH.A02(LocationSharingCtaHandler.class, "XMACallback cannot be null to view live location");
                                } else {
                                    InterfaceC22304AjR interfaceC22304AjR3 = message.A09;
                                    AbstractC42681u7.A02(null, null, new C22684Apk(interfaceC187018r0, locationSharingCtaHandler, fbUserSession, view, interfaceC22304AjR3 != null ? interfaceC22304AjR3.BG0() : null, (InterfaceC09350Kg) null, 19), AbstractC42831uN.A02(AbstractC26701Ci9.A00), 3);
                                }
                            } else if (str.equals("marketplace_xma_call_function") && C183228jl.A0T(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.marketplace.xma.callfunction.MarketplaceXmaCallFunctionHandler", "invoke");
                                MarketplaceXmaCallFunctionHandler marketplaceXmaCallFunctionHandler = c183228jl.A0J;
                                if (C24750yX.areEqual(interfaceC22303AjQ != null ? A03(interfaceC22303AjQ) : null, "CALLING_REQUEST_ALLOW_CALLS_CTA")) {
                                    C24750yX.A0G(marketplaceXmaCallFunctionHandler.A01, 0);
                                    AbstractC78323kT.A00(EnumC78313kS.A17, null, null, null, null);
                                }
                                String str4 = message.A1f;
                                if (str4 != null && interfaceC22303AjQ != null && (threadKey4 = message.A0V) != null && (strA0t = (c118285hP2 = (C118285hP) interfaceC22303AjQ).A0t(-673417101)) != null && (strA023 = A02(c118285hP2)) != null) {
                                    long j5 = Long.parseLong(strA023);
                                    String strA0t3 = c118285hP2.A0t(-1151218932);
                                    if (strA0t3 != null) {
                                        C9Sz c9Sz = marketplaceXmaCallFunctionHandler.A02;
                                        long jA0w = threadKey4.A0w();
                                        z = false;
                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c9Sz.mMailboxApiHandleMetaProvider.ARm(0);
                                        mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                                        if (!interfaceExecutorC879147rARm2.CtE(new C59046ThL(c9Sz, mailboxFutureImplA04, str4, strA0t, strA0t3, jA0w, j5))) {
                                            mailboxFutureImplA04.cancel(z);
                                        }
                                    }
                                }
                            } else if (str.equals("xma_montage_share") && C183228jl.A0V(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.montage.core.cta.MontageXmaCtaHandler", "invoke");
                                try {
                                    try {
                                        MontageXmaCtaHandler montageXmaCtaHandler = c183228jl.A0L;
                                        Context context = view.getContext();
                                        if (interfaceC22303AjQ != null && (strA0415 = A04(interfaceC22303AjQ)) != null) {
                                            long j6 = Long.parseLong(strA0415);
                                            C2TU c2tu = (C2TU) C273418w.A0D(montageXmaCtaHandler.A02);
                                            ImmutableList immutableListM410of = ImmutableList.m410of();
                                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(j6));
                                            ImmutableList immutableListM410of2 = ImmutableList.m410of();
                                            C273418w.A0G(montageXmaCtaHandler.A03);
                                            c2tu.A00(new C187738sR(context, montageXmaCtaHandler, 15), immutableListM410of, immutableListM411of, immutableListM410of2, 1, false, C54932cd.A00(montageXmaCtaHandler.A01));
                                        }
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } else if (str.equals("xma_poll_details_button") && C183228jl.A0Y(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.polling.core.xmabuttoncta.PollingXmaButtonCtaHandler", "invoke");
                                PollingXmaButtonCtaHandler pollingXmaButtonCtaHandler = c183228jl.A0N;
                                if (interfaceC22303AjQ != null && (strA0414 = A04(interfaceC22303AjQ)) != null && (threadKey3 = message.A0V) != null && interfaceC187018r0 != null) {
                                    C209359xQ c209359xQ = new C209359xQ(null, null, "xma_action_open_polling_details");
                                    String strA0t4 = (c183258jo == null || (interfaceC22305AjS2 = c183258jo.A00) == null || (c118275hOAzx2 = interfaceC22305AjS2.Azx()) == null) ? null : c118275hOAzx2.A0t(1015015152);
                                    EnumC198449Za enumC198449Za = EnumC198449Za.POLL_XMA_VOTE_BUTTON;
                                    c209359xQ.A00.putParcelable("extra_polling_extension_params", GPQ.A01(threadKey3, new PollingInputParams(enumC198449Za, threadKey3, null, strA0414, strA0t4, false)));
                                    ((ExecutorService) C273418w.A0D(pollingXmaButtonCtaHandler.A02)).execute(new RunnableC21609ATh(view, c209359xQ, interfaceC187018r0));
                                    ((TTy) AbstractC272018e.A05(163932)).A05(enumC198449Za, pollingXmaButtonCtaHandler.A01, threadKey3, strA0414);
                                }
                            } else if (str.equals("ctx_business_whatsapp_share") && C183228jl.A09(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.ads.core.ctahandler.CTXBusinessWhatsAppShareCtaHandler", "invoke");
                                CTXBusinessWhatsAppShareCtaHandler cTXBusinessWhatsAppShareCtaHandler = c183228jl.A05;
                                if (interfaceC22303AjQ != null) {
                                    C118285hP c118285hP5 = (C118285hP) interfaceC22303AjQ;
                                    String strA172 = AbstractC165607oQ.A17(c118285hP5);
                                    String strA0t5 = c118285hP5.A0t(-1184643414);
                                    if (strA0t5 == null) {
                                        strA0t5 = "-1";
                                    }
                                    FbUserSession fbUserSession2 = cTXBusinessWhatsAppShareCtaHandler.A01;
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "wa_business_number_share_cta_click");
                                    if (c62112rgA0A2.isSampled()) {
                                        AbstractC93744aC.A1A(c62112rgA0A2, Long.parseLong(strA0t5));
                                        c62112rgA0A2.Beo();
                                    }
                                    if (strA172 != null && strA172.length() != 0) {
                                        try {
                                            Uri uriA04 = C0C4.A04(strA172);
                                            if (uriA04 != null) {
                                                ((C140926iV) C273418w.A0D(cTXBusinessWhatsAppShareCtaHandler.A02)).A0K(AbstractC93734aB.A0B(view), uriA04, fbUserSession2, message, EnumC93794aH.A1V);
                                            }
                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                        }
                                    }
                                }
                            } else if (str.equals("xma_poll_details_card") && C183228jl.A0Z(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.polling.core.xmacardcta.PollingXmaCardCtaHandler", "invoke");
                                PollingXmaCardCtaHandler pollingXmaCardCtaHandler = c183228jl.A0O;
                                if (interfaceC22303AjQ != null && (strA0413 = A04(interfaceC22303AjQ)) != null && (threadKey2 = message.A0V) != null) {
                                    C209359xQ c209359xQ2 = new C209359xQ(null, null, "xma_action_open_polling_details");
                                    EnumC198449Za enumC198449Za2 = EnumC198449Za.POLL_XMA_CARD_BACKGROUND;
                                    c209359xQ2.A00.putParcelable("extra_polling_extension_params", GPQ.A01(threadKey2, new PollingInputParams(enumC198449Za2, threadKey2, null, strA0413, (c183258jo == null || (interfaceC22305AjS = c183258jo.A00) == null || (c118275hOAzx = interfaceC22305AjS.Azx()) == null) ? null : c118275hOAzx.A0t(1015015152), false)));
                                    if (interfaceC187018r0 != null) {
                                        interfaceC187018r0.Ch1(view, c209359xQ2);
                                    }
                                    ((TTy) AbstractC272018e.A05(163932)).A05(enumC198449Za2, pollingXmaCardCtaHandler.A01, threadKey2, strA0413);
                                }
                            } else if (str.equals("portal_referral_see_details") && C183228jl.A0a(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.portal.referral.ctahandler.PortalReferralSeeDetailsCTAHandler", "invoke");
                                if (interfaceC22303AjQ != null && (strA0412 = A04(interfaceC22303AjQ)) != null) {
                                    N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.portal.referral.see_details");
                                    n3iA0D2.A02("referral_id", strA0412);
                                    AbstractC165607oQ.A1F(AbstractC93734aB.A0B(view), AbstractC76803hP.A06(), n3iA0D2);
                                }
                            } else if (str.equals("xma_shops_pdp") && C183228jl.A0f(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.shops.pdp.implementations.cta.ShopsPdpCtaHandler", "invoke");
                                C273418w.A0G(c183228jl.A0S.A01);
                                Context contextA0B = AbstractC93734aB.A0B(view);
                                if (interfaceC22303AjQ == null || (strA0411 = A04(interfaceC22303AjQ)) == null) {
                                    strA0411 = "";
                                }
                                C34276GFz.A00(contextA0B, C0RG.A00, strA0411);
                            } else if (str.equals("xma_merchant_confirm_order") && C183228jl.A0e(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.shops.bioreview.implementations.cta.BuyerInitiatedOrderReviewCtaHandler", "invoke");
                                C271918d c271918dA00 = C271918d.A00(131714);
                                if (message.A0V != null) {
                                    if (interfaceC22303AjQ == null || (strA0410 = A04(interfaceC22303AjQ)) == null) {
                                        throw new AWM("targetId should not be null");
                                    }
                                    C44827L7j c44827L7j = (C44827L7j) c271918dA00.get();
                                    Context contextA0B2 = AbstractC93734aB.A0B(view);
                                    N3I n3iA0D3 = AbstractC165607oQ.A0D("com.bloks.www.minishops.pdp.bio.confirmation");
                                    n3iA0D3.A02("order_id", strA0410);
                                    AbstractC165607oQ.A1F(contextA0B2, c44827L7j, n3iA0D3);
                                }
                            } else if (str.equals("xma_offers_view_details") && C183228jl.A0X(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.pageoffers.core.cta.OffersViewDetailsCtaHandler", "invoke");
                                Context context2 = view.getContext();
                                FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context2);
                                if (fragmentActivityA0K != null) {
                                    C271918d c271918dA002 = C271918d.A00(131714);
                                    if (message.A0V != null) {
                                        if (interfaceC22303AjQ == null || (strA049 = A04(interfaceC22303AjQ)) == null) {
                                            throw new AWM("targetId should not be null");
                                        }
                                        C44827L7j c44827L7j2 = (C44827L7j) c271918dA002.get();
                                        C24750yX.A0C(context2);
                                        C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                                        C24750yX.A0C(c0x0BH4);
                                        N3I n3iA0D4 = AbstractC165607oQ.A0D("com.bloks.www.messagingoffers.details");
                                        n3iA0D4.A02("offer_id", strA049);
                                        n3iA0D4.A02("referrer", C24750yX.A04("MESSAGING_OFFER_XMA"));
                                        c44827L7j2.A0A(context2, c0x0BH4, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D4.A00(), 40, 75);
                                    }
                                }
                            } else if (str.equals("xma_offers_buy_now") && C183228jl.A0W(c183228jl)) {
                                try {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.pageoffers.core.buynowcta.OffersBuyNowCtaHandler", "invoke");
                                    try {
                                        OffersBuyNowCtaHandler offersBuyNowCtaHandler = c183228jl.A0M;
                                        C200409eI c200409eI = (C200409eI) C273318u.A05(offersBuyNowCtaHandler.A00, 66816);
                                        if (interfaceC22303AjQ == null || (strA048 = A04(interfaceC22303AjQ)) == null) {
                                            throw new AWM("targetId should not be null");
                                        }
                                        FbUserSession fbUserSession3 = offersBuyNowCtaHandler.A01;
                                        C206939rj c206939rj = new C206939rj(interfaceC22121Ag3, anonymousClass834);
                                        C24750yX.A0G(fbUserSession3, 0);
                                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA048, "offer_id");
                                        C06T.A00(c06tA0Q, "MESSAGING_OFFER_XMA", "referrer");
                                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GD.class, "CreateBuyerInitiatedOrderFromOffer", null, "input", "fbandroid", 199182015, 384, 253996971L, 253996971L, false, true));
                                        c99824lLA02.A00 = C1CL.A02(fbUserSession3);
                                        C273418w c273418wA00 = C27791Ba.A00((Context) C273418w.A0D(c200409eI.A01), 49494);
                                        AnonymousClass834 anonymousClass8342 = c206939rj.A01;
                                        if (anonymousClass8342 != null && (interfaceC22121Ag32 = c206939rj.A00) != null) {
                                            interfaceC22121Ag32.CgK(anonymousClass8342);
                                        }
                                        C5LB c5lb = (C5LB) C273418w.A0D(c200409eI.A03);
                                        C273418w.A0G(c200409eI.A01);
                                        c5lb.A04(new C668130m(0, c273418wA00, c206939rj, c200409eI), AbstractC119455kA.A00(C1O9.A02(fbUserSession3).A04(c99824lLA02)), "create_buyer_initiated_order_from_offer");
                                    } catch (Exception e3) {
                                        throw e3;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } else if (str.equals("lead_forms_response") && C183228jl.A0P(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.leadoutcomes.leadforms.viewformdetailscta.LeadFormsViewFormDetailsCtaHandler", "invoke");
                                C271918d c271918dA003 = C271918d.A00(131714);
                                if (message.A0V != null) {
                                    if (interfaceC22303AjQ == null || (strA047 = A04(interfaceC22303AjQ)) == null) {
                                        throw new AWM("targetId should not be null");
                                    }
                                    N3I n3iA0D5 = AbstractC165607oQ.A0D("com.bloks.www.biim.lead_forms.view_response");
                                    n3iA0D5.A02("referrer_ui_component", "messenger_view_form_details_cta");
                                    n3iA0D5.A02("response_id", strA047);
                                    Context context3 = view.getContext();
                                    FragmentActivity fragmentActivityA0K2 = AbstractC165627oS.A0K(context3);
                                    Object obj = c271918dA003.get();
                                    if (fragmentActivityA0K2 != null) {
                                        C24750yX.A0C(context3);
                                        C0X0 c0x0BH42 = fragmentActivityA0K2.BH4();
                                        C24750yX.A0C(c0x0BH42);
                                        ((C44827L7j) obj).A0A(context3, c0x0BH42, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D5.A00(), 60, 60);
                                    } else {
                                        C24750yX.A0C(context3);
                                        AbstractC165607oQ.A1F(context3, (C44827L7j) obj, n3iA0D5);
                                    }
                                }
                            } else if (str.equals("lead_forms_request") && C183228jl.A0Q(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.leadoutcomes.leadforms.viewformrequestcta.LeadFormsViewFormRequestCtaHandler", "invoke");
                                C271918d c271918dA004 = C271918d.A00(131714);
                                if (message.A0V != null) {
                                    if (interfaceC22303AjQ == null || (strA046 = A04(interfaceC22303AjQ)) == null) {
                                        throw new AWM("targetId should not be null");
                                    }
                                    N3I n3iA0D6 = AbstractC165607oQ.A0D("com.bloks.www.biim.lead_forms.business_defined");
                                    n3iA0D6.A02("referrer_ui_component", "messenger_view_form_details_cta");
                                    n3iA0D6.A02("form_id", strA046);
                                    AbstractC165607oQ.A1F(AbstractC93734aB.A0B(view), (C44827L7j) c271918dA004.get(), n3iA0D6);
                                }
                            } else if (str.equals("lead_forms_request_editable") && C183228jl.A0R(c183228jl)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.leadoutcomes.leadforms.viewformrequesteditablecta.LeadFormsViewFormRequestEditableCtaHandler", "invoke");
                                Context contextA0B3 = AbstractC93734aB.A0B(view);
                                HXU.A00(contextA0B3);
                                if (message.A0V != null) {
                                    if (interfaceC22303AjQ == null || (strA022 = A02((c118285hP = (C118285hP) interfaceC22303AjQ))) == null) {
                                        throw new AWM("targetId should not be null");
                                    }
                                    String strA0t6 = c118285hP.A0t(-1151218932);
                                    if (strA0t6 == null) {
                                        throw new AWM("formTitle should not be null");
                                    }
                                    Map mapA0D = C05A.A0D(C18N.A17("form_id", strA022), C18N.A17("form_title", strA0t6));
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                                        throw AbstractC165607oQ.A0z();
                                    }
                                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                                    while (itA10.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21113A8u.A00);
                                    }
                                    new C48944Ndo(true, "com.bloks.www.lro.intent_classification.business_form.editable.open.screen_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(contextA0B3, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(contextA0B3, null, true));
                                }
                            } else {
                                if (!str.equals("xma_services_decline_booking") || !C183228jl.A04(c183228jl)) {
                                    if (str.equals("xma_services_confirm_booking") && C183228jl.A03(c183228jl)) {
                                        try {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.appointments.xmactas.confirmcta.ServicesBookingConfirmCtaHandler", "invoke");
                                            try {
                                                ServicesBookingConfirmCtaHandler servicesBookingConfirmCtaHandler = c183228jl.A02;
                                                if (interfaceC22303AjQ == null || (strA044 = A04(interfaceC22303AjQ)) == null) {
                                                    throw new AWM("targetId should not be null");
                                                }
                                                ThreadKey threadKey6 = message.A0V;
                                                if (threadKey6 == null) {
                                                    throw new AWM("viewerUserId should not be null");
                                                }
                                                long j7 = threadKey6.A05;
                                                final C200619fI c200619fI = (C200619fI) C273318u.A05(servicesBookingConfirmCtaHandler.A00, 67629);
                                                if (anonymousClass834 != null && interfaceC22121Ag3 != null) {
                                                    interfaceC22121Ag3.CgK(anonymousClass834);
                                                }
                                                c200619fI.A06 = new C205529p0(interfaceC22121Ag3);
                                                C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, String.valueOf(j7), "actor_id");
                                                C06T.A00(c06tA0Q2, strA044, TraceFieldType.RequestID);
                                                C06T.A00(c06tA0Q2, "BIIM_XMA", "referrer");
                                                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                                GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U2, "input");
                                                C1OB c1obA02 = C1O9.A02(fbUserSession);
                                                C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(C9GQ.class, "InstantBookingAdminAcceptAppointment", null, "input", "fbandroid", 325913143, 384, 1740287651L, 1740287651L, false, true));
                                                AbstractC93734aB.A1N(c99824lLA022, 740420216588428L);
                                                C1E6.A0C(c200619fI.A04, new C45I() { // from class: X.9CN
                                                    @Override // p000X.C45I
                                                    public /* bridge */ /* synthetic */ void A02(Object obj2) {
                                                        InterfaceC22121Ag3 interfaceC22121Ag33;
                                                        C200619fI c200619fI2 = c200619fI;
                                                        ((JWF) c200619fI2.A01.get()).A00();
                                                        C205529p0 c205529p0 = c200619fI2.A06;
                                                        if (c205529p0 == null || (interfaceC22121Ag33 = c205529p0.A00) == null) {
                                                            return;
                                                        }
                                                        interfaceC22121Ag33.AFH();
                                                    }

                                                    @Override // p000X.C45I
                                                    public void A03(Throwable th4) {
                                                        InterfaceC22121Ag3 interfaceC22121Ag33;
                                                        C200619fI c200619fI2 = c200619fI;
                                                        C18N.A0I(c200619fI2.A02).DBI(C200619fI.class.getName(), AbstractC10760Rg.A0x("admin_accept_appointment: ", strA044, " ", th4.getMessage()));
                                                        ((C133746Pz) c200619fI2.A03.get()).A02(new C152387Av(2132023212));
                                                        C205529p0 c205529p0 = c200619fI2.A06;
                                                        if (c205529p0 == null || (interfaceC22121Ag33 = c205529p0.A00) == null) {
                                                            return;
                                                        }
                                                        interfaceC22121Ag33.AFH();
                                                    }
                                                }, c1obA02.A04(c99824lLA022));
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } catch (Exception e4) {
                                                throw e4;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                        }
                                    } else if (str.equals("xma_services_reschedule_booking") && C183228jl.A07(c183228jl)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.appointments.xmactas.reschedulecta.ServicesBookingRescheduleCtaHandler", "invoke");
                                        C271918d c271918dA005 = C271918d.A00(131714);
                                        ThreadKey threadKey7 = message.A0V;
                                        if (threadKey7 != null) {
                                            long j8 = threadKey7.A05;
                                            long j9 = threadKey7.A02;
                                            if (interfaceC22303AjQ == null || (strA043 = A04(interfaceC22303AjQ)) == null) {
                                                throw new AWM("targetId should not be null");
                                            }
                                            C44827L7j c44827L7j3 = (C44827L7j) c271918dA005.get();
                                            Context contextA0B4 = AbstractC93734aB.A0B(view);
                                            N3I n3iA0D7 = AbstractC165607oQ.A0D("com.bloks.www.biim.appointment.booking");
                                            n3iA0D7.A02("page_id", String.valueOf(j8));
                                            n3iA0D7.A02(TraceFieldType.RequestID, strA043);
                                            n3iA0D7.A02("customer_id", String.valueOf(j9));
                                            n3iA0D7.A02("referrer_ui_component", "biim_xma");
                                            AbstractC165607oQ.A1F(contextA0B4, c44827L7j3, n3iA0D7);
                                        }
                                    } else if (str.equals("xma_services_add_to_calendar") && C183228jl.A02(c183228jl)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.appointments.xmactas.addtocalendarcta.ServicesBookingAddToCalendarCtaHandler", "invoke");
                                        GSD gsd = (GSD) C272118f.A01(101175);
                                        ThreadKey threadKey8 = message.A0V;
                                        if (threadKey8 == null) {
                                            throw new AWM("pageId should not be null");
                                        }
                                        long j10 = threadKey8.A02;
                                        if (interfaceC22303AjQ == null || (strA042 = A04(interfaceC22303AjQ)) == null) {
                                            throw new AWM("targetId should not be null");
                                        }
                                        Context contextA0B5 = AbstractC93734aB.A0B(view);
                                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0C, Long.valueOf(j10), strA042, AbstractC36434HSp.A00(32), "BUBBLE_CREATE");
                                        C24750yX.A0C(strLocaleSafe);
                                        gsd.A05(contextA0B5, strLocaleSafe);
                                    } else if (str.equals("xma_services_view_appointment_details") && C183228jl.A05(c183228jl)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.appointments.xmactas.detailscta.ServicesBookingViewAppointmentDetailsCtaHandler", "invoke");
                                        C271918d c271918dA006 = C271918d.A00(131714);
                                        if (message.A0V != null) {
                                            if (interfaceC22303AjQ == null || (strA04 = A04(interfaceC22303AjQ)) == null) {
                                                throw new AWM("targetId should not be null");
                                            }
                                            C44827L7j c44827L7j4 = (C44827L7j) c271918dA006.get();
                                            Context contextA0B6 = AbstractC93734aB.A0B(view);
                                            N3I n3iA0D8 = AbstractC165607oQ.A0D("com.bloks.www.biim.appointment.booking.view_details");
                                            n3iA0D8.A03 = "messenger_booking_view_details_screen";
                                            n3iA0D8.A02("root_screen_id", "messenger_booking_view_details_screen");
                                            n3iA0D8.A02(TraceFieldType.RequestID, strA04);
                                            n3iA0D8.A02("referrer_ui_component", "biim_xma");
                                            AbstractC165607oQ.A1F(contextA0B6, c44827L7j4, n3iA0D8);
                                        }
                                    } else if (str.equals("xma_services_request_appointment") && C183228jl.A06(c183228jl)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.appointments.xmactas.requestappointment.RequestAppointmentCtaHandler", "invoke");
                                        RequestAppointmentCtaHandler requestAppointmentCtaHandler = c183228jl.A03;
                                        ParticipantInfo participantInfo = message.A0L;
                                        if (participantInfo != null && (str3 = participantInfo.A0G.f3830id) != null) {
                                            Context context4 = view.getContext();
                                            AbstractC272018e.A05(147678);
                                            FbUserSession fbUserSession4 = requestAppointmentCtaHandler.A00;
                                            C24750yX.A0F(context4);
                                            C18O.A1K(fbUserSession4, 0, context4);
                                            if (C18N.A1X(C1CO.A08(), 36319205527731301L)) {
                                                N3I n3iA0D9 = AbstractC165607oQ.A0D("com.bloks.www.appointment.booking.messenger_buyer.request_flow");
                                                n3iA0D9.A03 = "messenger_buyer_request_screen";
                                                n3iA0D9.A02("root_screen_id", "messenger_buyer_request_screen");
                                                n3iA0D9.A02("page_id", str3);
                                                n3iA0D9.A02("referrer_ui_component", "messenger_book_now_xma");
                                                AbstractC165607oQ.A1F(context4, AbstractC76803hP.A06(), n3iA0D9);
                                            } else {
                                                GTB gtb = (GTB) AbstractC272018e.A05(101283);
                                                Uri uriA042 = null;
                                                try {
                                                    uriA042 = C0C4.A04(StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/services_vertical/book_appointment/?page_id=%s&referrer=%s&referrer_surface=message", str3, "messenger_book_now_xma"));
                                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                                }
                                                gtb.A0B(context4, uriA042, fbUserSession4);
                                            }
                                        }
                                    } else if (str.equals("xma_smag_postback") && C183228jl.A0g(c183228jl)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.support.cta.smagpostback.SMAGPostbackCtaHandler", "invoke");
                                        SMAGPostbackCtaHandler sMAGPostbackCtaHandler = c183228jl.A0T;
                                        if (interfaceC22303AjQ != null) {
                                            ((GLN) C273418w.A0D(sMAGPostbackCtaHandler.A02)).A03(interfaceC22303AjQ);
                                            C118285hP c118285hP6 = (C118285hP) interfaceC22303AjQ;
                                            String strA0t7 = c118285hP6.A0t(-500227283);
                                            if (strA0t7 != null && strA0t7.length() != 0) {
                                                String strA027 = A02(c118285hP6);
                                                if (strA027 == null) {
                                                    strA027 = null;
                                                    AbstractC38141kx abstractC38141kxA0G = C37991kY.A00().A0F(strA0t7).A0G("postback");
                                                    if (abstractC38141kxA0G != null) {
                                                        strA027 = AbstractC93744aC.A0q(abstractC38141kxA0G, "cta_id", null);
                                                    }
                                                }
                                                WebhookPlatformPostbackMetadata webhookPlatformPostbackMetadata = new WebhookPlatformPostbackMetadata(strA027, null, null, null, null, message.A1f, false, true);
                                                C273418w.A0G(sMAGPostbackCtaHandler.A05);
                                                String strA0j = AbstractC93744aC.A0j();
                                                C5QF c5qf = new C5QF();
                                                c5qf.A0V = message.A0V;
                                                c5qf.A1q = strA0j;
                                                c5qf.A1g = strA0j;
                                                C5QF.A00(c5qf, c118285hP6.A0q());
                                                c5qf.A05(C2A9.A0M);
                                                IgnoreForWebhookPlatformMetadata ignoreForWebhookPlatformMetadata = new IgnoreForWebhookPlatformMetadata();
                                                ignoreForWebhookPlatformMetadata.A00 = true;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c5qf.A0L(AbstractC126755xw.A03(webhookPlatformPostbackMetadata, ignoreForWebhookPlatformMetadata));
                                                c5qf.A1s = strA0t7;
                                                C5QQ c5qq = (C5QQ) C1C7.A02(null, fbUserSession, 49653);
                                                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                                                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("MESSENGER_PLATFORM_POSTBACK");
                                                C5QV c5qv = C5QV.A17;
                                                C273418w.A0G(sMAGPostbackCtaHandler.A04);
                                                c5qq.A0P(c5qv, messageA0g, navigationTriggerA03, "MESSENGER_PLATFORM_POSTBACK", C35571gD.A00(fbUserSession));
                                            }
                                            String strA173 = AbstractC165607oQ.A17(c118285hP6);
                                            if (strA173 != null && strA173.length() != 0 && interfaceC187018r0 != null) {
                                                CallToAction callToActionA00 = A00(c118285hP6, new C77873ja(), strA173);
                                                C6ZP c6zp = C6ZO.A09;
                                                String strA028 = A02(c118285hP6);
                                                if (strA028 == null) {
                                                    strA028 = ConstantsKt.CAMERA_ID_FRONT;
                                                }
                                                InterfaceC187018r0.A00(c6zp.A01(callToActionA00, strA028, EnumC32459FLb.A0N.dbValue, ((C30851Pw) C273418w.A0D(sMAGPostbackCtaHandler.A03)).A03()), view, null, interfaceC187018r0);
                                            }
                                        }
                                    } else {
                                        if (!str.equals("xma_open_native") || !C183228jl.A0j(c183228jl)) {
                                            A05(view, fbUserSession, c183228jl, interfaceC22303AjQ, message, c8yu, threadKey, c1ye, interfaceC187018r0, c183258jo, str, str2, atomicIntegerA15);
                                            return;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.xma.template.core.cta.opennative.OpenNativeCtaHandler", "invoke");
                                        try {
                                            try {
                                                OpenNativeCtaHandler openNativeCtaHandler = c183228jl.A0V;
                                                if (interfaceC22303AjQ == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                String str5 = message.A1f;
                                                ((C34421GQn) C273418w.A0D(openNativeCtaHandler.A03)).A05(str5, null);
                                                InterfaceC22304AjR interfaceC22304AjR4 = message.A09;
                                                int intValue2 = (interfaceC22304AjR4 == null || (c118265hNBG0 = interfaceC22304AjR4.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) ? 0 : c118275hOA0y.getIntValue(1208616083);
                                                C34421GQn c34421GQn = (C34421GQn) C273418w.A0D(openNativeCtaHandler.A03);
                                                ThreadKey threadKey9 = message.A0V;
                                                c34421GQn.A02(threadKey9, str5, "xma_open_native", intValue2, false, false);
                                                if (interfaceC187018r0 != null) {
                                                    ((C6XU) C273418w.A0D(openNativeCtaHandler.A02)).A02(threadKey9, str5);
                                                    if (threadKey9 != null) {
                                                        C18150lk c18150lk = C0l9.A00;
                                                        Context context5 = openNativeCtaHandler.A00;
                                                        C118285hP c118285hP7 = (C118285hP) interfaceC22303AjQ;
                                                        String strA174 = AbstractC165607oQ.A17(c118285hP7);
                                                        if (strA174 == null) {
                                                            strA174 = "";
                                                        }
                                                        if (!c18150lk.A05(context5, threadKey9, strA174, "OpenNativeCtaHandler_actionUrl") || !AbstractC165637oT.A1Z((C34421GQn) C273418w.A0D(openNativeCtaHandler.A03), str5)) {
                                                            String strA0t8 = c118285hP7.A0t(-1190436537);
                                                            if (c18150lk.A05(context5, threadKey9, strA0t8 != null ? strA0t8 : "", "OpenNativeCtaHandler_nativeUrl") && AbstractC165637oT.A1Z((C34421GQn) C273418w.A0D(openNativeCtaHandler.A03), str5)) {
                                                            }
                                                            C118285hP c118285hP8 = (C118285hP) interfaceC22303AjQ;
                                                            CallToAction callToActionA002 = A00(c118285hP8, new C77873ja(), AbstractC165607oQ.A17(c118285hP8));
                                                            C6ZP c6zp2 = C6ZO.A09;
                                                            strA02 = A02(c118285hP8);
                                                            if (strA02 == null) {
                                                                strA02 = ConstantsKt.CAMERA_ID_FRONT;
                                                            }
                                                            InterfaceC187018r0.A00(c6zp2.A01(callToActionA002, strA02, EnumC32459FLb.A0N.dbValue, ((C30851Pw) C273418w.A0D(openNativeCtaHandler.A04)).A03()), view, null, interfaceC187018r0);
                                                        }
                                                        AbstractC165607oQ.A1D(context5, 2132034929, 1);
                                                    } else {
                                                        C118285hP c118285hP82 = (C118285hP) interfaceC22303AjQ;
                                                        CallToAction callToActionA0022 = A00(c118285hP82, new C77873ja(), AbstractC165607oQ.A17(c118285hP82));
                                                        C6ZP c6zp22 = C6ZO.A09;
                                                        strA02 = A02(c118285hP82);
                                                        if (strA02 == null) {
                                                        }
                                                        InterfaceC187018r0.A00(c6zp22.A01(callToActionA0022, strA02, EnumC32459FLb.A0N.dbValue, ((C30851Pw) C273418w.A0D(openNativeCtaHandler.A04)).A03()), view, null, interfaceC187018r0);
                                                    }
                                                } else {
                                                    C18960nH.A0E("OpenNativeCtaHandler", "Cannot process native url");
                                                    AbstractC165607oQ.A1D(view.getContext(), 2132023212, 1);
                                                    ((C34421GQn) C273418w.A0D(openNativeCtaHandler.A03)).A03(null, str5, "missing_xmaCallback", false);
                                                }
                                            } catch (Exception e5) {
                                                throw e5;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                        }
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.appointments.xmactas.declinecta.ServicesBookingDeclineCtaHandler", "invoke");
                                C271918d c271918dA007 = C271918d.A00(131714);
                                if (message.A0V != null) {
                                    if (interfaceC22303AjQ == null || (strA045 = A04(interfaceC22303AjQ)) == null) {
                                        throw new AWM("targetId should not be null");
                                    }
                                    C44827L7j c44827L7j5 = (C44827L7j) c271918dA007.get();
                                    Context contextA0B7 = AbstractC93734aB.A0B(view);
                                    N3I n3iA0D10 = AbstractC165607oQ.A0D("com.bloks.www.biim.appointment.booking.status_update");
                                    n3iA0D10.A02("action", "admin_decline");
                                    n3iA0D10.A02(TraceFieldType.RequestID, strA045);
                                    AbstractC165607oQ.A1F(contextA0B7, c44827L7j5, n3iA0D10);
                                }
                            }
                            msysInformationIdentifyCTAHandler.A00(view, interfaceC22303AjQ);
                        }
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e6) {
                        throw e6;
                    }
                }
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.business.bizrtc.xmactas.callsummary.RtcCallSummaryCtaHandler", "invoke");
            FbUserSession fbUserSessionA0K = C18P.A0K();
            C271918d c271918dA008 = C271918d.A00(82850);
            Context contextA0B8 = AbstractC93734aB.A0B(view);
            C271918d c271918d = new C271918d(contextA0B8, 69059);
            String str6 = ((FbUserSessionImpl) fbUserSessionA0K).A00;
            String strA03 = interfaceC22303AjQ != null ? A03(interfaceC22303AjQ) : null;
            Gson gson = new Gson();
            if (strA03 == null) {
                strA03 = "{}";
            }
            Map map = (Map) gson.A06(strA03, Map.class);
            C24750yX.A0F(map);
            String strA00 = AbstractC93724aA.A00(1661);
            if (map.containsKey(strA00)) {
                Object obj2 = map.get(strA00);
                if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
                    double dDoubleValue = d.doubleValue();
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93734aB.A0J(((A2P) c271918d.get()).A00), "rtc_summary_see_details_click");
                    if (c62112rgA0A3.isSampled()) {
                        AbstractC165617oR.A12(c62112rgA0A3, str6);
                    }
                    c271918dA008.get();
                    Map mapA0D2 = C05A.A0D(C18N.A17("call_duration", null), C18N.A17("client_provided_page_id", str6), C18N.A17(strA00, Long.valueOf((long) dDoubleValue)), C18N.A17("user_id", null));
                    LinkedHashMap linkedHashMapA103 = C18N.A10();
                    if (AbstractC165637oT.A09(linkedHashMapA103, mapA0D2) < 0) {
                        throw AbstractC165607oQ.A0z();
                    }
                    LinkedHashMap linkedHashMapA104 = C18N.A10();
                    Iterator itA102 = AnonymousClass001.A10(linkedHashMapA103);
                    while (itA102.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        AbstractC165637oT.A1R(entryA132.getKey(), linkedHashMapA104, entryA132, A8w.A00);
                    }
                    C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.screen_query.RTCCallSummarizationScreenQuery", null, C05A.A0A(linkedHashMapA103), linkedHashMapA104, 719983200, 0L, true);
                    HYA hyaA00 = AbstractC40364JBh.A00(contextA0B8, null, true);
                    HXU.A00(contextA0B8);
                    c48944Ndo.A01(contextA0B8, new C44971LEw(null, false, null, null, 32), hyaA00);
                }
            }
            j2 = c1ye.A00;
            if (Systrace.A0F(j2)) {
                C0CT.A00(j2, 820237276);
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A08(View view, C0Kf c0Kf, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0) {
        C183228jl c183228jl = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c183228jl.A2H;
        c1ye.A05("messaging.xma.template.cta.GenericXmaCtaHandlerSpec", "shouldIntercept");
        try {
            if (C183228jl.A0b(c183228jl)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.publicchats.ctahandler.jointointeract.ChannelsJoinToInteractCtaHandler", "shouldIntercept");
                try {
                    try {
                        ChannelsJoinToInteractCtaHandler channelsJoinToInteractCtaHandler = c183228jl.A0P;
                        boolean z = false;
                        C24750yX.A0G(c8yu, 3);
                        if (ThreadKey.A0l(threadKey) && !c8yu.A02("public_channels_is_user_subscribed")) {
                            channelsJoinToInteractCtaHandler.A00(view, c8yu, threadKey, interfaceC187018r0);
                            z = true;
                        }
                        if (c0Kf.test(Boolean.valueOf(z))) {
                            return z;
                        }
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            c1ye.A00();
            return false;
        } finally {
            c1ye.A00();
        }
    }
}
