package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.35M */
/* loaded from: classes2.dex */
public final class C35M extends AbstractC1519779e implements InterfaceC50468OUf {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;
    public final String A04;

    public C35M() {
        Context contextA00 = FbInjector.A00();
        this.A03 = contextA00;
        C24750yX.A0C(contextA00);
        this.A04 = (String) AbstractC272018e.A08(contextA00, null, 66274);
        this.A02 = C18N.A0L();
        this.A01 = C273318u.A00(98458);
        this.A00 = C273318u.A00(131826);
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str = this.A04;
        if (str != null) {
            C0M4 c0m4 = this.A02.A00;
            if (!C18N.A0R(c0m4).Ac7(C18O.A0K(C1YC.A0a, str), false) && !((InterfaceC76423fI) C273418w.A0D(this.A01)).BWz(str) && (C18N.A0R(c0m4).Ac7(C18O.A0K(C1YC.A0D, str), false) || C18N.A0R(c0m4).Atr(C18O.A0K(C1YC.A0C, str), 0) <= 0)) {
                ((L8B) C273418w.A0D(this.A00)).A05();
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50468OUf
    public void Cry() {
        String str = this.A04;
        if (str != null) {
            ((InterfaceC76423fI) C273418w.A0D(this.A01)).ANV(str);
            C48c c48cPutBoolean = C273418w.A0A(this.A02).putBoolean(C18O.A0K(C1YC.A0a, str), false);
            c48cPutBoolean.Ck8(C18O.A0K(C1YC.A0C, str), 0);
            c48cPutBoolean.commit();
        }
    }
}
