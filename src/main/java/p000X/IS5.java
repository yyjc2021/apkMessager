package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public final class IS5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public TimeZone A03;

    public IS5() {
        super("AppointmentDetailTimeInfoComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0Q;
        String string;
        FbUserSession fbUserSession = this.A02;
        long j = this.A01;
        long j2 = this.A00;
        TimeZone timeZone = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22360AkL.A1N(fbUserSession, timeZone);
        JB4 jb4 = (JB4) AbstractC165607oQ.A13(c41681s6.A0C, 115112);
        AbstractC272018e.A05(115113);
        Date date = new Date(j * 1000);
        long j3 = j2 * 1000;
        Date date2 = new Date(j3);
        if (date.getYear() == date2.getYear() && date.getMonth() == date2.getMonth() && date.getDay() == date2.getDay()) {
            strA0Q = jb4.A01(timeZone, j);
            string = jb4.A03(timeZone, j, j2);
        } else {
            String strA0s = AbstractC165617oR.A0s(jb4.A00, jb4.A01(timeZone, j), jb4.A02(timeZone, j), 2132034540);
            C24750yX.A0C(strA0s);
            strA0Q = c41681s6.A0Q(2132018668, strA0s);
            SimpleDateFormat simpleDateFormatA04 = jb4.A01.A04();
            simpleDateFormatA04.setTimeZone(timeZone);
            String str = simpleDateFormatA04.format(Long.valueOf(j3));
            C24750yX.A0C(str);
            string = jb4.A00.getString(2132034542, str, jb4.A02(timeZone, j2), timeZone.getDisplayName(timeZone.inDaylightTime(new Date(j3)), 0));
            C24750yX.A0C(string);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f046a);
        c2imA05.A1r(AnonymousClass277.TOP);
        c2imA05.A34(strA0Q);
        c26uA00.A2P(c2imA05.A2N());
        c26uA00.A2P(AbstractC165607oQ.A0h(c41681s6, string, C01942._name_removed__res_0x7f1f046a).A2N());
        C26T c26t = c26uA00.A00;
        C24750yX.A0C(c26t);
        return c26t;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Long.valueOf(this.A00), this.A02, this.A03, Long.valueOf(this.A01)};
    }
}
