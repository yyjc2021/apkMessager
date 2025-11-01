package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K8P implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K8P k8p) {
        C99824lL c99824lL = k8p.A00;
        if (c99824lL != null) {
            ECF.A1a("AiHomeAiPersonaSeenStateMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k8p.A01, new C84803wu(I3K.class, "AiHomeAiPersonaSeenStateMutation", null, null, "genai-intents-android", 1594581898, 0, 1431677817L, 1431677817L, false, true));
        k8p.A00 = c99824lLA0f;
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
