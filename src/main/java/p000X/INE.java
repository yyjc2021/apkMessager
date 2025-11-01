package p000X;

import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class INE extends C1H4 {
    public C29X A00;
    public C40945JZa A01;
    public TaskViewModel A02;
    public Integer A03;
    public SimpleDateFormat A04;
    public SimpleDateFormat A05;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = C38582IQy.A07;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026732);
        C40945JZa c40945JZa = this.A01;
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        if (c40945JZa != null) {
            calendar.setTime(c40945JZa.A05);
        }
        String str2 = DateFormat.getDateInstance(2, Locale.getDefault()).format(calendar.getTime());
        JZR jzr = this.A02.A04.A02.A03;
        C43763Kkl c43763KklA00 = C43763Kkl.A00(c2h4A0V, this, 28);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0m;
        c2h4A0V.A00(new C38582IQy(enumC40032Iyw, strA08, str2, c43763KklA00, false, false));
        if (jzr.A03) {
            C29Y c29y = C29X.A02;
            int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A0y, null);
            Integer num = C0RG.A00;
            AbstractC22355AkG.A1K(c2h4A0V.A00, c2h4A0V, AbstractC165637oT.A0J(AbstractC22362AkN.A0a(null, AbstractC22358AkJ.A0n(num, iA03), num, 0), 0.5d, 0));
        }
        C29Y c29y2 = C29X.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132026768);
        if (c40945JZa != null) {
            long j2 = c40945JZa.A00;
            if (Long.valueOf(j2) != null) {
                str = AbstractC36440HSv.A0k("hh:mm a").format(new Date(j2));
                C24750yX.A0C(str);
            } else {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(11, 9);
                calendar2.set(12, 0);
                calendar2.set(13, 0);
                str = (android.text.format.DateFormat.is24HourFormat(c2h4A0V2.A00.A0C) ? this.A05 : this.A04).format(calendar2.getTime());
                C24750yX.A0F(str);
            }
        }
        AbstractC165627oS.A1I(new C38582IQy(enumC40032Iyw, strA082, str, C43763Kkl.A00(c2h4A0V2, this, 29), false, false), c41681s62, c2h4A0V2, c2h4A0V, c29y2);
        C26T c26tA0C = C2H5.A0C(c41681s6, c2h4A0V, c29x);
        Integer num2 = C0RG.A01;
        return AbstractC36435HSq.A16(c26tA0C, c29y2, new KKZ(num2, num2, num2), C43710Kjs.A00, null);
    }
}
