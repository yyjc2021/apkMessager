package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.Locale;

/* renamed from: X.Tsz */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59592Tsz implements Runnable {
    public static final String __redex_internal_original_name = "NetworkTypeObserver$ListenerHolder$$ExternalSyntheticLambda0";
    public final /* synthetic */ TCU A00;

    public /* synthetic */ RunnableC59592Tsz(TCU tcu) {
        this.A00 = tcu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String country;
        TelephonyManager telephonyManager;
        TCU tcu = this.A00;
        U6L u6l = (U6L) tcu.A00.get();
        if (u6l != null) {
            int iA04 = tcu.A02.A04();
            C58766TcK c58766TcK = ((C58765TcJ) u6l).A00;
            C58766TcK c58766TcK2 = C58766TcK.A0F;
            synchronized (c58766TcK) {
                int i = c58766TcK.A00;
                if ((i == 0 || c58766TcK.A0D) && (i != iA04 || c58766TcK.A0C == null)) {
                    c58766TcK.A00 = iA04;
                    if (iA04 != 1 && iA04 != 0 && iA04 != 8) {
                        if (c58766TcK.A0C == null) {
                            Context context = c58766TcK.A07;
                            if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                country = telephonyManager.getNetworkCountryIso();
                                if (TextUtils.isEmpty(country)) {
                                }
                                c58766TcK.A0C = Ascii.toUpperCase(country);
                            }
                            country = Locale.getDefault().getCountry();
                            c58766TcK.A0C = Ascii.toUpperCase(country);
                        }
                        long jA00 = C58766TcK.A00(c58766TcK, iA04);
                        c58766TcK.A02 = jA00;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C58766TcK.A01(c58766TcK, c58766TcK.A01 > 0 ? (int) (jElapsedRealtime - c58766TcK.A04) : 0, c58766TcK.A03, jA00);
                        c58766TcK.A04 = jElapsedRealtime;
                        c58766TcK.A03 = 0L;
                        c58766TcK.A05 = 0L;
                        c58766TcK.A06 = 0L;
                        C111295Jr c111295Jr = c58766TcK.A0A;
                        c111295Jr.A04.clear();
                        c111295Jr.A00 = -1;
                        c111295Jr.A01 = 0;
                        c111295Jr.A02 = 0;
                    }
                }
            }
        }
    }
}
