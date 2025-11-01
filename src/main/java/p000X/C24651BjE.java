package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BjE */
/* loaded from: classes6.dex */
public final class C24651BjE extends C1H4 {
    public EnumC81693qi A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public List A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29556DuZ.A00);
        C2JI.A00(c479229a, new C22688Apo(0, c2jgA00, this), new Object[]{this.A04});
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22446Alm(this, 43));
        Function2 function2A022 = AbstractC76923hg.A02(c479229a, new C22446Alm(this, 42));
        long jA05 = C18O.A05(EnumC45451zD.A04);
        long jA052 = C18O.A05(EnumC45451zD.A07);
        C23173AyP c23173AyP = new C23173AyP(this);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC22357AkI.A0A());
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA05);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA052);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16250gj.A1J((Collection) c2jgA00.A00()), C22663ApP.A01(c2jgA00, 48), new E49(18, c2jgA00, function2A02, this, function2A022));
        return new C120995n2(c23173AyP, null, null, null, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, c2h6A0f, c2h6A0f2, null, null, null, false, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
