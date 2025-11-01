package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8d, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42453K8d implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42453K8d c42453K8d) {
        C99824lL c99824lL = c42453K8d.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineGenerateStreamingMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42453K8d.A01, new C84803wu(IBB.class, "GenAIImagineGenerateStreamingMutation", null, "params", "genai-imagine-android", -1965355627, 384, 3363818807L, 3363818807L, false, true));
        c42453K8d.A00 = c99824lLA0f;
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
