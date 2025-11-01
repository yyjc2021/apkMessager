package p000X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IMn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38468IMn extends C1H4 {
    public int A00;
    public Fragment A01;
    public EnumC39780Iun A02;
    public AnonymousClass473 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        JGO jgo = (JGO) C2J4.A00(c479229a, C43522Kgp.A00, AbstractC22352AkD.A1b(c479229a));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43991Kom.A01(this, 27));
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165637oT.A0P(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A00, 0), AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A13), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AnonymousClass473 anonymousClass473 = this.A03;
        int i = this.A00;
        Fragment fragment = this.A01;
        if (fragment != null) {
            return AbstractC165607oQ.A0Y(new C25054Bpj(fragment, jgo, this.A02, anonymousClass473, function1A01, i, true), c41681s6, c2h4A0V, c29xA0J);
        }
        throw AnonymousClass001.A0O();
    }
}
