package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K8Y implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K8Y k8y) {
        C99824lL c99824lL = k8y.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineBulkSendMediaToChatResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k8y.A01, new C84803wu(C38171IAi.class, "GenAIImagineBulkSendMediaToChat", null, null, "genai-imagine-android", -7581940, 0, 2451270646L, 2451270646L, false, true));
        k8y.A00 = c99824lLA0f;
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
