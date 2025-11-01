package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.Nnl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49418Nnl implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("FBPayGetServerEncryptionKeyMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(this.A01, new C84803wu(C46039LoS.class, TreeWithGraphQL.class, "FBPayGetServerEncryptionKeyMutation", null, "input", "fbpay-android", OMF.A00, 1072105243, 96, 4083977708L, 4083977708L, false, true));
        this.A00 = c99824lLA0f;
        return c99824lLA0f;
    }
}
