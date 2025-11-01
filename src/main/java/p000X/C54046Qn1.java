package p000X;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Qn1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54046Qn1 {
    public final C273418w A0D = C273518x.A00(65723);
    public final C273418w A0E = AbstractC93734aB.A0d();
    public final C0Js A0B = (C0Js) C272118f.A01(65751);
    public final C273418w A0C = C273518x.A00(148559);
    public long A09 = Long.MIN_VALUE;
    public long A07 = Long.MIN_VALUE;
    public long A08 = Long.MIN_VALUE;
    public long A0A = Long.MIN_VALUE;
    public int A00 = Integer.MIN_VALUE;
    public int A01 = Integer.MIN_VALUE;
    public int A02 = Integer.MIN_VALUE;
    public int A03 = Integer.MIN_VALUE;
    public int A04 = Integer.MIN_VALUE;
    public int A05 = Integer.MIN_VALUE;
    public int A06 = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC62122ri A00(C54046Qn1 c54046Qn1, String str) {
        boolean zHasSystemFeature;
        boolean z;
        boolean zIsWifiEnabled;
        boolean zIsScanAlwaysAvailable;
        C35291fi c35291fi = (C35291fi) C273418w.A0D(c54046Qn1.A0D);
        if (C51581Ovn.A00 == null) {
            synchronized (C51581Ovn.class) {
                if (C51581Ovn.A00 == null) {
                    C51581Ovn.A00 = new C51581Ovn(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C51581Ovn.A00.A00.A3q(str);
        if (!abstractC62122riA3q.A0C()) {
            return null;
        }
        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "foreground_location");
        QHU qhu = (QHU) C273418w.A0D(c54046Qn1.A0C);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        String strA00 = AbstractC93724aA.A00(1288);
        C112915Rb c112915RbA02 = ((C99214kJ) C273418w.A0D(qhu.A00)).A02(C0RG.A0C, false);
        C2L6 c2l62 = new C2L6(c38941mF);
        c2l62.A0r("state", AbstractC47171Mdb.A00(c112915RbA02.A01));
        Set set = c112915RbA02.A03;
        C24750yX.A0B(set);
        Set set2 = c112915RbA02.A02;
        C24750yX.A0B(set2);
        C2L6 c2l63 = new C2L6(c38941mF);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c2l63.A0s(AnonymousClass001.A0h(it), true);
        }
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            c2l63.A0s(AnonymousClass001.A0h(it2), false);
        }
        c2l62.A0i(c2l63, "available_providers_enabled");
        c2l6.A0i(c2l62, strA00);
        C2L6 c2l64 = new C2L6(c38941mF);
        C0M4 c0m4 = qhu.A01.A00;
        try {
            zHasSystemFeature = ((C42A) c0m4.get()).A00.getPackageManager().hasSystemFeature("android.hardware.wifi");
        } catch (Exception unused) {
            zHasSystemFeature = false;
        }
        c2l64.A0s("available", zHasSystemFeature);
        C42A c42a = (C42A) c0m4.get();
        String strA002 = AbstractC76793hO.A00(132);
        Context context = c42a.A00;
        if (context.checkCallingOrSelfPermission(strA002) == 0 && C42A.A00(c42a)) {
            int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("android.permission.CHANGE_WIFI_STATE");
            z = true;
            if (iCheckCallingOrSelfPermission != 0) {
            }
        } else {
            z = false;
        }
        c2l64.A0s("has_permission", z);
        c2l64.A0s("supports_timestamps", true);
        try {
            zIsWifiEnabled = ((WifiManager) ((C42A) c0m4.get()).A00.getSystemService("wifi")).isWifiEnabled();
        } catch (SecurityException unused2) {
            zIsWifiEnabled = false;
        }
        c2l64.A0s("enabled", zIsWifiEnabled);
        try {
            zIsScanAlwaysAvailable = ((WifiManager) ((C42A) c0m4.get()).A00.getSystemService("wifi")).isScanAlwaysAvailable();
        } catch (SecurityException unused3) {
            zIsScanAlwaysAvailable = false;
        }
        String string = Boolean.toString(zIsScanAlwaysAvailable);
        C24750yX.A0C(string);
        c2l64.A0r("can_always_scan", string);
        c2l6.A0i(c2l64, "wifi_status");
        abstractC62122riA3q.A04(c2l6, C18M.A00(399));
        long j = c54046Qn1.A09;
        if (j != Long.MIN_VALUE) {
            abstractC62122riA3q.A08("session_id", j);
        }
        long j2 = c54046Qn1.A07;
        if (j2 == Long.MIN_VALUE) {
            return abstractC62122riA3q;
        }
        abstractC62122riA3q.A08(TraceFieldType.RequestID, j2);
        return abstractC62122riA3q;
    }

    public static final void A01(AbstractC62122ri abstractC62122ri, C54046Qn1 c54046Qn1, C48212Mw1 c48212Mw1, Throwable th, Throwable th2, long j, long j2) {
        C2L6 c2l6;
        C2L6 c2l62;
        C2L6 c2l63;
        C2L6 c2l64;
        String simpleName;
        String str;
        Class<?> cls;
        String simpleName2;
        String str2;
        Class<?> cls2;
        abstractC62122ri.A08("scan_duration_ms", j - c54046Qn1.A08);
        if (c48212Mw1 != null) {
            C48673NGf c48673NGf = c48212Mw1.A01;
            if (c48673NGf == null) {
                c2l6 = null;
            } else {
                c2l6 = new C2L6(C38941mF.A00);
                c2l6.A0o("age_ms", C48308Mz1.A00(c48673NGf, j2, j));
                c2l6.A0q("accuracy_meters", c48673NGf.A02());
            }
            abstractC62122ri.A04(c2l6, "location_manager_result");
            List list = c48212Mw1.A0N;
            if (list == null) {
                c2l62 = null;
            } else {
                C38941mF c38941mF = C38941mF.A00;
                C77173i9 c77173i9 = new C77173i9(c38941mF);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c77173i9._children.add(new C2L9(j2 - ((C4UK) it.next()).A01));
                }
                c2l62 = new C2L6(c38941mF);
                c2l62.A0i(c77173i9, "ages_ms");
            }
            abstractC62122ri.A04(c2l62, "wifi_scan_result");
            if (c48212Mw1.A02 == null) {
                c2l63 = null;
            } else {
                c2l63 = new C2L6(C38941mF.A00);
                c2l63.A0s(AnonymousClass000.A00(305), true);
            }
            abstractC62122ri.A04(c2l63, "connected_wifi_result");
            C2L6 c2l65 = null;
            if (th == null) {
                c2l64 = null;
            } else {
                c2l64 = new C2L6(C38941mF.A00);
                c2l64.A0r("class", AnonymousClass001.A0X(th));
                if (th instanceof MM9) {
                    simpleName = ((MM9) th).type.toString();
                    str = "location_manager_exception_type";
                } else if (th instanceof ExecutionException) {
                    Throwable cause = th.getCause();
                    if (cause == null || (cls = cause.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                        simpleName = "";
                    }
                    str = "execution_exception_cause_class";
                }
                c2l64.A0r(str, simpleName);
            }
            abstractC62122ri.A04(c2l64, "location_manager_throwable");
            if (th2 != null) {
                c2l65 = new C2L6(C38941mF.A00);
                c2l65.A0r("class", AnonymousClass001.A0X(th2));
                if (th2 instanceof C52308PkN) {
                    simpleName2 = ((C52308PkN) th2).type.toString();
                    str2 = "wifi_scan_operation_exception_type";
                } else if (th2 instanceof ExecutionException) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null || (cls2 = cause2.getClass()) == null || (simpleName2 = cls2.getSimpleName()) == null) {
                        simpleName2 = "";
                    }
                    str2 = "execution_exception_cause_class";
                }
                c2l65.A0r(str2, simpleName2);
            }
            abstractC62122ri.A04(c2l65, "wifi_scan_throwable");
        }
    }

    public static final void A02(C54046Qn1 c54046Qn1, boolean z) {
        if (AnonymousClass001.A1N((c54046Qn1.A07 > Long.MIN_VALUE ? 1 : (c54046Qn1.A07 == Long.MIN_VALUE ? 0 : -1))) != z) {
            throw C18N.A0k();
        }
    }

    public static final void A03(C54046Qn1 c54046Qn1, boolean z) {
        if (AnonymousClass001.A1N((c54046Qn1.A08 > Long.MIN_VALUE ? 1 : (c54046Qn1.A08 == Long.MIN_VALUE ? 0 : -1))) != z) {
            throw C18N.A0k();
        }
    }

    public static final void A04(C54046Qn1 c54046Qn1, boolean z) {
        if (AnonymousClass001.A1N((c54046Qn1.A09 > Long.MIN_VALUE ? 1 : (c54046Qn1.A09 == Long.MIN_VALUE ? 0 : -1))) != z) {
            throw C18N.A0k();
        }
    }

    public static final void A05(C54046Qn1 c54046Qn1, boolean z) {
        if (AnonymousClass001.A1N((c54046Qn1.A0A > Long.MIN_VALUE ? 1 : (c54046Qn1.A0A == Long.MIN_VALUE ? 0 : -1))) != z) {
            throw C18N.A0k();
        }
    }

    public final void A06(C48212Mw1 c48212Mw1, Throwable th, Throwable th2) {
        try {
            A04(this, true);
            A02(this, true);
            A03(this, true);
            A05(this, false);
            this.A02++;
            C1BN.A09();
            AbstractC62122ri abstractC62122riA00 = A00(this, "fgl_scan_fail");
            if (abstractC62122riA00 != null) {
                long jNow = this.A0B.now();
                long jA00 = C273418w.A00(this.A0E);
                abstractC62122riA00.A08(ECE.A00(664), jNow - this.A07);
                A01(abstractC62122riA00, this, c48212Mw1, th, th2, jNow, jA00);
                abstractC62122riA00.A03();
            }
            this.A08 = Long.MIN_VALUE;
            this.A07 = Long.MIN_VALUE;
        } catch (IllegalStateException unused) {
        }
    }
}
