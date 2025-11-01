package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N29 {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public NH0 A02;

    public static final N29 A00(C45U c45u) {
        N29 n29 = new N29();
        n29.A01 = c45u.BBz();
        Context contextA00 = AbstractC272018e.A00();
        n29.A00 = ECG.A0F(147459);
        n29.A02 = ((C47838Mp9) ECF.A0U(contextA00, 132801).get()).A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n29;
    }

    public void A01() {
        C48215Mw4 c48215Mw4 = this.A02.A09;
        AbstractC36437HSs.A1Q(this.A01);
        if (c48215Mw4 == null || !c48215Mw4.A0z) {
            return;
        }
        this.A00.get();
    }

    public boolean A02() {
        C48215Mw4 c48215Mw4 = this.A02.A09;
        if (c48215Mw4 == null || c48215Mw4.A0C == null) {
            return false;
        }
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36311964215939220L);
    }
}
