package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class HF8 implements Runnable {
    public static final String __redex_internal_original_name = "XMAAttachmentCache$refetchXMAVideoUriViaGraphql$1$onSuccess$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C139336fj A01;
    public final /* synthetic */ XMACacheData A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;

    public HF8(FbUserSession fbUserSession, C139336fj c139336fj, XMACacheData xMACacheData, Message message, Integer num, String str) {
        this.A01 = c139336fj;
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A02 = xMACacheData;
        this.A04 = num;
        this.A03 = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139336fj c139336fj = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (!c139336fj.A07(fbUserSession, this.A02, this.A05)) {
            C18960nH.A04(C139336fj.class, "failed to save xma");
            return;
        }
        c139336fj.A06.A0B(fbUserSession, this.A03, this.A04, false, true);
    }
}
