package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.Nny, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49431Nny implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC50832Of0
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C99824lL ACR() {
        C99824lL c99824lL = this.A00;
        if (c99824lL != null) {
            ECF.A1a("AutofillSettingsUpdateCvvOptInResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(this.A01, new C84803wu(C45453LeB.class, TreeWithGraphQL.class, "AutofillSettingsUpdateCvvOptIn", null, null, "fbpay-android", OM3.A00, 1412504213, 0, 4278725110L, 4278725110L, false, true));
        this.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    public /* bridge */ /* synthetic */ C49431Nny A01(String str) {
        this.A01.A06("update_save_cvv", str);
        return this;
    }
}
