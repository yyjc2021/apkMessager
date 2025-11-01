package p000X;

import android.content.Context;
import com.facebook.stash.core.Stash;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4f5 */
/* loaded from: classes4.dex */
public final class C96254f5 {
    public Context A00;
    public Stash A01;
    public C96274f8 A02;
    public C5K5 A03;

    public static final List A00(C96254f5 c96254f5) {
        final C96274f8 c96274f8 = c96254f5.A02;
        C24750yX.A0G(c96274f8, 1);
        C96284f9 c96284f9 = new C96284f9(c96274f8);
        AbstractC50920Oh2 abstractC50920Oh2 = new AbstractC50920Oh2(c96274f8) { // from class: X.4fA
            public final List A00 = AbstractC16250gj.A1H(EnumC96304fB.A0f, EnumC96304fB.A0e, EnumC96304fB.A0g, EnumC96304fB.A0Z, EnumC96304fB.A0Y, EnumC96304fB.A0X, EnumC96304fB.A0d, EnumC96304fB.A0h, EnumC96304fB.A0a);

            @Override // p000X.AbstractC50920Oh2
            public QI2 A00(C96224f2 c96224f2) {
                return new Pb3(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
            }

            @Override // p000X.AbstractC50920Oh2
            public boolean A01(C52617PqO c52617PqO) {
                C24750yX.A0G(c52617PqO, 0);
                if (super.A00.A07) {
                    return this.A00.contains(c52617PqO.A01);
                }
                return false;
            }
        };
        C96314fC c96314fC = new C96314fC(c96274f8);
        C96324fE c96324fE = new C96324fE(c96274f8);
        C96334fF c96334fF = new C96334fF(c96274f8);
        C96354fH c96354fH = new C96354fH(c96274f8);
        AbstractC50920Oh2 abstractC50920Oh22 = new AbstractC50920Oh2(c96274f8) { // from class: X.4fK
            public final C0K4 A00 = AnonymousClass016.A00(C0RG.A00, C96394fL.A00);

            @Override // p000X.AbstractC50920Oh2
            public QI2 A00(C96224f2 c96224f2) {
                Paz paz = new Paz(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
                paz.A00 = AbstractC93734aB.A0X();
                paz.A01 = C273518x.A00(65750);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return paz;
            }

            @Override // p000X.AbstractC50920Oh2
            public boolean A01(C52617PqO c52617PqO) {
                C24750yX.A0G(c52617PqO, 0);
                return C18P.A1Z(this.A00) && c52617PqO.A01 == EnumC96304fB.A04;
            }
        };
        C96404fM c96404fM = new C96404fM(c96274f8);
        C96414fN c96414fN = new C96414fN(c96274f8);
        C96424fO c96424fO = new C96424fO(c96274f8);
        C7MX c7mx = new C7MX(c96274f8);
        List listSingletonList = Collections.singletonList(EnumC96304fB.A0n);
        C24750yX.A0C(listSingletonList);
        c7mx.A00 = listSingletonList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC16250gj.A1H(c96284f9, abstractC50920Oh2, c96314fC, c96324fE, c96334fF, c96354fH, abstractC50920Oh22, c96404fM, c96414fN, c96424fO, c7mx);
    }
}
