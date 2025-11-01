package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* loaded from: classes9.dex */
public final class No1 implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("AutofillUpdateConsentRequestMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(this.A01, new C84803wu(C45459LeH.class, TreeWithGraphQL.class, "AutofillUpdateConsentRequestMutation", null, null, "fbpay-android", OM6.A00, 1084643627, 0, 149749176L, 149749176L, false, true));
        this.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    public /* bridge */ /* synthetic */ No1 A01(String str) {
        this.A01.A06("autofill_type", str);
        return this;
    }

    public /* bridge */ /* synthetic */ No1 A02(String str) {
        this.A01.A06("operator", str);
        return this;
    }
}
