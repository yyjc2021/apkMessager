package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class ACV implements InterfaceC30081E7s {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C8YU A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ C205939po A06;

    public ACV(View view, FbUserSession fbUserSession, Message message, C8YU c8yu, ThreadKey threadKey, C205939po c205939po, long j) {
        this.A06 = c205939po;
        this.A00 = j;
        this.A02 = fbUserSession;
        this.A01 = view;
        this.A03 = message;
        this.A05 = threadKey;
        this.A04 = c8yu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC30081E7s
    public final void CQI(InterfaceC22303AjQ interfaceC22303AjQ) {
        if (interfaceC22303AjQ != 0) {
            try {
                String strA16 = AbstractC165607oQ.A16((HT4) interfaceC22303AjQ);
                if (strA16 != null) {
                    FbUserSession fbUserSession = this.A02;
                    View view = this.A01;
                    Context context = view.getContext();
                    C183208jj c183208jjA01 = C183208jj.A01(context, fbUserSession);
                    C183008jN c183008jN = (C183008jN) C272118f.A01(68334);
                    C24750yX.A0C(context);
                    C6TL c6tl = (C6TL) C28231Dh.A01(context, 114696);
                    Message message = this.A03;
                    C183018jO c183018jO = new C183018jO(fbUserSession, message, null, c183008jN, c6tl);
                    c183208jjA01.A07(view, fbUserSession, interfaceC22303AjQ, message, this.A04, this.A05, c183018jO, null, null, null, strA16, strA16);
                    return;
                }
            } catch (AWM unused) {
                C273418w.A06(this.A06.A00).DBI("MessageReplyXmaCtaHandler", AbstractC10760Rg.A0W("Unable to handle cta click. ctaId: ", this.A00));
                return;
            }
        }
        C273418w.A06(this.A06.A00).DBI("MessageReplyXmaCtaHandler", AbstractC10760Rg.A0W("Unable to load cta. ctaId: ", this.A00));
    }
}
