package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8j, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42459K8j implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42459K8j c42459K8j) {
        C99824lL c99824lL = c42459K8j.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineVideoProjectMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42459K8j.A01, new C84803wu(ICU.class, "GenAIImagineVideoProjectMutation", null, "input", "genai-imagine-android", -172109883, 128, 1761270212L, 1761270212L, false, true));
        c42459K8j.A00 = c99824lLA0f;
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
