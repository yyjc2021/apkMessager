package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8s, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42468K8s implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42468K8s c42468K8s) {
        C99824lL c99824lL = c42468K8s.A00;
        if (c99824lL != null) {
            ECF.A1a("MetaAIFeedbackMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42468K8s.A01, new C84803wu(ID4.class, "MetaAIFeedbackMutation", null, null, "genai-intents-android", 955553992, 0, 1188147423L, 1188147423L, false, true));
        c42468K8s.A00 = c99824lLA0f;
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
