package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DJ2 implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(DJ2 dj2) {
        C99824lL c99824lL = dj2.A00;
        if (c99824lL != null) {
            C18960nH.A0G("MetaAiCustomizationGenAiSetModeMutationResponse", "Incorrect usage of query builder. Query should only be built once.");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(B81.class, "MetaAiCustomizationGenAiSetModeMutation", null, null, "genai-intents-android", -1608193213, 0, 1021359222L, 1021359222L, false, true);
        c84803wu.A03(dj2.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        dj2.A00 = c99824lL2;
        return c99824lL2;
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
