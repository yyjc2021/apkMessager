package p000X;

import android.text.InputFilter;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BhH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24530BhH extends C1H4 {
    public int A00;
    public EnumC25946CKs A01;
    public MigColorScheme A02;
    public String A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29426DsR.A00);
        C2JI.A00(c479229a, C22472AmC.A09(c479229a, this, c2jgA00, 14), new Object[]{this.A03, Integer.valueOf(this.A00)});
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C57162hE c57162hE = (C57162hE) c2jgA00.A00();
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c2h4A0V.A00);
        c24072BZtA05.A2S(this.A02);
        c24072BZtA05.A01.A0M = this.A03;
        C24072BZt.A08(c24072BZtA05, C22690Apq.A01(this, 1));
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal == 1) {
            i = 2132029531;
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            i = 2132029532;
        }
        C24072BZt.A07(c24072BZtA05, c2h4A0V, i);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0U = false;
        int i2 = this.A00;
        c25503Bxf.A05 = i2;
        List listA07 = i2 >= 0 ? C24750yX.A07(new InputFilter.LengthFilter(i2)) : C17700kr.A00;
        C25503Bxf c25503Bxf2 = c24072BZtA05.A01;
        if (c25503Bxf2.A0P.isEmpty()) {
            c25503Bxf2.A0P = listA07;
        } else {
            c25503Bxf2.A0P.addAll(listA07);
        }
        c24072BZtA05.A1m(c57162hE);
        c24072BZtA05.A01.A0I = EnumC25925CJx.A02;
        return AbstractC165607oQ.A0Y(C24072BZt.A06(c24072BZtA05), c41681s6, c2h4A0V, c29xA0K);
    }
}
