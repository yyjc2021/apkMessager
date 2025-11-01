package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Calendar;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsK */
/* loaded from: classes6.dex */
public final class C25207BsK extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C273418w A02;
    public C57162hE A03;
    public C57162hE A04;
    public LithoView A05;
    public C26802Cjn A06;
    public MigColorScheme A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Calendar A0F;
    public Calendar A0G;
    public Calendar A0H;
    public Calendar A0I;
    public Calendar A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, C89744Gn c89744Gn, InterfaceC881248q interfaceC881248q, int i, boolean z, boolean z2) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24055BZc c24055BZcA05 = C25417BwH.A05(c2h4A0V.A00);
        c24055BZcA05.A2P(fbUserSession);
        c24055BZcA05.A1a(c89744Gn);
        c24055BZcA05.A2Q(this.A07);
        c24055BZcA05.A2R(z);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C18O.A13(c24055BZcA05, enumC45451zD, anonymousClass277);
        C25417BwH c25417BwHA2N = c24055BZcA05.A2N();
        C24750yX.A0C(c25417BwHA2N);
        c2h4A0V.A00(c25417BwHA2N);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        C29V c29v = z2 ? C29V.A09 : C29V.A05;
        AnonymousClass271 anonymousClass271A0K = AbstractC22355AkG.A0K(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, C29T.A09, this.A07, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V);
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A08);
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0M = AbstractC22363AkO.A0M(null, enumC45451zD, 0);
        Integer num = C0RG.A1G;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC22362AkN.A0U(c29xA0M, AbstractC165607oQ.A0s(num, 0, jA05), 0, jA07), num, C29968E3j.A00(c89744Gn, 23));
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        return C2H5.A0W(c41681s6AgU2, AbstractC22360AkL.A0O(anonymousClass271A0K, c41681s6AgU2), c29xA0T);
    }

    public static final AnonymousClass271 A06(C1GB c1gb, InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA07), 0, C18O.A05(EnumC45451zD.A04));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0Y(c41681s6AgU, AbstractC22360AkL.A0O(c1gb, c41681s6AgU), c29xA0K);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x025f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2H1 c2h1;
        AnonymousClass271 anonymousClass271A06;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        boolean z = this.A0O;
        MigColorScheme migColorScheme = this.A07;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(z ? migColorScheme.BHB() : migColorScheme.AlR()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        C41681s6 c41681s63 = anonymousClass655A0Y.A00;
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s63);
        c24072BZtA05.A27("nameInputTag");
        String str = this.A0C;
        if (str == null) {
            str = "";
        }
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0M = str;
        String str2 = this.A0D;
        c25503Bxf.A0J = str2 != null ? new BRX(str2, zA1b) : null;
        c25503Bxf.A04 = 16385;
        c24072BZtA05.A2S(this.A07);
        C24072BZt.A08(c24072BZtA05, C29968E3j.A00(this, 21));
        c24072BZtA05.A01.A0A = AbstractC165607oQ.A0b(C29968E3j.A00(this, 22));
        C24072BZt.A07(c24072BZtA05, anonymousClass655A0Y, 2132028990);
        c24072BZtA05.A0T();
        AnonymousClass655.A00(A06(C24072BZt.A06(c24072BZtA05), anonymousClass655A0Y), anonymousClass655A0Y, null, zA1b);
        C24072BZt c24072BZtA052 = C25503Bxf.A05(c41681s63);
        c24072BZtA052.A27("locationInputTag");
        c24072BZtA052.A01.A04 = 1;
        c24072BZtA052.A2S(this.A07);
        c24072BZtA052.A01.A07 = AbstractC165607oQ.A0b(C29968E3j.A00(this, 20));
        C24072BZt.A08(c24072BZtA052, C29813Dyu.A00);
        C24072BZt.A07(c24072BZtA052, anonymousClass655A0Y, 2132024837);
        String str3 = this.A0B;
        if (str3 != null) {
            c24072BZtA052.A01.A0M = str3;
        }
        c24072BZtA052.A0T();
        AnonymousClass655.A00(A06(C24072BZt.A06(c24072BZtA052), anonymousClass655A0Y), anonymousClass655A0Y, null, zA1b);
        Calendar calendarA00 = D5P.A00((D5P) C273418w.A0D(this.A02));
        calendarA00.add(12, 60 - calendarA00.get(12));
        Calendar calendar = this.A0J;
        Calendar calendar2 = this.A0I;
        Calendar calendarA002 = D5P.A00((D5P) C273418w.A0D(this.A02));
        calendarA002.add(12, 1);
        Date dateA0z = AbstractC22354AkF.A0z(calendarA002);
        Date dateA0z2 = AbstractC22354AkF.A0z(this.A0F);
        String str4 = this.A0E;
        MigColorScheme migColorScheme2 = this.A07;
        String strA08 = AbstractC480029j.A08(anonymousClass655A0Y, 2132033399);
        C0X0 c0x0 = this.A00;
        C57162hE c57162hE = this.A04;
        DLA dla = new DLA(this);
        DL8 dl8 = new DL8(this, calendarA00);
        AbstractC165617oR.A1V(fbUserSession, 1, migColorScheme2);
        AbstractC22360AkL.A1R(c0x0, c57162hE);
        C25138Br5 c25138Br5 = new C25138Br5();
        c25138Br5.A01 = fbUserSession;
        c25138Br5.A0A = "startDateAndTimeInputTag";
        c25138Br5.A06 = "startDatePicker";
        c25138Br5.A09 = "startTimePicker";
        c25138Br5.A0D = calendar;
        c25138Br5.A0C = calendar2;
        c25138Br5.A0F = dateA0z;
        c25138Br5.A0E = dateA0z2;
        c25138Br5.A0B = calendarA00;
        c25138Br5.A07 = str4;
        c25138Br5.A05 = migColorScheme2;
        c25138Br5.A08 = strA08;
        c25138Br5.A00 = c0x0;
        c25138Br5.A02 = c57162hE;
        c25138Br5.A04 = dla;
        c25138Br5.A03 = dl8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(A06(c25138Br5, anonymousClass655A0Y), anonymousClass655A0Y, null, zA1b);
        int iIntValue = this.A08.intValue();
        if (iIntValue == 1) {
            String strA082 = AbstractC480029j.A08(anonymousClass655A0Y, 2132017964);
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22360AkL.A0W(null, C29968E3j.A00(this, 19), 2), null, EnumC49722Gy.A04, C29V.A07, null, C29T.A05, this.A07, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        } else {
            if (iIntValue != 2) {
                if (iIntValue != zA1b) {
                    throw C18N.A16();
                }
                anonymousClass271A06 = null;
                AnonymousClass655.A00(anonymousClass271A06, anonymousClass655A0Y, null, zA1b);
                if (this.A0O) {
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                    C113425Ts c113425TsA05 = C113415Tr.A05(c2h4A0V2.A00);
                    c113425TsA05.A2S(AbstractC480029j.A08(c2h4A0V2, 2132018754));
                    c113425TsA05.A2R(this.A07);
                    c2h4A0V2.A00(c113425TsA05.A2N());
                    C89744Gn c89744GnA0b = AbstractC165607oQ.A0b(C29968E3j.A00(this, 17));
                    boolean z3 = this.A0M;
                    c2h4A0V2.A00(A05(fbUserSession, c89744GnA0b, c2h4A0V2, 2132029064, !z3, this.A0N));
                    AnonymousClass655.A00(AbstractC165617oR.A0H(A05(fbUserSession, AbstractC165607oQ.A0b(C29968E3j.A00(this, 18)), c2h4A0V2, 2132022422, z3, this.A0L), c41681s63, c2h4A0V2), anonymousClass655A0Y, null, zA1b);
                }
                c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b));
                if (!z) {
                    EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    AbstractC22356AkH.A1F(c2h4A0V3, null, this.A07, zA1b ? 1 : 0);
                    String str5 = this.A0A;
                    C29V c29v = C29V.A0B;
                    c2h4A0V3.A00(new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0N(null, EnumC45451zD.A07, zA1b ? 1 : 0, AbstractC22359AkK.A07()), null, EnumC49722Gy.A04, c29v, null, C29T.A02, this.A07, null, str5, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                    c2h4A0V.A00(AbstractC22354AkF.A0Z(new C25098BqR(null, c29v, DSI.A01(this, 43), EnumC94054aj.A02, this.A07, AbstractC480029j.A08(c2h4A0V3, 2132021129), null, null, null, this.A0K), c41681s62, c2h4A0V3, null, enumC49622Gn));
                }
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
            }
            C273418w.A0G(this.A02);
            Calendar calendar3 = this.A0J;
            C24750yX.A0G(calendar3, zA1b ? 1 : 0);
            Calendar calendar4 = Calendar.getInstance();
            calendar4.setTimeInMillis(calendar3.getTimeInMillis());
            calendar4.add(10, 3);
            Calendar calendar5 = this.A0H;
            Calendar calendar6 = this.A0G;
            C273418w.A0G(this.A02);
            Calendar calendar7 = Calendar.getInstance();
            calendar7.setTimeInMillis(calendar3.getTimeInMillis());
            calendar7.add(12, 1);
            Date dateA0z3 = AbstractC22354AkF.A0z(calendar7);
            C273418w.A0G(this.A02);
            Calendar calendar8 = Calendar.getInstance();
            calendar8.setTimeInMillis(calendar3.getTimeInMillis());
            calendar8.add(3, 2);
            Date dateA0z4 = AbstractC22354AkF.A0z(calendar8);
            String str6 = this.A09;
            MigColorScheme migColorScheme3 = this.A07;
            String strA083 = AbstractC480029j.A08(anonymousClass655A0Y, 2132022249);
            C0X0 c0x02 = this.A00;
            C57162hE c57162hE2 = this.A03;
            DL9 dl9 = new DL9(this);
            DL7 dl7 = new DL7(this, calendar4);
            AbstractC165617oR.A1V(fbUserSession, 1, migColorScheme3);
            AbstractC22360AkL.A1R(c0x02, c57162hE2);
            C25138Br5 c25138Br52 = new C25138Br5();
            c25138Br52.A01 = fbUserSession;
            c25138Br52.A0A = "endDateAndTimeInputTag";
            c25138Br52.A06 = "endDatePicker";
            c25138Br52.A09 = "endTimePicker";
            c25138Br52.A0D = calendar5;
            c25138Br52.A0C = calendar6;
            c25138Br52.A0F = dateA0z3;
            c25138Br52.A0E = dateA0z4;
            c25138Br52.A0B = calendar4;
            c25138Br52.A07 = str6;
            c25138Br52.A05 = migColorScheme3;
            c25138Br52.A08 = strA083;
            c25138Br52.A00 = c0x02;
            c25138Br52.A02 = c57162hE2;
            c25138Br52.A04 = dl9;
            c25138Br52.A03 = dl7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h1 = c25138Br52;
        }
        anonymousClass271A06 = A06(c2h1, anonymousClass655A0Y);
        AnonymousClass655.A00(anonymousClass271A06, anonymousClass655A0Y, null, zA1b);
        if (this.A0O) {
        }
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b));
        if (!z) {
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
