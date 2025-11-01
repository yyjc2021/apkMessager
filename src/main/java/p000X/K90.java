package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class K90 implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(K90 k90) {
        C99824lL c99824lL = k90.A00;
        if (c99824lL != null) {
            ECF.A1a("MetaAIWriteWithAISuggestionsWithTentativeResultsStreamMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(k90.A01, new C84803wu(IE2.class, "MetaAIWriteWithAISuggestionsWithTentativeResultsStreamMutation", null, null, "genai-wwai-android", 1793119766, 0, 1138751772L, 1138751772L, false, true));
        k90.A00 = c99824lLA0f;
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
