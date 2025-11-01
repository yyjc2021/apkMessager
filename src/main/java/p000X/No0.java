package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* loaded from: classes9.dex */
public final class No0 implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("AutofillSettingsUpdateReOptInDeclineResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(this.A01, new C84803wu(C45457LeF.class, TreeWithGraphQL.class, "AutofillSettingsUpdateReOptInDecline", null, null, "fbpay-android", OM5.A00, -97215012, 0, 2972538379L, 2972538379L, false, true));
        this.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    public /* bridge */ /* synthetic */ No0 A01(String str) {
        this.A01.A06("autofill_type", str);
        return this;
    }
}
