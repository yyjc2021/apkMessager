package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FeA */
/* loaded from: classes7.dex */
public final class C32890FeA {
    public C1Ae A00;
    public C273418w A01;
    public C34052G2b A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00(FbUserSession fbUserSession, BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String string;
        String strA13;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        String strA0t;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        if (broadcastFlowIntentModel == null) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (!(broadcastFlowIntentModel instanceof ForwardIntentModel)) {
            if (!(broadcastFlowIntentModel instanceof MediaShareIntentModel)) {
                if (broadcastFlowIntentModel instanceof FacebookStoryIntentModel) {
                    return ((FacebookStoryIntentModel) broadcastFlowIntentModel).A00.A08;
                }
                if (!(broadcastFlowIntentModel instanceof LinkShareIntentModel)) {
                    return broadcastFlowIntentModel instanceof TextShareIntentModel ? ((TextShareIntentModel) broadcastFlowIntentModel).A01.isExternalShareSource ? "EXTERNAL_TEXT_SHARE" : "TEXT_SHARE" : broadcastFlowIntentModel instanceof ContactShareIntentModel ? ((ContactShareIntentModel) broadcastFlowIntentModel).A01.A07 ? "AI_AGENT" : "CONTACT_SHARE" : broadcastFlowIntentModel.AYy();
                }
                LinkShareIntentModel linkShareIntentModel = (LinkShareIntentModel) broadcastFlowIntentModel;
                return linkShareIntentModel.A01.isExternalShareSource ? "EXTERNAL_LINK_SHARE" : linkShareIntentModel.A03;
            }
            MediaShareIntentModel mediaShareIntentModel = (MediaShareIntentModel) broadcastFlowIntentModel;
            ImmutableList immutableList = mediaShareIntentModel.A03;
            if (immutableList.isEmpty()) {
                return "MEDIA_SHARE_EMPTY";
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (mediaShareIntentModel.A02.isExternalShareSource) {
                sbA0k.append("EXTERNAL_");
            }
            C5VO c5vo = AbstractC93734aB.A0r(immutableList, 0).A0R;
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    sbA0k.append("MEDIA_SHARE_");
                    string = c5vo.toString();
                    break;
                }
                if (c5vo != AbstractC93734aB.A0q(c4ggA0e).A0R) {
                    string = "MEDIA_SHARE_MIXED";
                    break;
                }
            }
            sbA0k.append(string);
            return C24750yX.A03(sbA0k);
        }
        GE0 ge0 = (GE0) AbstractC93744aC.A0f(this.A00, 99994);
        if (ge0.A02(broadcastFlowIntentModel)) {
            return "FORWARD_TEXT";
        }
        ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
        if (ge0.A04(forwardIntentModel)) {
            return "FORWARD_CONTACT_SHARE";
        }
        C273418w.A0G(this.A01);
        if (C24750yX.areEqual(forwardIntentModel.A01.A05, C52N.A00(C0RG.A08))) {
            return "BROADCAST_CHANNEL";
        }
        C34052G2b c34052G2b = this.A02;
        Message message = forwardIntentModel.A00;
        String strA0t2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (message != null) {
            int iOrdinal = C82883ss.A00(c34052G2b.A01, message).ordinal();
            if (iOrdinal == 5) {
                strA0t2 = "STICKER";
            } else if (iOrdinal == 7) {
                strA0t2 = "AUDIO";
            } else if (iOrdinal != 8) {
                SentShareAttachment sentShareAttachment = message.A0S;
                Share share = sentShareAttachment != null ? sentShareAttachment.A02 : null;
                ImmutableList immutableList2 = message.A19;
                Share share2 = (immutableList2 == null || immutableList2.isEmpty()) ? null : (Share) immutableList2.get(0);
                C83343tv c83343tv = c34052G2b.A00;
                if (c83343tv.A0H(message)) {
                    strA0t2 = "PHOTO";
                } else if (c83343tv.A0I(message) || ((strA13 = AbstractC93734aB.A13(message)) != null && C8Vw.A00(ECH.A05(strA13), null, null, null, 15))) {
                    strA0t2 = "LINK_OR_XMA_SHARE";
                } else if (share != null) {
                    strA0t2 = "FACEBOOK_SHARE";
                } else if (C2A7.A0H(message)) {
                    strA0t2 = "TEXT";
                } else {
                    String str2 = message.A1v;
                    if (str2 != null) {
                        String strA0t3 = AbstractC93754aD.A0t(str2);
                        String strA00 = AbstractC165597oP.A00(376);
                        if (strA0t3.equals(strA00)) {
                            strA0t2 = strA00;
                        } else if (share2 == null || (str = share2.A0C) == null || str.length() == 0) {
                            InterfaceC22304AjR interfaceC22304AjR = message.A09;
                            if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null && (c118285hPA11 = c118275hOA0y.A11()) != null && (strA0t = c118285hPA11.A0t(3575610)) != null && strA0t.length() != 0) {
                                strA0t2 = AbstractC93754aD.A0t(strA0t);
                            }
                        } else {
                            strA0t2 = AbstractC18130li.A0V(C24750yX.A04(str), "instagram.com", false) ? "INSTAGRAM" : "OTHER_XMA";
                        }
                    }
                }
            } else {
                strA0t2 = "VIDEO";
            }
        }
        return AbstractC10760Rg.A0Z("FORWARD_", strA0t2);
    }
}
