package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K8U implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K8U k8u) {
        C99824lL c99824lL = k8u.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIEditBackdropSuggestionsResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k8u.A01, new C84803wu(IAY.class, "GenAIEditBackdropSuggestions", null, null, "genai-imagine-android", -317186997, 0, 2442453743L, 2442453743L, false, true));
        k8u.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    @Override // p000X.InterfaceC50457OTn
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
        return A00(this);
    }

    @Override // p000X.InterfaceC50832Of0
    public /* bridge */ /* synthetic */ InterfaceC76663fk ACR() {
        return A00(this);
    }
}
