package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2CJ */
/* loaded from: classes2.dex */
public final class C2CJ implements C44S {
    public static C2CK A0R = new C2CK();
    public final C2F0 A00;
    public final C2F0 A01;
    public final InterfaceC89734Gm A02;
    public final C4HZ A03;
    public final C4E1 A04;
    public final Context A05;
    public final InterfaceC90384Js A06;
    public final InterfaceC90384Js A07;
    public final InterfaceC90384Js A08;
    public final InterfaceC90384Js A09;
    public final InterfaceC90384Js A0A;
    public final AnonymousClass456 A0B;
    public final C4Fo A0C;
    public final C4KP A0D;
    public final C4C6 A0E;
    public final C4C6 A0F;
    public final EnumC48592Cb A0G;
    public final C48672Cl A0H;
    public final C48622Ce A0I;
    public final InterfaceC878947p A0J;
    public final C4GP A0K;
    public final Set A0L;
    public final Set A0M;
    public final Set A0N;
    public final Set A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C2CJ(C2CZ c2cz) {
        C89944Hm c89944Hm;
        C71493Qk c71493Qk;
        C2F0 c2f0;
        C3PW c3pw;
        P05 p05;
        if (C2B6.A04()) {
            C2B6.A03("ImagePipelineConfig()");
        }
        this.A0H = new C48672Cl(c2cz.A04);
        Context context = c2cz.A03;
        Object systemService = context.getSystemService("activity");
        if (systemService == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A06 = new C2DF((ActivityManager) systemService);
        this.A0E = new C2DL();
        this.A0F = new C2EP();
        synchronized (C89944Hm.class) {
            c89944Hm = C89944Hm.A00;
            if (c89944Hm == null) {
                c89944Hm = new C89944Hm();
                C89944Hm.A00 = c89944Hm;
            }
        }
        this.A0D = c89944Hm;
        this.A05 = context;
        this.A0G = c2cz.A00;
        this.A09 = new C2EN();
        synchronized (C71493Qk.class) {
            c71493Qk = C71493Qk.A00;
            if (c71493Qk == null) {
                c71493Qk = new C71493Qk();
                C71493Qk.A00 = c71493Qk;
            }
        }
        this.A02 = c71493Qk;
        InterfaceC90384Js interfaceC90384Js = AbstractC33501c9.A00;
        C24750yX.A0D(interfaceC90384Js);
        this.A08 = interfaceC90384Js;
        InterfaceC90384Js interfaceC90384Js2 = AbstractC33501c9.A01;
        C24750yX.A0D(interfaceC90384Js2);
        this.A0A = interfaceC90384Js2;
        if (C2B6.A04()) {
            C2B6.A03("DiskCacheConfig.getDefaultMainDiskCacheConfig");
            try {
                c2f0 = new C2F0(new C49222Ey(context));
            } finally {
                C2B6.A02();
            }
        } else {
            c2f0 = new C2F0(new C49222Ey(context));
        }
        this.A00 = c2f0;
        synchronized (C3PW.class) {
            c3pw = C3PW.A00;
            if (c3pw == null) {
                c3pw = new C3PW();
                C3PW.A00 = c3pw;
            }
        }
        this.A0B = c3pw;
        if (C2B6.A04()) {
            C2B6.A03("ImagePipelineConfig->mNetworkFetcher");
            p05 = new P05(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        } else {
            p05 = new P05(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        }
        this.A0K = p05;
        C4E1 c4e1 = new C4E1(new C2B4(null, null, null, 0, 0));
        this.A04 = c4e1;
        this.A0J = new C71543Qp();
        C18170lm c18170lm = C18170lm.A00;
        this.A0O = c18170lm;
        this.A0N = c18170lm;
        this.A0M = c18170lm;
        this.A0L = c18170lm;
        this.A0Q = true;
        this.A01 = this.A00;
        int i = c4e1.A01.A04.A00;
        C71513Qm c71513Qm = new C71513Qm();
        final String str = "FrescoIoBoundExecutor";
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new ThreadFactory(str) { // from class: X.3ah
            public final String A00;
            public final AtomicInteger A01 = new AtomicInteger(1);

            {
                this.A00 = str;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(new Runnable() { // from class: X.3Xl
                    public static final String __redex_internal_original_name = "PriorityThreadFactory$newThread$wrapperRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            AbstractC13400bm.A00(10, -1602848579);
                        } catch (Throwable unused) {
                        }
                        runnable.run();
                    }
                }, AbstractC10760Rg.A0P(this.A00, '-', this.A01.getAndIncrement()));
            }
        });
        C24750yX.A0C(executorServiceNewFixedThreadPool);
        c71513Qm.A02 = executorServiceNewFixedThreadPool;
        final String str2 = "FrescoDecodeExecutor";
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i, new ThreadFactory(str2) { // from class: X.3ah
            public final String A00;
            public final AtomicInteger A01 = new AtomicInteger(1);

            {
                this.A00 = str2;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(new Runnable() { // from class: X.3Xl
                    public static final String __redex_internal_original_name = "PriorityThreadFactory$newThread$wrapperRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            AbstractC13400bm.A00(10, -1602848579);
                        } catch (Throwable unused) {
                        }
                        runnable.run();
                    }
                }, AbstractC10760Rg.A0P(this.A00, '-', this.A01.getAndIncrement()));
            }
        });
        C24750yX.A0C(executorServiceNewFixedThreadPool2);
        c71513Qm.A01 = executorServiceNewFixedThreadPool2;
        final String str3 = "FrescoBackgroundExecutor";
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i, new ThreadFactory(str3) { // from class: X.3ah
            public final String A00;
            public final AtomicInteger A01 = new AtomicInteger(1);

            {
                this.A00 = str3;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(new Runnable() { // from class: X.3Xl
                    public static final String __redex_internal_original_name = "PriorityThreadFactory$newThread$wrapperRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            AbstractC13400bm.A00(10, -1602848579);
                        } catch (Throwable unused) {
                        }
                        runnable.run();
                    }
                }, AbstractC10760Rg.A0P(this.A00, '-', this.A01.getAndIncrement()));
            }
        });
        C24750yX.A0C(executorServiceNewFixedThreadPool3);
        c71513Qm.A00 = executorServiceNewFixedThreadPool3;
        final String str4 = "FrescoLightWeightBackgroundExecutor";
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new ThreadFactory(str4) { // from class: X.3ah
            public final String A00;
            public final AtomicInteger A01 = new AtomicInteger(1);

            {
                this.A00 = str4;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(new Runnable() { // from class: X.3Xl
                    public static final String __redex_internal_original_name = "PriorityThreadFactory$newThread$wrapperRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            AbstractC13400bm.A00(10, -1602848579);
                        } catch (Throwable unused) {
                        }
                        runnable.run();
                    }
                }, AbstractC10760Rg.A0P(this.A00, '-', this.A01.getAndIncrement()));
            }
        });
        C24750yX.A0C(executorServiceNewFixedThreadPool4);
        c71513Qm.A03 = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i, new ThreadFactory(str3) { // from class: X.3ah
            public final String A00;
            public final AtomicInteger A01 = new AtomicInteger(1);

            {
                this.A00 = str3;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                C24750yX.A0G(runnable, 0);
                return new Thread(new Runnable() { // from class: X.3Xl
                    public static final String __redex_internal_original_name = "PriorityThreadFactory$newThread$wrapperRunnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            AbstractC13400bm.A00(10, -1602848579);
                        } catch (Throwable unused) {
                        }
                        runnable.run();
                    }
                }, AbstractC10760Rg.A0P(this.A00, '-', this.A01.getAndIncrement()));
            }
        });
        C24750yX.A0C(scheduledExecutorServiceNewScheduledThreadPool);
        c71513Qm.A04 = scheduledExecutorServiceNewScheduledThreadPool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c71513Qm;
        this.A0P = c2cz.A02;
        this.A0I = c2cz.A01;
        this.A0C = new C2DC();
        C71503Ql c71503Ql = new C71503Ql();
        C71523Qn c71523Qn = new C71523Qn();
        c71523Qn.A00 = c71503Ql;
        C4E1 c4e12 = this.A04;
        InterfaceC89734Gm interfaceC89734Gm = this.A02;
        C2F0 c2f02 = this.A00;
        C2F0 c2f03 = this.A01;
        C18O.A1L(c4e12, 2, c71513Qm);
        C18O.A1O(interfaceC89734Gm, 4, c2f02);
        C24750yX.A0G(c2f03, 7);
        C3OZ c3oz = new C3OZ();
        c3oz.A04 = c71523Qn;
        c3oz.A05 = c4e12;
        c3oz.A03 = c71513Qm;
        c3oz.A02 = interfaceC89734Gm;
        c3oz.A00 = c2f02;
        c3oz.A01 = c2f03;
        c3oz.A06 = AnonymousClass016.A00(C0RG.A00, new C50366OOc(c3oz, 40));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c3oz;
        if (C2B6.A04()) {
        }
    }

    @Override // p000X.C44S
    public InterfaceC88644Bd AbY() {
        return null;
    }

    @Override // p000X.C44S
    public C4Fo AbZ() {
        return this.A0C;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Aba() {
        return this.A06;
    }

    @Override // p000X.C44S
    public C4C6 Abb() {
        return this.A0E;
    }

    @Override // p000X.C44S
    public C4KP Ad5() {
        return this.A0D;
    }

    @Override // p000X.C44S
    public C2FC AdT() {
        return null;
    }

    @Override // p000X.C44S
    public C48622Ce Aez() {
        return this.A0I;
    }

    @Override // p000X.C44S
    public Set AiI() {
        return this.A0L;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Ak9() {
        return this.A07;
    }

    @Override // p000X.C44S
    public EnumC48592Cb AkX() {
        return this.A0G;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Aln() {
        return this.A08;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js Am2() {
        return this.A09;
    }

    @Override // p000X.C44S
    public C4C6 Am3() {
        return this.A0F;
    }

    @Override // p000X.C44S
    public C4HZ AnH() {
        return this.A03;
    }

    @Override // p000X.C44S
    public C48672Cl AnL() {
        return this.A0H;
    }

    @Override // p000X.C44S
    public InterfaceC89734Gm AsL() {
        return this.A02;
    }

    @Override // p000X.C44S
    public InterfaceC75693dT AsN() {
        return null;
    }

    @Override // p000X.C44S
    public void Ayp() {
    }

    @Override // p000X.C44S
    public AnonymousClass456 Ayq() {
        return this.A0B;
    }

    @Override // p000X.C44S
    public C4GP B1i() {
        return this.A0K;
    }

    @Override // p000X.C44S
    public C4E1 B6Z() {
        return this.A04;
    }

    @Override // p000X.C44S
    public InterfaceC878947p B7r() {
        return this.A0J;
    }

    @Override // p000X.C44S
    public Set BAM() {
        return this.A0N;
    }

    @Override // p000X.C44S
    public Set BAN() {
        return this.A0O;
    }

    @Override // p000X.C44S
    public boolean BWU() {
        return this.A0P;
    }

    @Override // p000X.C44S
    public InterfaceC90384Js BaD() {
        return this.A0A;
    }

    @Override // p000X.C44S
    public boolean Bad() {
        return this.A0Q;
    }

    @Override // p000X.C44S
    public Context getContext() {
        return this.A05;
    }
}
