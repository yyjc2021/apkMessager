package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgP */
/* loaded from: classes6.dex */
public final class C24476BgP extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C35254Gon A02;
    public ImmutableList A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC93754aD.A0S(num, 100.0f, zA1b ? 1 : 0), 16.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0J, num, AbstractC26294Cb3.A00(c41681s6, migColorScheme), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C24065BZm c24065BZmA05 = C25415BwF.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c24065BZmA05.A2O(fbUserSession);
        c24065BZmA05.A01.A04 = AbstractC480029j.A09(c2h4A0V, this.A04, 2132019551);
        c24065BZmA05.A02.set(3);
        c24065BZmA05.A2Q(migColorScheme);
        ExF exF = new ExF();
        C23996BWv c23996BWv = new C23996BWv(exF, c41681s62, zA1b ? 1 : 0, zA1b ? 1 : 0);
        String[] strArr = {"colorScheme", "contextualProfileActionsListener", "fbUserSession", "items"};
        c23996BWv.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c23996BWv.A02 = bitSetA1D;
        c23996BWv.A01 = exF;
        c23996BWv.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        exF.A00 = fbUserSession;
        bitSetA1D.set(2);
        exF.A03 = this.A03;
        bitSetA1D.set(3);
        exF.A02 = this.A02;
        bitSetA1D.set(1);
        exF.A01 = migColorScheme;
        bitSetA1D.set(zA1b ? 1 : 0);
        AbstractC88894Cm.A02(bitSetA1D, strArr);
        c23996BWv.A0D();
        c24065BZmA05.A2P(c23996BWv.A01);
        return AbstractC165607oQ.A0Y(C24065BZm.A06(c24065BZmA05), c41681s6, c2h4A0V, c29xA01);
    }
}
