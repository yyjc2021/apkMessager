package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BeN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24350BeN extends C1H4 {
    public int A00;
    public MigColorScheme A01;
    public E8T A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, C29677DwW.A00(this, c479229a, 10), new Object[]{this.A03});
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C120725mb c120725mb = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!list.isEmpty()) {
            int i = this.A00;
            EnumC120715ma enumC120715ma = EnumC120715ma.A02;
            c120725mb = new C120725mb(AbstractC22352AkD.A0Q(), AbstractC165637oT.A0P(null, num, 0), EnumC44251wz.A04, null, migColorScheme, enumC120715ma, this.A02, list, i, true, false, false);
        }
        return AbstractC165617oR.A0J(c120725mb, c41681s6, c2h4A0V, c29xA0d);
    }
}
