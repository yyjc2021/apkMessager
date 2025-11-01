package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5aW */
/* loaded from: classes4.dex */
public final class C114775aW extends L8G {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;
    public final C114785aX A08;

    public C114775aW() {
        super(new L84(1), new C187288rW(3), new C187288rW(4));
        this.A04 = C273518x.A00(131141);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 98373);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A07 = contextA002;
        this.A01 = C27791Ba.A00(contextA002, 131211);
        this.A06 = C27791Ba.A00(contextA002, 131203);
        this.A00 = C273518x.A00(65725);
        this.A05 = C273318u.A00(68802);
        this.A03 = C273518x.A00(83138);
        this.A08 = new C17340kF() { // from class: X.5aX
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float A00(Context context, Uri uri, C114775aW c114775aW) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C4GG c4ggA0e = C18N.A0e(AbstractC114765aV.A00);
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            C24750yX.A0F(strA0h);
            C78833lS c78833lSA0B = c114775aW.A0B(strA0h);
            if (c78833lSA0B != null && uri.equals(c78833lSA0B.A01(context))) {
                if (strA0h == null) {
                    return 1.0f;
                }
                switch (strA0h.hashCode()) {
                    case -1690710689:
                        str5 = "messagekid";
                        return strA0h.equals(str5) ? 0.15f : 0.2f;
                    case -1606828125:
                        if (strA0h.equals("doubleknock")) {
                            return 0.175f;
                        }
                        break;
                    case -1494521591:
                        if (strA0h.equals("singlepop")) {
                            return 0.35f;
                        }
                        break;
                    case -1323665194:
                        str3 = "dreamy";
                        if (strA0h.equals(str3)) {
                            return 0.3f;
                        }
                        break;
                    case -1082154559:
                        str5 = "fanfare";
                        if (strA0h.equals(str5)) {
                        }
                        break;
                    case -1010578843:
                        str4 = "openup";
                        if (!strA0h.equals(str4)) {
                            return 0.25f;
                        }
                        break;
                    case -901890033:
                        str3 = "sizzle";
                        if (strA0h.equals(str3)) {
                        }
                        break;
                    case -806135584:
                        str2 = "doublepop";
                        if (!strA0h.equals(str2)) {
                            return 0.4f;
                        }
                        break;
                    case -701784216:
                        str = "zipzap";
                        if (strA0h.equals(str)) {
                            return 0.1f;
                        }
                        break;
                    case -341289037:
                        if (strA0h.equals("resonate")) {
                            return 0.015f;
                        }
                        break;
                    case -81857902:
                        str3 = "vibration";
                        if (strA0h.equals(str3)) {
                        }
                        break;
                    case 114595:
                        str = "tap";
                        if (strA0h.equals(str)) {
                        }
                        break;
                    case 3441010:
                        str = "ping";
                        if (strA0h.equals(str)) {
                        }
                        break;
                    case 93745868:
                        if (strA0h.equals("birde")) {
                            return 0.075f;
                        }
                        break;
                    case 99162322:
                        str2 = "hello";
                        if (!strA0h.equals(str2)) {
                        }
                        break;
                    case 107027353:
                        str5 = "pulse";
                        if (strA0h.equals(str5)) {
                        }
                        break;
                    case 901835663:
                        str4 = "triple pop";
                        if (!strA0h.equals(str4)) {
                        }
                        break;
                    case 1316697938:
                        str = "whistle";
                        if (strA0h.equals(str)) {
                        }
                        break;
                    case 1936513698:
                        str = "crickets";
                        if (strA0h.equals(str)) {
                        }
                        break;
                }
            }
        }
        return 1.0f;
    }

    public static final C1288265b A01(C114775aW c114775aW, String str, float f) {
        if (c114775aW.A0D()) {
            return c114775aW.A07(str, f);
        }
        return null;
    }

    @NeverInline
    public static final void A02(C114775aW c114775aW, String str, String str2) {
        if (c114775aW.A0D()) {
            C114785aX c114785aX = c114775aW.A08;
            if (c114785aX.A03(str2) == null) {
                c114785aX.A05(str2, str2);
                c114775aW.A0A(str);
            }
        }
    }

    public static final boolean A03(C114775aW c114775aW) {
        C114685aL c114685aL = (C114685aL) C273418w.A0D(c114775aW.A03);
        return (c114685aL.A01 ? c114685aL.A05.get() : ((AudioManager) C273418w.A0D(c114685aL.A02)).getStreamVolume(1)) > 0;
    }

    public final C78833lS A0B(String str) {
        C24750yX.A0G(str, 0);
        C3lQ c3lQA09 = A09(str);
        C24750yX.A0C(c3lQA09);
        if (c3lQA09 instanceof C78833lS) {
            return (C78833lS) c3lQA09;
        }
        return null;
    }

    @NeverInline
    public void A0C(String str) {
        if (A0D()) {
            A0A(str);
        }
    }

    public final boolean A0D() {
        C0M4 c0m4 = this.A04.A00;
        return (c0m4.get() == C02P.A0Q || c0m4.get() == C02P.A0j) && ((C51032No) C273418w.A0D(this.A02)).A00() && AbstractC93754aD.A1X(this.A00) && A03(this);
    }
}
