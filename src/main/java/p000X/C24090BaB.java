package p000X;

import android.graphics.Color;

/* renamed from: X.BaB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24090BaB extends C1H4 {
    public int A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iAlpha = Color.alpha(this.A00);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C23878BPf c23878BPf = new C23878BPf(c03gA0x, 2);
        long jA0E = AbstractC165627oS.A0E();
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC120875mq.A00(AbstractC165647oU.A0P(null, C0RG.A00, 0, jA0E), iAlpha / 255.0f), C0RG.A0Y, new ECa(c03gA0x, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24089BaA c24089BaA = new C24089BaA();
        c24089BaA.A00 = c23878BPf;
        return AbstractC22358AkJ.A0S(c24089BaA, c41681s6, c2h4A0V, c29xA0Y);
    }
}
