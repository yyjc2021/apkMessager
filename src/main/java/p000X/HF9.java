package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class HF9 implements Runnable {
    public static final String __redex_internal_original_name = "XMAAttachmentCache$runThreadVideoUriQuery$1$onSuccess$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C139336fj A01;
    public final /* synthetic */ XMACacheData A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;

    public HF9(FbUserSession fbUserSession, C139336fj c139336fj, XMACacheData xMACacheData, Message message, Integer num, String str) {
        this.A01 = c139336fj;
        this.A03 = message;
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A02 = xMACacheData;
        this.A04 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139336fj c139336fj = this.A01;
        Message message = this.A03;
        FbUserSession fbUserSession = this.A00;
        if (c139336fj.A07(fbUserSession, this.A02, this.A05)) {
            c139336fj.A06.A0B(fbUserSession, message, this.A04, false, true);
        } else {
            C18960nH.A04(C139336fj.class, "failed to save xma");
        }
    }
}
