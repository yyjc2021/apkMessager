package p000X;

import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILe */
/* loaded from: classes8.dex */
public final class C38433ILe extends C1H4 {
    public C89744Gn A00;
    public Integer A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Integer num = C0RG.A0Y;
        String strA08 = AbstractC480029j.A08(c479229a, 2132022357);
        Integer num2 = C0RG.A00;
        JWT jwt = new JWT(strA08, null, num2);
        JW1 jw1 = new JW1(AbstractC480029j.A08(c479229a, 2132022356), null);
        boolean z = this.A02;
        if (z) {
            num2 = C0RG.A0N;
        }
        Integer num3 = this.A01;
        String strA082 = AbstractC480029j.A08(c479229a, num3 != null ? num3.intValue() : 2132022359);
        C22611AoV c22611AoV = new C22611AoV(this, 0);
        J31 j31 = new J31();
        j31.A00 = strA082;
        j31.A01 = c22611AoV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1Y;
        EnumC41571rt enumC41571rt2 = z ? null : EnumC41571rt.A0J;
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A04;
        Integer numValueOf = Integer.valueOf(C01892.facebook_null_states_null_state_clapper_play_132__dark);
        J5W j5w = new J5W();
        j5w.A01 = enumC41571rt2;
        j5w.A03 = enumC41571rt;
        j5w.A02 = enumC41571rt;
        j5w.A00 = enumC39945IxS;
        j5w.A04 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1N(num, 1, num2);
        INK ink = new INK();
        ink.A05 = num;
        ink.A03 = jwt;
        ink.A02 = jw1;
        ink.A06 = true;
        ink.A04 = num2;
        ink.A00 = j31;
        ink.A01 = j5w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ink;
    }
}
