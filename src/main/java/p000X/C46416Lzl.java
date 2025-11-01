package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Lzl */
/* loaded from: classes9.dex */
public final class C46416Lzl extends AbstractC1519779e {
    public final C273418w A01 = C273518x.A00(65777);
    public final C273418w A00 = C273318u.A00(132464);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007d  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        String strA01;
        boolean z2;
        String strA00;
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        Object obj = quickPromotionDefinition.customRenderParams.get("prefill_type");
        if (obj != null) {
            if (!((L77) C273418w.A0D(this.A01)).A08("android.permission.READ_CONTACTS") || (strA00 = ((N2y) C273418w.A0D(this.A00)).A00()) == null) {
                z = false;
                strA01 = ((N2y) C273418w.A0D(this.A00)).A01();
                if (strA01 == null) {
                    boolean z3 = strA01.length() == 0;
                    C1BN.A0A();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (!(obj.equals("me_contact") && z) && (!obj.equals("sim_api") || z3)) {
                        z2 = false;
                        if (!Boolean.parseBoolean(contextualFilter._value)) {
                            return z2;
                        }
                        if (!z2) {
                            return zA0Q;
                        }
                    } else {
                        z2 = true;
                        if (C18N.A1X(interfaceC90164IoA08, 36315481791080265L)) {
                        }
                        if (!Boolean.parseBoolean(contextualFilter._value)) {
                        }
                    }
                }
            } else {
                z = true;
                if (strA00.length() == 0) {
                }
                strA01 = ((N2y) C273418w.A0D(this.A00)).A01();
                if (strA01 == null) {
                }
            }
        }
        return false;
    }
}
