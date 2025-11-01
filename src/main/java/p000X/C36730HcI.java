package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.HcI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36730HcI implements InterfaceC44377Kvf {
    public Map A00;
    public final Handler A01;
    public final C17340kF A02;
    public final C36606HaH A03;
    public final Object A04;

    public C36730HcI() {
        HandlerThread handlerThread = new HandlerThread("Bloks_ACQ_CleanupThread", 19);
        handlerThread.start();
        Object objA0S = AnonymousClass001.A0S();
        this.A04 = objA0S;
        this.A03 = new C36606HaH();
        synchronized (objA0S) {
            C17340kF c17340kF = new C17340kF(50);
            this.A02 = c17340kF;
            this.A00 = c17340kF.A06();
        }
        this.A01 = AbstractC36437HSs.A0W(handlerThread);
    }

    public void A00(C36924Hfa c36924Hfa, LEE lee, LEF lef, C36878Hen c36878Hen, BloksComponentQueryResources bloksComponentQueryResources, long j, boolean z) {
        C17340kF c17340kF;
        RunnableC36928Hfe runnableC36928Hfe;
        Runnable runnable;
        AbstractC93754aD.A1K(lee, lef);
        String strA01 = lee.A01();
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryLRUMemoryCache", AbstractC10760Rg.A0Z("storeResponseForKey:", strA01));
            Object obj = this.A04;
            synchronized (obj) {
                try {
                    c17340kF = this.A02;
                    AbstractC36927Hfd abstractC36927Hfd = (AbstractC36927Hfd) c17340kF.A03(strA01);
                    if (abstractC36927Hfd != null && (runnable = abstractC36927Hfd.A02) != null) {
                        this.A01.removeCallbacks(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jMax = c36878Hen.A00;
            if (jMax == Long.MAX_VALUE) {
                runnableC36928Hfe = null;
            } else {
                runnableC36928Hfe = new RunnableC36928Hfe(this, lee);
                Handler handler = this.A01;
                if (lef == LEF.A03) {
                    jMax = Math.max(jMax, 5L);
                }
                handler.postDelayed(runnableC36928Hfe, TimeUnit.SECONDS.toMillis(jMax));
            }
            synchronized (obj) {
                try {
                    c17340kF.A05(strA01, new C36925Hfb(c36924Hfa, lef, bloksComponentQueryResources, runnableC36928Hfe, null, j, z));
                    LinkedHashMap linkedHashMapA06 = c17340kF.A06();
                    this.A00 = linkedHashMapA06;
                    this.A03.A01(new HYR(linkedHashMapA06));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C24750yX.A0G(C0RG.A00, 0);
        } finally {
            AbstractC40851qU.A00();
        }
    }

    public void A01(LEE lee) {
        String strA01 = lee.A01();
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryLRUMemoryCache", "removeResponseForKey");
            synchronized (this.A04) {
                C18O.A1K(C0RG.A00, 0, C0RG.A01);
                C17340kF c17340kF = this.A02;
                c17340kF.A04(strA01);
                LinkedHashMap linkedHashMapA06 = c17340kF.A06();
                this.A00 = linkedHashMapA06;
                this.A03.A01(new HYR(linkedHashMapA06));
            }
        } finally {
            AbstractC40851qU.A00();
        }
    }

    @Override // p000X.InterfaceC44377Kvf
    public AbstractC36927Hfd DEX(LEE lee) throws NoSuchAlgorithmException {
        AbstractC36927Hfd abstractC36927Hfd;
        String strA01 = lee.A01();
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryLRUMemoryCache", AbstractC10760Rg.A0Z("syncFetchResponseForKey:", strA01));
            synchronized (this.A04) {
                abstractC36927Hfd = (AbstractC36927Hfd) this.A02.A03(strA01);
            }
            return abstractC36927Hfd;
        } finally {
            AbstractC40851qU.A00();
        }
    }
}
