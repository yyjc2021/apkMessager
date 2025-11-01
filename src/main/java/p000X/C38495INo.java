package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.INo */
/* loaded from: classes8.dex */
public final class C38495INo extends C1H4 {
    public NG9 A00;
    public C1H4 A01;
    public Integer A02;
    public String A03;
    public String A04;
    public List A05;
    public Map A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A05.isEmpty()) {
            NHD.A02(this.A00.A0N, "MultiEntriesDropdown should never be created for an empty list of entries");
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
        Integer num = C0RG.A01;
        return AbstractC22355AkG.A0K(new C38515IOi(ng9, AbstractC22361AkM.A0P(C61692qy.A01(AbstractC22362AkN.A0T(c29xA0P, AbstractC165607oQ.A0q(num, 1.0f, 1), 1), num, "android.widget.Spinner", 0), new C43772Kku(39, this, c2h4A0V)), new HTR(3, c2h4A0V, this)), c41681s6, c2h4A0V);
    }
}
