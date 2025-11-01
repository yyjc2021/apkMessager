package p000X;

import android.text.TextWatcher;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bm5 */
/* loaded from: classes6.dex */
public final class C24828Bm5 extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public TextWatcher A04;
    public C57162hE A05;
    public C29X A06;
    public EnumC25925CJx A07;
    public MigColorScheme A08;
    public CharSequence A09;
    public CharSequence A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C24073BZu c24073BZuA06 = C24073BZu.A06(AbstractC165637oT.A0G(c41681s6.A0C), c41681s6);
        c24073BZuA06.A2X(this.A08);
        c24073BZuA06.A2Z(this.A0A);
        c24073BZuA06.A2Y(this.A09);
        boolean z = this.A0B;
        C25502Bxe c25502Bxe = c24073BZuA06.A01;
        c25502Bxe.A0P = z;
        c24073BZuA06.A2R(this.A03);
        c24073BZuA06.A2Q(this.A02);
        c24073BZuA06.A2b(this.A0C);
        c24073BZuA06.A2P(this.A01);
        c25502Bxe.A02 = this.A00;
        c25502Bxe.A01 = 0;
        c24073BZuA06.A2W(this.A07);
        c25502Bxe.A0G = null;
        List listA07 = C24750yX.A07(this.A04);
        C25502Bxe c25502Bxe2 = c24073BZuA06.A01;
        if (c25502Bxe2.A0O.isEmpty()) {
            c25502Bxe2.A0O = listA07;
        } else {
            c25502Bxe2.A0O.addAll(listA07);
        }
        C25502Bxe c25502Bxe3 = c24073BZuA06.A01;
        c25502Bxe3.A0K = null;
        c25502Bxe3.A0I = null;
        c24073BZuA06.A2V(null);
        c25502Bxe3.A09 = null;
        c25502Bxe3.A0A = null;
        c25502Bxe3.A07 = null;
        c25502Bxe3.A0B = null;
        c25502Bxe3.A08 = null;
        AbstractC49322Fi.A00(c24073BZuA06, this.A06);
        c24073BZuA06.A1m(this.A05);
        C25502Bxe c25502BxeA2N = c24073BZuA06.A2N();
        C24750yX.A0C(c25502BxeA2N);
        return c25502BxeA2N;
    }
}
