package p000X;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.SystemClock;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: X.55J */
/* loaded from: classes4.dex */
public final class C55J implements Animator.AnimatorListener {
    public static final List A0L = Arrays.asList("aloha", "showreel_native", "tab_bar", "messenger_kids", "stars");
    public C6QO A01;
    public C40237J6a A02;
    public String A03;
    public ByteBuffer A04;
    public C6Q4 A05;
    public C55P A06;
    public InputStream A07;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final Integer A0H;
    public final String A0I;
    public final UUID A0J;
    public final boolean A0K;
    public final Context A0E = FbInjector.A00();
    public final C0M4 A0F = new C271918d(49255);
    public final C0M4 A0G = new C271918d(396);
    public final C0M4 A09 = new C271818c(65727);
    public final C0M4 A0A = new C271818c(68660);
    public boolean A08 = false;
    public long A00 = -1;

    public C55J(InputStream inputStream, Integer num, String str, String str2, String str3, boolean z) {
        char c;
        this.A03 = str2;
        this.A0C = str;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        C24750yX.A0G(str2, 1);
        if (str3 != null && str3.length() != 0) {
            String strA0Z = AbstractC10760Rg.A0Z("", "_nc_b=1");
            if (AbstractC061004r.A0I(str2, C55K.A00) && C18N.A1X(C1CO.A08(), 36310632789443627L) && strA0Z != null && strA0Z.length() != 0) {
                boolean zA0V = AbstractC18130li.A0V(str3, "?", false);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (zA0V) {
                    sbA0k.append(str3);
                    c = '&';
                } else {
                    sbA0k.append(str3);
                    c = '?';
                }
                sbA0k.append(c);
                str3 = AnonymousClass001.A0e(strA0Z, sbA0k);
            }
        }
        this.A0B = str3;
        this.A0H = num;
        if (str3 == null) {
            this.A0I = "disk";
        } else if (C55L.A00(str3)) {
            this.A0I = "network";
        } else {
            this.A0I = "disk";
            this.A03 = str3;
        }
        this.A07 = inputStream;
        this.A0J = AbstractC066106z.A00();
        Number number = (Number) ((C55M) C272118f.A01(49254)).A00.get(str);
        boolean z2 = true;
        if (number != null && new Random().nextInt(number.intValue()) != 0) {
            z2 = false;
        }
        this.A0K = z2;
        this.A0D = z;
    }

