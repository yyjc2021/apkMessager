package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.58P */
/* loaded from: classes4.dex */
public final class C58P implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C58Q c58q = (C58Q) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c58q, 2);
        C24045BYs c24045BYsA06 = C25499Bxb.A06(c41681s6);
        C25499Bxb c25499Bxb = c24045BYsA06.A01;
        c25499Bxb.A01 = fbUserSession;
        BitSet bitSet = c24045BYsA06.A02;
        bitSet.set(zA0Q ? 1 : 0);
        c25499Bxb.A06 = c58q.A02;
        bitSet.set(3);
        String strA0P = c41681s6.A0P(2132030620);
        C25499Bxb c25499Bxb2 = c24045BYsA06.A01;
        c25499Bxb2.A05 = strA0P;
        BitSet bitSet2 = c24045BYsA06.A02;
        bitSet2.set(2);
        c25499Bxb2.A04 = c58q.A01;
        bitSet2.set(0);
        c25499Bxb2.A03 = c58q.A00;
        bitSet2.set(4);
        c24045BYsA06.A0T();
        c24045BYsA06.A0u(EnumC45451zD.A03.A00());
        c24045BYsA06.A0r(EnumC45451zD.A04.A00());
        C25499Bxb c25499BxbA2N = c24045BYsA06.A2N();
        C24750yX.A0C(c25499BxbA2N);
        return c25499BxbA2N;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C58Q.class;
    }
}
