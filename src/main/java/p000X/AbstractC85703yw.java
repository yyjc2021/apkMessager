package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.SystemClock;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.3yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85703yw {
    public static long A00;
    public static BroadcastReceiver A01;
    public static Context A02;
    public static C47722Mn7 A03;
    public static AnonymousClass404 A04;
    public static String A05;
    public static String A06;
    public static boolean A07;
    public static boolean A08;
    public static final C85713yx A0B;
    public static final C85713yx A0C;
    public static volatile C85713yx A0D;
    public static volatile String A0E;
    public static final Semaphore A0A = new Semaphore(1);
    public static final List A09 = new LinkedList();
    public static volatile String A0F = "https://graph.facebook.com/v2.2/maps_configs?fields=base_url,static_base_url,osm_config,url_override_config&pretty=0&access_token=";

    static {
        C85713yx c85713yx = new C85713yx("https://www.facebook.com/maps/tile/?", "https://www.facebook.com/maps/static/?", null, null, null, Integer.MAX_VALUE);
        A0B = c85713yx;
        A0C = new C85713yx("https://maps.instagram.com/maps/tile/?", "https://maps.instagram.com/maps/static/?", null, null, null, Integer.MAX_VALUE);
        A0D = c85713yx;
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        A03(A07);
        C85713yx c85713yx = A0D;
        String[] strArr = c85713yx.A05;
        if (strArr != null) {
            int i4 = 1 << i3;
            int length = strArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                C53550QNp[][] c53550QNpArr = c85713yx.A06;
                int length2 = c53550QNpArr[i5].length;
                for (int i6 = 0; i6 < length2; i6++) {
                    C53550QNp c53550QNp = c53550QNpArr[i5][i6];
                    double d = i4;
                    if (((int) (c53550QNp.A01 * d)) <= i && i <= ((int) (c53550QNp.A02 * d)) && ((int) (c53550QNp.A03 * d)) <= i2 && i2 <= ((int) (c53550QNp.A00 * d))) {
                        return strArr[i5];
                    }
                }
            }
        }
        return c85713yx.A01;
    }

    public static String A01(String str) {
        AnonymousClass404 anonymousClass404 = A04;
        if (anonymousClass404 != null) {
            C4GG it = anonymousClass404.A01.iterator();
            while (it.hasNext()) {
                ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it.next();
                if (zeroUrlRewriteRule.A01.matcher(str).matches()) {
                    return zeroUrlRewriteRule.A00(str);
                }
            }
        }
        return str;
    }

    public static void A02() throws MissingResourceException {
        String strA0Z;
        String language = Locale.getDefault().getLanguage();
        if (language.length() == 2) {
            String country = Locale.getDefault().getCountry();
            strA0Z = AbstractC10760Rg.A0Z(language, country.length() == 2 ? AbstractC10760Rg.A0Z("_", country) : "");
        } else {
            strA0Z = "en";
        }
        A05 = strA0Z;
        A06 = strA0Z.toLowerCase(Locale.US);
        try {
            Locale.getDefault().getISO3Language();
        } catch (MissingResourceException unused) {
        }
    }

    public static void A03(boolean z) {
        if (A08 || A0E == null || A02 == null) {
            return;
        }
        Semaphore semaphore = A0A;
        if (semaphore.availablePermits() <= 0) {
            if (z) {
                try {
                    if (semaphore.tryAcquire(10L, TimeUnit.SECONDS)) {
                        semaphore.release();
                        return;
                    }
                    return;
                } catch (InterruptedException e) {
                    C53996QlE.A09.A04(e);
                    return;
                }
            }
            return;
        }
        long j = A00;
        if (j == 0 || SystemClock.uptimeMillis() - j >= 3600000) {
            A07 = z;
            Context context = A02;
            C51624OwU c51624OwU = new C51624OwU();
            c51624OwU.A00 = 0L;
            InterfaceC50548OXz interfaceC50548OXzAIX = null;
            try {
                QBM.A00(context);
                interfaceC50548OXzAIX = QBM.A00.AIX();
            } catch (C55158RbW e2) {
                C53996QlE.A09.A04(e2);
            }
            c51624OwU.A01 = interfaceC50548OXzAIX;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            NOh.A03(c51624OwU, "MapConfigUpdateDispatchable");
        }
    }
}
