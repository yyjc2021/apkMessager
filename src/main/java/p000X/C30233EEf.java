package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import java.util.Map;

/* renamed from: X.EEf */
/* loaded from: classes7.dex */
public final class C30233EEf {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public Map A04;
    public Map A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public volatile int A09;
    public volatile String A0A;

    public static final int A00(C30233EEf c30233EEf) {
        String str = c30233EEf.A0A;
        return (C24750yX.areEqual(str, C2B8.A0e._loggingName) || C24750yX.areEqual(str, C2B8.A0d._loggingName) || C24750yX.areEqual(str, C2B8.A0Y._loggingName) || C24750yX.areEqual(str, C2B8.A0a._loggingName)) ? 282133973 : 282139155;
    }

    public static final QuickPerformanceLogger A01(C30233EEf c30233EEf) {
        return C273418w.A0C(c30233EEf.A02);
    }

    public static final void A02(C30233EEf c30233EEf) {
        C273418w.A0G(c30233EEf.A03);
        if (C18N.A1X(C1CO.A05(c30233EEf.A01), 72341976708161611L)) {
            return;
        }
        A03(c30233EEf, (short) 4);
    }

    public static void A03(C30233EEf c30233EEf, short s) {
        A04(c30233EEf, s);
        A01(c30233EEf).markerEnd(A00(c30233EEf), c30233EEf.A09, s);
        c30233EEf.A09 = -1;
        c30233EEf.A05.clear();
        c30233EEf.A04.clear();
        c30233EEf.A07 = false;
        c30233EEf.A08 = false;
        c30233EEf.A06 = false;
        c30233EEf.A00 = -1;
    }

    public static final void A04(C30233EEf c30233EEf, short s) {
        C273418w.A0G(c30233EEf.A03);
        if (C18N.A1X(C1CO.A05(c30233EEf.A01), 72341615931301177L)) {
            components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndWithActionIdNative(A00(c30233EEf), c30233EEf.A09, s);
        }
    }

    public final void A05(int i, String str, boolean z, boolean z2, int i2, boolean z3) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i3;
        String str2;
        C24750yX.A0G(str, 0);
        if (this.A09 != str.hashCode()) {
            A02(this);
            return;
        }
        int iA00 = A00(this);
        if (z && !this.A07) {
            this.A07 = true;
            C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "primary_fetch_count", i2);
            C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "primary_fetch_end");
            C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "remote_headerless_fetch_count", i);
            int i4 = this.A00;
            if (i4 != -1) {
                int i5 = i - i4;
                if (i5 < 0) {
                    i5 = 0;
                }
                C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "remote_headerless_unique_fetch_count", i5);
                return;
            }
            return;
        }
        if (z2 && !this.A08) {
            this.A08 = true;
            C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "secondary_fetch_count", i2);
            quickPerformanceLoggerA0C = C273418w.A0C(this.A02);
            i3 = this.A09;
            str2 = "secondary_fetch_end";
        } else {
            if (!z3 || this.A06) {
                return;
            }
            this.A06 = true;
            C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "meta_ai_fetch_count", i2);
            quickPerformanceLoggerA0C = C273418w.A0C(this.A02);
            i3 = this.A09;
            str2 = "meta_ai_fetch_end";
        }
        quickPerformanceLoggerA0C.markerPoint(iA00, i3, str2);
    }

    public final void A06(String str) {
        C24750yX.A0G(str, 0);
        if (this.A09 != str.hashCode()) {
            A02(this);
            return;
        }
        int iA00 = A00(this);
        C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "local_fetch_start");
        C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "primary_fetch_start");
        C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "secondary_fetch_start");
        C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "meta_ai_fetch_start");
    }

    public final void A07(String str, int i) {
        if (this.A09 != str.hashCode()) {
            A02(this);
            return;
        }
        this.A00 = i;
        int iA00 = A00(this);
        C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "local_fetch_count", i);
        C273418w.A0C(this.A02).markerPoint(iA00, this.A09, "local_fetch_end");
    }

    public final void A08(String str, Integer num) {
        C24750yX.A0I(str, num);
        if (this.A09 != str.hashCode()) {
            A02(this);
        } else {
            C273418w.A0C(this.A02).markerAnnotate(A00(this), this.A09, "fail_reason", num.intValue() != 0 ? "network_fail" : "network_timeout");
            A03(this, (short) 3);
        }
    }

    public final void A09(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (this.A09 != str.hashCode()) {
            A02(this);
            return;
        }
        if ("local_fetch".equals(str2)) {
            C273418w.A0C(this.A02).markerPoint(A00(this), this.A09, AbstractC10760Rg.A0Z(str2, "_model_xform_end"));
        }
        if ("remote_fetch".equals(str2)) {
            String strA0Z = AbstractC10760Rg.A0Z(str2, "_model_xform");
            Map map = this.A04;
            int iA03 = C18P.A03(C18N.A0m(strA0Z, map));
            C18N.A1N(strA0Z, map, iA03 + 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (iA03 == 0) {
                sbA0k.append(strA0Z);
            } else {
                sbA0k.append(strA0Z);
                sbA0k.append('_');
                sbA0k.append(iA03);
            }
            C273418w.A0C(this.A02).markerPoint(A00(this), this.A09, AnonymousClass001.A0e("_end", sbA0k));
        }
    }

    public final void A0A(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (this.A09 != str.hashCode()) {
            A02(this);
            return;
        }
        if ("local_fetch".equals(str2)) {
            C273418w.A0C(this.A02).markerPoint(A00(this), this.A09, AbstractC10760Rg.A0Z(str2, "_model_xform_start"));
        }
        if ("remote_fetch".equals(str2)) {
            String strA0Z = AbstractC10760Rg.A0Z(str2, "_model_xform");
            Map map = this.A05;
            int iA03 = C18P.A03(C18N.A0m(strA0Z, map));
            C18N.A1N(strA0Z, map, iA03 + 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (iA03 == 0) {
                sbA0k.append(strA0Z);
            } else {
                sbA0k.append(strA0Z);
                sbA0k.append('_');
                sbA0k.append(iA03);
            }
            C273418w.A0C(this.A02).markerPoint(A00(this), this.A09, AnonymousClass001.A0e("_start", sbA0k));
        }
    }

    public final void A0B(String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        if (!C24750yX.areEqual(this.A0A, str2)) {
            C273418w.A0C(this.A02).markerAnnotate(A00(this), this.A09, "cancel_reason", "switch_surface");
            C273418w.A0C(this.A02).endAllInstancesOfMarker(A00(this), (short) 4);
            this.A0A = str2;
        }
        int i = this.A09;
        int iHashCode = str.hashCode();
        if (i != iHashCode || z) {
            C273418w.A0C(this.A02).markerAnnotate(A00(this), this.A09, "cancel_reason", "new_query");
            A03(this, (short) 4);
        }
        this.A09 = iHashCode;
        if (z) {
            str2 = "null_state";
        }
        int iA00 = A00(this);
        C273418w.A0C(this.A02).markerStart(iA00, this.A09, true);
        C273418w.A0G(this.A03);
        if (C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72341615931301177L) && str2.equals(C2B8.A0S._loggingName)) {
            components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerStartNative(iA00, this.A09, 32832, "MCIQPLTTR");
        }
        C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 15);
        C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "surface", str2);
        C273418w.A0C(this.A02).markerAnnotate(iA00, this.A09, "query_length", str.length());
    }
}
