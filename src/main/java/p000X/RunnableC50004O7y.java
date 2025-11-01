package p000X;

import android.os.Looper;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.android.gms.location.LocationRequest;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.O7y */
/* loaded from: classes9.dex */
public final class RunnableC50004O7y implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayFbLocationManager$2";
    public final /* synthetic */ C46175Lsk A00;

    public RunnableC50004O7y(C46175Lsk c46175Lsk) {
        this.A00 = c46175Lsk;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        C59512ms c59512ms;
        C46175Lsk c46175Lsk = this.A00;
        synchronized (c46175Lsk) {
            if (c46175Lsk.A06) {
                try {
                    C48202Mvr c48202Mvr = c46175Lsk.A01;
                    Preconditions.checkNotNull(c48202Mvr);
                    if (c48202Mvr.A08 || (c59512ms = c46175Lsk.A09) == null || C59512ms.A01(c59512ms) == C0RG.A00) {
                        L7H l7h = c46175Lsk.A04;
                        C48202Mvr c48202Mvr2 = c46175Lsk.A01;
                        LocationRequest locationRequestA00 = LocationRequest.A00();
                        int iIntValue = c48202Mvr2.A05.intValue();
                        if (iIntValue == 0) {
                            i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                        } else if (iIntValue == 1) {
                            i = 102;
                        } else {
                            if (iIntValue != 2) {
                                throw new IllegalArgumentException();
                            }
                            i = 100;
                        }
                        AbstractC47434Mi4.A00(i);
                        locationRequestA00.A01 = i;
                        locationRequestA00.A03(c48202Mvr2.A03);
                        Long l = c48202Mvr2.A07;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            if (jLongValue > 0) {
                                long j = jLongValue + 2000;
                                C1ZW.A08(C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))), "durationMillis must be greater than 0");
                                locationRequestA00.A06 = j;
                            }
                        }
                        O2E o2e = c46175Lsk.A02;
                        Looper looperMyLooper = Looper.myLooper();
                        C1ZW.A03(looperMyLooper, "invalid null looper");
                        C1ZW.A03(o2e, "Listener must not be null");
                        C1ZW.A03(looperMyLooper, "Looper must not be null");
                        MTA mta = new MTA();
                        OHT oht = new OHT();
                        oht.A00 = new HandlerC35011fB(looperMyLooper);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mta.A00 = oht;
                        C1ZW.A03(o2e, "Listener must not be null");
                        mta.A02 = o2e;
                        C1ZW.A04("LocationListener");
                        C46970MYp c46970MYp = new C46970MYp();
                        c46970MYp.A00 = o2e;
                        c46970MYp.A01 = "LocationListener";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mta.A01 = c46970MYp;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        l7h.A06(new MCW(l7h, mta, locationRequestA00));
                    } else {
                        c46175Lsk.A0B();
                    }
                } catch (SecurityException unused) {
                    C46175Lsk.A00(c46175Lsk, true);
                    c46175Lsk.A0D(new MM9(MGF.PERMISSION_DENIED));
                }
            }
        }
    }
}
