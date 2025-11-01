package com.facebook.common.dextricksdi;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.DexLibLoader;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.Experiments;
import com.facebook.common.dextricks.verifier.Verifier;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC117035eg;
import p000X.AbstractC23830wA;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C056002b;
import p000X.C0M4;
import p000X.C0w6;
import p000X.C0w9;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1Vd;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C46a;
import p000X.C4A5;
import p000X.C98654jG;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class ColdstartExperimentsController implements C46a {
    public final Context A00;
    public final C98654jG A01;
    public final C0M4 A02;
    public static final AtomicLong A04 = new AtomicLong(Long.MAX_VALUE);
    public static final Object A03 = new Object();

    @NeverInline
    public ColdstartExperimentsController() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = new C271818c(65727);
        this.A01 = (C98654jG) C272118f.A01(68648);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        DexStore mainDexStore;
        DexStore mainDexStore2;
        if (EndToEnd.A04()) {
            return;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (!mobileConfigUnsafeContext.Ac4(36311981393645957L)) {
            z = mobileConfigUnsafeContext.Ac4(36311981393973638L);
        }
        C0w6.A02(this.A00, Experiments.DISABLE_MONITOR_VISITLOCKS, z);
        if (z && (DalvikInternals.installArtHacks(128, Build.VERSION.SDK_INT) & 128) == 0) {
            C18N.A0I(this.A02).DBI("MONITOR_VISITLOCKS", "Could not hook method");
        }
        if (mobileConfigUnsafeContext.AxI(36593456370288184L) > 0) {
            if (mobileConfigUnsafeContext.Ac4(36311981394104712L)) {
                synchronized (A03) {
                    try {
                        mainDexStore2 = DexLibLoader.getMainDexStore();
                    } catch (IOException | IllegalStateException e) {
                        C18960nH.A0J("ColdstartExperimentsController", "unable to clear dex config", e);
                    }
                    if (mainDexStore2 == null) {
                        throw AnonymousClass001.A0P("Main DexStore is null");
                    }
                    mainDexStore2.atomicReplaceConfig(new DexStore.Config.Builder().build());
                }
                return;
            }
            int i = mobileConfigUnsafeContext.Ac4(36311981392793984L) ? 65536 : -1;
            byte bA00 = (byte) C1Vd.A00(AbstractC117035eg.A00, interfaceC90164IoA08, 0);
            C056002b c056002bA00 = this.A01.A00();
            synchronized (A03) {
                try {
                    mainDexStore = DexLibLoader.getMainDexStore();
                } catch (IOException | IllegalStateException e2) {
                    C18960nH.A0J("ColdstartExperimentsController", "unable to set dex config", e2);
                }
                if (mainDexStore == null) {
                    throw AnonymousClass001.A0P("Main DexStore is null");
                }
                DexStore.Config.Builder builder = new DexStore.Config.Builder(mainDexStore.readConfig());
                builder.mArtTruncatedDexSize = i;
                builder.mPgoCompilerFilter = (byte) 0;
                builder.mMultidexCompilationStrategy = bA00;
                builder.mEnableMixedMode = false;
                builder.mEnableMixedModeClassPath = false;
                builder.mEnableMixedModePgo = false;
                builder.mDoPeriodicPgoCompilation = c056002bA00.A2W;
                builder.setMinTimeBetweenPgoCompilationDays(c056002bA00.A06);
                mainDexStore.atomicReplaceConfig(builder.build());
            }
        }
    }

    public void A01() {
        C18O.A0C().A02();
        A04.set(SystemClock.elapsedRealtime());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Context context = this.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        C0w6.A02(context, Experiments.MDCLAN_BLACKLIST_GK_ENABLED_FILENAME, mobileConfigUnsafeContext.Ac5(36323938587071437L, false));
        C0w6.A02(context, Experiments.ANDROID_ABORTHOOKS_ENABLED, mobileConfigUnsafeContext.Ac5(36323938587202511L, false));
        C0w6.A02(context, Experiments.ANDROID_ENABLE_OXYGEN_CRASH_REPORTER, mobileConfigUnsafeContext.Ac5(36323938587136974L, false));
        A00();
        C0w6.A02(context, Experiments.ENABLE_IO_LOGGING_ACROSS_ADD_DEXES, mobileConfigUnsafeContext.Ac5(36323938587268048L, false));
        C0w6.A02(context, Experiments.DISABLE_DEX_VERIFIER, mobileConfigUnsafeContext.Ac4(36313656430370339L));
        C0w6.A02(context, Experiments.DISABLE_RUNTIME_VERIFICATION_INPAINTER, mobileConfigUnsafeContext.Ac4(36322547012357199L));
        if (mobileConfigUnsafeContext.Ac4(36322547012422736L)) {
            Verifier.forceDisableRuntimeVerificationWithInpainter();
        }
        C0w6.A02(context, Experiments.DISABLE_DEX_COLLISION_CHECK, mobileConfigUnsafeContext.Ac4(36313656430435876L));
        C0w6.A02(context, Experiments.MDCLJ_USE_DUMMY_EXCEPTION, false);
        C0w6.A02(context, Experiments.USE_REFLECTION_CLASSLOADER, mobileConfigUnsafeContext.Ac4(36313656431222310L));
        C0w6.A02(context, Experiments.SKIP_MANIFEST, mobileConfigUnsafeContext.Ac4(36322813300395393L));
        C0w6.A02(context, Experiments.SKIP_MANIFEST_RELEASE, mobileConfigUnsafeContext.Ac4(36322813300592002L));
        C0w6.A02(context, Experiments.ENABLE_MDCLL, mobileConfigUnsafeContext.Ac4(36322813301181829L));
        C0w6.A01(context, Experiments.CLASS_RECORDER_COINFLIP_RATE, (int) mobileConfigUnsafeContext.AxJ(36604288277552253L, 0L));
        C0w6.A01(context, Experiments.CLASS_RECORDER_THRESHOLD, (int) mobileConfigUnsafeContext.AxJ(36604288277617790L, 25000L));
        C0w6.A02(context, Experiments.CLASS_RECORDER_RUN_INITIALIZER, mobileConfigUnsafeContext.Ac5(36322813300985219L, false));
        C0w6.A02(context, Experiments.CLASS_RECORDER_PRELOAD_CLASS, mobileConfigUnsafeContext.Ac5(2342165822514744708L, true));
        C0w6.A02(context, Experiments.DISABLE_DEX_ISUPTODATE_CHECK, mobileConfigUnsafeContext.Ac4(36311294198615023L));
        C0w6.A02(context, Experiments.ENABLED_MPROTECT_CODE_BACKGROUND, mobileConfigUnsafeContext.Ac4(36312363644949533L));
        C4A5 c4a5A03 = C1CO.A03();
        C0w9 c0w9 = new C0w9();
        c0w9.A00 = context;
        AbstractC23830wA.A02(c0w9, Experiments.DISABLE_ARTDEBUGFIX);
        if (C18N.A1X(c4a5A03, 72339773389343580L)) {
            C0w6.A02(context, Experiments.DISABLE_ARTDEBUGFIX, true);
        }
        C0w6.A02(context, Experiments.DISABLE_COLDSTART_CLASS_PRELOADING, mobileConfigUnsafeContext.Ac4(36324303653918177L));
        C0w6.A02(context, Experiments.DISABLE_SECONDARY_CLASS_PRELOADING, mobileConfigUnsafeContext.Ac4(36324303653983714L));
        C0w6.A01(context, Experiments.CLASS_PRELOAD_OP, (int) mobileConfigUnsafeContext.AxI(36604288277945471L));
        C0w6.A02(context, Experiments.HALFNOSIS_LOGGING_SAMPLING, mobileConfigUnsafeContext.Ac4(36326253569006607L));
        C0w6.A01(context, Experiments.HALFNOSIS_LOGGING_SAMPLING_COINFLIP, (int) mobileConfigUnsafeContext.AxI(36607728545767709L));
        C0w6.A02(context, Experiments.SYNCHRONIZED_DEX_CONFIG, mobileConfigUnsafeContext.Ac4(36322813301312902L));
        C0w6.A02(context, Experiments.IS_MLOCK_TEST_ENABLED, mobileConfigUnsafeContext.Ac4(36326369533385790L));
        C0w6.A02(context, Experiments.CLASS_LOADER_INSTALL_JIT_SUSPEND, mobileConfigUnsafeContext.Ac4(36326446842535020L));
        C0w6.A02(context, Experiments.STARTUP_JIT_SUSPEND, mobileConfigUnsafeContext.Ac4(36326446842600557L));
    }

    @Override // p000X.C46a
    public int Afn() {
        return -1;
    }

    @Override // p000X.C46a
    public void Bwy(int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (SystemClock.elapsedRealtime() - A04.get() > 10000) {
            A01();
        } else if (i == 14373) {
            AbstractC93764aE.A0i();
            A00();
        }
    }
}
