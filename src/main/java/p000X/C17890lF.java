package p000X;

import android.app.ActivityThread;
import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.0lF */
/* loaded from: classes.dex */
public final class C17890lF {
    public static volatile C17890lF A02;
    public final String A00;
    public final C17880lE A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.A00;
            String str2 = ((C17890lF) obj).A00;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 != null) {
                return false;
            }
        }
        return true;
    }

    public static C17890lF A00() {
        C17890lF c17890lF;
        C17890lF c17890lF2 = A02;
        if (c17890lF2 != null) {
            return c17890lF2;
        }
        synchronized (C17890lF.class) {
            c17890lF = A02;
            if (c17890lF == null) {
                ActivityThread activityThreadA00 = AbstractC17070ja.A00();
                if (activityThreadA00 != null) {
                    c17890lF = A01(activityThreadA00.getProcessName());
                    A02 = c17890lF;
                    if (TextUtils.isEmpty(c17890lF.A00)) {
                        Pair pairA00 = AbstractC17930lJ.A00("/proc/self/cmdline");
                        if (TextUtils.isEmpty((CharSequence) pairA00.first)) {
                            c17890lF = A02;
                        } else {
                            c17890lF = A01((String) pairA00.first);
                            A02 = c17890lF;
                        }
                    }
                } else {
                    c17890lF = new C17890lF(null, null);
                }
            }
        }
        return c17890lF;
    }

    public static C17890lF A01(String str) {
        String str2;
        if (str == null) {
            return new C17890lF(null, null);
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length > 1) {
            str2 = strArrSplit[1];
            if (str2 == null) {
                throw AnonymousClass001.A0L("Invalid name");
            }
        } else {
            str2 = "";
        }
        return new C17890lF("".equals(str2) ? C17880lE.A01 : new C17880lE(str2), str);
    }

    public String A03() {
        if (this.A00 == null) {
            return "<unknown>";
        }
        if (A05()) {
            return "<default>";
        }
        C17880lE c17880lE = this.A01;
        if (c17880lE != null) {
            return c17880lE.A00;
        }
        return null;
    }

    public String A04() {
        C17880lE c17880lE = this.A01;
        if (c17880lE != null) {
            return c17880lE.A00;
        }
        return null;
    }

    public boolean A05() {
        return C17880lE.A01.equals(this.A01);
    }

    public int hashCode() {
        String str = this.A00;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        String str = this.A00;
        return str == null ? "<unknown>" : str;
    }

    public C17890lF(C17880lE c17880lE, String str) {
        this.A00 = str;
        this.A01 = c17880lE;
    }

    public static boolean A02() {
        int iMyUid = Process.myUid() % LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
        return 99000 <= iMyUid ? iMyUid <= 99999 : 90000 <= iMyUid;
    }

    public C17890lF() {
        this(null, null);
    }
}
