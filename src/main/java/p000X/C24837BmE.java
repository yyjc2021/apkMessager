package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24837BmE extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public EnumC25946CKs A02;
    public MigColorScheme A03;
    public String A04;
    public List A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA01 = C61692qy.A01(c29xA0S, num, AbstractC22357AkI.A0M(migColorScheme), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC25946CKs enumC25946CKs = this.A02;
        boolean z = this.A0B;
        Function0 function0 = this.A06;
        Function0 function02 = this.A07;
        AbstractC22361AkM.A0y(2, enumC25946CKs, function0, function02);
        C24531BhI c24531BhI = new C24531BhI();
        c24531BhI.A01 = migColorScheme;
        c24531BhI.A00 = enumC25946CKs;
        c24531BhI.A04 = z;
        c24531BhI.A02 = function0;
        c24531BhI.A03 = function02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c24531BhI, c2h4A0V);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6A0M);
        c22826AsKA05.A2S(true);
        c22826AsKA05.A01.A06 = true;
        C29X c29xA0M = AbstractC22363AkO.A0M(null, EnumC45451zD.A05, zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        MigColorScheme migColorScheme2 = this.A03;
        EnumC25946CKs enumC25946CKs2 = this.A02;
        String str = this.A04;
        int i = this.A00;
        Function1 function1 = this.A08;
        AbstractC22360AkL.A0x(1, 2, migColorScheme2, enumC25946CKs2, str);
        C24750yX.A0G(function1, 5);
        C24530BhH c24530BhH = new C24530BhH();
        c24530BhH.A02 = migColorScheme2;
        c24530BhH.A01 = enumC25946CKs2;
        c24530BhH.A03 = str;
        c24530BhH.A00 = i;
        c24530BhH.A04 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24530BhH);
        boolean z2 = this.A0C;
        Function1 function12 = this.A0A;
        C24750yX.A0G(function12, 4);
        C24974BoR c24974BoR = new C24974BoR();
        c24974BoR.A01 = migColorScheme2;
        c24974BoR.A00 = enumC25946CKs2;
        c24974BoR.A03 = z2;
        c24974BoR.A02 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24974BoR);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        C24266Bd1 c24266Bd1 = new C24266Bd1();
        c24266Bd1.A00 = fbUserSession;
        c24266Bd1.A02 = migColorScheme2;
        c24266Bd1.A01 = enumC25946CKs2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24266Bd1);
        List list = this.A05;
        Function1 function13 = this.A09;
        C24750yX.A0G(list, 3);
        C24750yX.A0G(function13, 4);
        C24406BfH c24406BfH = new C24406BfH();
        c24406BfH.A00 = fbUserSession;
        c24406BfH.A01 = migColorScheme2;
        c24406BfH.A02 = list;
        c24406BfH.A03 = function13;
        C22826AsK.A07(AbstractC22358AkJ.A0S(c24406BfH, c41681s6A0M, c2h4A0V2, c29xA0M), c2h4A0V, c22826AsKA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