    public static C6QO A00(C55J c55j, C55P c55p) throws C79373mT {
        try {
            C6QO c6qo = new C6QO(c55p);
            c6qo.A03 = false;
            c6qo.A04 = false;
            c6qo.A02 = false;
            c6qo.A00 = 1;
            if (c55j.A05()) {
                ((C56266RzI) c6qo).A04.A04.A08 = true;
            }
            c6qo.A01 = c55j;
            c6qo.A6E(c55j);
            return c6qo;
        } catch (C79373mT e) {
            String str = c55j.A03;
            if (!"yay.kf".equals(str) && !"confused.kf".equals(str)) {
                C18N.A0I(c55j.A09).DBK("IncompatibleAssetException", AbstractC10760Rg.A0k(c55j.A0C, ":", str), e, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            }
            c55j.A04(e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0045 A[Catch: 3mT -> 0x005d, all -> 0x0062, TryCatch #0 {3mT -> 0x005d, blocks: (B:29:0x0006, B:31:0x0013, B:33:0x0028, B:35:0x0036, B:36:0x003b, B:38:0x0045, B:39:0x004c), top: B:49:0x0006, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C55P A01(FbUserSession fbUserSession, C55J c55j, InputStream inputStream) throws IOException {
        String strA0k;
        byte[] byteArray;
        C6Q4 c6q4;
        A03(c55j, "asset_decode_started");
        try {
            try {
                C6Q3 c6q3 = (C6Q3) C1C7.A04(fbUserSession, 49321);
                boolean z = c55j.A0D;
                if (z) {
                    strA0k = AbstractC10760Rg.A0k(c55j.A0C, "_", c55j.A03);
                    byteArray = (byte[]) c6q3.A00.A03(strA0k);
                    if (byteArray == null) {
                    }
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
                    c55j.A04 = byteBufferWrap;
                    c6q4 = c55j.A05;
                    if (c6q4 == null) {
                        c6q4 = new C6Q4();
                        c55j.A05 = c6q4;
                    }
                    C55P c55pA00 = c6q4.A00(byteBufferWrap);
                    A03(c55j, "asset_decode_ended");
                    return c55pA00;
                }
                strA0k = null;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C0DY.A00(inputStream, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                if (z) {
                    c6q3.A00.A05(strA0k, byteArray);
                }
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(byteArray);
                c55j.A04 = byteBufferWrap2;
                c6q4 = c55j.A05;
                if (c6q4 == null) {
                }
                C55P c55pA002 = c6q4.A00(byteBufferWrap2);
                A03(c55j, "asset_decode_ended");
                return c55pA002;
            } catch (C79373mT e) {
                c55j.A04(e);
                throw e;
            }
        } finally {
            C4FW.A00(inputStream);
        }
    }

    private void A02() {
        if (this.A02 == null && A05()) {
            C40237J6a c40237J6aA0C = ((HTL) this.A0G.get()).A0C(FbInjector.A00(), this.A0C, this.A03, this.A0I, this.A0J, C063805w.A00(this.A0E));
            this.A02 = c40237J6aA0C;
            if (this.A08) {
                return;
            }
            AnonymousClass001.A1B("session_started", C18P.A0D(c40237J6aA0C.A04), c40237J6aA0C.A0C);
            this.A08 = true;
        }
    }

    public static void A03(C55J c55j, String str) {
        c55j.A02();
        C40237J6a c40237J6a = c55j.A02;
        if (c40237J6a != null) {
            AnonymousClass001.A1B(str, C18P.A0D(c40237J6a.A04), c40237J6a.A0C);
            if (str.equals("play_started")) {
                int iHashCode = c40237J6a.A0D.hashCode();
                C0M4 c0m4 = c40237J6a.A05;
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(15007746, iHashCode);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
                String str2 = c40237J6a.A0B;
                lightweightQuickPerformanceLogger.markerAnnotate(15007746, iHashCode, "project_name", str2);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) c0m4.get();
                String str3 = c40237J6a.A08;
                lightweightQuickPerformanceLogger2.markerAnnotate(15007746, iHashCode, "asset_name", str3);
                C02M.A04(str2, str3, "Keyframes:project_name:%s;asset_name:%s", 1207810833);
            } else if (str.equals("play_ended")) {
                ((LightweightQuickPerformanceLogger) c40237J6a.A05.get()).markerEnd(15007746, c40237J6a.A0D.hashCode(), (short) 2);
                C02M.A00(1814299309);
            }
            if (!str.equals("asset_decode_started")) {
                if (str.equals("asset_decode_ended")) {
                    ((LightweightQuickPerformanceLogger) c40237J6a.A05.get()).markerEnd(15007747, c40237J6a.A0D.hashCode(), (short) 2);
                    C02M.A00(498472688);
                    return;
                }
                return;
            }
            int iHashCode2 = c40237J6a.A0D.hashCode();
            C0M4 c0m42 = c40237J6a.A05;
            ((LightweightQuickPerformanceLogger) c0m42.get()).markerStart(15007747, iHashCode2);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = (LightweightQuickPerformanceLogger) c0m42.get();
            String str4 = c40237J6a.A0B;
            lightweightQuickPerformanceLogger3.markerAnnotate(15007747, iHashCode2, "project_name", str4);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger4 = (LightweightQuickPerformanceLogger) c0m42.get();
            String str5 = c40237J6a.A08;
            lightweightQuickPerformanceLogger4.markerAnnotate(15007747, iHashCode2, "asset_name", str5);
            C02M.A04(str4, str5, "KFDECODE:project_name:%s;asset_name:%s", 222097570);
        }
    }

    @NeverInline
    private void A04(Throwable th) {
        AbstractC93744aC.A1M(th, "fail_reason", AnonymousClass001.A0w());
        A03(this, "session_failed");
    }

    private boolean A05() {
        this.A0F.get();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314395164287383L) && this.A0K;
    }

    public C2CD A06(FbUserSession fbUserSession) {
        C2CA c2ca = new C2CA();
        c2ca.A06 = new InterfaceC75693dT(fbUserSession, this) { // from class: X.55N
            public FbUserSession A00;
            public final /* synthetic */ C55J A01;

            public C55N(FbUserSession fbUserSession2, C55J this) {
                this.A01 = this;
                this.A00 = fbUserSession2;
            }

            @Override // p000X.InterfaceC75693dT
            public /* bridge */ /* synthetic */ C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws Throwable {
                InputStream inputStreamA06;
                InputStream inputStream = null;
                try {
                    inputStreamA06 = c2cf.A06();
                    if (inputStreamA06 != null) {
                        try {
                            C2CF.A03(c2cf);
                            if (c2cf.A07 == C2DZ.A00) {
                                C55J c55j = this.A01;
                                C55P c55pA01 = C55J.A01(this.A00, c55j, inputStreamA06);
                                ByteBuffer byteBuffer = c55j.A04;
                                if (byteBuffer != null) {
                                    C6QN c6qn = new C6QN(c55pA01, byteBuffer);
                                    C4FW.A00(inputStreamA06);
                                    return c6qn;
                                }
                            }
                        } catch (Exception unused) {
                            C4FW.A00(inputStreamA06);
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamA06;
                            C4FW.A00(inputStream);
                            throw th;
                        }
                    }
                    C4FW.A00(inputStreamA06);
                    return null;
                } catch (Exception unused2) {
                    inputStreamA06 = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        };
        C2C8 c2c8 = new C2C8(c2ca);
        C2F8 c2f8A01 = C2F8.A01(C0C4.A04(this.A0B));
        c2f8A01.A04 = c2c8;
        A02();
        return c2f8A01.A04();
    }

    @NeverInline
    public C6QO A07() throws C79373mT {
        C55P c55p = this.A06;
        if (c55p != null) {
            C6QO c6qoA00 = A00(this, c55p);
            this.A01 = c6qoA00;
            return c6qoA00;
        }
        C79373mT c79373mT = new C79373mT("Keyframes document is not initialized");
        A04(c79373mT);
        throw c79373mT;
    }

    public C55P A08(FbUserSession fbUserSession) throws Resources.NotFoundException, C79373mT, IOException {
        C55P c55p = this.A06;
        if (c55p != null) {
            return c55p;
        }
        InputStream inputStreamOpenRawResource = this.A07;
        if (inputStreamOpenRawResource == null) {
            String str = this.A0B;
            if (str != null) {
                inputStreamOpenRawResource = this.A0E.getAssets().open(str);
            } else {
                Integer num = this.A0H;
                if (num != null) {
                    inputStreamOpenRawResource = this.A0E.getResources().openRawResource(num.intValue());
                }
            }
            this.A07 = inputStreamOpenRawResource;
        }
        if (inputStreamOpenRawResource != null) {
            C55P c55pA01 = A01(fbUserSession, this, inputStreamOpenRawResource);
            this.A06 = c55pA01;
            return c55pA01;
        }
        C79373mT c79373mT = new C79373mT("Cannot decode null stream");
        A04(c79373mT);
        throw c79373mT;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x009c  */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationEnd(Animator animator) {
        boolean z;
        long jConvert = 0;
        long j = 0;
        long j2 = 0;
        float f = 0.0f;
        long j3 = 0;
        long j4 = 0;
        if (this.A01 != null) {
            A03(this, "play_ended");
            this.A00 = -1L;
            C6QO c6qo = this.A01;
            if (c6qo != null) {
                C6QT c6qt = ((C56266RzI) c6qo).A04.A04;
                if (c6qt.A08) {
                    long j5 = c6qt.A06;
                    if (j5 != 0) {
                        SystemClock.uptimeMillis();
                        long jUptimeMillis = (SystemClock.uptimeMillis() * 1000000) - j5;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                        timeUnit.convert(jUptimeMillis, timeUnit2);
                        C6QT c6qt2 = ((C56266RzI) this.A01).A04.A04;
                        C6QT c6qt3 = c6qt2.A08 ? c6qt2 : null;
                        if (c6qt3.A08) {
                            long j6 = c6qt3.A06;
                            if (j6 != 0) {
                                long jUptimeMillis2 = (SystemClock.uptimeMillis() * 1000000) - j6;
                                f = jUptimeMillis2 <= 0 ? 60.0f : c6qt3.A03 / (jUptimeMillis2 / 1.0E9f);
                                jConvert = timeUnit.convert((SystemClock.uptimeMillis() * 1000000) - j6, timeUnit2);
                                j3 = c6qt3.A04;
                                j4 = c6qt3.A07;
                                j2 = c6qt3.A02;
                                j = c6qt3.A01;
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        C40237J6a c40237J6a = this.A02;
                        if (c40237J6a == null || !z) {
                            return;
                        }
                        C35291fi c35291fi = (C35291fi) c40237J6a.A06.get();
                        if (C7CS.A00 == null) {
                            synchronized (C7CS.class) {
                                if (C7CS.A00 == null) {
                                    C7CS.A00 = new C7CS(c35291fi);
                                }
                            }
                        }
                        AbstractC62122ri abstractC62122riA3q = C7CS.A00.A00.A3q(C18M.A00(1450));
                        if (abstractC62122riA3q.A0C()) {
                            int refreshRate = (int) ((WindowManager) c40237J6a.A07.get()).getDefaultDisplay().getRefreshRate();
                            abstractC62122riA3q.A06("frame_rate", f);
                            abstractC62122riA3q.A09("session_id", c40237J6a.A0D.toString());
                            abstractC62122riA3q.A08("one_frame_drop_count", j3);
                            abstractC62122riA3q.A08("two_frame_drop_count", j4);
                            abstractC62122riA3q.A08("four_frame_drop_count", j2);
                            abstractC62122riA3q.A08("eight_frame_drop_count", j);
                            abstractC62122riA3q.A08("animation_duration", jConvert);
                            abstractC62122riA3q.A09("project_name", c40237J6a.A0B);
                            abstractC62122riA3q.A09("keyframes_version", c40237J6a.A0A);
                            abstractC62122riA3q.A05(c40237J6a.A03.A06(), C18M.A00(83));
                            abstractC62122riA3q.A07("year_class", c40237J6a.A00);
                            abstractC62122riA3q.A07("display_refresh_rate", refreshRate);
                            abstractC62122riA3q.A09("disk".equals(c40237J6a.A09) ? "asset_name" : "asset_id", c40237J6a.A08);
                            abstractC62122riA3q.A03();
                        }
                    }
                }
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        List list = A0L;
        String str = this.A0C;
        if (list.contains(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.A00;
        if (j == -1 || jUptimeMillis - j <= 60000) {
            return;
        }
        new Handler().post(new KRB(this));
        C18N.A0I(this.A09).DBJ("LongRunningAnimationException", AbstractC10760Rg.A0k(str, ":", this.A03), HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        A03(this, "play_started");
        this.A00 = SystemClock.uptimeMillis();
    }
}
