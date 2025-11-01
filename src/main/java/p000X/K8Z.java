package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K8Z implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K8Z k8z) {
        C99824lL c99824lL = k8z.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineEditMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k8z.A01, new C84803wu(C38183IAu.class, "GenAIImagineEditMutation", null, "params", "genai-imagine-android", 625754525, 384, 3367155523L, 3367155523L, false, true));
        k8z.A00 = c99824lLA0f;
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
