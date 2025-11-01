package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.9MV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MV extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C6BA A05;
    public C6ER A06;
    public C5WZ A07;
    public InterfaceC21908AcS A08;
    public InterfaceC22151Agb A09;
    public JX1 A0A;
    public InterfaceC147926v3 A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequence;
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArr = {C18N.A17(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C9JP c9jpA05 = C9Q1.A05(c479229a.A06);
        FbUserSession fbUserSession = this.A04;
        C9Q1 c9q1 = c9jpA05.A01;
        c9q1.A00 = fbUserSession;
        BitSet bitSet = c9jpA05.A02;
        bitSet.set(0);
        C5WZ c5wz = this.A07;
        c9q1.A04 = c5wz.A01;
        bitSet.set(2);
        C186288pk c186288pk = (C186288pk) c5wz.B09(C1298569k.A00);
        boolean z = c186288pk == null || (charSequence = (CharSequence) c186288pk.A00) == null || charSequence.length() == 0;
        C9Q1 c9q12 = c9jpA05.A01;
        c9q12.A05 = !z;
        c9q12.A06 = c5wz.A0F;
        c9jpA05.A02.set(1);
        c9q12.A03 = this.A06;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C187128rE.A00(this, c479229a, 31));
        C9Q1 c9q13 = c9jpA05.A01;
        c9q13.A01 = c49332FjA0b;
        c9q13.A02 = this.A05;
        AbstractC88894Cm.A03(c9jpA05.A02, c9jpA05.A03);
        c9jpA05.A0D();
        C9Q1 c9q14 = c9jpA05.A01;
        C24750yX.A0C(c9q14);
        return new C2YA(c9q14, null, c03rArr);
    }
}
