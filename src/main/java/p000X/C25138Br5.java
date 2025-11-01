package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: X.Br5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25138Br5 extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C57162hE A02;
    public E7R A03;
    public E9K A04;
    public MigColorScheme A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Calendar A0B;
    public Calendar A0C;
    public Calendar A0D;
    public Date A0E;
    public Date A0F;

    public static final Calendar A05(long j) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.clear();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
        return calendar2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA12;
        C24750yX.A0G(c479229a, 0);
        Fragment fragmentA0a = this.A00.A0a(this.A06);
        ((C1CI) C272118f.A01(16424)).A06(new RunnableC28794Dgt(c479229a, this, fragmentA0a instanceof C37434Hqa ? (C37434Hqa) fragmentA0a : null));
        Calendar calendar = this.A0C;
        this.A00.A0a(this.A09);
        ((C1CI) C272118f.A01(16424)).A06(new RunnableC28795Dgu(c479229a, this, calendar));
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c479229a.A06);
        c24072BZtA05.A27(this.A0A);
        Calendar calendar2 = this.A0D;
        if (calendar2 == null || (strA12 = AbstractC22357AkI.A12(DateFormat.getDateTimeInstance(2, 3), calendar2.getTimeInMillis())) == null) {
            strA12 = "";
        }
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0M = strA12;
        String str = this.A07;
        c25503Bxf.A0J = str != null ? new BRX(str, false) : null;
        c24072BZtA05.A1m(this.A02);
        c25503Bxf.A04 = 1;
        c24072BZtA05.A2S(this.A05);
        c24072BZtA05.A2T(this.A08);
        c24072BZtA05.A01.A07 = AbstractC165607oQ.A0b(C29968E3j.A00(this, 16));
        c24072BZtA05.A0T();
        return C24072BZt.A06(c24072BZtA05);
    }
}
