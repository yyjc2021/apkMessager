package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.push.constants.PushProperty;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gda */
/* loaded from: classes7.dex */
public final class C34682Gda implements CallerContextable {
    public static final String __redex_internal_original_name = "NewMessageHandlerHelper";
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public AggregatedReliabilityLogger A0A;
    public C33015Fht A0B;
    public C1OF A0C;
    public GQd A0D;
    public C101144ns A0E;
    public C100654n3 A0F;
    public C123085qr A0G;
    public C90254Jb A0H;
    public C34589Gc0 A0I;
    public GD6 A0J;
    public InterfaceC12750aj A0K;

    public static final MontageStickerOverlayBounds A00(H5I h5i) throws NumberFormatException {
        C24750yX.A0G(h5i, 0);
        String str = h5i.xCoordinate;
        C24750yX.A0B(str);
        double d = Double.parseDouble(str);
        String str2 = h5i.yCoordinate;
        C24750yX.A0B(str2);
        double d2 = Double.parseDouble(str2);
        String str3 = h5i.width;
        C24750yX.A0B(str3);
        double d3 = Double.parseDouble(str3);
        String str4 = h5i.height;
        C24750yX.A0B(str4);
        double d4 = Double.parseDouble(str4);
        String str5 = h5i.rotation;
        C24750yX.A0B(str5);
        return new MontageStickerOverlayBounds(d, d2, d3, d4, Double.parseDouble(str5));
    }

    public static void A01(NewMessageNotification newMessageNotification, C34682Gda c34682Gda) {
        C126345wz c126345wzA01 = ((C126335wy) c34682Gda.A08.get()).A01(newMessageNotification);
        C24750yX.A0G(c34682Gda.A00, 0);
        C126115wb c126115wb = c126345wzA01.A00;
        c126115wb.A01(C0RG.A01);
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        if (pushProperty != null) {
            String strName = pushProperty.A04.name();
            String strA00 = C18M.A00(550);
            C24750yX.A0G(strName, 1);
            c126115wb.A03(strA00, strName);
        }
    }

