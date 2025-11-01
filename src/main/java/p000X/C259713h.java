package p000X;

import android.content.Intent;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.13h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C259713h {
    public int A00;
    public C11T A01;
    public C07900Ct A02;
    public LinkedHashSet A03;
    public AtomicLong A04;
    public AtomicLong A05;
    public boolean A06;
    public static final long A08 = TimeUnit.MINUTES.toMillis(5);
    public static final long A07 = TimeUnit.HOURS.toMillis(24);
    public static final ExecutorC253910z A09 = ExecutorC253910z.A00();

    public synchronized C11L A02(String str) {
        C11L c11lA00;
        c11lA00 = A00(this, str);
        this.A03.remove(str);
        C11S c11sAQE = this.A01.AQE();
        c11sAQE.Co5(str);
        A01(c11sAQE, this);
        return c11lA00;
    }

    public synchronized void A03(Intent intent, C11L c11l, C11L c11l2, C11L c11l3, C11L c11l4, String str, String str2, String str3) {
        intent.getPackage();
        C11T c11t = this.A01;
        if (!c11t.contains(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C259613g c259613g = new C259613g();
            c259613g.A02 = intent;
            c259613g.A09 = str;
            c259613g.A04 = c11l;
            c259613g.A03 = c11l2;
            c259613g.A08 = str2;
            c259613g.A0A = str3;
            c259613g.A05 = c11l3;
            c259613g.A06 = c11l4;
            c259613g.A07 = C072009u.A00;
            c259613g.A01 = jCurrentTimeMillis;
            c259613g.A00 = jCurrentTimeMillis;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA02 = c259613g.A02();
            if (!TextUtils.isEmpty(strA02)) {
                C11S c11sAQE = c11t.AQE();
                c11sAQE.CkG(str, strA02);
                A01(c11sAQE, this);
            }
            this.A03.add(str);
        }
    }

    public static C11L A00(C259713h c259713h, String str) throws JSONException, URISyntaxException {
        C11L c11l;
        String str2;
        String str3;
        long jCurrentTimeMillis;
        C11L c11l2 = C072009u.A00;
        C11L c11l3 = c11l2;
        String str4 = "";
        try {
            String string = c259713h.A01.getString(str, "");
            if (TextUtils.isEmpty(string)) {
                return c11l2;
            }
            C259613g c259613gA01 = C259613g.A01(string);
            if (c259613gA01 != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - c259613gA01.A01;
                c11l2 = c259613gA01.A04;
                c11l3 = c259613gA01.A03;
                str2 = c259613gA01.A0A;
                c11l = c259613gA01.A05;
                str3 = c259613gA01.A09;
                Intent intent = c259613gA01.A02;
                if (intent.getPackage() != null) {
                    str4 = intent.getPackage();
                }
            } else {
                c11l = c11l2;
                str2 = "";
                str3 = "";
                jCurrentTimeMillis = -1;
            }
            C257312j c257312j = new C257312j();
            c257312j.A00 = jCurrentTimeMillis;
            c257312j.A01 = c11l2;
            c257312j.A03 = c11l3;
            c257312j.A06 = str2;
            c257312j.A02 = c11l;
            c257312j.A05 = str3;
            c257312j.A04 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return C11L.A01(c257312j);
        } catch (ClassCastException e) {
            C18960nH.A0K("NotificationDeliveryStorePreferences", "fail to read notif storeKey %s", e, str);
            return c11l2;
        }
    }

    public static void A01(final C11S c11s, final C259713h c259713h) {
        if (c259713h.A06) {
            A09.execute(new Runnable() { // from class: X.13f
                public static final String __redex_internal_original_name = "NotificationDeliveryStorePreferences$1";

                @Override // java.lang.Runnable
                public void run() {
                    c11s.commit();
                }
            });
        } else {
            c11s.commit();
        }
    }
}
