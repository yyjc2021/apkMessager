package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.K8g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42456K8g implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C42456K8g c42456K8g) {
        C99824lL c99824lL = c42456K8g.A00;
        if (c99824lL != null) {
            ECF.A1a("GenAIImagineSendMediaToChatResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c42456K8g.A01, new C84803wu(C38194IBf.class, "GenAIImagineSendMediaToChat", null, null, "genai-imagine-android", 562134205, 0, 899364119L, 899364119L, false, true));
        c42456K8g.A00 = c99824lLA0f;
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
