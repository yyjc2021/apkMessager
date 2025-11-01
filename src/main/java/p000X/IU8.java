package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class IU8 extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("MeetingPlanTimeInputComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public IU8() {
        super("MeetingPlanTimeInputComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 345733772) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            IU8 iu8 = (IU8) c4aq;
            long j = iu8.A00;
            String str = iu8.A04;
            MigColorScheme migColorScheme = iu8.A03;
            C24750yX.A0G(c41681s6, 0);
            C18O.A1L(str, 2, migColorScheme);
            ((C34192GBv) AbstractC272018e.A05(100074)).A00(str, ECE.A00(488));
            boolean zA1N = AnonymousClass001.A1N((j > 0L ? 1 : (j == 0L ? 0 : -1)));
            Calendar calendar = Calendar.getInstance();
            if (zA1N) {
                calendar.setTime(new Date(j));
            }
            Context contextA00 = C41681s6.A00(c41681s6);
            int i2 = migColorScheme instanceof DarkColorScheme ? 4 : 5;
            DatePickerDialogC37017HhC datePickerDialogC37017HhC = new DatePickerDialogC37017HhC(contextA00, i2, new C42069Juw(c41681s6, calendar, i2), calendar.get(1), calendar.get(2), calendar.get(5));
            datePickerDialogC37017HhC.getDatePicker().setMinDate(Calendar.getInstance().getTimeInMillis() - 1000);
            datePickerDialogC37017HhC.getDatePicker().setMaxDate(Calendar.getInstance().getTimeInMillis() + 2592000000L);
            C5ET.A00(datePickerDialogC37017HhC);
            datePickerDialogC37017HhC.show();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        String strA0s;
        C2H9 c2h9A2N;
        long j = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C18O.A1L(c41681s6, 0, migColorScheme);
        if (j != 0) {
            z = true;
            Context contextA00 = C41681s6.A00(c41681s6);
            Locale localeA04 = ((C1D3) C272118f.A01(16469)).A04();
            Date date = new Date(j);
            strA0s = AbstractC165617oR.A0s(contextA00, new SimpleDateFormat("EEE, MMM d", localeA04).format(date), new SimpleDateFormat("h:mm a", localeA04).format(date), 2132034546);
            C24750yX.A0C(strA0s);
        } else {
            z = false;
            strA0s = "";
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C17340kF c17340kF = AbstractC41831JpM.A00;
        I1T i1t = new I1T(c41681s6);
        i1t.A0s(SY2.A5m);
        i1t.A0r();
        i1t.A0t(EnumC40079Izt.SIZE_20);
        ((I13) i1t).A00 = migColorScheme.B7P();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC42040JuP.A0I(i1t, enumC45451zD, anonymousClass277);
        AbstractC42040JuP.A0D(A05, i1t, anonymousClass273A01);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2h(z ? 2132034547 : 2132034548);
        c2heA05.A2U();
        c2heA05.A2c();
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        if (z) {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2q(strA0s);
            c2heA052.A2V();
            c2heA052.A2W();
            c2heA052.A2p(migColorScheme);
            c2heA052.A0g(AbstractC165607oQ.A02(enumC45451zD));
            c2h9A2N = c2heA052.A2N();
        } else {
            c2h9A2N = null;
        }
        anonymousClass273A01.A2P(AbstractC165607oQ.A0X(c26uA01, c2h9A2N));
        anonymousClass273A01.A2U();
        AbstractC22354AkF.A1H(anonymousClass273A01, c41681s6, IU8.class, "MeetingPlanTimeInputComponent", 345733772);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, Long.valueOf(this.A00), this.A04};
    }
}
