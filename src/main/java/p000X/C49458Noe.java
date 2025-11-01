package p000X;

import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49458Noe implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CancelStreamUploadMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46800MQn c46800MQn = (C46800MQn) obj;
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "cancel_stream_upload");
        c864640tA0G.A0F = AbstractC10760Rg.A0k(ECE.A00(604), c46800MQn.A00, "/?phase=cancel");
        c864640tA0G.A0Y = true;
        c864640tA0G.A0J = ECF.A14(ImmutableList.builder(), new BasicNameValuePair("Stream-Id", c46800MQn.A01));
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return null;
    }
}
