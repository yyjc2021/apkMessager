package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BoO */
/* loaded from: classes6.dex */
public final class C24971BoO extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("MagicModImageComponent");
    public Uri A00;
    public InterfaceC84623wX A01;
    public Float A02;
    public Float A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29674DwT(this, 16));
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A08 = AbstractC165607oQ.A0f(AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A0I));
        InterfaceC84623wX interfaceC84623wX = this.A01;
        if (interfaceC84623wX != null) {
            ((HTF) c53gA0E).A01 = interfaceC84623wX;
        }
        Float f = this.A03;
        if (f != null) {
            AbstractC165607oQ.A1J(c53gA0E, AbstractC165617oR.A00(AbstractC22358AkJ.A0E(c479229a.A06), f.floatValue()));
        }
        C41681s6 c41681s6 = c479229a.A06;
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(this.A00);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2Q(new C189468wC(c2jgA00, this, 3));
        c53eA06.A2T(A04);
        Number number = (Number) c2jgA00.A00();
        if (number != null) {
            c53eA06.A0V(number.floatValue());
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
