package p000X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bdm */
/* loaded from: classes6.dex */
public final class C24313Bdm extends C1H4 {
    public List A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A00;
        if (list.isEmpty()) {
            return null;
        }
        C03R c03r = (C03R) C2J4.A00(c479229a, new C43763Kkl(38, c479229a, this), new Object[0]);
        int iA04 = AbstractC22357AkI.A04(c03r);
        int iA042 = AbstractC22356AkH.A04(c03r);
        int size = list.size();
        if (size > 4) {
            size = 4;
        }
        int iCeil = (int) Math.ceil((size * 1.0f) / 2.0f);
        E7C e7c = (E7C) C2J4.A00(c479229a, C29662DwH.A00, new Object[0]);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C43763Kkl(39, c479229a, this), new Object[0]);
        int iA05 = AbstractC165637oT.A05(c479229a, 12.0d);
        C23187Ayf c23187Ayf = new C23187Ayf();
        c23187Ayf.A01 = iA05;
        c23187Ayf.A00 = size;
        c23187Ayf.A02 = iCeil;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(null, (iA04 * iCeil) + ((iCeil - 1) * 12) + 6, 0);
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A04(c120895ms, AbstractC12100Xa.A11(list.subList(0, size)), E3X.A00, new C44000Kov(drawable, this, size, iA042, iA04));
        return new C120995n2(c4fk, c23187Ayf, null, null, null, c29xA0J, null, new C02(c41681s6, c77983jn, e7c, 0, iCeil, z), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
