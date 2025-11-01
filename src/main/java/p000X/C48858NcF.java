package p000X;

import com.google.common.base.Functions$IdentityFunction;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.NcF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48858NcF implements C0L8 {
    public final /* synthetic */ EZI A00;
    public final /* synthetic */ MN0 A01;

    public C48858NcF(EZI ezi, MN0 mn0) {
        this.A01 = mn0;
        this.A00 = ezi;
    }

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws Exception {
        C0TY c0ty = (C0TY) obj;
        C24750yX.A0G(c0ty, 0);
        EZI ezi = this.A00;
        C24750yX.A0G(ezi, 1);
        C95224d5 c95224d5A00 = NCU.A00();
        C24750yX.A0C(c95224d5A00);
        try {
            Object objA0n = AbstractC93754aD.A0n(N5S.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebookpay.payments.api.FbpayConvertPaypalBaToCibMutation.BuilderForInput");
            C49420Nnn c49420Nnn = (C49420Nnn) objA0n;
            return M7R.A00(c0ty, c95224d5A00, InterfaceC50832Of0.A00(ezi, c49420Nnn.A01, c49420Nnn), O4F.A00, Functions$IdentityFunction.INSTANCE);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }
}
