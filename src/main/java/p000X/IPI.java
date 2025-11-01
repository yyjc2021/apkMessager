package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IPI extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("DynamicDescriptorCTAButtonSpec");
    public FbUserSession A00;
    public MG2 A01;
    public Map A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA03;
        C24750yX.A0G(c479229a, 0);
        Map map = this.A02;
        MG2 mg2 = this.A01;
        if (map.containsKey(mg2)) {
            Object obj = map.get(mg2);
            C24750yX.A0F(obj);
            iA03 = ((NFz) obj).A03();
        } else {
            iA03 = 2132021883;
        }
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(412873616736935L));
        C41681s6 c41681s6 = c479229a.A06;
        I12 i12 = new I12(c41681s6);
        I0R i0r = new I0R(c41681s6);
        i0r.A0q(iA03);
        i0r.A0A = this.A03;
        AbstractC42040JuP.A0H(i0r, new C29978E3t(11, c479229a, this));
        ((I1C) i0r).A03 = EnumC39945IxS.A02;
        i12.A0q(i0r);
        C1GB c1gbA0T = i12.A0T(A04);
        if (c1gbA0T == null) {
            return null;
        }
        return AbstractC22352AkD.A0V(c1gbA0T, null, c03rArrA1b);
    }
}
