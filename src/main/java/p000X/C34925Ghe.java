package p000X;

import com.facebook.messaging.service.model.SendMessageByRecipientsParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghe */
/* loaded from: classes7.dex */
public final class C34925Ghe implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CreateThreadMethod";
    public final GFn A01 = (GFn) C272118f.A01(99905);
    public final C34124G8a A00 = (C34124G8a) AbstractC272018e.A05(100839);

    @NeverInline
    public C34925Ghe() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SendMessageByRecipientsParams sendMessageByRecipientsParams = (SendMessageByRecipientsParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = sendMessageByRecipientsParams.A02;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("name", str));
        }
        this.A00.A00(sendMessageByRecipientsParams.A00, null, null, arrayListA0t);
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("to", GFn.A00(sendMessageByRecipientsParams.A01).toString()), arrayListA0t);
        ECF.A1P(c864640tA0M, AbstractC76793hO.A00(148));
        ECH.A1H(c864640tA0M, "me/threads", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC93754aD.A0r(c867842a.A01(), "tid");
    }
}
