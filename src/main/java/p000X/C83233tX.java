package p000X;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.DeadObjectException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.Executor;

/* renamed from: X.3tX */
/* loaded from: classes3.dex */
public final class C83233tX {
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final EnumC32161Yh A07;
    public final C15Q A08;
    public EnumC32161Yh A00 = null;
    public final C0M4 A0A = new C271818c(131073);
    public final C0M4 A09 = new C271818c(132530);
    public final C0M4 A06 = new C271818c(131194);

    public C83233tX() {
        EnumC32161Yh enumC32161Yh = null;
        C271818c c271818c = new C271818c(13);
        this.A04 = c271818c;
        this.A02 = new C271818c(16413);
        this.A03 = new C271818c(14);
        this.A01 = new C271818c(16709);
        this.A05 = new C271818c(32945);
        this.A08 = new C15Q() { // from class: X.3tY
            @Override // p000X.C15Q
            public void Csz(FbUserSession fbUserSession) {
                this.A00.A03(fbUserSession);
            }
        };
        if (((C0G3) c271818c.get()).A03()) {
            ((Executor) this.A02.get()).execute(new Runnable() { // from class: X.3tZ
                public static final String __redex_internal_original_name = "PushServiceSelector$2";

                @Override // java.lang.Runnable
                public void run() {
                    C83233tX c83233tX = this.A00;
                    ((C0HU) c83233tX.A03.get()).A00(c83233tX.A08);
                }
            });
        }
        if (!A01() && !A02()) {
            enumC32161Yh = EnumC32161Yh.FCM;
        }
        this.A07 = enumC32161Yh;
    }

    private synchronized EnumC32161Yh A00(FbUserSession fbUserSession) {
        EnumC32161Yh enumC32161Yh;
        C0M4 c0m4 = this.A04;
        c0m4.get();
        if (((C0G3) c0m4.get()).A04(fbUserSession)) {
            this.A00 = EnumC32161Yh.FBNS_LITE;
            ((InterfaceC165397nt) this.A0A.get()).AFB();
        } else {
            ((InterfaceC165397nt) this.A09.get()).AFB();
            if (((FbSharedPreferences) ((C88904Cn) this.A05.get()).A00.get()).Ac7(C88904Cn.A01, false)) {
                enumC32161Yh = EnumC32161Yh.FBNS;
            } else {
                ((InterfaceC165397nt) this.A0A.get()).AFB();
                enumC32161Yh = null;
            }
            this.A00 = enumC32161Yh;
        }
        return this.A00;
    }

    public static boolean A01() {
        return "Amazon".equals(Build.MANUFACTURER) || "SD4930UR".equals(Build.MODEL);
    }

    public static boolean A02() {
        return "Nokia".equals(Build.MANUFACTURER) && !"N1".equals(Build.MODEL);
    }

    public C0SN A03(FbUserSession fbUserSession) {
        EnumC32161Yh enumC32161Yh;
        EnumC32161Yh enumC32161YhA00;
        C0SN c0sn = new C0SN(0);
        if (A01()) {
            enumC32161Yh = EnumC32161Yh.ADM;
        } else if (A02()) {
            enumC32161Yh = EnumC32161Yh.NNA;
        } else {
            enumC32161Yh = this.A07;
            C0CO.A02(enumC32161Yh);
        }
        c0sn.add(enumC32161Yh);
        if (!A01() && !A02() && (enumC32161YhA00 = A00(fbUserSession)) != null) {
            c0sn.add(enumC32161YhA00);
        }
        c0sn.toString();
        return c0sn;
    }

    public void A04(final String str, final Class... clsArr) {
        final FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        ((Executor) this.A02.get()).execute(new Runnable() { // from class: X.5PU
            public static final String __redex_internal_original_name = "PushServiceSelector$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C83233tX c83233tX = this;
                Class[] clsArr2 = clsArr;
                String str2 = str;
                for (Class cls : clsArr2) {
                    ComponentName componentName = new ComponentName(FbInjector.A00(), (Class<?>) cls);
                    C071709r c071709r = C071709r.A02;
                    C0M4 c0m4 = c83233tX.A06;
                    try {
                    } catch (RuntimeException e) {
                        if (!(e.getCause() instanceof DeadObjectException)) {
                            throw e;
                        }
                        C0NH c0nh = c071709r.A01;
                        if (c0nh != null) {
                            c0nh.softReport(AnonymousClass000.A00(103), "getComponentEnabledSetting DeadObjectException", e);
                        }
                    }
                    if (1 == ((PackageManager) c0m4.get()).getComponentEnabledSetting(componentName)) {
                        componentName.toString();
                    } else {
                        if (str2 == null || C0Nt.A04(((AbstractC18840mw) c83233tX.A01.get()).A01, str2)) {
                            try {
                                ((PackageManager) c0m4.get()).setComponentEnabledSetting(componentName, 1, 1);
                            } catch (RuntimeException e2) {
                                if (!(e2.getCause() instanceof DeadObjectException)) {
                                    throw e2;
                                }
                                C0NH c0nh2 = c071709r.A01;
                                if (c0nh2 != null) {
                                    c0nh2.softReport(AnonymousClass000.A00(103), "setComponentEnabledSetting DeadObjectException", e2);
                                }
                            }
                            componentName.toString();
                        }
                        C18960nH.A0C(C83233tX.class, "Component: %s bypass update to state enabled", componentName.toString());
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0018 A[FALL_THROUGH, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(EnumC32161Yh enumC32161Yh) {
        EnumC32161Yh enumC32161YhA00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        switch (enumC32161Yh) {
            case ADM:
                return A01();
            case NNA:
                return A02();
            case FCM:
            case GCM:
            case GCM_V3:
                enumC32161YhA00 = this.A07;
                break;
            case FBNS:
            case FBNS_LITE:
                if (!A01() && !A02()) {
                    enumC32161YhA00 = A00(fbUserSessionA06);
                    break;
                }
                break;
            default:
                return false;
        }
        if (enumC32161Yh == enumC32161YhA00) {
            return true;
        }
    }
}
