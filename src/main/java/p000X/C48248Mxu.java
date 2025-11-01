package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* renamed from: X.Mxu */
/* loaded from: classes9.dex */
public final class C48248Mxu {
    public final C273418w A00 = C273518x.A00(132282);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00() {
        int i;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C48139MuR c48139MuR = (C48139MuR) C273418w.A0D(this.A00);
        Date date = new Date();
        C24750yX.A0G(fbUserSessionA03, 0);
        if (c48139MuR.A01 == null || c48139MuR.A00 == null) {
            C02M.A05("FeedFetchScheduler.parsePeakConfig", -1705517071);
            try {
                HashMap mapA0w = AnonymousClass001.A0w();
                String strA0k = C18O.A0k(C1CO.A08(), 36877001520448288L);
                try {
                } catch (IOException e) {
                    C273418w.A06(c48139MuR.A02).CqN(EnumC16870jG.FAIL_FUNCTIONAL, C18M.A00(132), "fb4a_news_feed_peak_config.fb4a_news_feed_peak_config json is malformed", e);
                }
                if (strA0k.length() == 0) {
                    i = -342985556;
                    C02M.A00(i);
                    if (!mapA0w.isEmpty()) {
                        return false;
                    }
                    if (!mapA0w.containsKey("start_hour_gmt") || !mapA0w.containsKey("start_minutes") || !mapA0w.containsKey("end_hour_gmt") || !mapA0w.containsKey("end_minutes")) {
                        C273418w.A06(c48139MuR.A02).CqM(EnumC16870jG.FAIL_FUNCTIONAL, C18M.A00(132), "fb4a_news_feed_peak_config.fb4a_news_feed_peak_config is invalid");
                        return false;
                    }
                    Object obj = mapA0w.get("start_hour_gmt");
                    if (obj == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iA01 = AnonymousClass001.A01(obj);
                    Object obj2 = mapA0w.get("start_minutes");
                    if (obj2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iA012 = AnonymousClass001.A01(obj2);
                    Object obj3 = mapA0w.get("end_hour_gmt");
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iA013 = AnonymousClass001.A01(obj3);
                    Object obj4 = mapA0w.get("end_minutes");
                    if (obj4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iA014 = AnonymousClass001.A01(obj4);
                    c48139MuR.A01 = Integer.valueOf((iA01 * 60) + iA012);
                    c48139MuR.A00 = Integer.valueOf((iA013 * 60) + iA014);
                } else {
                    AbstractC78133k5 abstractC78133k5A05 = ((C38441lR) C273418w.A0D(c48139MuR.A03)).A05(strA0k);
                    abstractC78133k5A05.A22();
                    while (abstractC78133k5A05.A22() != EnumC39391nP.A02) {
                        AnonymousClass001.A1E(AbstractC44810L6p.A0q(abstractC78133k5A05), mapA0w, abstractC78133k5A05.A1y());
                    }
                    abstractC78133k5A05.close();
                    i = 764351412;
                    C02M.A00(i);
                    if (!mapA0w.isEmpty()) {
                    }
                }
            } catch (Throwable th) {
                C02M.A00(-1021734438);
                throw th;
            }
        }
        Calendar calendar = Calendar.getInstance(c48139MuR.A04);
        calendar.setTime(date);
        int i2 = (calendar.get(11) * 60) + calendar.get(12);
        Integer num = c48139MuR.A01;
        if (num == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iIntValue = num.intValue();
        Integer num2 = c48139MuR.A00;
        if (num2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iIntValue2 = num2.intValue();
        if (iIntValue > iIntValue2) {
            if (i2 < iIntValue) {
            }
        }
        if (i2 < iIntValue) {
            return false;
        }
        return i2 <= iIntValue2;
    }
}
