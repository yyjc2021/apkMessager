package p000X;

import android.os.SystemClock;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22840u7 implements InterfaceC21340rU, InterfaceC13200bS {
    public static C22840u7 A03;
    public final C19740oc A00;
    public final C0v3 A01;
    public final List A02 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        A00(null, null, null);
    }

    public void A00(String str, final String str2, final WeakReference weakReference) {
        String strSubstring = "";
        if (str == null || str.equals("")) {
            str = LigerHttpResponseHandler.DEFAULT_REASON;
        }
        if (str2 == null || str2.equals("")) {
            str2 = LigerHttpResponseHandler.DEFAULT_REASON;
        }
        C0v3 c0v3 = this.A01;
        C20430po c20430poA01 = c0v3.A03;
        if (c20430poA01 == null) {
            c20430poA01 = c0v3.A01();
        }
        Object obj = c20430poA01.A02;
        synchronized (obj) {
            C20430po.A05(c20430poA01, str, 3, 80, false);
            C20430po.A02(c20430poA01);
        }
        synchronized (obj) {
            if (str2.length() < 80) {
                C20430po.A05(c20430poA01, str2, 85, 80, false);
            } else {
                String strSubstring2 = str2.substring(0, 80);
                strSubstring = str2.substring(80);
                C20430po.A05(c20430poA01, strSubstring2, 85, 80, false);
            }
            C20430po.A05(c20430poA01, strSubstring, 622, StringTreeSet.OFFSET_BASE_ENCODING, false);
            String str3 = c20430poA01.A00;
            if (str3 != null) {
                C20430po.A05(c20430poA01, str3, 1778, 207, false);
            }
            C20430po.A02(c20430poA01);
            c20430poA01.A00 = str2;
        }
        C21660s1 c21660s1 = C19510oB.A04;
        if (c21660s1 != null) {
            c21660s1.A04 = str;
            c21660s1.A03 = str2;
            c21660s1.A01 = SystemClock.uptimeMillis();
        }
        synchronized (C19510oB.class) {
            if (!str2.equals(C19510oB.A05)) {
                C19510oB.A05 = str2;
                final HashSet hashSet = new HashSet(C19510oB.A01);
                C19510oB.A03.execute(new Runnable() { // from class: X.0Do
                    public static final String __redex_internal_original_name = "GlobalAppState$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        HashSet hashSet2 = hashSet;
                        String str4 = str2;
                        boolean z = C19510oB.A06;
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19490o9) it.next()).C2z(str4);
                        }
                    }
                });
            }
        }
        c20430poA01.A08(SystemClock.uptimeMillis());
        Iterator it = this.A02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onEndpointChanged");
        }
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0O;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        A03 = this;
    }

    public C22840u7(C19740oc c19740oc, C0v3 c0v3) {
        this.A01 = c0v3;
        this.A00 = c19740oc;
        C19510oB.A04(this, false);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
