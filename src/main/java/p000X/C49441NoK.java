package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestParams;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestResult;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoK */
/* loaded from: classes9.dex */
public final class C49441NoK implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CreateGroupRequestMethod";
    public NF1 A00;
    public C47P A01;
    public String A02;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        CreateGroupRequestParams createGroupRequestParams = (CreateGroupRequestParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("requestee_amount_map", AbstractC44811L6q.A0j(createGroupRequestParams.A01)));
        arrayListA0t.add(new BasicNameValuePair("offline_threading_id", createGroupRequestParams.A05));
        arrayListA0t.add(new BasicNameValuePair("memo_text", createGroupRequestParams.A04));
        String str = createGroupRequestParams.A03;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("group_thread_id", str));
        }
        String str2 = createGroupRequestParams.A07;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_id", str2));
        }
        String str3 = createGroupRequestParams.A08;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("theme_name", str3));
        }
        String str4 = createGroupRequestParams.A02;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("gift_type", str4));
        }
        String str5 = createGroupRequestParams.A06;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("platform_context_id", str5));
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(84));
        ECH.A1H(c864640tA0M, StringFormatUtil.formatStrLocaleSafe("/%s/group_payment_requests", this.A02), arrayListA0t);
        MediaResource mediaResource = createGroupRequestParams.A00;
        if (mediaResource != null) {
            c864640tA0M.A0I = ImmutableList.m411of((Object) new C864240o(this.A00.A01(mediaResource), "memo_images"));
        }
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return this.A01.A0M(c867842a.A01(), CreateGroupRequestResult.class);
    }
}
