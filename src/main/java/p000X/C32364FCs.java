package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCs */
/* loaded from: classes7.dex */
public final class C32364FCs extends AbstractC1519779e {
    public final C273418w A00 = C273318u.A00(164248);
    public final C273418w A01 = AbstractC93734aB.A0X();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "jio_pna_qp");
        C273418w.A0G(this.A00);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("check_point", "client filter");
            c62112rgA0A.A0E("has_valid_jio_phone");
            c62112rgA0A.A0D("should_ping_jio");
            c62112rgA0A.A0E("should_pass_filter");
            c62112rgA0A.Beo();
        }
        return false;
    }
}
