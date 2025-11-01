package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42471K8v implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42471K8v c42471K8v) {
        C99824lL c99824lL = c42471K8v.A00;
        if (c99824lL != null) {
            ECF.A1a("MetaAIStopGenerationMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42471K8v.A01, new C84803wu(I4R.class, "MetaAIStopGenerationMutation", null, null, "genai-intents-android", -588261683, 0, 3115657529L, 3115657529L, false, true));
        c42471K8v.A00 = c99824lLA0f;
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
