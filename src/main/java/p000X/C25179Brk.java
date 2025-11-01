package p000X;

import android.graphics.drawable.Drawable;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brk */
/* loaded from: classes6.dex */
public final class C25179Brk extends C1H4 {
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public Drawable A00;
    public C1GB A01;
    public C27506CwL A02;
    public C27176Cq7 A03;
    public String A04;
    public List A05;
    public List A06;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        A08 = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        A07 = enumC45451zD2.A00();
        A0A = enumC45451zD2.A00();
        A09 = enumC45451zD.A00();
    }

    public static final C2GI A05(InterfaceC881248q interfaceC881248q, List list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C2GK c2gkA05 = C2GI.A05(interfaceC881248q.AgU());
        c2gkA05.A2O(AbstractC22353AkE.A02());
        c2gkA05.A1t(AnonymousClass277.START, i);
        c2gkA05.A1t(AnonymousClass277.END, i2);
        c2gkA05.A2Q(list);
        c2gkA05.A0D();
        return c2gkA05.A01;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA03 = this.A00;
        if (drawableA03 == null) {
            drawableA03 = AbstractC50172Iv.A03(0.0f, -1, 520093696);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C25445Bwj c25445Bwj = new C25445Bwj();
        BY3 by3 = new BY3(c25445Bwj, c41681s6, 0, 0);
        by3.A03 = new String[]{"content"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        by3.A02 = bitSetA1D;
        by3.A01 = c25445Bwj;
        by3.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25445Bwj.A01 = AbstractC165627oS.A0U(this.A01);
        by3.A02.set(0);
        C25445Bwj c25445Bwj2 = by3.A01;
        c25445Bwj2.A00 = drawableA03;
        c25445Bwj2.A04 = this.A02;
        c25445Bwj2.A06 = this.A04;
        c25445Bwj2.A05 = this.A03;
        C2GI c2giA05 = A05(c479229a, this.A05, A08, A07);
        if (c2giA05 != null) {
            by3.A01.A02 = c2giA05.makeShallowCopy();
        }
        C2GI c2giA052 = A05(c479229a, this.A06, A0A, A09);
        if (c2giA052 != null) {
            by3.A01.A03 = c2giA052.makeShallowCopy();
        }
        AbstractC88894Cm.A01(by3.A02, by3.A03);
        by3.A0D();
        C25445Bwj c25445Bwj3 = by3.A01;
        C24750yX.A0C(c25445Bwj3);
        return c25445Bwj3;
    }
}
