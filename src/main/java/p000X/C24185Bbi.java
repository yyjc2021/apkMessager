package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bbi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24185Bbi extends C1H4 {
    public int A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List<CTo> list = this.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (CTo cTo : list) {
            C78993ln c78993lnA05 = C78983lm.A05(c479229a.A06);
            c78993lnA05.A2Q(8.0f);
            AbstractC165617oR.A1H(c78993lnA05, EnumC45451zD.A07);
            int i = cTo.A01;
            int i2 = this.A00;
            MigColorScheme migColorScheme = this.A01;
            c78993lnA05.A2R(i == i2 ? migColorScheme.B7L() : migColorScheme.BCP());
            arrayListA1R.add(c78993lnA05.A2O());
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC22361AkM.A0Q(C0RG.A07, 0, AbstractC22359AkK.A07()), C0RG.A00, C28u.CENTER);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator it = arrayListA1R.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0S);
    }
}