    public static void A02(NewMessageResult newMessageResult, C34682Gda c34682Gda, boolean z) {
        NewMessageNotification newMessageNotificationA02;
        Message message = newMessageResult.A01;
        if (z) {
            newMessageNotificationA02 = c34682Gda.A0J.A01(newMessageResult);
            if (newMessageNotificationA02 == null) {
                return;
            }
        } else {
            ThreadSummary threadSummary = newMessageResult.A03;
            ThreadCustomization threadCustomizationBIp = threadSummary != null ? threadSummary.BIp() : ThreadCustomization.A03;
            C90254Jb c90254Jb = c34682Gda.A0H;
            EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0D;
            String str = message.A1f;
            int iHashCode = newMessageResult.hashCode();
            ThreadSummary threadSummary2 = newMessageResult.A03;
            newMessageNotificationA02 = c90254Jb.A02(message, threadCustomizationBIp, ServerMessageAlertFlags.A06, new PushProperty(enumC110885Ia, null, null, threadSummary2 != null ? threadSummary2.A1Y : null, null, str, null, null, null, null, null, null, null, null, null, iHashCode, 0L, 0L, 0L, false));
        }
        A01(newMessageNotificationA02, c34682Gda);
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            c34682Gda.A0I.A03(threadKey, newMessageNotificationA02);
        }
    }

    public Bundle A03(Message message, ThreadSummary threadSummary, HR6 hr6, long j) {
        String str;
        ThreadSummary threadSummary2;
        String str2;
        String strA00 = AbstractC93724aA.A00(396);
        C02M.A05("NewMessageHandler.db", -2136124735);
        try {
            C0M4 c0m4 = this.A07;
            C101084nm c101084nm = (C101084nm) c0m4.get();
            FbUserSession fbUserSession = this.A00;
            ThreadKey threadKey = message.A0V;
            c101084nm.A0C(threadKey, "DeltaNewMessage", "handleDeltaInDb-DeltaNewMessage", AbstractC10760Rg.A0Z(strA00, C4IA.A02(message)), j);
            this.A03.get();
            NewMessageResult newMessageResultA0O = this.A0F.A0O(ECG.A0b(EnumC94414bQ.A06, message, this.A01.now()), C34041G1k.A02, j, false);
            HR9 hr9AzY = hr6.AzY();
            Long lB30 = hr9AzY.B30();
            long jLongValue = lB30 != null ? lB30.longValue() : -1L;
            if (newMessageResultA0O != null && newMessageResultA0O.A01 == null) {
                String strAzR = hr9AzY.AzR();
                String string = hr9AzY.BIx().toString();
                Long lBJj = hr9AzY.BJj();
                long jLongValue2 = lBJj != null ? lBJj.longValue() : -1L;
                ((C101084nm) c0m4.get()).A0C(threadKey, "DeltaNewMessage", "handleDeltaInDb-BadNewMessageDelta", AbstractC10760Rg.A0Z(strA00, C4IA.A02(message)), j);
                GC5 gc5 = (GC5) this.A05.get();
                C2R7 c2r7A0H = ECF.A0H("sync_bad_new_message_delta");
                c2r7A0H.A0E("message_id", strAzR);
                c2r7A0H.A0E("thread_key", string);
                c2r7A0H.A0D("timestamp", jLongValue2);
                c2r7A0H.A0D("offlineThreadingId", jLongValue);
                gc5.A00.A00(c2r7A0H, FLP.MESSAGES_QUEUE_TYPE);
            }
            C123085qr c123085qr = this.A0G;
            CallerContext callerContextA06 = CallerContext.A06(C34682Gda.class);
            Integer num = C0RG.A0j;
            boolean z = false;
            if (threadSummary != null && threadSummary.A0c == EnumC28011By.A0Q) {
                z = true;
            }
            C2N6.A07(callerContextA06, "callerContext");
            C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
            C123085qr.A04(fbUserSession, callerContextA06, c123085qr, message, num, z, false);
            ReqContext reqContextA04 = C03H.A04(C123085qr.__redex_internal_original_name, 0);
            try {
                ParticipantInfo participantInfo = message.A0L;
                if (participantInfo != null && (str2 = participantInfo.A0G.f3830id) != null && !ECG.A1b(str2, fbUserSession)) {
                    G0R g0r = (G0R) c123085qr.A06.get();
                    C83343tv c83343tv = g0r.A01;
                    if (c83343tv.A0H(message)) {
                        String str3 = message.A1f;
                        C4GG c4ggA0m = ECI.A0m(c83343tv.A0E(message));
                        while (c4ggA0m.hasNext()) {
                            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0m.next();
                            C62112rg c62112rgA0A = C18O.A0A(g0r.A00, "messenger_photo_sync");
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f("message_id", str3 == null ? "" : str3);
                                c62112rgA0A.A7f("pigeon_reserved_keyword_module", "media_quality");
                                c62112rgA0A.A7f("media_type", "photo");
                                c62112rgA0A.A5N("is_preview", Boolean.valueOf(imageAttachmentData.A0G));
                                String str4 = imageAttachmentData.A0C;
                                c62112rgA0A.A6X("media_fbid", Long.valueOf(str4 != null ? Long.parseLong(str4) : 0L));
                                c62112rgA0A.A6X(Property.ICON_TEXT_FIT_HEIGHT, C18N.A0l(imageAttachmentData.A02));
                                c62112rgA0A.A5N("render_as_sticker", Boolean.valueOf(imageAttachmentData.A0J));
                                c62112rgA0A.A6X(Property.ICON_TEXT_FIT_WIDTH, C18N.A0l(imageAttachmentData.A03));
                                c62112rgA0A.A5N(AbstractC76793hO.A00(77), Boolean.valueOf(imageAttachmentData.A0I));
                                String str5 = message.A1q;
                                c62112rgA0A.A6X(AbstractC93724aA.A00(170), Long.valueOf(str5 != null ? Long.parseLong(str5) : 0L));
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                    if (c83343tv.A0J(message)) {
                        String str6 = message.A1f;
                        VideoAttachmentData videoAttachmentDataA0C = c83343tv.A0C(message);
                        if (videoAttachmentDataA0C != null) {
                            C62112rg c62112rgA0A2 = C18O.A0A(g0r.A00, "messenger_photo_sync");
                            if (c62112rgA0A2.isSampled()) {
                                if (str6 == null) {
                                    str6 = "";
                                }
                                c62112rgA0A2.A7f("message_id", str6);
                                c62112rgA0A2.A7f("pigeon_reserved_keyword_module", "media_quality");
                                c62112rgA0A2.A7f("media_type", "video");
                                c62112rgA0A2.A5N("is_preview", Boolean.valueOf(videoAttachmentDataA0C.A0Q));
                                String str7 = videoAttachmentDataA0C.A0K;
                                c62112rgA0A2.A6X("media_fbid", Long.valueOf(str7 != null ? Long.parseLong(str7) : 0L));
                                c62112rgA0A2.A6X("duration_ms", C18N.A0l(videoAttachmentDataA0C.A04));
                                c62112rgA0A2.A6X(AbstractC76793hO.A00(35), C18N.A0l(videoAttachmentDataA0C.A06));
                                c62112rgA0A2.Beo();
                            }
                        }
                    }
                }
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
                if (message.A1f != null) {
                    this.A06.get();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("newMessageResult", newMessageResultA0O);
                if (newMessageResultA0O != null && (threadSummary2 = newMessageResultA0O.A03) != null) {
                    bundleA0G.putParcelable("threadSummary", threadSummary2);
                }
                if (participantInfo != null && (str = participantInfo.A0G.f3830id) != null && ECG.A1b(str, fbUserSession) && !message.A10.isEmpty()) {
                    this.A0C.A0H(message, __redex_internal_original_name);
                }
                C02M.A00(429887836);
                return bundleA0G;
            } finally {
            }
        } catch (Throwable th) {
            C02M.A00(-2082480162);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x0535  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Message A04(ThreadSummary threadSummary, HR6 hr6) {
        String strA0c;
        boolean z;
        StoryBackgroundInfo storyBackgroundInfo;
        String str;
        C56592g5 c56592g5;
        List list;
        String strA0C;
        MontageFeedbackOverlay montageFeedbackOverlay;
        if (hr6.AzY().B30() == null) {
            C0NH c0nhA0I = C18N.A0I(this.A02);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Got null offlineThreadId from message delta, threadKey=");
            sbA0k.append(hr6.AzY().BIx());
            sbA0k.append(", messageId=");
            c0nhA0I.DBI(__redex_internal_original_name, AnonymousClass001.A0e(hr6.AzY().AzR(), sbA0k));
        }
        C34444GSs c34444GSs = (C34444GSs) this.A04.get();
        FbUserSession fbUserSession = this.A00;
        Map mapAiT = hr6.AiT();
        if (mapAiT != null) {
            z = Boolean.parseBoolean(AnonymousClass001.A0c(AbstractC76793hO.A00(3), mapAiT));
            strA0c = AnonymousClass001.A0c(AbstractC76793hO.A00(425), mapAiT);
        } else {
            strA0c = null;
            z = false;
        }
        HR9 hr9AzY = hr6.AzY();
        String strAc1 = hr6.Ac1();
        Long lBFj = hr6.BFj();
        List listAZq = hr6.AZq();
        EnumC182298hz enumC182298hzBLI = hr6.BLI();
        Message messageA03 = C34444GSs.A03(fbUserSession, threadSummary, hr9AzY, c34444GSs, Integer.valueOf(enumC182298hzBLI != null ? enumC182298hzBLI.value : 0), lBFj, strAc1, strA0c, hr6.Azo(), hr6.BM1(), listAZq, mapAiT, z);
        C34444GSs.A05(messageA03, c34444GSs, fbUserSession).A01(messageA03, EnumC182358i5.SYNC_PROTOCOL_NEW_MESSAGE_DELTA);
        Iterator it = c34444GSs.A03.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onSuccess");
        }
        if (!(hr6 instanceof C35504GtT)) {
            return messageA03;
        }
        C5QF c5qfA0k = ECF.A0k(messageA03);
        H21 h21 = ((C35504GtT) hr6).A00;
        MontageAttributionData montageAttributionData = null;
        if (!C0DB.A01(h21.extensibleMetadata.montageStoryOverlays)) {
            List<C32392FEu> list2 = h21.extensibleMetadata.montageStoryOverlays;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (C32392FEu c32392FEu : list2) {
                int i = c32392FEu.setField_;
                if (i == 1) {
                    C35844H4i c35844H4i = (C35844H4i) C32392FEu.A00(c32392FEu, 1);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    String strValueOf = String.valueOf(c35844H4i.pollId);
                    String str2 = c35844H4i.style;
                    String str3 = c35844H4i.questionText;
                    H4Z h4z = c35844H4i.votingControlBounds;
                    C24750yX.A0G(h4z, 0);
                    Double d = h4z.xCoordinate;
                    C24750yX.A0B(d);
                    double dDoubleValue = d.doubleValue();
                    Double d2 = h4z.yCoordinate;
                    C24750yX.A0B(d2);
                    double dDoubleValue2 = d2.doubleValue();
                    Double d3 = h4z.width;
                    C24750yX.A0B(d3);
                    double dDoubleValue3 = d3.doubleValue();
                    Double d4 = h4z.height;
                    C24750yX.A0B(d4);
                    double dDoubleValue4 = d4.doubleValue();
                    Double d5 = h4z.rotation;
                    C24750yX.A0B(d5);
                    MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(dDoubleValue, dDoubleValue2, dDoubleValue3, dDoubleValue4, d5.doubleValue());
                    for (int i2 = 0; i2 < c35844H4i.pollOptions.size(); i2++) {
                        arrayListA0t.add(new MontageFeedbackPollOption(null, C18N.A0w(c35844H4i.pollOptions, i2), i2, 0, 0));
                    }
                    montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageFeedbackPoll(null, montageStickerOverlayBounds, C18N.A0d(arrayListA0t), strValueOf, str2, str3, null, -1, true, false));
                } else if (i == 2) {
                    C35790H2g c35790H2g = (C35790H2g) C32392FEu.A00(c32392FEu, 2);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    String strValueOf2 = String.valueOf(c35790H2g.reactionStickerId);
                    String strValueOf3 = String.valueOf(c35790H2g.imageAssetId);
                    String str4 = c35790H2g.reactionStickerUri;
                    MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = A00(c35790H2g.bounds);
                    for (H2V h2v : c35790H2g.assets) {
                        String strValueOf4 = String.valueOf(h2v.assetId);
                        String str5 = h2v.assetType;
                        String str6 = h2v.assetUri;
                        MontageStickerOverlayBounds montageStickerOverlayBoundsA002 = A00(h2v.initialStateBounds);
                        C24750yX.A0F(str5);
                        C24750yX.A0F(strValueOf4);
                        C24750yX.A0F(str6);
                        C24750yX.A0F(montageStickerOverlayBoundsA002);
                        arrayListA0t2.add(new MontageStickerAnimationAsset(montageStickerOverlayBoundsA002, str5, strValueOf4, str6));
                    }
                    montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageReactionSticker(montageStickerOverlayBoundsA00, C18N.A0d(arrayListA0t2), null, strValueOf2, strValueOf3, str4));
                } else if (i == 3) {
                    C35845H4j c35845H4j = (C35845H4j) C32392FEu.A00(c32392FEu, 3);
                    C64Z c64zA00 = EJK.A00("StoryOverlaySliderPollSticker");
                    c64zA00.setString("background_color", c35845H4j.backgroundColor);
                    c64zA00.setString("emoji", c35845H4j.emoji);
                    TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "StoryCardSliderPoll", 864418276);
                    ECF.A1O(treeBuilderJNIA0T, ECG.A13(c35845H4j.sliderPollId));
                    c64zA00.setTree("slider_poll", treeBuilderJNIA0T.getResult(C58462jc.class, 864418276));
                    c64zA00.setString("question_text_color", c35845H4j.questionTextColor);
                    c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlaySliderStyle", c35845H4j.style), "slider_style");
                    H5I h5i = c35845H4j.bounds;
                    C24750yX.A0G(h5i, 0);
                    C64Z c64zA002 = C58462jc.A00();
                    String str7 = h5i.xCoordinate;
                    C24750yX.A0B(str7);
                    c64zA002.A06("x", Double.parseDouble(str7));
                    String str8 = h5i.yCoordinate;
                    C24750yX.A0B(str8);
                    c64zA002.A06("y", Double.parseDouble(str8));
                    String str9 = h5i.width;
                    C24750yX.A0B(str9);
                    c64zA002.A06(Property.ICON_TEXT_FIT_WIDTH, Double.parseDouble(str9));
                    String str10 = h5i.height;
                    C24750yX.A0B(str10);
                    c64zA002.A06(Property.ICON_TEXT_FIT_HEIGHT, Double.parseDouble(str10));
                    String str11 = h5i.rotation;
                    C24750yX.A0B(str11);
                    c64zA002.A06("rotation", Double.parseDouble(str11));
                    C58462jc c58462jcA01 = c64zA002.A01();
                    C24750yX.A0C(c58462jcA01);
                    c64zA00.setTree("voting_control_bounds", (Tree) c58462jcA01);
                    TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", -1672642741);
                    treeBuilderJNIA0T2.setString("text", c35845H4j.questionText);
                    c64zA00.setTree("question_text", treeBuilderJNIA0T2.getResult(C58462jc.class, -1672642741));
                    EJK ejk = (EJK) c64zA00.getResult(EJK.class, 431007235);
                    H5I h5i2 = c35845H4j.bounds;
                    MontageStickerOverlayBounds montageStickerOverlayBounds2 = new MontageStickerOverlayBounds(Double.parseDouble(h5i2.xCoordinate), Double.parseDouble(h5i2.yCoordinate), Double.parseDouble(h5i2.width), Double.parseDouble(h5i2.height), Double.parseDouble(h5i2.rotation));
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String str12 = c35845H4j.backgroundColor;
                    String str13 = c35845H4j.emoji;
                    String str14 = c35845H4j.questionText;
                    HashSet hashSetA0e = AbstractC93764aE.A0e("stickerBounds", hashSetA0x, hashSetA0x);
                    String str15 = c35845H4j.style;
                    String str16 = c35845H4j.questionTextColor;
                    MontageSliderSticker montageSliderSticker = new MontageSliderSticker();
                    montageSliderSticker.A03 = str12;
                    montageSliderSticker.A04 = str13;
                    montageSliderSticker.A05 = str14;
                    montageSliderSticker.A00 = ejk;
                    montageSliderSticker.A02 = montageStickerOverlayBounds2;
                    montageSliderSticker.A06 = str15;
                    montageSliderSticker.A07 = str16;
                    montageSliderSticker.A01 = null;
                    montageSliderSticker.A08 = Collections.unmodifiableSet(hashSetA0e);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    montageFeedbackOverlay = new MontageFeedbackOverlay(montageSliderSticker);
                } else if (i == 4) {
                    H4O h4o = (H4O) C32392FEu.A00(c32392FEu, 4);
                    String strValueOf5 = String.valueOf(h4o.eventId);
                    MontageStickerOverlayBounds montageStickerOverlayBoundsA003 = A00(h4o.stickerBounds);
                    String str17 = h4o.eventInfoBarStyle;
                    MontageEventsSticker montageEventsSticker = new MontageEventsSticker();
                    montageEventsSticker.A0D = false;
                    montageEventsSticker.A0E = false;
                    montageEventsSticker.A01 = null;
                    montageEventsSticker.A02 = null;
                    montageEventsSticker.A03 = null;
                    montageEventsSticker.A04 = strValueOf5;
                    montageEventsSticker.A05 = str17;
                    montageEventsSticker.A06 = null;
                    montageEventsSticker.A07 = null;
                    montageEventsSticker.A08 = null;
                    montageEventsSticker.A09 = null;
                    montageEventsSticker.A00 = montageStickerOverlayBoundsA003;
                    montageEventsSticker.A0A = null;
                    montageEventsSticker.A0B = null;
                    montageEventsSticker.A0C = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    montageFeedbackOverlay = new MontageFeedbackOverlay(montageEventsSticker);
                } else if (i == 6) {
                    H2X h2x = (H2X) C32392FEu.A00(c32392FEu, 6);
                    GL9 gl9 = new GL9();
                    gl9.A02 = A00(h2x.bounds);
                    gl9.A08 = h2x.actionTitle;
                    gl9.A06 = h2x.attachedStoryId;
                    gl9.A07 = h2x.attachedStoryUrl;
                    montageFeedbackOverlay = GL9.A00(gl9, FKS.A02);
                } else if (i == 7) {
                    H2W h2w = (H2W) C32392FEu.A00(c32392FEu, 7);
                    GL9 gl92 = new GL9();
                    gl92.A02 = A00(h2w.bounds);
                    gl92.A08 = h2w.contentTitle;
                    gl92.A06 = h2w.contentId.toString();
                    gl92.A07 = h2w.contentUrl;
                    montageFeedbackOverlay = GL9.A00(gl92, FKS.A03);
                } else if (i == 5) {
                    H4P h4p = (H4P) C32392FEu.A00(c32392FEu, 5);
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    MontageStickerOverlayBounds montageStickerOverlayBoundsA004 = A00(h4p.linkStickerBounds);
                    HashSet hashSetA0m = ECJ.A0m(montageStickerOverlayBoundsA004, "montageStickerOverlayBounds", hashSetA0x2, hashSetA0x2);
                    String str18 = h4p.linkStickerStyle;
                    C2N6.A07(str18, "style");
                    String str19 = h4p.linkStickerUrl;
                    C2N6.A07(str19, "url");
                    montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageLinkSticker(montageStickerOverlayBoundsA004, h4p.integrityContextIdentifier, str18, str19, hashSetA0m));
                }
                builderA0x.add((Object) montageFeedbackOverlay);
            }
            ImmutableList immutableListBuild = builderA0x.build();
            if (immutableListBuild != null) {
                c5qfA0k.A15 = ImmutableList.copyOf((Collection) immutableListBuild);
            }
        }
        C35759H1b c35759H1b = h21.extensibleMetadata.montageAttribution;
        if (c35759H1b != null) {
            List<H28> list3 = c35759H1b.attributionEntities;
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            if (list3 != null) {
                for (H28 h28 : list3) {
                    if (h28 != null) {
                        builderA0x2.add((Object) new EntityAtRange(new Entity(null, h28.url), h28.length.intValue(), h28.offset.intValue()));
                    }
                }
            }
            montageAttributionData = new MontageAttributionData(null, builderA0x2.build(), c35759H1b.plainText);
        }
        c5qfA0k.A0W = montageAttributionData;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        C35816H3g c35816H3g = h21.extensibleMetadata;
        Long l = c35816H3g.textFormatPresetId;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c35816H3g.shareAttachmentIds);
        C35816H3g c35816H3g2 = h21.extensibleMetadata;
        C35826H3q c35826H3q = c35816H3g2.defaultBackground;
        C35824H3o c35824H3o = c35816H3g2.backgroundColorInfo;
        if (c35824H3o == null || c35824H3o.colorInfo.isEmpty()) {
            storyBackgroundInfo = null;
            if (c35826H3q != null && (str = c35826H3q.color) != null && !str.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C35760H1c c35760H1c = c35826H3q.gradient;
                if (c35760H1c == null || (list = c35760H1c.style) == null || list.isEmpty() || ((C35761H1d) C18N.A0p(c35826H3q.gradient.style)).color.isEmpty()) {
                    c56592g5 = new C56592g5();
                    c56592g5.A00(ImmutableList.m411of((Object) c35826H3q.color));
                } else {
                    Iterator it2 = c35826H3q.gradient.style.iterator();
                    while (it2.hasNext()) {
                        String str20 = ((C35761H1d) it2.next()).color;
                        if (str20 != null && !str20.isEmpty()) {
                            builder.add((Object) str20);
                        }
                    }
                    c56592g5 = new C56592g5();
                    c56592g5.A00(builder.build());
                    String str21 = c35826H3q.gradient.direction;
                    if (str21 != null) {
                        c56592g5.A01(GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(59), str21));
                    }
                }
                storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
            }
        } else {
            String str22 = ((H2U) c35824H3o.colorInfo.get(0)).topColor;
            String strA0C2 = null;
            if (str22 != null) {
                Matcher matcher = AbstractC33535FrE.A00.matcher(str22);
                if (matcher.matches()) {
                    strA0C2 = ECL.A0C(matcher);
                }
            }
            String str23 = ((H2U) c35824H3o.colorInfo.get(0)).bottomColor;
            String strA0C3 = null;
            if (str23 != null) {
                Matcher matcher2 = AbstractC33535FrE.A00.matcher(str23);
                if (matcher2.matches()) {
                    strA0C3 = ECL.A0C(matcher2);
                }
            }
            if (strA0C2 != null && strA0C3 != null) {
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) strA0C2, (Object) strA0C3);
                c56592g5 = new C56592g5();
                c56592g5.A00(immutableListM412of);
                c56592g5.A01("TOP_BOTTOM");
                String str24 = ((H2U) c35824H3o.colorInfo.get(0)).captionFontColor;
                if (str24 != null) {
                    Matcher matcher3 = AbstractC33535FrE.A00.matcher(str24);
                    if (matcher3.matches() && (strA0C = ECL.A0C(matcher3)) != null) {
                        c56592g5.A02 = strA0C;
                    }
                }
            }
            storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
        }
        C35816H3g c35816H3g3 = h21.extensibleMetadata;
        c5qfA0k.A0X = new MontageMetadata(null, null, null, storyBackgroundInfo, null, null, null, immutableListM410of, immutableListM410of2, immutableListCopyOf, null, null, null, null, null, null, l, null, null, null, null, null, null, null, false, false, false, c35816H3g3.canShowStoryInThread.booleanValue(), c35816H3g3.hasLongTextMetadata.booleanValue(), c35816H3g3.hasMediaText.booleanValue(), false, false, false, false);
        return AbstractC93734aB.A0g(c5qfA0k);
    }

    public SingletonImmutableSet A05(H5C h5c) {
        return ECK.A14(h5c.messageMetadata, ECJ.A0O(this.A09));
    }

    public void A06(ThreadSummary threadSummary, H5C h5c) {
        Message messageA04 = A04(threadSummary, new C35503GtS(this.A00, h5c));
        NewMessageResult newMessageResult = new NewMessageResult(EnumC94414bQ.A06, messageA04, null, threadSummary, this.A01.now());
        boolean zEquals = Boolean.TRUE.equals(h5c.messageMetadata.shouldBuzzDevice);
        String str = messageA04.A1f;
        if (str != null) {
            C33015Fht.A00("recovered", str);
        }
        C02M.A05("DeltaNewMessageHandler.HandleZpFromDeltaCovered", 475953865);
        try {
            A02(newMessageResult, this, zEquals);
            C02M.A00(1052076067);
            if (str != null) {
                this.A06.get();
            }
        } catch (Throwable th) {
            C02M.A00(-1496210832);
            throw th;
        }
    }

    public void A07(NewMessageResult newMessageResult) {
        NewMessageNotification newMessageNotificationA01;
        Message message = newMessageResult.A01;
        ParticipantInfo participantInfo = message.A0L;
        Preconditions.checkNotNull(participantInfo);
        String str = participantInfo.A0G.f3830id;
        if (str == null || str.equals(this.A0K.get()) || (newMessageNotificationA01 = this.A0J.A01(newMessageResult)) == null) {
            return;
        }
        A01(newMessageNotificationA01, this);
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            this.A0I.A03(threadKey, newMessageNotificationA01);
        }
    }

    public void A08(NewMessageResult newMessageResult, H5C h5c, long j) {
        boolean zEquals = h5c.messageMetadata.actorFbId.toString().equals(this.A0K.get());
        if (!zEquals) {
            C33015Fht.A00("cache", h5c.messageMetadata.messageId);
        }
        C02M.A05("DeltaNewMessageHandler.HandleZpFromCache", 1217126650);
        if (newMessageResult != null) {
            try {
                boolean zEquals2 = Boolean.TRUE.equals(h5c.messageMetadata.shouldBuzzDevice);
                this.A0E.A0B(newMessageResult, j);
                A02(newMessageResult, this, zEquals2);
            } catch (Throwable th) {
                C02M.A00(1537812271);
                throw th;
            }
        }
        C02M.A00(-1442258461);
        if (zEquals) {
            this.A0A.A08(null, C0RG.A01, h5c.messageMetadata.offlineThreadingId.toString());
        }
        this.A06.get();
        if (newMessageResult != null) {
            this.A0I.A02(newMessageResult.A01, j);
        }
    }
}
