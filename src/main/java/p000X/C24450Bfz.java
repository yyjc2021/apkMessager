package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bfz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24450Bfz extends C1H4 {
    public int A00;
    public C29X A01;
    public List A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A02;
        int size = list.size();
        int i = this.A00;
        int i2 = (size / i) + (list.size() % i == 0 ? 0 : 1);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (int i3 = 0; i3 < i2; i3++) {
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            C29X c29xA00 = C61672qw.A00(C61672qw.A00(null, num, 100.0f, 0), C0RG.A0C, 0.0f, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            for (int i4 = 0; i4 < i; i4++) {
                Object objA0a = AbstractC12100Xa.A0a(list, (i * i3) + i4);
                c2h4A0V2.A00((C1GB) (objA0a == null ? C2H5.A0q(c2h4A0V2.A00, C61672qw.A00(null, num, 100.0f, 0)) : this.A03.invoke(objA0a)));
            }
            AbstractC22353AkE.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
