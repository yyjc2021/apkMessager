package com.facebook.messenger.app;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Debug;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.app.MessengerApplicationImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC16190gd;
import p000X.AbstractC16220gg;
import p000X.AbstractC272018e;
import p000X.C02O;
import p000X.C02S;
import p000X.C09430Kq;
import p000X.C0LR;
import p000X.C0M4;
import p000X.C0MI;
import p000X.C0RU;
import p000X.C10R;
import p000X.C14460dd;
import p000X.C14470de;
import p000X.C16130gX;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C272818m;
import p000X.C273618z;
import p000X.C29321Iv;
import p000X.C2AG;
import p000X.C61292qD;
import p000X.C61342qK;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class MessengerApplicationImpl extends C09430Kq implements C0LR, C10R, CallerContextable {
    public final C14470de A00;
    public final C0M4 A06;
    public final MessengerApplication A07;
    public final C0M4 A03 = new C271818c(65725);
    public final C0M4 A04 = new C271818c(66262);
    public final C0M4 A01 = new C271818c(147528);
    public final C0M4 A09 = new C271818c(67028);
    public final C0M4 A08 = new C271818c(67031);
    public final C0M4 A0A = new C271818c(65574);
    public final C0M4 A05 = new C271818c(65879);
    public final C0M4 A02 = new C271818c(67661);

    public MessengerApplicationImpl(MessengerApplication messengerApplication) {
        this.A07 = messengerApplication;
        this.A00 = messengerApplication.A04;
        this.A06 = new C271918d(messengerApplication, 67117);
        C02S.A07 = C02O.A00;
    }

    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0de, java.lang.Throwable] */
    @Override // p000X.C09430Kq
    public void A00() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C14470de c14470deA00 = AbstractC16220gg.A01;
        if (c14470deA00 == null) {
            c14470deA00 = AbstractC16220gg.A00();
        }
        C14460dd c14460ddA00 = c14470deA00.A00("MessengerApplicationImpl.onCreate");
        try {
            C14470de c14470de = AbstractC16220gg.A01;
            ?? A00 = c14470de;
            if (c14470de == null) {
                A00 = AbstractC16220gg.A00();
            }
            try {
                C14460dd c14460ddA002 = A00.A00("app_runOnApplicationInit");
                try {
                    C16130gX c16130gX = C16130gX.A0M;
                    if (c16130gX == null) {
                        Preconditions.checkNotNull(c16130gX);
                        throw C0RU.createAndThrow();
                    }
                    C271918d c271918d = new C271918d(66216);
                    C271818c c271818c = new C271818c(16445);
                    AbstractC16190gd.A01 = c271918d;
                    AbstractC16190gd.A00 = c271818c;
                    C0M4 c0m4 = this.A02;
                    c16130gX.A02((C0MI) c0m4.get());
                    ((StrictModeDI) AbstractC272018e.A05(292)).initiliazeStrictMode(this.A07);
                    c14460ddA002.close();
                    C14470de c14470deA002 = AbstractC16220gg.A01;
                    if (c14470deA002 == null) {
                        c14470deA002 = AbstractC16220gg.A00();
                    }
                    C14460dd c14460ddA003 = c14470deA002.A00("app_waitForAppInitLock");
                    try {
                        ((C273618z) C272118f.A01(67309)).A02();
                        c14460ddA003.close();
                        c14460ddA00.close();
                        C272818m c272818m = (C272818m) c0m4.get();
                        if (c272818m.A05.getAndSet(true)) {
                            return;
                        }
                        c272818m.A00 = 824316542;
                        C272818m.A00(c272818m);
                    } catch (Throwable th) {
                        throw th;
                    }
                } finally {
                    c14460ddA002.close();
                }
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A00, th2);
                throw A00;
            }
        } catch (Throwable th3) {
            try {
                c14460ddA00.close();
                throw th3;
            } catch (Throwable th4) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                throw th3;
            }
        }
    }

    @Override // p000X.C09430Kq
    public void A01() {
        C2AG.A00(C1BN.A00(), (C2AG) this.A05.get(), 15);
    }

    @Override // p000X.C09430Kq
    public void A02(final int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Runnable runnable = new Runnable() { // from class: X.2q7
            public static final String __redex_internal_original_name = "MessengerApplicationImpl$$ExternalSyntheticLambda0";

            /* JADX WARN: Removed duplicated region for block: B:58:0x01bc  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0212  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x02d3  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x02e1  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x02f2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C63082tI c63082tIA3v;
                C0ME c0me;
                List listUnmodifiableList;
                MessengerApplicationImpl messengerApplicationImpl = this;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                int i2 = i;
                C0M4 c0m4 = messengerApplicationImpl.A06;
                C4KL c4kl = (C4KL) c0m4.get();
                C24750yX.A0G(fbUserSession2, 0);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36310456682348918L)) {
                    long j = c4kl.A00;
                    long jNow = ((InterfaceC17960lN) c4kl.A04.A00.get()).now();
                    c4kl.A00 = jNow;
                    long j2 = j == 0 ? -1L : jNow - j;
                    long j3 = c4kl.A01;
                    c4kl.A01 = i2;
                    C35291fi c35291fi = (C35291fi) c4kl.A05.A00.get();
                    if (AnonymousClass557.A00 == null) {
                        synchronized (AnonymousClass557.class) {
                            if (AnonymousClass557.A00 == null) {
                                AnonymousClass557.A00 = new AnonymousClass557(c35291fi);
                            }
                        }
                    }
                    c63082tIA3v = AnonymousClass557.A00.A00.A3v(C4KL.A08);
                    if (c63082tIA3v.A0F()) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        ((ActivityManager) C273418w.A0D(c4kl.A03)).getMemoryInfo(memoryInfo);
                        c63082tIA3v.A0C("trim_level", Integer.valueOf(i2));
                        c63082tIA3v.A0C("milliseconds_since_last_trim", Long.valueOf(j2));
                        c63082tIA3v.A0C("last_trim_level", Long.valueOf(j3));
                        Context context = c4kl.A02;
                        c63082tIA3v.A0C(AnonymousClass000.A00(MapboxConstants.ANIMATION_DURATION_SHORT), Integer.valueOf(C063805w.A00(context)));
                        c63082tIA3v.A0C("device_total_memory_bytes", Long.valueOf(AbstractC064005y.A03(context)));
                        c63082tIA3v.A0C("low_memory_threshold_bytes", Long.valueOf(memoryInfo.threshold));
                        c63082tIA3v.A0C("before_trim_available_memory_bytes", Long.valueOf(memoryInfo.availMem));
                        c63082tIA3v.A0B("before_trim_system_in_low_memory_state", Boolean.valueOf(memoryInfo.lowMemory));
                        Runtime runtime = Runtime.getRuntime();
                        c63082tIA3v.A0C("before_trim_java_heap_kb", Long.valueOf(runtime.totalMemory() - runtime.freeMemory()));
                        c63082tIA3v.A0C("before_trim_native_heap_total_bytes", Long.valueOf(Debug.getNativeHeapSize()));
                        c63082tIA3v.A0C("before_trim_native_heap_allocated_bytes", Long.valueOf(Debug.getNativeHeapAllocatedSize()));
                        c63082tIA3v.A0C("before_trim_native_heap_free_bytes", Long.valueOf(Debug.getNativeHeapFreeSize()));
                        if (mobileConfigUnsafeContext.Ac4(36310456682414455L)) {
                            Debug.MemoryInfo memoryInfo2 = new Debug.MemoryInfo();
                            Debug.getMemoryInfo(memoryInfo2);
                            c63082tIA3v.A0C("before_trim_total_pss_kb", Integer.valueOf(memoryInfo2.getTotalPss()));
                            c63082tIA3v.A0C("before_trim_total_private_dirty_kb", Integer.valueOf(memoryInfo2.getTotalPrivateDirty()));
                            c63082tIA3v.A0C("before_trim_total_shared_dirty_kb", Integer.valueOf(memoryInfo2.getTotalSharedDirty()));
                        }
                    }
                } else {
                    c63082tIA3v = null;
                }
                C2AG c2ag = (C2AG) messengerApplicationImpl.A05.get();
                if (i2 == 5) {
                    c0me = C0ME.A07;
                } else if (i2 == 10) {
                    c0me = C0ME.A06;
                } else if (i2 == 15) {
                    c0me = C0ME.A05;
                } else if (i2 == 20) {
                    c0me = C0ME.A08;
                } else if (i2 == 40) {
                    c0me = C0ME.A02;
                } else {
                    if (i2 != 60) {
                        if (i2 == 80) {
                            c0me = C0ME.A03;
                        }
                        Context contextA00 = FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        C2AG.A00(C1BN.A06(interfaceC90234Iy2), c2ag, i2);
                        if (((C1GO) messengerApplicationImpl.A03.get()).A08() >= 1000 && ((InterfaceC88614Az) messengerApplicationImpl.A01.get()).BVQ() && C17890lF.A00().A05()) {
                            if (i2 <= 20 || i2 == 15) {
                                if (((C4BJ) messengerApplicationImpl.A04.get()).BYw()) {
                                    Object objA04 = C1C7.A04(fbUserSession2, 81952);
                                    if (objA04 == null) {
                                        Preconditions.checkNotNull(objA04);
                                        throw C0RU.createAndThrow();
                                    }
                                    C475027a c475027a = (C475027a) objA04;
                                    synchronized (c475027a) {
                                        c475027a.A00 = null;
                                    }
                                }
                            } else if (i2 == 10) {
                                ((C36241hQ) C1C7.A04(fbUserSession2, 67889)).A01.clear();
                            }
                            if (i2 != 15 || i2 >= 80) {
                            }
                        }
                        C4KL c4kl2 = (C4KL) c0m4.get();
                        if (c63082tIA3v == null && c63082tIA3v.A0F()) {
                            ActivityManager.MemoryInfo memoryInfo3 = new ActivityManager.MemoryInfo();
                            ((ActivityManager) C273418w.A0D(c4kl2.A03)).getMemoryInfo(memoryInfo3);
                            c63082tIA3v.A0C("after_trim_available_memory_bytes", Long.valueOf(memoryInfo3.availMem));
                            c63082tIA3v.A0B("after_trim_system_in_low_memory_state", Boolean.valueOf(memoryInfo3.lowMemory));
                            Runtime runtime2 = Runtime.getRuntime();
                            c63082tIA3v.A0C("after_trim_java_heap_kb", Long.valueOf(runtime2.totalMemory() - runtime2.freeMemory()));
                            c63082tIA3v.A0C("after_trim_native_heap_total_bytes", Long.valueOf(Debug.getNativeHeapSize()));
                            c63082tIA3v.A0C("after_trim_native_heap_allocated_bytes", Long.valueOf(Debug.getNativeHeapAllocatedSize()));
                            c63082tIA3v.A0C("after_trim_native_heap_free_bytes", Long.valueOf(Debug.getNativeHeapFreeSize()));
                            if (C18N.A1X(C1CO.A08(), 36310456682414455L)) {
                                Debug.MemoryInfo memoryInfo4 = new Debug.MemoryInfo();
                                Debug.getMemoryInfo(memoryInfo4);
                                c63082tIA3v.A0C("after_trim_total_pss_kb", Integer.valueOf(memoryInfo4.getTotalPss()));
                                c63082tIA3v.A0C("after_trim_total_private_dirty_kb", Integer.valueOf(memoryInfo4.getTotalPrivateDirty()));
                                c63082tIA3v.A0C("after_trim_total_shared_dirty_kb", Integer.valueOf(memoryInfo4.getTotalSharedDirty()));
                            }
                            c63082tIA3v.A09();
                            return;
                        }
                    }
                    c0me = C0ME.A04;
                }
                Set set = c2ag.A05;
                synchronized (set) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(set));
                    C24750yX.A0C(listUnmodifiableList);
                }
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC17600kh) it.next()).onTrim(c0me);
                }
                if (FbInjector.A02 != null) {
                }
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy22 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                FbUserSession fbUserSession32 = C19p.A07;
                C2AG.A00(C1BN.A06(interfaceC90234Iy22), c2ag, i2);
                if (((C1GO) messengerApplicationImpl.A03.get()).A08() >= 1000) {
                    if (i2 <= 20) {
                        if (((C4BJ) messengerApplicationImpl.A04.get()).BYw()) {
                        }
                        if (i2 != 15) {
                            ((C36241hQ) C1C7.A04(fbUserSession2, 67889)).A01.clear();
                        }
                    }
                }
                C4KL c4kl22 = (C4KL) c0m4.get();
                if (c63082tIA3v == null) {
                }
            }
        };
        if (((C29321Iv) this.A08.get()).A06()) {
            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
            C1IT c1it = (C1IT) this.A09.get();
            c1i7.A01 = runnable;
            c1i7.A03("TrimMemory");
            c1i7.A02("ForUiThread");
            c1i7.A04 = String.valueOf(i);
            c1it.A03(c1i7.A01(), "KeepExisting");
        } else {
            runnable.run();
        }
        C61342qK c61342qK = ((C61292qD) C1Y5.A00("com_facebook_messaging_app_plugins_interfaces_lowmemory_OnTrimMemorySpec", "All", new Object[0])).A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c61342qK.A00;
        c1ye.A05("messaging.app.lowmemory.OnTrimMemorySpec", "onTrimMemory");
        c1ye.A00();
    }

    @Override // p000X.C10R
    public Resources B45() {
        return (Resources) this.A0A.get();
    }

    @Override // p000X.C0LR
    public Context getContext() {
        return this.A07;
    }
}
