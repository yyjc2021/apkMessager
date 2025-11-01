package p000X;

import android.os.Handler;
import com.facebook.proxygen.LigerSamplePolicy;
import redex.C$StoreFenceHelper;

/* renamed from: X.KaX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43189KaX implements Runnable {
    public static final String __redex_internal_original_name = "LocationSharingPresenter$3";
    public final /* synthetic */ C37744Hvw A00;

    public RunnableC43189KaX(C37744Hvw c37744Hvw) {
        this.A00 = c37744Hvw;
    }

    public static void A00(C37744Hvw c37744Hvw) {
        c37744Hvw.A0A("init", new Object[0]);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37744Hvw.A0I = new KRH(c37744Hvw);
        c37744Hvw.A0H = new KRI(c37744Hvw);
        c37744Hvw.A0K = new RunnableC43189KaX(c37744Hvw);
        c37744Hvw.A0J = new KRJ(c37744Hvw);
    }

    @Override // java.lang.Runnable
    public void run() {
        C37744Hvw c37744Hvw = this.A00;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            c37744Hvw.A08.ChF(new C42324K3d(), c37744Hvw.A0L);
            Handler handler = c37744Hvw.A04;
            long j = c37744Hvw.A03;
            if (j <= 0) {
                j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
            }
            handler.postDelayed(this, j);
        }
    }
}
