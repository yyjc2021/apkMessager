package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2p.service.model.request.CreatePaymentRequestParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NpQ */
/* loaded from: classes9.dex */
public final class C49497NpQ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CreatePaymentRequestMethod";
    public final C6UO A00 = AbstractC36440HSv.A0Q();
    public final NF1 A01 = (NF1) C272118f.A01(100995);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        CreatePaymentRequestParams createPaymentRequestParams = (CreatePaymentRequestParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("amount", createPaymentRequestParams.A01));
        arrayListA0t.add(new BasicNameValuePair("offline_threading_id", createPaymentRequestParams.A05));
        arrayListA0t.add(new BasicNameValuePair("memo_text", createPaymentRequestParams.A04));
        String str2 = createPaymentRequestParams.A03;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("group_thread_id", str2));
        }
        String str3 = createPaymentRequestParams.A07;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_id", str3));
        }
        String str4 = createPaymentRequestParams.A08;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_name", str4));
        }
        String str5 = createPaymentRequestParams.A02;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("gift_type", str5));
        }
        C7BY c7by = this.A00.A00;
        if (c7by != null && (str = c7by.A02) != null) {
            arrayListA0t.add(new BasicNameValuePair("entry_point", str));
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(1195));
        ECH.A1H(c864640tA0M, StringFormatUtil.formatStrLocaleSafe("/%s/p2p_payment_requests", createPaymentRequestParams.A06), arrayListA0t);
        MediaResource mediaResource = createPaymentRequestParams.A00;
        if (mediaResource != null) {
            c864640tA0M.A0I = ImmutableList.m411of((Object) new C864240o(this.A01.A01(mediaResource), "memo_images"));
        }
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return ECG.A11(ECG.A0h(c867842a), "id");
    }
}
