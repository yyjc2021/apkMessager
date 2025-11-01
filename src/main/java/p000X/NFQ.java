package p000X;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.InputEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public final class NFQ {
    public InterfaceC89054Dg A00;
    public final C273418w A02;
    public final List A04;
    public final Context A06 = FbInjector.A00();
    public final C273418w A03 = AbstractC22354AkF.A0B();
    public final ExecutorService A07 = Executors.newSingleThreadExecutor();
    public final ExecutorService A05 = Executors.newSingleThreadExecutor();
    public final C273418w A01 = ECF.A0Z();

    public NFQ() {
        C273418w c273418wA00 = C273518x.A00(16463);
        this.A02 = c273418wA00;
        this.A04 = AnonymousClass001.A0t();
        K54 k54 = new K54(this, 0);
        ((C27961Bs) ((C27951Br) C273418w.A0D(c273418wA00)).A00.get()).A02(k54);
        this.A00 = k54;
    }

    public static final void A00(InputEvent inputEvent, NFQ nfq, Long l, String str, long j) throws UnsupportedEncodingException {
        UserFlowLogger userFlowLoggerA0O;
        String str2;
        String strEncode = URLEncoder.encode(str, "UTF-8");
        try {
            Context context = nfq.A06;
            MeasurementManager measurementManager = (MeasurementManager) context.getApplicationContext().getSystemService(MeasurementManager.class);
            if (measurementManager == null && (measurementManager = MeasurementManager.get(context.getApplicationContext())) == null) {
                AbstractC93744aC.A0O(nfq.A03).flowEndFail(j, "MEASUREMENT_MANAGER_NULL", null);
                return;
            }
            Uri uriA0F = AbstractC93734aB.A0F(AbstractC10760Rg.A11("https://www.facebook.com/privacy_sandbox/mobile/register/source?tracking_data=", strEncode, "&event_time=", "&platform=fb", l != null ? l.longValue() : -1L));
            if (Build.VERSION.SDK_INT >= 31) {
                measurementManager.registerSource(uriA0F, inputEvent, nfq.A05, new C48756NRo(nfq, j));
            } else {
                measurementManager.registerSource(uriA0F, inputEvent, nfq.A05, new NQN(nfq, j));
            }
        } catch (Exception e) {
            e = e;
            userFlowLoggerA0O = AbstractC93744aC.A0O(nfq.A03);
            str2 = "REGISTRATION_INTERNAL_EXCEPTION";
            userFlowLoggerA0O.flowEndFail(j, str2, e.getMessage());
        } catch (NoClassDefFoundError e2) {
            e = e2;
            userFlowLoggerA0O = AbstractC93744aC.A0O(nfq.A03);
            str2 = "REGISTRATION_NO_CLASS_FOUND";
            userFlowLoggerA0O.flowEndFail(j, str2, e.getMessage());
        } catch (NoSuchMethodError e3) {
            e = e3;
            userFlowLoggerA0O = AbstractC93744aC.A0O(nfq.A03);
            str2 = "REGISTRATION_NO_METHOD_FOUND";
            userFlowLoggerA0O.flowEndFail(j, str2, e.getMessage());
        }
    }

    public final void A01(NMA nma, FbUserSession fbUserSession, Long l) {
        C24750yX.A0G(fbUserSession, 0);
        long jGenerateNewFlowId = AbstractC93744aC.A0O(this.A03).generateNewFlowId(635764737);
        C18O.A1I(AbstractC93744aC.A0O(this.A03), "MeasurementManagerUtil", jGenerateNewFlowId, false);
        boolean z = false;
        if (Build.VERSION.SDK_INT < C18N.A08(C1CO.A03(), 72621076568211845L)) {
            AbstractC93744aC.A0O(this.A03).flowMarkPoint(jGenerateNewFlowId, "NOT_PASS_LOWEST_VERSION_CHECK");
        } else {
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                AbstractC93744aC.A0O(this.A03).flowMarkPoint(jGenerateNewFlowId, "DEVICE_ELIGIBLE");
                z = true;
            } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                AbstractC93744aC.A0O(this.A03).flowMarkPoint(jGenerateNewFlowId, "DEVICE_INELIGIBLE");
            }
        }
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A03);
        if (!z) {
            userFlowLoggerA0O.flowEndFail(jGenerateNewFlowId, "SHOULD_NOT_REGISTER_SOURCE", null);
            return;
        }
        userFlowLoggerA0O.flowMarkPoint(jGenerateNewFlowId, "CLICK_EVENT_SPONSORED");
        this.A07.execute(new RunnableC50176OFk(nma, fbUserSession, this, (C94204az) C1C7.A02(null, fbUserSession, 131169), l, jGenerateNewFlowId));
    }
}
