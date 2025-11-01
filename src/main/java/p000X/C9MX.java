package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9MX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MX extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public JZA A03;
    public C4ZN A04;
    public C6BA A05;
    public InterfaceC21904AcO A06;
    public C6ER A07;
    public ImmutableList A08;
    public Boolean A09;
    public Function1 A0A;
    public Function2 A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C9JP c9jpA05 = C9Q1.A05(c479229a.A06);
        FbUserSession fbUserSession = this.A02;
        C9Q1 c9q1 = c9jpA05.A01;
        c9q1.A00 = fbUserSession;
        BitSet bitSet = c9jpA05.A02;
        bitSet.set(0);
        c9q1.A04 = this.A08;
        bitSet.set(2);
        c9q1.A05 = this.A0D;
        c9q1.A06 = this.A0E;
        bitSet.set(1);
        c9q1.A03 = this.A07;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C187128rE.A00(this, c479229a, 34));
        C9Q1 c9q12 = c9jpA05.A01;
        c9q12.A01 = c49332FjA0b;
        c9q12.A02 = this.A05;
        AbstractC88894Cm.A03(c9jpA05.A02, c9jpA05.A03);
        c9jpA05.A0D();
        C9Q1 c9q13 = c9jpA05.A01;
        C24750yX.A0C(c9q13);
        return new C2YA(c9q13, null, c03rArrA1R);
    }
}
