package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bli, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24805Bli extends C1H4 {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public C29X A02;
    public C28066DKl A03;
    public C27222Cqr A04;
    public S2B A05;
    public S2B A06;
    public MigColorScheme A07;
    public ImmutableList A08;
    public String A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gb;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A07;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61692qy.A01(AbstractC165647oU.A0Q(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2), C0RG.A01, num, 100.0f, zA1b ? 1 : 0), C0RG.A08, "landing_page_root_component", 2).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String str = this.A09;
        S2B s2b = this.A05;
        if (this.A0A) {
            BX8 bx8A05 = C25390Bvq.A05(c2h4A0V.A00);
            C25390Bvq c25390Bvq = bx8A05.A01;
            c25390Bvq.A00 = fbUserSession;
            BitSet bitSet = bx8A05.A02;
            bitSet.set(3);
            c25390Bvq.A04 = true;
            bitSet.set(4);
            c25390Bvq.A03 = str;
            bitSet.set(2);
            c25390Bvq.A01 = s2b;
            bitSet.set(zA1b ? 1 : 0);
            c25390Bvq.A02 = migColorScheme;
            bitSet.set(1);
            AbstractC88894Cm.A04(bitSet, bx8A05.A03);
            bx8A05.A0D();
            c1gb = bx8A05.A01;
        } else {
            c1gb = null;
        }
        c2h4A0V.A00(c1gb);
        ImmutableList immutableList = this.A08;
        C27222Cqr c27222Cqr = this.A04;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        AbstractC22352AkD.A1I(c41681s62);
        C25601BzF c25601BzF = new C25601BzF();
        c25601BzF.A00 = fbUserSession;
        c25601BzF.A03 = immutableList;
        c25601BzF.A01 = c27222Cqr;
        c25601BzF.A02 = migColorScheme;
        AbstractC22358AkJ.A1K(c25601BzF, c2SdA05, zA1b ? 1 : 0);
        c2SdA05.A2R(abstractC89334Eq);
        c2h4A0V.A00(c2SdA05.A2N());
        C28066DKl c28066DKl = this.A03;
        S2B s2b2 = this.A06;
        C25360BvM c25360BvM = new C25360BvM();
        BX4 bx4 = new BX4(c25360BvM, c41681s62, zA1b ? 1 : 0, zA1b ? 1 : 0);
        String[] strArr = {"colorScheme", "ctaButtonClickListener", "fbUserSession", "platformLandingPageCTARow"};
        bx4.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bx4.A02 = bitSetA1D;
        bx4.A01 = c25360BvM;
        bx4.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25360BvM.A00 = fbUserSession;
        bitSetA1D.set(2);
        c25360BvM.A01 = c28066DKl;
        bitSetA1D.set(3);
        c25360BvM.A02 = s2b2;
        bitSetA1D.set(1);
        c25360BvM.A03 = migColorScheme;
        AbstractC93744aC.A1G(bx4, bitSetA1D, strArr, zA1b ? 1 : 0, 4);
        C25360BvM c25360BvM2 = bx4.A01;
        C24750yX.A0C(c25360BvM2);
        return AbstractC165607oQ.A0Y(c25360BvM2, c41681s6, c2h4A0V, c29xA00);
    }
}
