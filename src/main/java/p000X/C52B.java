package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.storage.cask.fbapps.FBCask;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.52B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52B {
    public static final C52C A06 = new C52C();
    public long A00;
    public boolean A01;
    public final C52H A02;
    public final C52K A03;
    public final AnonymousClass473 A04;
    public final Locale A05;

    public C52B(Context context, InterfaceC162037i5 interfaceC162037i5, FBCask fBCask, C1HD c1hd, AnonymousClass473 anonymousClass473) {
        Locale locale = ((C09730Mi) C0JQ.A00(context.getResources().getConfiguration()).A00).A00.get(0);
        if (locale == null && (locale = Locale.getDefault()) == null && (locale = Locale.US) == null) {
            C24750yX.A0F(locale);
        }
        C24750yX.A0G(locale, 2);
        this.A05 = locale;
        this.A04 = anonymousClass473;
        this.A01 = true;
        this.A02 = new C52H(fBCask, c1hd, anonymousClass473);
        this.A03 = new C52K(interfaceC162037i5, this);
    }

    public static final C46972MYr A00(int i, boolean z) {
        C46972MYr c46972MYr = new C46972MYr();
        c46972MYr.A03 = z;
        c46972MYr.A00 = i;
        c46972MYr.A01 = 256;
        c46972MYr.A02 = MapboxConstants.ANIMATION_DURATION;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46972MYr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(QuickPerformanceLogger quickPerformanceLogger, String str, int i, boolean z) throws IOException {
        C24750yX.A0G(str, 0);
        C52C c52c = A06;
        String strA00 = C52L.A00(quickPerformanceLogger, str, i);
        Locale locale = this.A05;
        boolean z2 = this.A01;
        C52K c52k = this.A03;
        Runnable runnable = C52M.A00;
        C24750yX.A0G(c52c, 0);
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(637347993, i);
        }
        if (strA00 == null || strA00.length() == 0) {
            if (c52k != null) {
                c52k.A00(null, quickPerformanceLogger, str, i);
            }
            if (quickPerformanceLogger != null) {
                if (strA00 == null) {
                    strA00 = "url is null";
                }
                quickPerformanceLogger.markerAnnotate(637347993, "url is not valid", strA00);
                quickPerformanceLogger.markerEnd(637347993, (short) 3);
                return;
            }
            return;
        }
        NQD nqd = (NQD) C52M.A01.get(strA00);
        if (nqd != null) {
            if (c52k != null) {
                c52k.A00(nqd, quickPerformanceLogger, str, i);
            }
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(637347993, i, "return cachedPageInfo for url", strA00);
                quickPerformanceLogger.markerEnd(637347993, i, (short) 2);
                return;
            }
            return;
        }
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(637347993, i, "load_page_start");
        }
        HashMap map = C52M.A02;
        AbstractCollection abstractCollection = (AbstractCollection) map.get(strA00);
        if (abstractCollection != null) {
            abstractCollection.add(c52k);
            return;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(c52k);
        map.put(strA00, arrayListA0u);
        RunnableC50173OFh runnableC50173OFh = new RunnableC50173OFh(new NQD(A00(i, z), quickPerformanceLogger, strA00), quickPerformanceLogger, strA00, str, locale, i);
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(637347993, i, "fetch the url immediately", z2);
        }
        if (z2) {
            C52C.A01.execute(runnableC50173OFh);
            return;
        }
        if (C52M.A00 != null) {
            synchronized (c52c) {
                Handler handler = c52c.A00;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }
        synchronized (c52c) {
            Handler handlerA0A = c52c.A00;
            if (handlerA0A == null) {
                handlerA0A = AnonymousClass001.A0A(AbstractC93744aC.A08("WhatsApp Worker Scheduler", 10));
                c52c.A00 = handlerA0A;
            }
            RQQ rqq = new RQQ(c52c, runnableC50173OFh);
            C24750yX.A0F(handlerA0A);
            handlerA0A.postDelayed(rqq, 700L);
        }
        C52M.A00 = runnableC50173OFh;
    }
}
