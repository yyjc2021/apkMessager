package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8q, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42466K8q implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42466K8q c42466K8q) {
        C99824lL c99824lL = c42466K8q.A00;
        if (c99824lL != null) {
            ECF.A1a("MetaAIDeleteTaskMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42466K8q.A01, new C84803wu(IDA.class, "MetaAIDeleteTaskMutation", null, null, "genai-intents-android", -1535413009, 0, 1268734113L, 1268734113L, false, true));
        c42466K8q.A00 = c99824lLA0f;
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
