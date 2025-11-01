package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.Nnz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49432Nnz implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("AutofillSettingsUpdateMetaPayDisclosureResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(this.A01, new C84803wu(C45455LeD.class, TreeWithGraphQL.class, "AutofillSettingsUpdateMetaPayDisclosure", null, null, "fbpay-android", OM4.A00, 440795585, 0, 3201704904L, 3201704904L, false, true));
        this.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    public /* bridge */ /* synthetic */ C49432Nnz A01(String str) {
        this.A01.A06("autofill_type", str);
        return this;
    }
}
