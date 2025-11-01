package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25244Bsx extends LithoView implements EC0 {
    public C273418w A00;
    public C0K4 A01;
    public C0K4 A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C25466Bx4 c25466Bx4A2N;
        Bu8 bu8;
        BW0 bw0 = (BW0) interfaceC21880Abz;
        C24750yX.A0G(bw0, 0);
        C41681s6 c41681s6 = ((LithoView) this).A0A;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0N();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A01);
        if (bw0.A03) {
            BZC bzcA05 = C25466Bx4.A05(c41681s6);
            bzcA05.A2P(fbUserSessionA0C);
            bzcA05.A2Q(getResources().getString(bw0.A00.tabTitle));
            bzcA05.A1q(AnonymousClass277.BOTTOM);
            c25466Bx4A2N = bzcA05.A2N();
        } else {
            c25466Bx4A2N = null;
        }
        c26uA01.A2P(c25466Bx4A2N);
        String str = bw0.A01;
        if (str != null) {
            FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(this.A01);
            Bu8 bu82 = new Bu8();
            C24020BXt c24020BXt = new C24020BXt(bu82, c41681s6, 0, 0);
            c24020BXt.A03 = new String[]{"colorScheme", "fbUserSession", "hasHeader", "username"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c24020BXt.A02 = bitSetA1D;
            c24020BXt.A01 = bu82;
            c24020BXt.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bu82.A00 = fbUserSessionA0C2;
            bitSetA1D.set(1);
            bu82.A02 = str;
            bitSetA1D.set(3);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A00);
            Bu8 bu83 = c24020BXt.A01;
            bu83.A01 = migColorSchemeA0o;
            BitSet bitSet = c24020BXt.A02;
            bitSet.set(0);
            bu83.A03 = bw0.A03;
            bitSet.set(2);
            c24020BXt.A1q(AnonymousClass277.BOTTOM);
            AbstractC88894Cm.A05(c24020BXt.A02, c24020BXt.A03, 4);
            c24020BXt.A0D();
            bu8 = c24020BXt.A01;
            C24750yX.A0C(bu8);
        } else {
            bu8 = null;
        }
        c26uA01.A2P(bu8);
        FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(this.A01);
        C5X c5x = (C5X) this.A02.getValue();
        EnumC25967CLn enumC25967CLn = bw0.A00;
        List list = bw0.A02;
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC22362AkN.A0L(null, 12.0d, 0);
        AbstractC22363AkO.A1U(fbUserSessionA0C3, enumC25967CLn, list, c5x);
        C24543BhU c24543BhU = new C24543BhU();
        c24543BhU.A00 = fbUserSessionA0C3;
        c24543BhU.A03 = enumC25967CLn;
        c24543BhU.A04 = list;
        c24543BhU.A02 = c5x;
        c24543BhU.A01 = c29xA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c24543BhU);
        FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(this.A01);
        EnumC25967CLn enumC25967CLn2 = bw0.A00;
        C5X c5x2 = (C5X) this.A02.getValue();
        String str2 = enumC25967CLn2.contentCategory;
        C18Q.A0W(fbUserSessionA0C4, str2, c5x2);
        C24273Bd8 c24273Bd8 = new C24273Bd8();
        c24273Bd8.A00 = fbUserSessionA0C4;
        c24273Bd8.A02 = str2;
        c24273Bd8.A01 = c5x2;
        A10(AbstractC165617oR.A0G(c26uA01, c24273Bd8));
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-21379402);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A02);
        C0DX.A0C(-1883474573, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1875662294);
        C8r3.A0R(this.A02);
        super.onDetachedFromWindow();
        C0DX.A0C(1383775222, iA06);
    }
}
