package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.2qL */
/* loaded from: classes2.dex */
public final class C61352qL extends AbstractC62102rf {
    public static long A05;
    public static long A06;
    public static C68503Aj A07;
    public static String A08;
    public static String A09;
    public static C46808MQy A0A;
    public static C46808MQy A0B;
    public static MY4 A0C;
    public static boolean A0D;
    public static boolean A0E;
    public static boolean A0F;
    public static final Object A0G = new Object();
    public final C0M4 A02;
    public final C0M4 A04;
    public final C0M4 A01 = new C271818c(16422);
    public final C0M4 A03 = new C271818c(16518);
    public final C35261ff A00 = (C35261ff) C272118f.A01(16661);

    public C61352qL() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A04 = c273418wA00;
        this.A02 = new C271818c(65750);
        C0M4 c0m4 = c273418wA00.A00;
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36311234068417465L) && A0C == null && !A0E) {
            if (!C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36311234072284094L)) {
                A01(this);
                return;
            }
            synchronized (C61352qL.class) {
                if (A0E) {
                    return;
                }
                A0E = true;
                ((ScheduledExecutorService) C272118f.A01(16431)).schedule(new CallableC62292rz(this, 5), C18N.A0B((InterfaceC88924Cq) c0m4.get(), 36592709048927289L), TimeUnit.SECONDS);
            }
        }
    }

    private C46808MQy A00(Integer num) {
        int iA08;
        C0M4 c0m4 = this.A04;
        int iA082 = C18N.A08(C18N.A0N(c0m4), 36592709047419955L);
        if (C18N.A1X(C18N.A0N(c0m4), 36311234069334970L)) {
            iA08 = C18N.A08(C18N.A0N(c0m4), num == C0RG.A00 ? 36592709047551028L : 36592709048075319L);
        } else {
            iA08 = 0;
        }
        C46808MQy c46808MQy = new C46808MQy();
        c46808MQy.A01 = iA082;
        c46808MQy.A00 = iA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46808MQy;
    }

    public static void A01(C61352qL c61352qL) {
        String strA0v;
        String strA0v2;
        String strA0v3;
        String strA0v4;
        String str;
        int iA08;
        String strA0v5;
        String strA0v6;
        String str2;
        int iA082;
        boolean zA1X;
        int iA083;
        int iA084;
        ExecutorService executorService;
        boolean zA1X2;
        String strA0v7;
        String strA0v8;
        boolean zA1X3;
        C3JJ c3jj;
        Random random;
        synchronized (C61352qL.class) {
            if (A0C == null && !A0D) {
                C0M4 c0m4 = c61352qL.A03;
                C68503Aj c68503Aj = new C68503Aj();
                c68503Aj.A00 = c0m4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A07 = c68503Aj;
                C3Cb c3Cb = new C3Cb();
                c3Cb.A00 = C1CO.A08();
                c3Cb.A01 = c0m4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C0M4 c0m42 = c61352qL.A04;
                A0F = C18N.A1X(C18N.A0O(c0m42), 36311234071956413L);
                A08 = C18N.A0v(C18N.A0O(c0m42), 36874184025440573L);
                A09 = C18N.A0v(C18N.A0O(c0m42), 36874184025506110L);
                A05 = TimeUnit.MINUTES.toMillis(C18N.A0B(C18N.A0O(c0m42), 36592709048861752L));
                try {
                    strA0v = C18N.A0v(C18N.A0O(c0m42), 36874184023998773L);
                    strA0v2 = C18N.A0v(C18N.A0O(c0m42), 36874184024064310L);
                    strA0v3 = C18N.A0v(C18N.A0O(c0m42), 36874184024326455L);
                    strA0v4 = C18N.A0v(C18N.A0O(c0m42), 36874184024391992L);
                    str = strA0v4;
                    iA08 = C18N.A08(C18N.A0O(c0m42), 36592709048009782L);
                    strA0v5 = C18N.A0v(C18N.A0O(c0m42), 36874184024654138L);
                    strA0v6 = C18N.A0v(C18N.A0O(c0m42), 36874184024588601L);
                    str2 = strA0v6;
                    iA082 = C18N.A08(C18N.A0O(c0m42), 36592709047813173L);
                    zA1X = C18N.A1X(C18N.A0O(c0m42), 2342154243283749819L);
                    iA083 = C18N.A08(C18N.A0O(c0m42), 36592709046699058L);
                    iA084 = C18N.A08(C18N.A0O(c0m42), 36592709046633521L);
                    executorService = (ExecutorService) c61352qL.A01.get();
                    zA1X2 = C18N.A1X(C18N.A0O(c0m42), 36311234071694268L);
                    strA0v7 = C18N.A0v(C18N.A0O(c0m42), 36874184025178427L);
                    strA0v8 = C18N.A0v(C18N.A0O(c0m42), 36874184025243964L);
                    zA1X3 = C18N.A1X(C18N.A0O(c0m42), 36311234069334970L);
                    c3jj = new C3JJ(c3Cb, c61352qL);
                    random = new Random();
                } catch (IllegalArgumentException | NullPointerException e) {
                    c61352qL.A00.A01("sonar_prober_failed_init");
                    c3Cb.A00("Init failed", e.getMessage());
                    A0D = true;
                }
                if (executorService == null) {
                    throw AnonymousClass001.A0R("mExecutorService == null");
                }
                if (strA0v == null) {
                    throw AnonymousClass001.A0R("mSonarProberEndpoint == null");
                }
                if (strA0v7 == null) {
                    throw AnonymousClass001.A0R("mSonarHost == null");
                }
                if (strA0v8 == null) {
                    throw AnonymousClass001.A0R("mSonar6Host == null");
                }
                if (!zA1X3) {
                    strA0v5 = "";
                    str2 = "";
                    strA0v3 = "";
                    str = "";
                } else {
                    if (strA0v5 == null) {
                        throw AnonymousClass001.A0R("mBandwidthDownloadInfoParams == null");
                    }
                    if (strA0v6 == null) {
                        throw AnonymousClass001.A0R("mBandwidthDownloadPath == null");
                    }
                    if (iA082 == -1) {
                        throw AnonymousClass001.A0L("mBandwidthTimeoutSec == -1");
                    }
                    if (strA0v3 == null) {
                        throw AnonymousClass001.A0R("mBandwidthUploadInfoParams == null");
                    }
                    if (strA0v4 == null) {
                        throw AnonymousClass001.A0R("mBandwidthUploadPath == null");
                    }
                    if (iA08 == -1) {
                        throw AnonymousClass001.A0L("mBandwidthUploadSizeBytes == -1");
                    }
                }
                if (!zA1X) {
                    if (iA083 == -1) {
                        throw AnonymousClass001.A0L("mBandwidthPeakHoursStart == -1");
                    }
                    if (iA084 == -1) {
                        throw AnonymousClass001.A0L("mBandwidthPeakHoursEnd == -1");
                    }
                }
                if (iA083 != -1 && (iA083 < 0 || iA083 > 23)) {
                    throw AbstractC10760Rg.A05("mBandwidthPeakHoursStart must be >= 0 and <= 23 (current value: ", ").", iA083);
                }
                if (iA084 != -1 && (iA084 < 0 || iA084 > 23)) {
                    throw AbstractC10760Rg.A05("mBandwidthPeakHoursEnd must be >= 0 and <= 23 (current value: ", ").", iA084);
                }
                if (iA083 != -1 && iA084 != -1 && iA083 >= iA084) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("mBandwidthPeakHoursStart (value: ", ") >= mBandwidthPeakHoursEnd (", ").", iA083, iA084));
                }
                MUR mur = new MUR();
                mur.A02 = strA0v;
                mur.A03 = strA0v2;
                mur.A04 = zA1X2;
                mur.A00 = strA0v7;
                mur.A01 = strA0v8;
                C46305Lvx c46305Lvx = new C46305Lvx();
                ((MUR) c46305Lvx).A02 = strA0v;
                ((MUR) c46305Lvx).A03 = strA0v5;
                c46305Lvx.A04 = zA1X2;
                ((MUR) c46305Lvx).A00 = strA0v7;
                ((MUR) c46305Lvx).A01 = strA0v8;
                ((AbstractC46307Lvz) c46305Lvx).A01 = -1;
                ((AbstractC46307Lvz) c46305Lvx).A00 = -1;
                ((MUR) c46305Lvx).A02 = strA0v;
                ((MUR) c46305Lvx).A03 = strA0v5;
                ((AbstractC46307Lvz) c46305Lvx).A02 = iA082;
                ((AbstractC46307Lvz) c46305Lvx).A03 = zA1X;
                ((AbstractC46307Lvz) c46305Lvx).A01 = iA083;
                ((AbstractC46307Lvz) c46305Lvx).A00 = iA084;
                c46305Lvx.A00 = str2;
                C46306Lvy c46306Lvy = new C46306Lvy();
                ((MUR) c46306Lvy).A02 = strA0v;
                String str3 = strA0v3;
                ((MUR) c46306Lvy).A03 = str3;
                c46306Lvy.A04 = zA1X2;
                ((MUR) c46306Lvy).A00 = strA0v7;
                ((MUR) c46306Lvy).A01 = strA0v8;
                ((AbstractC46307Lvz) c46306Lvy).A01 = -1;
                ((AbstractC46307Lvz) c46306Lvy).A00 = -1;
                ((MUR) c46306Lvy).A02 = strA0v;
                ((MUR) c46306Lvy).A03 = str3;
                ((AbstractC46307Lvz) c46306Lvy).A02 = iA082;
                ((AbstractC46307Lvz) c46306Lvy).A03 = zA1X;
                ((AbstractC46307Lvz) c46306Lvy).A01 = iA083;
                ((AbstractC46307Lvz) c46306Lvy).A00 = iA084;
                c46306Lvy.A01 = str;
                c46306Lvy.A00 = iA08;
                C47254Mf1 c47254Mf1 = new C47254Mf1();
                MY4 my4 = new MY4();
                my4.A01 = mur;
                my4.A00 = c46305Lvx;
                my4.A03 = c46306Lvy;
                my4.A06 = executorService;
                my4.A04 = c3jj;
                my4.A05 = random;
                my4.A02 = c47254Mf1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A0C = my4;
                A0A = c61352qL.A00(null);
                A0B = c61352qL.A00(C0RG.A00);
            }
        }
    }

    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
        super.ClJ(httpResponse, httpContext);
        if (A0C == null || A0A == null || A0B == null) {
            return;
        }
        if (A0F) {
            ((ExecutorService) this.A01.get()).submit(new CallableC62292rz(this, 6));
        }
        A0C.A00(A0A);
    }
}
