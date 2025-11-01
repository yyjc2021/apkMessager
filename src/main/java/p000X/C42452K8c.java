package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42452K8c implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42452K8c c42452K8c) {
        C99824lL c99824lL = c42452K8c.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineGenerateMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42452K8c.A01, new C84803wu(IB6.class, "GenAIImagineGenerateMutation", null, "params", "genai-imagine-android", 639309967, 384, 274134008L, 274134008L, false, true));
        c42452K8c.A00 = c99824lLA0f;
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
