package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25245Bsy extends LithoView implements EC1 {
    public C273418w A00;
    public AB2 A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005a  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        C26u c26uA01;
        C22817AsB c22817AsB = (C22817AsB) interfaceC21880Abz;
        C24750yX.A0G(c22817AsB, 0);
        C41681s6 c41681s6 = ((LithoView) this).A0A;
        Resources resources = getResources();
        String string = resources.getString(2132032096);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C22822AsG c22822AsG = new C22822AsG(c41681s6, new C22821AsF());
        C22821AsF c22821AsF = c22822AsG.A01;
        c22821AsF.A00 = fbUserSessionA02;
        BitSet bitSet = c22822AsG.A02;
        bitSet.set(0);
        boolean z3 = c22817AsB.A03;
        c22821AsF.A05 = z3;
        bitSet.set(3);
        boolean z4 = c22817AsB.A05;
        c22821AsF.A07 = z4;
        bitSet.set(5);
        boolean z5 = c22817AsB.A01;
        c22821AsF.A03 = z5;
        bitSet.set(1);
        boolean z6 = c22817AsB.A02;
        c22821AsF.A04 = z6;
        bitSet.set(2);
        boolean z7 = c22817AsB.A04;
        if (z7) {
            z = z4 ? false : true;
        }
        c22821AsF.A06 = z;
        bitSet.set(4);
        if (resources.getConfiguration().orientation == 2) {
            z2 = z6;
        }
        c22821AsF.A02 = z2;
        AbstractC165617oR.A19(this.A00, fbUserSessionA02, 0);
        c22821AsF.A09 = C18N.A1X(C1CO.A08(), 36323354466209966L);
        AB2 ab2 = this.A01;
        c22821AsF.A01 = ab2.get();
        bitSet.set(6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c22822AsG.A1L(enumC45451zD.sizeRes);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c22822AsG.A1y(anonymousClass277, c22817AsB.A00);
        c22822AsG.A21(anonymousClass277, (z3 ? EnumC45451zD.A04 : EnumC45451zD.A07).sizeRes);
        AbstractC165627oS.A1F(c22822AsG, bitSet, c22822AsG.A03, 7);
        C22821AsF c22821AsF2 = c22822AsG.A01;
        BZC bzcA05 = null;
        if (!z7 || z4) {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A1z(anonymousClass277, enumC45451zD.sizeRes);
            if (z3 && !z6) {
                bzcA05 = C25466Bx4.A05(c41681s6);
                bzcA05.A2P(fbUserSessionA02);
                bzcA05.A1z(anonymousClass277, EnumC45451zD.A05.sizeRes);
                bzcA05.A2Q(string);
            }
            c26uA01.A2O(bzcA05);
            c26uA01.A2P(c22821AsF2);
        } else {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C22822AsG c22822AsG2 = new C22822AsG(c41681s6, new C22821AsF());
            C22821AsF c22821AsF3 = c22822AsG2.A01;
            c22821AsF3.A00 = fbUserSessionA02;
            BitSet bitSet2 = c22822AsG2.A02;
            bitSet2.set(0);
            c22821AsF3.A05 = z3;
            bitSet2.set(3);
            c22821AsF3.A07 = false;
            bitSet2.set(5);
            c22821AsF3.A03 = z5;
            bitSet2.set(1);
            c22821AsF3.A04 = z6;
            bitSet2.set(2);
            c22821AsF3.A06 = true;
            bitSet2.set(4);
            c22821AsF3.A08 = true;
            c22821AsF3.A09 = true;
            c22821AsF3.A01 = ab2.get();
            bitSet2.set(6);
            AbstractC165627oS.A1F(c22822AsG2, bitSet2, c22822AsG2.A03, 7);
            C22821AsF c22821AsF4 = c22822AsG2.A01;
            C29Y c29y = C29X.A02;
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            long jA05 = C18O.A05(enumC45451zD2);
            Integer num = C0RG.A0H;
            C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
            Integer num2 = C0RG.A01;
            C29X c29xA002 = C61672qw.A00(c29xA00, num2, 1.0f, 1);
            Integer num3 = C0RG.A0C;
            C29X c29xA003 = C61672qw.A00(c29xA002, num3, 1.0f, 1);
            Integer num4 = C0RG.A0N;
            anonymousClass273A01.A2P(new C22823AsH(c22821AsF4, C61672qw.A00(c29xA003, num4, 50.0f, 1)));
            C80113nm c80113nmA02 = AbstractC79973nY.A02(C8J1.A01(this));
            C24750yX.A0G(c80113nmA02, 2);
            C24913BnS c24913BnS = new C24913BnS();
            c24913BnS.A00 = fbUserSessionA02;
            c24913BnS.A01 = c80113nmA02;
            c24913BnS.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22355AkG.A1D(c26uA01, new C22823AsH(c24913BnS, C61672qw.A00(AbstractC165647oU.A0Q(AbstractC22362AkN.A0c(null, enumC45451zD2, num, 0), num2, num3, 1.0f, 1), num4, 50.0f, 1)), anonymousClass273A01);
        }
        A10(c26uA01.A00);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1093789320);
        super.onAttachedToWindow();
        this.A01.get().A0Z(this);
        C0DX.A0C(1126008092, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1576444942);
        super.onDetachedFromWindow();
        A0y();
        this.A01.get().A0X();
        C0DX.A0C(-432828988, iA06);
    }
}
