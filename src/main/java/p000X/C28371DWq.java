package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* renamed from: X.DWq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28371DWq implements InterfaceC30103E8p {
    public Context A00;
    public C273418w A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        Message messageA0g = message;
        AbstractC165637oT.A11(0, fbUserSession, messageA0g, navigationTrigger);
        C24750yX.A0G(str, 5);
        C5QQ c5qq = (C5QQ) C1C7.A02(null, fbUserSession, 49653);
        String str2 = this.A04;
        if (str2.length() > 0 || this.A05.length() > 0) {
            SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", null, this.A06, this.A02, this.A05, str2, null, null, null, null, null, null, null, null, null, null, null, 4, 2016, false);
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            List listEmptyList2 = Collections.emptyList();
            C24750yX.A0C(listEmptyList2);
            Share share = new Share(null, null, null, null, null, null, null, null, null, null, null, null, null, "sendAttribution", null, null, null, null, listEmptyList, listEmptyList2);
            C5QF c5qf = new C5QF(messageA0g);
            c5qf.A0S = GF5.A00(null, share, sendTamXMAMessageParams);
            messageA0g = AbstractC93734aB.A0g(c5qf);
        }
        if (threadKey != null) {
            ListenableFuture listenableFutureA0O = c5qq.A0O(AbstractC27681Czq.A00(str), messageA0g, navigationTrigger, this.A03);
            C273418w.A0J(this.A01, new C28516Dc6(7), listenableFutureA0O);
        }
    }
}
