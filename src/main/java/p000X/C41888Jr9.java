package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.Jr9 */
/* loaded from: classes8.dex */
public final class C41888Jr9 {
    public int A00;
    public int A01;
    public int A02;
    public DecimalFormat A03;
    public Locale A04;
    public final Context A05;
    public final Set A06 = ImmutableSet.A04(new Locale("zh"), new Locale("ja"), new Locale("ko"));
    public final Set A07 = ImmutableSet.A03(new Locale("en"), new Locale("pt"));
    public final Set A09 = new SingletonImmutableSet(new Locale("pt", "PT"));
    public final Set A08 = ImmutableSet.A03(new Locale("es", "ES"), new Locale("pt", "PT"));

    public C41888Jr9() {
        Context contextA00 = FbInjector.A00();
        this.A05 = contextA00;
        A00(this);
        C08100Dq c08100Dq = new C08100Dq(new C42668KGm(this, 0));
        C09a.A00();
        C23940wd.A04(contextA00, c08100Dq);
    }

    public static void A00(C41888Jr9 c41888Jr9) {
        int i;
        c41888Jr9.A04 = Locale.getDefault();
        c41888Jr9.A03 = new DecimalFormat();
        if (c41888Jr9.A01(c41888Jr9.A06)) {
            c41888Jr9.A00 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
            c41888Jr9.A01 = 4;
            i = 8;
        } else {
            c41888Jr9.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            c41888Jr9.A01 = 3;
            i = 9;
        }
        c41888Jr9.A02 = i;
    }

    private boolean A01(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Locale locale = (Locale) it.next();
            if (locale.getCountry().length() == 0 || this.A04.getCountry().equals(locale.getCountry())) {
                if (this.A04.getLanguage().equals(locale.getLanguage())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02(int i) {
        String strA0b;
        boolean zA01;
        Context context;
        int i2;
        String strA0f;
        Set set;
        if (Build.VERSION.SDK_INT >= 30) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 2342157636306281085L)) {
                return AbstractC40376JBt.A00(this.A04, i);
            }
        }
        int i3 = this.A00;
        if (i >= i3) {
            double d = i;
            int i4 = 0;
            int i5 = 1;
            while (true) {
                int i6 = this.A01;
                if (i4 + i6 > this.A02) {
                    break;
                }
                i5 *= i3;
                if (i5 > d) {
                    break;
                }
                i4 += i6;
            }
            int iFloor = i;
            int i7 = i4;
            if (i4 > 1) {
                iFloor = (int) Math.floor(d / Math.pow(10.0d, i4 - 1));
                i7 = 1;
            }
            double d2 = iFloor;
            double dPow = Math.pow(10.0d, i7);
            int i8 = (int) (d2 / dPow);
            int i9 = (int) (d2 % dPow);
            if (i8 >= 10 || i9 == 0) {
                strA0b = this.A03.format(i8);
            } else {
                strA0b = AbstractC10760Rg.A0b(this.A03.format(i8), Integer.toString(i9), this.A03.getDecimalFormatSymbols().getDecimalSeparator());
            }
            if (i4 != 3) {
                if (i4 != 6) {
                    if (i4 == 9) {
                        set = this.A08;
                    }
                    if (i4 != 3) {
                        context = this.A05;
                        i2 = 2132029384;
                    } else if (i4 == 4) {
                        context = this.A05;
                        i2 = 2132029383;
                    } else if (i4 == 6) {
                        context = this.A05;
                        i2 = 2132029381;
                    } else if (i4 == 8) {
                        context = this.A05;
                        i2 = 2132029380;
                    } else {
                        if (i4 != 9) {
                            throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Invalid multiplier: ", i4));
                        }
                        context = this.A05;
                        i2 = 2132029378;
                    }
                    strA0f = C18O.A0f(context, strA0b, i2);
                    if (strA0f != null) {
                        return strA0f;
                    }
                } else {
                    set = this.A09;
                }
                zA01 = !A01(set);
            } else {
                zA01 = A01(this.A07);
            }
            if (zA01) {
                if (i4 != 3) {
                }
                strA0f = C18O.A0f(context, strA0b, i2);
                if (strA0f != null) {
                }
            }
        }
        return this.A03.format(i);
    }
}
