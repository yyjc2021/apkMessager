package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.BlD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24774BlD extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C27096Con A02;
    public E8B A03;
    public MigColorScheme A04;
    public Integer A05;
    public List A06;
    public List A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190114);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA03 = C2H6.A03(jA05, -1);
        int i = this.A00;
        C27096Con c27096Con = this.A02;
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA03);
        C2H6 c2h6A0f4 = AbstractC22352AkD.A0f(jA03);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s62);
        C120895ms.A04(c120895ms, this.A06, E1W.A00, new C29982E3x(this, jA05));
        return AbstractC22355AkG.A0K(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A00(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), i, z), c120895ms.A01, null, c27096Con, c2h6A0f, c2h6A0f2, c2h6A0f3, c2h6A0f4, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V);
    }
}
