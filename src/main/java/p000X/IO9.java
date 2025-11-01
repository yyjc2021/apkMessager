package p000X;

import com.facebook.orca.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO9 extends C1H4 {
    public NG9 A00;
    public C57162hE A01;
    public C57162hE A02;
    public C57162hE A03;
    public C57162hE A04;
    public C57162hE A05;
    public C57162hE A06;
    public Integer A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public List A0E;
    public Map A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public Function1 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public boolean A0N;
    public boolean A0O;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A00;
        C29W c29w = C29W.A05;
        int iA0A = AbstractC165627oS.A0A(ng9, c29w, 1);
        C38458IMd c38458IMd = new C38458IMd();
        c38458IMd.A01 = ng9;
        c38458IMd.A00 = R.string._name_removed__res_0x7f140010;
        c38458IMd.A04 = c29w;
        c38458IMd.A02 = null;
        c38458IMd.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38458IMd);
        if (this.A0O) {
            List list = this.A0E;
            Integer num = this.A07;
            Function1 function1 = this.A0K;
            Map map = this.A0F;
            C24750yX.A0G(ng9, 1);
            AbstractC22361AkM.A0y(2, list, function1, map);
            C38455IMa c38455IMa = new C38455IMa();
            c38455IMa.A00 = ng9;
            c38455IMa.A02 = list;
            c38455IMa.A01 = num;
            c38455IMa.A04 = function1;
            c38455IMa.A03 = map;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c38455IMa);
        }
        if (this.A0N) {
            String str = this.A0B;
            String str2 = this.A08;
            String str3 = this.A09;
            String str4 = this.A0A;
            String str5 = this.A0C;
            String str6 = this.A0D;
            Function1 function12 = this.A0J;
            Function1 function13 = this.A0G;
            Function1 function14 = this.A0H;
            Function1 function15 = this.A0I;
            Function1 function16 = this.A0L;
            Function1 function17 = this.A0M;
            C57162hE c57162hE = this.A04;
            C57162hE c57162hE2 = this.A01;
            C57162hE c57162hE3 = this.A02;
            C57162hE c57162hE4 = this.A03;
            C57162hE c57162hE5 = this.A05;
            C57162hE c57162hE6 = this.A06;
            C24750yX.A0H(ng9, 1, str);
            AbstractC22363AkO.A0u(iA0A, str2, str3, str4, str5);
            AbstractC22362AkN.A1U(str6, function12, function13);
            AbstractC93764aE.A15(function14, function15, function16);
            AbstractC22360AkL.A1R(function17, c57162hE);
            AbstractC93764aE.A0l(15, c57162hE2, c57162hE3, c57162hE4);
            C24750yX.A0G(c57162hE5, 18);
            C24750yX.A0G(c57162hE6, 19);
            IO7 io7 = new IO7();
            io7.A00 = ng9;
            io7.A0A = str;
            io7.A07 = str2;
            io7.A08 = str3;
            io7.A09 = str4;
            io7.A0B = str5;
            io7.A0C = str6;
            io7.A0G = function12;
            io7.A0D = function13;
            io7.A0E = function14;
            io7.A0F = function15;
            io7.A0H = function16;
            io7.A0I = function17;
            io7.A04 = c57162hE;
            io7.A01 = c57162hE2;
            io7.A02 = c57162hE3;
            io7.A03 = c57162hE4;
            io7.A05 = c57162hE5;
            io7.A06 = c57162hE6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(io7);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
