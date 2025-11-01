package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class IKV extends C1H4 {
    public String A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0D, zA1b ? 1 : 0, AbstractC165627oS.A0F());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I14 i14A08 = AbstractC42040JuP.A08(c41681s62, zA1b ? 1 : 0);
        String strA0Z = AbstractC10760Rg.A0Z(this.A00, ": ");
        if (strA0Z == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = strA0Z;
        i14A08.A04 = EnumC40022Iym.A08;
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V);
        String str = this.A01;
        if (str != null) {
            I14 i14A082 = AbstractC42040JuP.A08(c41681s62, zA1b ? 1 : 0);
            i14A082.A06 = str;
            AbstractC42040JuP.A0K(EnumC41571rt.A0B, i14A082, AbstractC42040JuP.A09(i14A082, EnumC40022Iym.A09));
            AbstractC42040JuP.A0C(callerContext, i14A082, c2h4A0V);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Q);
    }
}
