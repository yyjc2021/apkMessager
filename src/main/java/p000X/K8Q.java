package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K8Q implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K8Q k8q) {
        C99824lL c99824lL = k8q.A00;
        if (c99824lL != null) {
            ECF.A1a("AiMediaRegenerateResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k8q.A01, new C84803wu(I92.class, "AiMediaRegenerate", null, null, "genai-intents-android", 586345571, 0, 2297864491L, 2297864491L, false, true));
        k8q.A00 = c99824lLA0f;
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
