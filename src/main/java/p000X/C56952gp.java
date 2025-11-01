package p000X;

import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.2gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56952gp {
    public final TelephonyManager A00;
    public final C56942go A01;
    public final C56932gn A02;
    public final InterfaceC12750aj A03;
    public final InterfaceC12750aj A04;

    public C56952gp(TelephonyManager telephonyManager, C56942go c56942go, C56932gn c56932gn, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2) {
        this.A00 = telephonyManager;
        this.A02 = c56932gn;
        this.A01 = c56942go;
        this.A03 = interfaceC12750aj;
        this.A04 = interfaceC12750aj2;
    }

    private void A00(String str, String str2, boolean z) {
        InterfaceC12750aj interfaceC12750aj = this.A03;
        if (interfaceC12750aj != null) {
            ((C59522mu) interfaceC12750aj.get()).A00(null, "SafeTelephonyManager", str, str2, null, null, z);
        }
    }

    public static boolean A01(C56952gp c56952gp) {
        if (c56952gp.A01 == null || Build.VERSION.SDK_INT < 29) {
            return false;
        }
        return !C19510oB.A08();
    }

    public static boolean A02(C56952gp c56952gp) {
        InterfaceC12750aj interfaceC12750aj = c56952gp.A04;
        if (interfaceC12750aj == null) {
            return false;
        }
        C59542mx c59542mx = (C59542mx) interfaceC12750aj.get();
        return c59542mx.A00.getApplicationInfo().targetSdkVersion >= 29 ? c59542mx.A02() : c59542mx.A01();
    }

    public int A03() {
        return this.A00.getActiveModemCount();
    }

    @NeverInline
    public int A04() {
        try {
            return this.A00.getCallState();
        } catch (SecurityException e) {
            C18960nH.A0J("SafeTelephonyManager", "getCallState: Caught Security Exception ", e);
            return 0;
        }
    }

    public int A05() {
        if (Build.VERSION.SDK_INT < 30) {
            return this.A00.getNetworkType();
        }
        try {
            return this.A00.getDataNetworkType();
        } catch (SecurityException unused) {
            return 0;
        }
    }

    public int A06() {
        return this.A00.getSimSpecificCarrierId();
    }

    public CellLocation A07(String str) {
        String str2;
        CellLocation cellLocation = null;
        if (A01(this)) {
            A00("getCellLocation", str, true);
        } else if (A02(this)) {
            A00("getCellLocation", str, false);
            try {
                TelephonyManager telephonyManager = this.A00;
                C0ET.A00();
                try {
                    cellLocation = telephonyManager.getCellLocation();
                    return cellLocation;
                } catch (Exception unused) {
                    return cellLocation;
                }
            } catch (NullPointerException e) {
                e = e;
                str2 = "getCellLocation failed due to NullPointerException";
                C18960nH.A0H("SafeTelephonyManager", str2, e);
                return cellLocation;
            } catch (SecurityException e2) {
                e = e2;
                str2 = "getCellLocation failed due to SecurityException";
                C18960nH.A0H("SafeTelephonyManager", str2, e);
                return cellLocation;
            }
        }
        return null;
    }

    public List A08(String str) {
        ArrayList arrayListA0t = null;
        if (A01(this)) {
            A00("getAllCellInfo", str, true);
            return null;
        }
        A00("getAllCellInfo", str, false);
        try {
            TelephonyManager telephonyManager = this.A00;
            C0ET.A00();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo != null) {
                return allCellInfo;
            }
            arrayListA0t = AnonymousClass001.A0t();
            return arrayListA0t;
        } catch (SecurityException unused) {
            return arrayListA0t;
        }
    }

    public void A09(PhoneStateListener phoneStateListener, int i) {
        String str;
        if ((i & 1040) != 0 && (!A02(this) || A01(this))) {
            i = i & (-1025) & (-17);
        }
        if ((i & 1) != 0) {
            if (A01(this)) {
                i &= -2;
            } else {
                A02(this);
            }
        }
        try {
            this.A00.listen(phoneStateListener, i);
        } catch (IllegalStateException e) {
            e = e;
            str = "Failed to register listener due to exceeded limit: ";
            C18960nH.A0H("SafeTelephonyManager", str, e);
        } catch (NullPointerException e2) {
            e = e2;
            str = "A null pointer exception is thrown here because a SELinux 'find' permission is required to access the access an object in the telelphony registry. ";
            C18960nH.A0H("SafeTelephonyManager", str, e);
        } catch (SecurityException e3) {
            e = e3;
            str = "Listen: Caught Security Exception ";
            C18960nH.A0H("SafeTelephonyManager", str, e);
        }
    }

    public void A0A(TelephonyCallback telephonyCallback) {
        this.A00.unregisterTelephonyCallback(telephonyCallback);
    }

    public void A0B(Executor executor, TelephonyCallback telephonyCallback) {
        String str;
        try {
            this.A00.registerTelephonyCallback(executor, telephonyCallback);
        } catch (IllegalStateException e) {
            e = e;
            str = "registerTelephonyCallback: Caught IllegalStateException ";
            C18960nH.A0J("SafeTelephonyManager", str, e);
        } catch (SecurityException e2) {
            e = e2;
            str = "registerTelephonyCallback: Caught Security Exception ";
            C18960nH.A0J("SafeTelephonyManager", str, e);
        }
    }

    public void A0C(Executor executor, TelephonyCallback telephonyCallback) {
        String str;
        try {
            this.A00.registerTelephonyCallback(2, executor, telephonyCallback);
        } catch (IllegalStateException e) {
            e = e;
            str = "registerTelephonyCallbackIncludeLocationData: Caught IllegalStateException ";
            C18960nH.A0J("SafeTelephonyManager", str, e);
        } catch (SecurityException e2) {
            e = e2;
            str = "registerTelephonyCallbackIncludeLocationData: Caught Security Exception ";
            C18960nH.A0J("SafeTelephonyManager", str, e);
        }
    }

    public void A0D(Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (A01(this)) {
            A00("requestCellInfoUpdate", "CellDiagnostics", true);
            return;
        }
        A00("requestCellInfoUpdate", "CellDiagnostics", false);
        try {
            this.A00.requestCellInfoUpdate(executor, cellInfoCallback);
        } catch (NullPointerException | SecurityException unused) {
        }
    }

    public boolean A0E() {
        return this.A00.isDataRoamingEnabled();
    }
}
