package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class ILR extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0A, zA1b ? 1 : 0, AbstractC165627oS.A0F());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I14 i14A08 = AbstractC42040JuP.A08(c41681s62, zA1b ? 1 : 0);
        i14A08.A06 = AbstractC93744aC.A0v("%6s: ", Arrays.copyOf(new Object[]{AbstractC47133Mct.A00(this.A00)}, 1));
        i14A08.A04 = EnumC40022Iym.A0Q;
        i14A08.AUx(0.0f);
        AbstractC42040JuP.A0K(EnumC41571rt.A20, i14A08, C41921Jrm.A00());
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V);
        I14 i14A082 = AbstractC42040JuP.A08(c41681s62, zA1b ? 1 : 0);
        String str = this.A02;
        if (str == null) {
            ((AbstractC42040JuP) i14A082).A00 = true;
        }
        i14A082.A06 = str;
        i14A082.A04 = EnumC40022Iym.A08;
        AbstractC42040JuP.A0C(callerContext, i14A082, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Q);
    }
}
