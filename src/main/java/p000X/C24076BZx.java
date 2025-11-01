package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.BZx */
/* loaded from: classes6.dex */
public final class C24076BZx extends C1H4 {
    public MigColorScheme A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        long jNow = realtimeSinceBootClock.now();
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(6);
        int i2 = calendar.get(1);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM dd", locale);
        List list = AbstractC26675Chj.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str = (String) obj;
            AbstractC08010Dg abstractC08010Dg = AbstractC08010Dg.A01;
            int iA06 = abstractC08010Dg.A06(0, 30);
            int iA062 = abstractC08010Dg.A06(0, 24);
            int iA063 = abstractC08010Dg.A06(0, 60);
            calendar.setTimeInMillis(jNow);
            calendar.add(6, -iA06);
            calendar.set(11, iA062);
            calendar.set(12, iA063);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            Date date = new Date(timeInMillis);
            String str2 = (calendar.get(6) == i && calendar.get(1) == i2) ? simpleDateFormat.format(date) : simpleDateFormat2.format(date);
            C24750yX.A0F(str2);
            List list2 = AbstractC26675Chj.A00;
            String strA0w = i3 < list2.size() ? C18N.A0w(list2, i3) : "Explore this topic with AI assistance and discover comprehensive insights, practical tips, and engaging discussions that expand your knowledge and provide valuable perspectives on this subject.";
            String strA0i = C18P.A0i();
            AbstractC93764aE.A0j(1, str, str2, strA0w);
            BQ6 bq6 = new BQ6();
            bq6.A04 = str;
            bq6.A03 = str2;
            bq6.A01 = strA0w;
            bq6.A00 = timeInMillis;
            bq6.A02 = strA0i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bq6);
            i3 = i4;
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A00;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2), C0RG.A01, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iA05 = AbstractC165637oT.A05(c2h4A0V, 1.0d);
        long jA0G = AbstractC165627oS.A0G();
        int iA02 = AbstractC165617oR.A02(c2h4A0V, jA0G);
        int iA022 = AbstractC165617oR.A02(c2h4A0V, jA0G);
        C23188Ayg c23188Ayg = new C23188Ayg();
        c23188Ayg.A00 = iA05;
        c23188Ayg.A02 = iA02;
        c23188Ayg.A01 = iA022;
        c23188Ayg.A03 = AbstractC22352AkD.A06(migColorScheme.BCk());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, arrayListA1R, C29789DyW.A00, C22602AoL.A01(this, 32));
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, c23188Ayg, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0Q);
    }
}
