package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INT extends C1H4 {
    public int A00;
    public int A01;
    public Drawable A02;
    public C29X A03;
    public String A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        Drawable drawable = this.A02;
        if (drawable == null) {
            drawable = null;
        }
        c53gA0E.A07(drawable);
        C53F c53fA01 = HTG.A01(InterfaceC84623wX.A01, c53gA0E);
        C41681s6 c41681s6 = c479229a.A06;
        IV6 iv6 = new IV6();
        C38313IGo c38313IGo = new C38313IGo(iv6, c41681s6, 0, 0);
        c38313IGo.A03 = new String[]{"fadeTransitionMs", "photoTransitionMs"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38313IGo.A02 = bitSetA1D;
        c38313IGo.A00 = iv6;
        c38313IGo.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iv6.A00 = this.A00;
        bitSetA1D.set(0);
        iv6.A01 = this.A01;
        bitSetA1D.set(1);
        iv6.A05 = this.A06;
        List list = this.A05;
        if (list != null) {
            if (iv6.A04.isEmpty()) {
                iv6.A04 = list;
            } else {
                iv6.A04.addAll(list);
            }
        }
        CallerContext callerContextA0B = CallerContext.A0B(this.A04);
        IV6 iv62 = c38313IGo.A00;
        iv62.A03 = callerContextA0B;
        iv62.A02 = c53fA01;
        AbstractC49322Fi.A00(c38313IGo, this.A03);
        AbstractC88894Cm.A05(c38313IGo.A02, c38313IGo.A03, 2);
        c38313IGo.A0D();
        IV6 iv63 = c38313IGo.A00;
        C24750yX.A0C(iv63);
        return iv63;
    }
}
