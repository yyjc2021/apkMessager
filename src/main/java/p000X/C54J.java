package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.54J, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54J implements InterfaceC163537kc, InterfaceC162187iK {
    public final InterfaceC90384Js A00;
    public final InterfaceC90694Lb A01;
    public final C4KU A02;
    public final ExecutorService A03;
    public final InterfaceC90384Js A04;
    public final InterfaceC90384Js A05;
    public final InterfaceC90384Js A06;
    public final InterfaceC90384Js A07;
    public final InterfaceC90384Js A08;
    public final InterfaceC90384Js A09;
    public final InterfaceC90384Js A0A;
    public final C0Js A0B;
    public final InterfaceC88984Cy A0C;
    public final C2A3 A0D;
    public final ScheduledExecutorService A0E;

    public C54J(InterfaceC90384Js interfaceC90384Js, InterfaceC90384Js interfaceC90384Js2, InterfaceC90384Js interfaceC90384Js3, InterfaceC90384Js interfaceC90384Js4, InterfaceC90384Js interfaceC90384Js5, InterfaceC90384Js interfaceC90384Js6, InterfaceC90384Js interfaceC90384Js7, C0Js c0Js, InterfaceC90694Lb interfaceC90694Lb, C4KU c4ku, InterfaceC88984Cy interfaceC88984Cy, C2A3 c2a3, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(interfaceC90694Lb, 1);
        C24750yX.A0G(scheduledExecutorService, 2);
        C24750yX.A0G(c0Js, 4);
        C24750yX.A0G(c4ku, 5);
        this.A01 = interfaceC90694Lb;
        this.A0E = scheduledExecutorService;
        this.A03 = executorService;
        this.A0B = c0Js;
        this.A02 = c4ku;
        this.A0C = interfaceC88984Cy;
        this.A00 = interfaceC90384Js;
        this.A07 = interfaceC90384Js2;
        this.A08 = interfaceC90384Js3;
        this.A09 = interfaceC90384Js4;
        this.A06 = interfaceC90384Js5;
        this.A04 = interfaceC90384Js6;
        this.A05 = interfaceC90384Js7;
        this.A0D = c2a3;
        InterfaceC90384Js interfaceC90384Js8 = AbstractC33501c9.A00;
        C24750yX.A0D(interfaceC90384Js8);
        this.A0A = interfaceC90384Js8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C50907Ogn A00(Bitmap.Config config, C53F c53f, C110695Gz c110695Gz) {
        InterfaceC55966RtO k7s;
        C50906Ogm c50906Ogm;
        C52640Pqm c52640Pqm;
        C27803D5d c27803D5d;
        boolean z;
        String str;
        C40211J4z c40211J4zA01;
        Bitmap.Config config2 = config;
        InterfaceC164937n0 interfaceC164937n0 = c110695Gz.A04;
        AnonymousClass667 anonymousClass667AWY = this.A01.AWY(new Rect(0, 0, interfaceC164937n0.getWidth(), interfaceC164937n0.getHeight()), c110695Gz);
        C1521279u c1521279u = new C1521279u();
        c1521279u.A00 = anonymousClass667AWY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA01 = AnonymousClass001.A01(this.A00.get());
        if (iA01 != 0) {
            boolean z2 = true;
            if (iA01 == 1) {
                c40211J4zA01 = A01(c110695Gz);
            } else if (iA01 != 2) {
                k7s = iA01 == 3 ? new K7S() : new C158607cE();
            } else {
                c40211J4zA01 = A01(c110695Gz);
                z2 = false;
            }
            K7R k7r = new K7R();
            k7r.A01 = c40211J4zA01;
            k7r.A02 = z2;
            k7r.A00 = new SparseArray();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            k7s = k7r;
        }
        InterfaceC55966RtO interfaceC55966RtO = k7s;
        InterfaceC90384Js interfaceC90384Js = this.A09;
        Object obj = interfaceC90384Js.get();
        C24750yX.A0C(obj);
        boolean zA1U = AnonymousClass001.A1U(obj);
        C152267Aj c152267Aj = new C152267Aj();
        c152267Aj.A00 = interfaceC55966RtO;
        c152267Aj.A01 = anonymousClass667AWY;
        c152267Aj.A04 = zA1U;
        C54402R4d c54402R4d = new C54402R4d(c152267Aj);
        c152267Aj.A02 = c54402R4d;
        c152267Aj.A03 = new C66B(anonymousClass667AWY, c54402R4d, zA1U);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object obj2 = this.A07.get();
        C24750yX.A0C(obj2);
        int iA012 = AnonymousClass001.A01(obj2);
        C53V c53v = null;
        if (iA012 > 0) {
            C54399R4a c54399R4a = new C54399R4a();
            c54399R4a.A00 = iA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C4KU c4ku = this.A02;
            if (config == null) {
                config2 = Bitmap.Config.ARGB_8888;
            }
            ExecutorService executorService = this.A03;
            c52640Pqm = new C52640Pqm();
            c52640Pqm.A03 = c4ku;
            c52640Pqm.A02 = c152267Aj;
            c52640Pqm.A00 = config2;
            c52640Pqm.A04 = executorService;
            c52640Pqm.A01 = new SparseArray();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50906Ogm = c54399R4a;
        } else {
            c50906Ogm = null;
            c52640Pqm = null;
        }
        if (c53f != null) {
            c53v = ((HTG) c53f).A05;
            c27803D5d = ((HTG) c53f).A02;
        } else {
            c27803D5d = null;
        }
        C50906Ogm c50906Ogm2 = c50906Ogm;
        if (C18P.A1U(interfaceC90384Js)) {
            String strA0s = c110695Gz.A02;
            C4KU c4ku2 = this.A02;
            Object obj3 = this.A04.get();
            C24750yX.A0C(obj3);
            int iA013 = AnonymousClass001.A01(obj3);
            Object obj4 = this.A05.get();
            C24750yX.A0C(obj4);
            int iA014 = AnonymousClass001.A01(obj4);
            C53546QNl c53546QNl = new C53546QNl();
            c53546QNl.A02 = c4ku2;
            c53546QNl.A01 = iA013;
            c53546QNl.A00 = iA014;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object obj5 = this.A06.get();
            C24750yX.A0C(obj5);
            boolean zA1U2 = AnonymousClass001.A1U(obj5);
            C50906Ogm c50906Ogm3 = new C50906Ogm();
            c50906Ogm3.A04 = c1521279u;
            c50906Ogm3.A08 = c152267Aj;
            c50906Ogm3.A07 = c53546QNl;
            c50906Ogm3.A0A = zA1U2;
            if (strA0s == null) {
                strA0s = AbstractC93744aC.A0s(c50906Ogm3);
            }
            c50906Ogm3.A09 = strA0s;
            c50906Ogm3.A01 = c1521279u.DLn();
            c50906Ogm3.A00 = c1521279u.BSB();
            long millis = TimeUnit.SECONDS.toMillis(1L) / (c1521279u.A00.A01 / c1521279u.getFrameCount());
            if (millis < 1) {
                millis = 1;
            }
            int i = (int) millis;
            c50906Ogm3.A03 = i;
            c50906Ogm3.A02 = i;
            c50906Ogm3.A05 = new QHP(c50906Ogm3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50906Ogm2 = c50906Ogm3;
        }
        C4KU c4ku3 = this.A02;
        Object obj6 = interfaceC90384Js.get();
        C24750yX.A0C(obj6);
        boolean zA1U3 = AnonymousClass001.A1U(obj6);
        C50909Ogp c50909Ogp = new C50909Ogp();
        c50909Ogp.A0I = c4ku3;
        c50909Ogp.A0A = interfaceC55966RtO;
        c50909Ogp.A09 = c1521279u;
        c50909Ogp.A0D = c152267Aj;
        c50909Ogp.A0N = zA1U3;
        c50909Ogp.A0B = c50906Ogm2;
        c50909Ogp.A0C = c52640Pqm;
        c50909Ogp.A0H = c53v;
        c50909Ogp.A0G = c27803D5d;
        if (c53v != null) {
            z = c53v.A02;
        }
        c50909Ogp.A0M = z;
        c50909Ogp.A0L = c53v != null && c53v.A01;
        float[] fArr = null;
        if (c53v != null && !z) {
            float f = c53v.A00;
            if (f == 0.0f) {
                fArr = c53v.A04;
            } else {
                fArr = new float[8];
                Arrays.fill(fArr, 0, 8, f);
            }
        }
        c50909Ogp.A0O = fArr;
        c50909Ogp.A05 = Bitmap.Config.ARGB_8888;
        c50909Ogp.A07 = new Paint(6);
        c50909Ogp.A08 = new Path();
        c50909Ogp.A06 = new Matrix();
        c50909Ogp.A03 = -1;
        c50909Ogp.A02 = -1;
        C27803D5d c27803D5d2 = c50909Ogp.A0G;
        if (c27803D5d2 != null && c27803D5d2.A00() && (str = c27803D5d2.A01) != null && str.length() != 0) {
            try {
                C7n7 c7n7 = (C7n7) C1075053c.A01().AK9("bitmap-animation-thumbnail");
                c50909Ogp.A0F = c7n7;
                if (c7n7 != null) {
                    try {
                        Uri uriA0F = AbstractC93734aB.A0F(str);
                        C53G c53g = new C53G(C53F.A0P);
                        ((HTF) c53g).A05 = c50909Ogp.A0H;
                        C53F c53f2 = new C53F(c53g);
                        C1076553s c1076553sA03 = C1075053c.A03();
                        Resources system = Resources.getSystem();
                        C24750yX.A0C(system);
                        C1075053c.A01().ATM(null, null, null, c7n7, c1076553sA03.A03(system, null, null, null, c53f2, C5LL.A01(uriA0F, null), "BitmapAnimationBackend", false), null, new C42424K7a(c50909Ogp, str), "BitmapAnimationBackend");
                    } catch (Exception e) {
                        AbstractC17300kB.A02(C50909Ogp.class, AbstractC10760Rg.A0Z("Failed to load thumbnail through Fresco: ", str), e);
                        C7n7 c7n72 = c50909Ogp.A0F;
                        if (c7n72 != null) {
                            C1075053c.A01().Cmq(c7n72);
                        }
                        c50909Ogp.A0F = null;
                    }
                }
            } catch (Exception e2) {
                AbstractC17300kB.A02(C50909Ogp.class, "Failed to initialize thumbnail drawable", e2);
                c50909Ogp.A0F = null;
            }
        }
        C50909Ogp.A01(c50909Ogp);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c50909Ogp.A0J = this.A0D;
        C0Js c0Js = this.A0B;
        ScheduledExecutorService scheduledExecutorService = this.A0E;
        C50907Ogn c50907Ogn = new C50907Ogn();
        ((AbstractC50910Ogq) c50907Ogn).A00 = c50909Ogp;
        c50907Ogn.A05 = false;
        c50907Ogn.A03 = new RunnableC51054OjG(c50907Ogn);
        c50907Ogn.A02 = c50909Ogp;
        c50907Ogn.A01 = c0Js;
        c50907Ogn.A04 = scheduledExecutorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c50907Ogn;
    }

    private final C40211J4z A01(C110695Gz c110695Gz) {
        int iHashCode = c110695Gz.hashCode();
        Object obj = this.A08.get();
        C24750yX.A0C(obj);
        boolean zA1U = AnonymousClass001.A1U(obj);
        C158467bu c158467bu = new C158467bu();
        c158467bu.A01 = zA1U;
        c158467bu.A00 = AbstractC10760Rg.A0V("anim://", iHashCode);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC88984Cy interfaceC88984Cy = this.A0C;
        C40211J4z c40211J4z = new C40211J4z();
        c40211J4z.A00 = c158467bu;
        c40211J4z.A02 = interfaceC88984Cy;
        c40211J4z.A03 = new LinkedHashSet();
        c40211J4z.A01 = new K93(c40211J4z);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40211J4z;
    }

    @Override // p000X.InterfaceC163537kc
    public Drawable AK8(C4LQ c4lq) {
        InterfaceC164937n0 interfaceC164937n0;
        C24750yX.A0G(c4lq, 0);
        if (!(c4lq instanceof C5H0)) {
            return null;
        }
        C5H0 c5h0 = (C5H0) c4lq;
        synchronized (c5h0) {
            C110695Gz c110695Gz = c5h0.A00;
            interfaceC164937n0 = c110695Gz == null ? null : c110695Gz.A04;
        }
        C110695Gz c110695GzA00 = c5h0.A00();
        C0CO.A02(c110695GzA00);
        C24750yX.A0C(c110695GzA00);
        C50907Ogn c50907OgnA00 = A00(interfaceC164937n0 != null ? interfaceC164937n0.getAnimatedBitmapConfig() : null, null, c110695GzA00);
        return C18P.A1U(this.A0A) ? new C51336Or0(c50907OgnA00) : new C6F9(c50907OgnA00);
    }

    @Override // p000X.InterfaceC162187iK
    public Drawable AKA(Resources resources, C53F c53f, C4LQ c4lq) throws Throwable {
        InterfaceC164937n0 interfaceC164937n0;
        String strA0V;
        Object c0ak;
        C24750yX.A0G(c4lq, 1);
        if (!(c4lq instanceof C5H0)) {
            return null;
        }
        C5H0 c5h0 = (C5H0) c4lq;
        synchronized (c5h0) {
            try {
                C110695Gz c110695Gz = c5h0.A00;
                interfaceC164937n0 = c110695Gz == null ? null : c110695Gz.A04;
            } catch (Throwable th) {
                th = th;
            }
        }
        C110695Gz c110695GzA00 = c5h0.A00();
        if (c110695GzA00 == null || (strA0V = c110695GzA00.A02) == null) {
            strA0V = AbstractC10760Rg.A0V(AbstractC76793hO.A00(230), System.identityHashCode(c4lq));
        }
        long jNanoTime = System.nanoTime();
        C2A3 c2a3 = this.A0D;
        if (c2a3 != null) {
            C24750yX.A0G(strA0V, 0);
            if (C18P.A1U(c2a3.A00)) {
                int iHashCode = strA0V.hashCode();
                QuickPerformanceLogger quickPerformanceLogger = c2a3.A01;
                if (quickPerformanceLogger != null && quickPerformanceLogger.isMarkerOn(117389613, iHashCode, true)) {
                    quickPerformanceLogger.markerPoint(117389613, iHashCode, "DrawableCreation_start", jNanoTime, TimeUnit.NANOSECONDS);
                }
            }
        }
        try {
            C110695Gz c110695GzA002 = c5h0.A00();
            C0CO.A02(c110695GzA002);
            C24750yX.A0C(c110695GzA002);
            c0ak = A00(interfaceC164937n0 != null ? interfaceC164937n0.getAnimatedBitmapConfig() : null, c53f, c110695GzA002);
        } catch (Throwable th2) {
            c0ak = new C0AK(th2);
        }
        th = C0AW.A00(c0ak);
        if (th != null) {
            if (th instanceof NullPointerException) {
                Object objAnW = c5h0.AnW(null, "uri_source");
                C24750yX.A0C(objAnW);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(th.getMessage());
                throw AnonymousClass001.A0R(AnonymousClass001.A0Z(objAnW, " uri=", sbA0k));
            }
            throw th;
        }
        InterfaceC56121RwM interfaceC56121RwM = (InterfaceC56121RwM) c0ak;
        Drawable c51336Or0 = C18P.A1U(this.A0A) ? new C51336Or0(interfaceC56121RwM) : new C6F9(interfaceC56121RwM);
        long jNanoTime2 = System.nanoTime();
        if (c2a3 != null) {
            C24750yX.A0G(strA0V, 0);
            if (C18P.A1U(c2a3.A00)) {
                int iHashCode2 = strA0V.hashCode();
                QuickPerformanceLogger quickPerformanceLogger2 = c2a3.A01;
                if (quickPerformanceLogger2 != null && quickPerformanceLogger2.isMarkerOn(117389613, iHashCode2, true)) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    quickPerformanceLogger2.markerPoint(117389613, iHashCode2, "DrawableCreation_end", jNanoTime2, timeUnit);
                    quickPerformanceLogger2.markerEnd(117389613, iHashCode2, (short) 2, jNanoTime2, timeUnit);
                }
            }
        }
        return c51336Or0;
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        C24750yX.A0G(c4lq, 0);
        return c4lq instanceof C5H0;
    }
}
