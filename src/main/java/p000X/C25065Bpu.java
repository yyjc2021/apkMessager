package p000X;

import android.os.Build;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25065Bpu extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public C89744Gn A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public String A06;
    public String A07;

    public static final void A05(C41681s6 c41681s6, C57162hE c57162hE, InterfaceC881248q interfaceC881248q) {
        if (Build.VERSION.SDK_INT < 30 || AbstractC22358AkJ.A04(interfaceC881248q.AgU().A0C) != 1) {
            return;
        }
        C25503Bxf.A06(c41681s6, c57162hE);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29268Dpt.A00);
        C27566Cxk c27566Cxk = (C27566Cxk) AbstractC272018e.A05(82396);
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(this.A02);
        AbstractC165617oR.A1H(c24072BZtA05, EnumC45451zD.A03);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A04 = 16385;
        c24072BZtA05.A2S(this.A04);
        c25503Bxf.A02 = this.A00;
        c25503Bxf.A0U = true;
        int iA00 = c27566Cxk.A00();
        C25503Bxf c25503Bxf2 = c24072BZtA05.A01;
        c25503Bxf2.A05 = iA00;
        c25503Bxf2.A0L = this.A05;
        c24072BZtA05.A2Q(new InputFilter.LengthFilter(c27566Cxk.A00()));
        c24072BZtA05.A01.A0I = EnumC25925CJx.A02;
        c24072BZtA05.A2R(this.A03);
        c24072BZtA05.A1m((C57162hE) c2jgA00.A00());
        c24072BZtA05.A1c(AbstractC165607oQ.A0b(new C22732Aqe(17, c2h4A0V, this, c2jgA00)));
        String str = this.A06;
        if (str != null) {
            c24072BZtA05.A01.A0M = str;
        }
        c24072BZtA05.A2T(this.A07);
        return AbstractC165607oQ.A0Y(c24072BZtA05.A2N(), c41681s6, c2h4A0V, c29xA0E);
    }
}
