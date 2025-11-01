package p000X;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.4wY */
/* loaded from: classes4.dex */
public final class C105124wY {
    public long A00;
    public final ContentObserver A01;
    public final Handler A02;
    public final C49Y A03;
    public final C273418w A04;
    public final C273418w A05 = C273518x.A00(65750);
    public final Runnable A06;
    public final Context A07;

    public C105124wY() {
        Context contextA0D = C18N.A0D();
        this.A07 = contextA0D;
        this.A04 = C27791Ba.A00(contextA0D, 131205);
        this.A03 = (C49Y) AbstractC93734aB.A12(contextA0D);
        final Handler handler = (Handler) AbstractC272018e.A05(16418);
        this.A02 = handler;
        this.A06 = new Runnable() { // from class: X.4wZ
            public static final String __redex_internal_original_name = "PhoneContactsObserver$1";

            @Override // java.lang.Runnable
            public void run() {
                C1BN.A09();
                C105124wY c105124wY = this.A00;
                c105124wY.A03.Cus("com.facebook.orca.ACTION_PHONE_CONTACTS_CHANGED");
                c105124wY.A00 = 0L;
            }
        };
        this.A01 = new ContentObserver(handler) { // from class: X.4wa
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                C105124wY c105124wY = this;
                long j = c105124wY.A00;
                C0Js c0Js = (C0Js) C273418w.A0D(c105124wY.A05);
                if (j == 0) {
                    c105124wY.A00 = c0Js.now();
                } else if (c0Js.now() - c105124wY.A00 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                    return;
                }
                Handler handler2 = handler;
                Runnable runnable = c105124wY.A06;
                handler2.removeCallbacks(runnable);
                handler2.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
        };
    }
}
