package p000X;

import com.facebook.zero.protocol.params.ZeroRequestBaseParams;
import com.facebook.zero.protocol.results.FetchZeroInterstitialEligibilityResult;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.46I */
/* loaded from: classes3.dex */
public final class C46I extends C79M implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchZeroInterstitialEligibilityMethod";
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C46I() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA01 = C79M.A01((ZeroRequestBaseParams) obj);
        arrayListA01.toString();
        return new C864740u(C0RG.A01, "fetchZeroInterstitialEligibility", "GET", "method/mobile.zeroInterstitialEligibility", arrayListA01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C47P c47p = this.A00;
        return c47p.A0L(new C4Qu(c47p, abstractC38141kxA01), c47p._typeFactory.A0A(FetchZeroInterstitialEligibilityResult.class));
    }
}
