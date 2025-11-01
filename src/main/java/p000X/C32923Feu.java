package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.share.model.ComposerAppAttribution;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Feu */
/* loaded from: classes7.dex */
public final class C32923Feu {
    public InterfaceC76673fl A00;
    public C100734nC A01;
    public C82883ss A02;
    public C2A7 A03;
    public InterfaceC12750aj A04;

    public JSONObject A00(FbUserSession fbUserSession, Message message) throws JSONException {
        ParticipantInfo participantInfo;
        int i;
        String string;
        if (message == null || (participantInfo = message.A0L) == null) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        ThreadKey threadKey = message.A0V;
        JSONObject jSONObjectPut = jSONObjectA15.put("thread_type", threadKey.A06.name());
        SendError sendErrorA08 = message.A08();
        C5QL c5ql = sendErrorA08.A02;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("sendError.type", c5ql.serializedString);
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("id", message.A1f).put("timeStampMs", message.A05).put("thread_key", threadKey).put("msgType", message.A04().dbKeyValue).put("msgLogType", this.A02.A01(fbUserSession, message));
        long j = message.A04;
        JSONObject jSONObjectPut4 = jSONObjectPut3.put(AbstractC165597oP.A00(723), j > 0 ? Long.toString(j) : "").put("senderInfo", participantInfo);
        String strA13 = AbstractC93734aB.A13(message);
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("text length", strA13 == null ? -1 : strA13.length());
        ImmutableList immutableList = message.A10;
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("attachments.count", immutableList == null ? -1 : immutableList.size());
        ImmutableList immutableList2 = message.A19;
        JSONObject jSONObjectPut7 = jSONObjectPut6.put("shares.count", immutableList2 == null ? -1 : immutableList2.size()).put("offlineThreadingId", message.A1q).put(AbstractC165597oP.A00(572), message.A2C).put(Property.SYMBOL_Z_ORDER_SOURCE, message.A1v).put(AbstractC93724aA.A00(310), message.A02().name()).put("sendChannel", message.A03().name()).put("sentByUser", Objects.equal(this.A04.get(), participantInfo.A0G.f3830id)).put("sentByDevice", AnonymousClass001.A1N((j > 0L ? 1 : (j == 0L ? 0 : -1)))).put("sendError.type.shouldNotBeRetried", c5ql.shouldNotBeRetried).put("sendError.errorMessage", sendErrorA08.A06);
        String str = sendErrorA08.A03;
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectPut8 = jSONObjectPut7.put("sendError.detail", str);
        String str2 = sendErrorA08.A07;
        if (str2 == null) {
            str2 = "";
        }
        JSONObject jSONObjectPut9 = jSONObjectPut8.put("sendError.originalException", str2).put("sendError.errorNumber", sendErrorA08.A00);
        long j2 = sendErrorA08.A01;
        JSONObject jSONObjectPut10 = jSONObjectPut9.put("sendError.timeStamp", j2 > 0 ? Long.toString(j2) : "").put("mediaAttachments.type", !C2A7.A0F(message) ? "none" : ((MediaResource) C18N.A0p(message.A18)).A0R.toString());
        if (C2A7.A0F(message)) {
            ImmutableList immutableList3 = message.A18;
            int size = immutableList3.size();
            i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i = (int) (i + AbstractC93734aB.A0r(immutableList3, i2).A07);
            }
        } else {
            i = -1;
        }
        JSONObject jSONObjectPut11 = jSONObjectPut10.put("mediaAttachments.totalSize", i);
        ImmutableList immutableList4 = message.A18;
        JSONObject jSONObjectPut12 = jSONObjectPut11.put("mediaAttachments.count", immutableList4 == null ? -1 : immutableList4.size()).put("hasUnavailableAttachment", message.A26).put("publicity", message.A06().A00);
        ImmutableMap immutableMap = message.A1B;
        if (immutableMap == null || immutableMap.size() == 0) {
            string = null;
        } else {
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
            while (c4ggA0S.hasNext()) {
                AbstractC93764aE.A11(c2l6A0v, c4ggA0S);
            }
            string = c2l6A0v.toString();
        }
        JSONObject jSONObjectPut13 = jSONObjectPut12.put("clientTags", string);
        PendingSendQueueKey pendingSendQueueKey = message.A0Q;
        JSONObject jSONObjectPut14 = jSONObjectPut13.put("sendQueueType", pendingSendQueueKey == null ? "" : pendingSendQueueKey.A00.serializedValue);
        SentShareAttachment sentShareAttachment = message.A0S;
        JSONObject jSONObjectPut15 = jSONObjectPut14.put("sentShareAttachments.type", sentShareAttachment == null ? "" : sentShareAttachment.A01.DBSerialValue);
        ComposerAppAttribution composerAppAttribution = message.A0g;
        JSONObject jSONObjectPut16 = jSONObjectPut15.put("composerAppAttribution.appId", composerAppAttribution == null ? "" : composerAppAttribution.A01);
        ContentAppAttribution contentAppAttribution = message.A0A;
        jSONObjectPut16.put("contentAppAttribution.appId", contentAppAttribution == null ? "" : contentAppAttribution.A04).put(AbstractC76793hO.A00(580), message.A1k).put(AbstractC76793hO.A00(189), message.A1M != null ? "MESSAGE_REACTION" : "");
        return jSONObjectPut2;
    }
}
