package p000X;

import java.lang.reflect.InvocationTargetException;

/* renamed from: X.MWq */
/* loaded from: classes9.dex */
public final class C46927MWq {
    public MQC A00;
    public boolean A01;

    public void A00(OW5 ow5) throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C48430N4v.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.AREffectConsentStateQuery.Builder");
            InterfaceC89604Fx interfaceC89604FxACR = ((C49383Nn9) objA0n).ACR();
            C24750yX.A0C(interfaceC89604FxACR);
            if (!this.A01 && (interfaceC89604FxACR instanceof AbstractC91064Mx)) {
                AbstractC91064Mx abstractC91064Mx = (AbstractC91064Mx) interfaceC89604FxACR;
                abstractC91064Mx.A04 = 10800000L;
                abstractC91064Mx.A03 = 10800000L;
            }
            MQC mqc = this.A00;
            C44962LEl c44962LEl = new C44962LEl(ow5, 3);
            mqc.A01.A08(mqc.A00, new C49374Nmy(ow5, 2), c44962LEl, interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
