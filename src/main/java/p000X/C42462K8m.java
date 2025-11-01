package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8m, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42462K8m implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42462K8m c42462K8m) {
        C99824lL c99824lL = c42462K8m.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAITaskExecuteMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42462K8m.A01, new C84803wu(C38227ICm.class, "GenAITaskExecuteMutation", null, null, "genai-intents-android", 626534866, 0, 4126521207L, 4126521207L, false, true));
        c42462K8m.A00 = c99824lLA0f;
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
