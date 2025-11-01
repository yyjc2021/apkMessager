package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Cx */
/* loaded from: classes4.dex */
public final class C109805Cx implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109815Cy c109815Cy = (C109815Cy) e7d;
        C18Q.A0W(c41681s6, c109815Cy, c79793nF);
        C32011ExX c32011ExX = new C32011ExX();
        C7K6 c7k6 = new C7K6(c32011ExX, c41681s6, 0, 0);
        c7k6.A03 = new String[]{"model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7k6.A02 = bitSetA1D;
        c7k6.A01 = c32011ExX;
        c7k6.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32011ExX.A00 = ((AbstractC88894Cm) c7k6).A02.A01(c79793nF.A00);
        c7k6.A01.A01 = c109815Cy;
        BitSet bitSet = c7k6.A02;
        bitSet.set(0);
        AbstractC88894Cm.A01(bitSet, c7k6.A03);
        c7k6.A0D();
        C32011ExX c32011ExX2 = c7k6.A01;
        C24750yX.A0C(c32011ExX2);
        return c32011ExX2;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109815Cy.class;
    }
}
