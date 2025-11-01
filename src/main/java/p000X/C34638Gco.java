package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.facebook.messaging.service.model.FetchMessageResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.service.model.SendMessageMethodParams;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.message.BasicHeader;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gco */
/* loaded from: classes7.dex */
public final class C34638Gco implements CallerContextable {
    public static final String __redex_internal_original_name = "SendViaGraphHandler";
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C34370GKg A02;
    public C5RA A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C82883ss A08;
    public C33173FlA A09;
    public C868442g A0A;
    public C54492bp A0B;
    public C33337Fns A0C;
    public C34925Ghe A0D;
    public EZK A0E;
    public EZL A0F;
    public C34930Ghj A0G;

    public NewMessageResult A00(SendMessageParams sendMessageParams, long j) throws Exception {
        Message message = sendMessageParams.A05;
        if (this.A0A.A02(this.A00, message.A0V)) {
            this.A07.get();
            FbUserSession fbUserSession = this.A00;
            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341422657051529L)) {
                throw AnonymousClass001.A0P("trigger story creation api failure for testing purpose");
            }
            Message messageA0g = sendMessageParams.A05;
            C863740i c863740i = new C863740i();
            c863740i.A00 = sendMessageParams.A04;
            int i = sendMessageParams.A01;
            if (i > 0) {
                HashMap map = new HashMap(messageA0g.A1B);
                map.put(AbstractC93724aA.A00(1396), Integer.toString(i));
                C5QF c5qfA0k = ECF.A0k(messageA0g);
                c5qfA0k.A0J(map);
                messageA0g = AbstractC93734aB.A0g(c5qfA0k);
            }
            if (messageA0g.A1b == null && C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72341693240843774L)) {
                return (NewMessageResult) AbstractC102924rJ.A00(C0AR.A00, new C22378Ake(new Object() { // from class: X.Fnt
                }, new BTQ(FbInjector.A00(), fbUserSession, messageA0g), this.A04.get(), (InterfaceC09350Kg) null, 32));
            }
            ThreadKey threadKey = (ThreadKey) this.A03.A00((InterfaceC93664a3) this.A05.get(), c863740i, messageA0g);
            C5QF c5qfA0k2 = ECF.A0k(messageA0g);
            c5qfA0k2.A0V = threadKey;
            c5qfA0k2.A04(EnumC114265Ym.GRAPH);
            c5qfA0k2.A05(C2A9.A0N);
            c5qfA0k2.A0Q = new PendingSendQueueKey(messageA0g.A0Q.A00, threadKey);
            return ECG.A0b(EnumC94414bQ.A05, AbstractC93734aB.A0g(c5qfA0k2), this.A01.now());
        }
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null && sentShareAttachment.A01 == FLS.A04) {
            throw new Exception("Sending payments in an app that doesn't support payments.");
        }
        Message message2 = sendMessageParams.A05;
        C43O c43o = new C43O(this.A03.A00);
        String string = Long.toString(j);
        String str = sendMessageParams.A07;
        SendMessageMethodParams sendMessageMethodParams = new SendMessageMethodParams();
        sendMessageMethodParams.A00 = message2;
        sendMessageMethodParams.A01 = string;
        sendMessageMethodParams.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C34930Ghj c34930Ghj = this.A0G;
        TriState triState = TriState.UNSET;
        c43o.A02(new C43S(triState, c34930Ghj, sendMessageMethodParams, null, "send"));
        ThreadKey threadKey2 = message2.A0V;
        FetchMessageParams fetchMessageParams = new FetchMessageParams();
        fetchMessageParams.A01 = "{result=send:$.uuid}";
        fetchMessageParams.A00 = threadKey2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c43o.A02(new C43S(triState, this.A0E, fetchMessageParams, "send", "fetch_sent"));
        ImmutableList immutableList = message2.A18;
        CallerContext callerContextA09 = (immutableList != null && immutableList.size() == 1 && ((MediaResource) C18N.A0p(immutableList)).A0R.equals(C5VO.A04)) ? CallerContext.A09(getClass(), "audio_upload") : AbstractC93744aC.A0C(this);
        FbTraceNode fbTraceNodeA00 = C34370GKg.A00(sendMessageParams.A04);
        FhW.A00(fbTraceNodeA00).put("op", "send_message_via_graph");
        Parcelable.Creator creator = FbTraceNode.CREATOR;
        C863740i c863740i2 = new C863740i();
        c863740i2.A00 = fbTraceNodeA00;
        String strA01 = this.A0B.A01(this.A00);
        if (!AbstractC29281Ij.A09(strA01)) {
            c863740i2.A00(ImmutableList.m411of((Object) new BasicHeader("X-MSGR-Region", strA01)));
        }
        c43o.A00(callerContextA09, c863740i2, "sendMessage");
        Map map2 = c43o.A06;
        String strA0t = AbstractC93744aC.A0t("send", map2);
        FetchMessageResult fetchMessageResult = (FetchMessageResult) map2.get("fetch_sent");
        if (fetchMessageResult != null) {
            FhW.A00(fbTraceNodeA00).put("message_id", strA0t);
            return new NewMessageResult(EnumC94414bQ.A06, ECJ.A0I(fetchMessageResult.A00), null, null, this.A01.now());
        }
        C2R7 c2r7A0H = ECF.A0H("missing_sent_msg");
        c2r7A0H.A0E("server_received_msg_id", strA0t);
        c2r7A0H.A0E("offline_threading_id", message2.A1q);
        if (threadKey2 != null) {
            c2r7A0H.A0E("thread_type", threadKey2.A06.name());
            c2r7A0H.A0D("thread_fbid", threadKey2.A0w());
        }
        c2r7A0H.A0E(TraceFieldType.MsgType, this.A08.A01(this.A00, message2));
        C35291fi c35291fi = (C35291fi) this.A06.get();
        if (C30484EPp.A00 == null) {
            synchronized (C30484EPp.class) {
                if (C30484EPp.A00 == null) {
                    C30484EPp.A00 = new C30484EPp(c35291fi);
                }
            }
        }
        C30484EPp.A00.A03(c2r7A0H);
        throw AnonymousClass001.A0R("Failed to get result from fetch_sent");
    }
}
