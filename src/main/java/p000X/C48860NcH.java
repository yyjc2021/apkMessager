package p000X;

import android.content.Context;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.inject.FbInjector;
import com.google.common.base.Functions$IdentityFunction;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.NcH */
/* loaded from: classes9.dex */
public final class C48860NcH implements C0L8 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ N2K A01;
    public final /* synthetic */ C46905MVr A02;
    public final /* synthetic */ String A03;

    public C48860NcH(Context context, N2K n2k, C46905MVr c46905MVr, String str) {
        this.A01 = n2k;
        this.A03 = str;
        this.A02 = c46905MVr;
        this.A00 = context;
    }

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C82663sU c82663sU = (C82663sU) obj;
        C0TY c0ty = (C0TY) c82663sU.A01;
        String str = this.A03;
        Object obj2 = c82663sU.A00;
        C06D.A02(obj2);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.A02.A07);
        C49412Nnf c49412NnfA00 = AbstractC47398MhT.A00();
        EZI eziA0G = AbstractC44815L6u.A0G(95);
        AbstractC44815L6u.A1E(eziA0G, "platform_trust_token", (String) obj2, str, mapUnmodifiableMap);
        InterfaceC76663fk interfaceC76663fkA00 = InterfaceC50832Of0.A00(eziA0G, c49412NnfA00.A01, c49412NnfA00);
        if (NOo.A03(FbInjector.A00())) {
            BlueFBPayGatingProvider.A00(FbInjector.A00());
            C24750yX.A0I(interfaceC76663fkA00, C0RG.A00);
            interfaceC76663fkA00.setOverrideRequestURL(EnumC84823wx.A08);
        }
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        return M7R.A00(c0ty, ncuA0D.A00.A00, interfaceC76663fkA00, new O44(5), Functions$IdentityFunction.INSTANCE);
    }
}
