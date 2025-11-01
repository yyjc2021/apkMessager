package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ew8 */
/* loaded from: classes7.dex */
public final class C31942Ew8 extends C1H4 {
    public C273418w A00;
    public UBW A01;
    public MigColorScheme A02;
    public ImmutableList A03;
    public Integer A04;
    public Function1 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(101069);
        DBB dbbA00 = ((C27464CvY) C273418w.A0D(this.A00)).A00(c479229a.A06, this.A02);
        boolean z = this.A07;
        if (z && this.A04 != null) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c273418wA00);
            String strA08 = AbstractC480029j.A08(c479229a, 0);
            c0m4A0I.get();
            dbbA00.A0H(C35598Guz.A00, strA08, "");
        }
        C0M4 c0m4 = c273418wA00.A00;
        FuH fuH = (FuH) c0m4.get();
        String strA082 = AbstractC480029j.A08(c479229a, 2132026116);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A03(null, dbbA00, ubw, "", strA082, 0L, !this.A07, this.A06);
        Context context = fuH.A00;
        dbbA00.A0L(AbstractC165627oS.A14(context, AbstractC22360AkL.A0q(context), 2132026107));
        if (this.A06 && !z) {
            c0m4.get();
            dbbA00.A0D(2132026112);
            C27808D5i c27808D5i = new C27808D5i();
            C35431Grv.A00(c27808D5i, this, 1);
            c27808D5i.A01 = this.A04;
            Iterator<E> it = this.A03.iterator();
            while (it.hasNext()) {
                C03R c03r = (C03R) it.next();
                c27808D5i.A06((String) c03r.first, Integer.valueOf(AnonymousClass001.A01(c03r.second)));
            }
            DBB.A04(c27808D5i, dbbA00);
        }
        return dbbA00.A0A();
    }
}
