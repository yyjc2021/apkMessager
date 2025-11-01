package p000X;

import com.facebook.zero.protocol.params.ZeroOptinParams;
import com.facebook.zero.protocol.results.ZeroOptinResult;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.4BB */
/* loaded from: classes3.dex */
public final class C4BB extends C79M implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ZeroOptinMethod";
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C4BB() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ZeroOptinParams zeroOptinParams = (ZeroOptinParams) obj;
        ArrayList arrayListA01 = C79M.A01(zeroOptinParams);
        arrayListA01.add(new BasicNameValuePair("enc_phone", zeroOptinParams.A00));
        arrayListA01.toString();
        return new C864740u(C0RG.A01, "zeroOptin", "GET", "method/mobile.zeroOptin", arrayListA01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C47P c47p = this.A00;
        return c47p.A0L(new C4Qu(null, abstractC38141kxA01), c47p._typeFactory.A0A(ZeroOptinResult.class));
    }
}
