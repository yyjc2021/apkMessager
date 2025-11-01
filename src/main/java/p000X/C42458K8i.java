package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42458K8i implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42458K8i c42458K8i) {
        C99824lL c99824lL = c42458K8i.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineVideoFeedbackMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42458K8i.A01, new C84803wu(IC4.class, "GenAIImagineVideoFeedbackMutation", null, "params", "genai-imagine-android", -1910515293, 384, 3001768329L, 3001768329L, false, true));
        c42458K8i.A00 = c99824lLA0f;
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
