package p000X;

import android.net.Uri;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.messages.MessengerPageThreadActionSystemAddDetailsProperty;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.storyreply.StoryReplyMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.facebook.xapp.messaging.threadview.model.writewithai.WriteWithAiMetadata;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.2A7 */
/* loaded from: classes2.dex */
public final class C2A7 {
    public static final ImmutableList A06 = ImmutableList.m414of((Object) "PAYMENT_RECEIVED", (Object) "APPOINTMENT_BOOKED", (Object) "ORDER_PLACED", (Object) "ORDER_SHIPPED");
    public static final ImmutableSet A07 = ImmutableSet.A04(C2A9.A0N, C2A9.A0M, C2A9.A0A);
    public boolean A00 = false;
    public final C0M4 A01 = new C271818c(66287);
    public final C0M4 A02 = new C271818c(65727);
    public final C0M4 A03 = new C271918d(148089);
    public final C02P A04 = (C02P) C272118f.A01(131141);
    public final C0M4 A05 = new C271818c(67425);

    public static long A00(Message message) {
        long j = message.A04;
        return (j == 0 || j >= message.A05) ? message.A05 : j;
    }

    public static Share A01(Message message) {
        ImmutableList immutableList = message.A19;
        if (!immutableList.isEmpty()) {
            return (Share) C18N.A0p(immutableList);
        }
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null) {
            return sentShareAttachment.A02;
        }
        return null;
    }

    public static C5Wd A02(Message message) {
        C7M8 c7m8 = new C7M8();
        c7m8.A03("id");
        C118365ha c118365ha = new C118365ha();
        c118365ha.A03("id");
        c7m8.A00 = new C5WZ(c118365ha);
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            c7m8.A01(C5WO.A00, highlightsTabMetadata);
        }
        return new C5Wd(c7m8);
    }

    public static C113935Wc A03(Message message) {
        C6FP c6fp = new C6FP();
        c6fp.A03("id");
        c6fp.A05("stickerId");
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            c6fp.A01(C5WO.A00, highlightsTabMetadata);
        }
        StickerPackMetadata stickerPackMetadata = message.A0w;
        if (stickerPackMetadata != null) {
            c6fp.A01(C5WU.A00, stickerPackMetadata);
        }
        return new C113935Wc(c6fp);
    }

    public static C5W2 A04(Message message) {
        AnonymousClass392 anonymousClass392;
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A03("id");
        c113905Vz.A02 = message.A0F().A00;
        ImmutableMap immutableMap = message.A1B;
        if (immutableMap.containsKey("intent_model")) {
            c113905Vz.A01(C35897H6j.A00, new C9IO((String) immutableMap.get("intent_model"), 1));
        }
        ImmutableList immutableList = message.A13;
        if (immutableList != null && !immutableList.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                MagicWordRange magicWordRange = (MagicWordRange) it.next();
                MagicWord magicWord = magicWordRange.A02;
                arrayListA0t.add(new C7JL(magicWordRange.A01, magicWordRange.A00, magicWord != null ? magicWord.A02 : ""));
            }
            c113905Vz.A01(C5WI.A00, new C186288pk(arrayListA0t, 0));
        }
        EnumC113145Sj enumC113145SjA00 = message.A0B().A00();
        if (enumC113145SjA00.serverConstant > 0) {
            c113905Vz.A01(C5WK.A00, new C131036Em(null, enumC113145SjA00));
        }
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = message.A0x;
        if (wearablesAttributionMessageMetadata != null) {
            c113905Vz.A01(C5WM.A00, wearablesAttributionMessageMetadata);
        }
        if (message.A24) {
            c113905Vz.A01(C5W6.A00, new WriteWithAiMetadata(true));
        }
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            c113905Vz.A01(C5WO.A00, highlightsTabMetadata);
        }
        NoteMetadata noteMetadata = message.A0v;
        if (noteMetadata != null) {
            c113905Vz.A01(C5WQ.A00, noteMetadata);
        }
        String str = message.A1m;
        if (str != null && message.A1k != null) {
            String string = AnonymousClass392.UNSPECIFIED.toString();
            String strA00 = ECE.A00(613);
            if (immutableMap.containsKey(strA00)) {
                if (C5QV.A0x.toString().equals(immutableMap.get(strA00))) {
                    anonymousClass392 = AnonymousClass392.QUICK_EMOJI;
                } else if (C5QV.A0y.toString().equals(immutableMap.get(strA00))) {
                    anonymousClass392 = AnonymousClass392.SUGGESTED_REPLY;
                }
                string = anonymousClass392.toString();
            }
            C159617e6 c159617e6 = C159617e6.A00;
            String str2 = message.A1j;
            StoryReplyMetadata storyReplyMetadata = new StoryReplyMetadata();
            storyReplyMetadata.A01 = str;
            storyReplyMetadata.A00 = str2;
            storyReplyMetadata.A02 = string;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c113905Vz.A01(c159617e6, storyReplyMetadata);
            c113905Vz.A01(C5W9.A00, new C186368ps(PiB.A0W.toString(), 0));
        }
        if (immutableMap.containsKey("message_is_genai_multimodal")) {
            c113905Vz.A01(C5W9.A00, new C186368ps(PiB.A0E.toString(), 0));
        }
        GenAIPromptContextMetadata genAIPromptContextMetadata = message.A0j;
        if (genAIPromptContextMetadata != null) {
            c113905Vz.A01(C28486Dbc.A00, genAIPromptContextMetadata);
        }
        SubsequentSendMetadata subsequentSendMetadata = message.A0k;
        if (subsequentSendMetadata != null) {
            c113905Vz.A01(C81B.A00, subsequentSendMetadata);
        }
        AiForwardedMetadata aiForwardedMetadata = message.A0m;
        if (aiForwardedMetadata != null) {
            c113905Vz.A01(C5WW.A00, aiForwardedMetadata);
        }
        return new C5W2(c113905Vz);
    }

    public static C113955Wf A05(Message message) {
        C6FQ c6fq = new C6FQ();
        c6fq.A03("id");
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            c6fq.A01(C5WO.A00, highlightsTabMetadata);
        }
        return new C113955Wf(c6fq);
    }

    public static Integer A06(Message message, C2A7 c2a7) {
        ImmutableMap immutableMap = message.A1C;
        String str = immutableMap != null ? (String) immutableMap.get(ECE.A00(182)) : null;
        if (str != null) {
            try {
                String strOptString = C18N.A18(str).optString(ECE.A00(662));
                if (!AbstractC29281Ij.A0A(str)) {
                    for (Integer num : C3FF.A00) {
                        if ((1 - num.intValue() != 0 ? "REACTION" : "REPLY").equalsIgnoreCase(strOptString)) {
                            return num;
                        }
                    }
                }
            } catch (JSONException e) {
                C18N.A0I(c2a7.A02).softReport("MessageUtil", "Error parsing status reply data", e);
                return null;
            }
        }
        return null;
    }

    public static String A07(FbUserSession fbUserSession, Message message, Boolean bool) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        String strA0t;
        Uri uriA04;
        if (message.A1w == null && !A0V(message)) {
            SecretString secretStringA0F = message.A0F();
            String str = secretStringA0F.A00;
            if ((str == null || str.isEmpty()) && (interfaceC22304AjR = message.A09) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null) {
                C118285hP c118285hPA11 = c118275hOA0y.A11();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (c118285hPA11 != null && (strA0t = c118285hPA11.A0t(3575610)) != null && (strA0t.equals(AbstractC93724aA.A00(217)) || (strA0t.equals(AbstractC93724aA.A00(1729)) && C18N.A1X(interfaceC90164IoA08, 36318990787165007L)))) {
                    String strA0t2 = c118285hPA11.A0t(1852205030);
                    if (strA0t2 != null) {
                        try {
                            uriA04 = C0C4.A04(strA0t2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                            uriA04 = null;
                        }
                        C24750yX.A0G(fbUserSession, 1);
                        C32853FdQ c32853FdQ = new C32853FdQ();
                        c32853FdQ.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Uri uriA00 = c32853FdQ.A00(uriA04);
                        if (uriA00 != null) {
                            return uriA00.toString();
                        }
                    }
                }
            }
            if (bool.booleanValue()) {
                secretStringA0F = message.A0G();
            }
            return secretStringA0F.A00;
        }
        return null;
    }

    public static String A08(GenericAdminMessageInfo genericAdminMessageInfo) {
        String str;
        if (!"PAGE_THREAD_ACTION_SYSTEM_ADD_DETAILS".equals(genericAdminMessageInfo.A09)) {
            return null;
        }
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
        if (genericAdminMessageExtensibleData == null) {
            genericAdminMessageExtensibleData = null;
        }
        if (!(genericAdminMessageExtensibleData instanceof MessengerPageThreadActionSystemAddDetailsProperty) || (str = ((MessengerPageThreadActionSystemAddDetailsProperty) genericAdminMessageExtensibleData).A01) == null) {
            return null;
        }
        return str;
    }

    public static String A09(Message message) {
        ImmutableMap immutableMap = message.A1D;
        if (immutableMap == null) {
            return null;
        }
        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A09;
        if (immutableMap.get(enumC113895Vy) == null || ((MessagePersonaPlatformMetadata) immutableMap.get(enumC113895Vy)).A00 == null) {
            return null;
        }
        return ((MessagePersonaPlatformMetadata) immutableMap.get(enumC113895Vy)).A00.A00;
    }

    public static String A0A(Message message) {
        C118265hN c118265hNBG0;
        HT4 ht4;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (ht4 = (HT4) c118265hNBG0.A0L(-54785808, C58462jc.class, -1874146071)) == null) {
            return null;
        }
        return ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLXMALayoutType", 2011608879);
    }

    public static boolean A0B(FbUserSession fbUserSession, Message message) {
        ParticipantInfo participantInfo = message.A0L;
        return (participantInfo == null || fbUserSession == null || !Objects.equal(participantInfo.A0G.f3830id, ((FbUserSessionImpl) fbUserSession).A02)) ? false : true;
    }

    @NeverInline
    public static boolean A0C(GenericAdminMessageInfo genericAdminMessageInfo, String str) {
        return str.equals(genericAdminMessageInfo.A09);
    }

    public static boolean A0D(Message message) {
        ImmutableList immutableList = message.A10;
        return (immutableList == null || immutableList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0E(Message message) {
        if (message == null) {
            return false;
        }
        ImmutableList immutableList = message.A18;
        if (immutableList.isEmpty() || !((MediaResource) immutableList.get(0)).A03()) {
            ImmutableList immutableList2 = message.A10;
            if (immutableList2.isEmpty() || ((Attachment) immutableList2.get(0)).A0N == null || !"image/gif".equals(((Attachment) immutableList2.get(0)).A0N)) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0F(Message message) {
        ImmutableList immutableList = message.A18;
        return (immutableList == null || immutableList.isEmpty()) ? false : true;
    }

    public static boolean A0G(Message message) {
        ImmutableList immutableList;
        if (message.A09 != null || A0D(message)) {
            return true;
        }
        ImmutableList immutableList2 = message.A19;
        if (immutableList2 != null && !immutableList2.isEmpty()) {
            return true;
        }
        MmsData mmsDataA07 = message.A07();
        if (mmsDataA07 != null && (immutableList = mmsDataA07.A02) != null && !immutableList.isEmpty()) {
            return true;
        }
        ImmutableList immutableList3 = message.A14;
        return (immutableList3 == null || immutableList3.isEmpty()) ? false : true;
    }

    public static boolean A0H(Message message) {
        return !AbstractC29281Ij.A09(message.A0F().A00);
    }

    public static boolean A0I(Message message) {
        return !A07.contains(message.A04());
    }

    public static boolean A0J(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "GROUP_ADMIN_MODEL_NUX");
    }

    public static boolean A0K(Message message) {
        if (message == null || !(A0D(message) || A0F(message))) {
            return false;
        }
        ImmutableList immutableList = message.A18;
        if (C0DB.A00(immutableList)) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C5VO c5vo = ((MediaResource) it.next()).A0R;
                if (c5vo != C5VO.A0G && c5vo != C5VO.A06) {
                    return false;
                }
            }
        }
        ImmutableList immutableList2 = message.A10;
        if (!C0DB.A00(immutableList2)) {
            return true;
        }
        C4GG it2 = immutableList2.iterator();
        while (it2.hasNext()) {
            if (((Attachment) it2.next()).A07 == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0L(Message message) {
        return message.A0B().A00().isAvatarType && !AbstractC29281Ij.A0A(message.A0F().A00);
    }

    public static boolean A0M(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        return (message.A04() != C2A9.A07 || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null || !immutableListBGY.contains(C6GL.A1C)) ? false : true;
    }

    public static boolean A0N(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA0y;
        return (!A0P(message) || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA0y = c118275hOA0y.A0y()) == null || !"xma_view_messenger_community_event".equals(c118285hPA0y.A0t(3575610))) ? false : true;
    }

    public static boolean A0O(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        if (message.A04() != C2A9.A04 || (genericAdminMessageInfo = message.A0D) == null) {
            return false;
        }
        String strA00 = ECE.A00(39);
        String str = genericAdminMessageInfo.A09;
        return strA00.equals(str) || ECE.A00(38).equals(str) || ECE.A00(22).equals(str);
    }

    public static boolean A0P(Message message) {
        C118265hN c118265hNBG0;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
            return false;
        }
        ImmutableList immutableListBGY = c118265hNBG0.BGY();
        return immutableListBGY.contains(C6GL.A1H) || immutableListBGY.contains(C6GL.A0W);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0Q(Message message) {
        ImmutableList immutableList = message.A10;
        return (immutableList == null || immutableList.isEmpty() || ((Attachment) immutableList.get(0)).A06 == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0R(Message message) {
        if (!A0Q(message)) {
            return false;
        }
        EphemeralMediaData ephemeralMediaData = ((Attachment) message.A10.get(0)).A06;
        Preconditions.checkNotNull(ephemeralMediaData);
        return ephemeralMediaData.A00 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0S(Message message) {
        if (!A0D(message)) {
            return false;
        }
        ImmutableList immutableList = message.A10;
        if (((Attachment) immutableList.get(0)).A04 == EnumC55002cn.STICKER) {
            return AbstractC188278uD.A00.contains(Long.valueOf(((Attachment) immutableList.get(0)).A03));
        }
        return false;
    }

    public static boolean A0T(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            return false;
        }
        if (A0C(genericAdminMessageInfo, "MESSENGER_CALL_LOG")) {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            MessengerCallLogProperties messengerCallLogProperties = (MessengerCallLogProperties) genericAdminMessageExtensibleData;
            if (messengerCallLogProperties != null && AbstractC29281Ij.A0B(messengerCallLogProperties.A07, "group_call_started")) {
                return true;
            }
        }
        if (!A0C(genericAdminMessageInfo, "MESSENGER_CALL_LOG")) {
            return false;
        }
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2 = genericAdminMessageInfo.A03;
        if (genericAdminMessageExtensibleData2 == null) {
            genericAdminMessageExtensibleData2 = null;
        }
        MessengerCallLogProperties messengerCallLogProperties2 = (MessengerCallLogProperties) genericAdminMessageExtensibleData2;
        return messengerCallLogProperties2 != null && AbstractC29281Ij.A0B(messengerCallLogProperties2.A07, "group_call_ended");
    }

    public static boolean A0U(Message message) {
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            return false;
        }
        String strA00 = ECE.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        String str = genericAdminMessageInfo.A09;
        if (strA00.equals(str) || ECE.A00(123).equals(str)) {
            return true;
        }
        return "MESSENGER_CALL_LOG".equals(str) && (genericAdminMessageExtensibleData = genericAdminMessageInfo.A03) != null && (genericAdminMessageExtensibleData instanceof MessengerCallLogProperties) && AbstractC29281Ij.A0B(((MessengerCallLogProperties) genericAdminMessageExtensibleData).A07, "group_call_started");
    }

    public static boolean A0V(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "GROUP_POLL");
    }

    public static boolean A0W(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "INSTANT_GAME_UPDATE");
    }

    public static boolean A0X(Message message) {
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null || !immutableListBGY.contains(C6GL.A0V)) ? false : true;
    }

    public static boolean A0Y(Message message) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || c118275hOA0y.getIntValue(1208616083) != 3015) ? false : true;
    }

    public static boolean A0Z(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, ECE.A00(327));
    }

    public static boolean A0a(Message message) {
        Long l = message.A1V;
        return l != null && l.longValue() > 0;
    }

    public static boolean A0b(Message message) {
        String str = message.A1w;
        return C5x9.A04(str) && !Objects.equal(str, AbstractC93724aA.A00(228));
    }

    public static boolean A0c(Message message) {
        return message.A1w != null || A0v(message);
    }

    @NeverInline
    public static boolean A0d(Message message) {
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null) {
            return false;
        }
        return immutableListBGY.contains(C6GL.A0b) || immutableListBGY.contains(C6GL.A0a);
    }

    public static boolean A0e(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "MESSENGER_RESPOND_REMINDER_CANCEL_SUGGESTION");
    }

    public static boolean A0f(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "MESSENGER_RESPOND_REMINDER_CONFIRMATION");
    }

    public static boolean A0g(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "MESSENGER_RESPOND_REMINDER");
    }

    public static boolean A0h(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "MESSENGER_RESPOND_REMINDER_USER_CANCEL");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0i(Message message) {
        if (message == null) {
            return false;
        }
        ImmutableList immutableList = message.A19;
        return C0DB.A00(immutableList) && C0DB.A00(((Share) immutableList.get(0)).A04) && ShareMedia.Type.A02.equals(((ShareMedia) ((Share) immutableList.get(0)).A04.get(0)).A00) && !AbstractC29281Ij.A09(message.A0F().A00);
    }

    public static boolean A0j(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        return (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (immutableListBGY = c118265hNBG0.BGY()) == null || immutableListBGY.isEmpty() || !C6GL.A0l.equals(immutableListBGY.get(0))) ? false : true;
    }

    public static boolean A0k(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        return message.A04() == C2A9.A04 && (genericAdminMessageInfo = message.A0D) != null && A0C(genericAdminMessageInfo, "PHONE_CONTACT_UPLOAD");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0l(Message message) {
        ImmutableList immutableList;
        if (message != null && (immutableList = message.A18) != null && !immutableList.isEmpty() && immutableList.get(0) != 0) {
            return ((MediaResource) immutableList.get(0)).A16;
        }
        if (!A0Q(message)) {
            return false;
        }
        EphemeralMediaData ephemeralMediaData = ((Attachment) message.A10.get(0)).A06;
        Preconditions.checkNotNull(ephemeralMediaData);
        return !EphemeralMediaState.PERMANENT.equals(ephemeralMediaData.A01);
    }

    public static boolean A0m(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        if (message != null && (genericAdminMessageInfo = message.A0D) != null && A0C(genericAdminMessageInfo, ECE.A00(364))) {
            return true;
        }
        if (message.A04() != C2A9.A04) {
            return false;
        }
        GenericAdminMessageInfo genericAdminMessageInfo2 = message.A0D;
        if (genericAdminMessageInfo2 == null || !A0C(genericAdminMessageInfo2, "CONFIRM_FRIEND_REQUEST")) {
            return genericAdminMessageInfo2 != null && A0C(genericAdminMessageInfo2, "ACCEPT_PENDING_THREAD");
        }
        return true;
    }

    @NeverInline
    public static boolean A0n(Message message) {
        return message.A04() == C2A9.A0M;
    }

    @NeverInline
    public static boolean A0o(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        return genericAdminMessageInfo != null && A0C(genericAdminMessageInfo, "GROUP_POLL");
    }

    public static boolean A0p(Message message) {
        C2A9 c2a9A04 = message.A04();
        return c2a9A04 == C2A9.A0I || c2a9A04 == C2A9.A0C || c2a9A04 == C2A9.A0D || c2a9A04 == C2A9.A0W || c2a9A04 == C2A9.A0E || c2a9A04 == C2A9.A07;
    }

    public static boolean A0q(Message message) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        return message.A04() == C2A9.A04 && (genericAdminMessageInfo = message.A0D) != null && A0C(genericAdminMessageInfo, "RAMP_UP_WELCOME_MESSAGE");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0r(Message message) {
        boolean z;
        boolean z2;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment == null || (sendTamXMAMessageParams = sentShareAttachment.A04) == null) {
            z = false;
        } else {
            z = true;
            if (sendTamXMAMessageParams.A00 != 2003) {
            }
        }
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo != null) {
            z2 = participantInfo.A0G != null;
        }
        return (z || !z2 || AbstractC29281Ij.A0A(message.A1k)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0s(Message message) {
        return A0D(message) && ((Attachment) message.A10.get(0)).A04 == EnumC55002cn.SELFIE_STICKER;
    }

    public static boolean A0t(Message message) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null || !AbstractC165597oP.A00(112).equals(c118285hPA11.A0t(3575610))) ? false : true;
    }

    public static boolean A0u(Message message) {
        C118265hN c118265hNBG0;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || !c118265hNBG0.BGY().contains(C6GL.A1E)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean A0v(Message message) {
        return A0D(message) && ((Attachment) message.A10.get(0)).A04 == EnumC55002cn.THIRD_PARTY_STICKER;
    }

    public static boolean A0w(Message message) {
        C118265hN c118265hNBG0;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || !c118265hNBG0.BGY().contains(C6GL.A1J)) ? false : true;
    }

    public static boolean A0x(Message message) {
        if (!A0D(message) && !A0F(message)) {
            return false;
        }
        ImmutableList immutableList = message.A18;
        if (C0DB.A00(immutableList)) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C5VO c5vo = ((MediaResource) it.next()).A0R;
                if (c5vo != C5VO.A0I && c5vo != C5VO.A07) {
                    return false;
                }
            }
        }
        ImmutableList immutableList2 = message.A10;
        if (C0DB.A00(immutableList2)) {
            C4GG it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                if (((Attachment) it2.next()).A08 == null) {
                    return false;
                }
            }
        }
        if (C0DB.A00(immutableList)) {
            C4GG it3 = immutableList.iterator();
            while (it3.hasNext()) {
                if (((MediaResource) it3.next()).A08 > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                    return false;
                }
            }
        }
        if (!C0DB.A00(immutableList2)) {
            return true;
        }
        C4GG it4 = immutableList2.iterator();
        while (it4.hasNext()) {
            if (((Attachment) it4.next()).A08 != null && r0.A03 > 30) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0y(Message message, Message message2) {
        return message2 != null && Objects.equal(message.A1f, message2.A1f) && Objects.equal(message.A1q, message2.A1q);
    }

    @NeverInline
    public static boolean A0z(Message message, Message message2) {
        ParticipantInfo participantInfo;
        ParticipantInfo participantInfo2 = message.A0L;
        if (participantInfo2 == null || (participantInfo = message2.A0L) == null) {
            return false;
        }
        return Objects.equal(participantInfo2.A0G, participantInfo.A0G);
    }

    public static boolean A10(MessagesCollection messagesCollection, String str, long j) {
        if (str != null || j != -1) {
            C4GG it = messagesCollection.A01.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if ((str != null && str.equals(message.A1f)) || j == message.A05) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A11(Message message) {
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || this.A04 != C02P.A0Q || !c118265hNBG0.BGY().contains(C6GL.A0o) || (i8vBHs = c118265hNBG0.BHs()) == null || i8vBHs.A0c(-19805526, C38102I7r.class, -228116867).isEmpty()) ? false : true;
    }

    public boolean A12(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        if (A11(message) || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
            return false;
        }
        ImmutableList immutableListBGY = c118265hNBG0.BGY();
        return immutableListBGY.contains(C6GL.A0p) || immutableListBGY.contains(C6GL.A0u);
    }

    public boolean A13(Message message) {
        if (A12(message) || A11(message)) {
            return true;
        }
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo != null) {
            return A0C(genericAdminMessageInfo, ECE.A00(7)) || A0C(genericAdminMessageInfo, ECE.A00(25));
        }
        return false;
    }

    public boolean A14(Message message) {
        String str = message.A0F().A00;
        return str != null && ((C2IP) ((InterfaceC77103i2) this.A01.get())).Bbq(str, Integer.MAX_VALUE);
    }

    public boolean A15(Message message) {
        C2A9 c2a9A04;
        if (message.A09 != null) {
            return ((C54182bI) this.A05.get()).A00(message.A0V) || (c2a9A04 = message.A04()) == C2A9.A07 || c2a9A04 == C2A9.A0U || c2a9A04 == C2A9.A0S || A0T(message) || c2a9A04 == C2A9.A0B;
        }
        return false;
    }
}
