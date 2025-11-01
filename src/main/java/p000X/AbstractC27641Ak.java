package p000X;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Random;
import java.util.Set;

/* renamed from: X.1Ak */
/* loaded from: classes2.dex */
public abstract class AbstractC27641Ak {
    public static C1B0 A00(Context context, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C0M4 c0m45, C0M4 c0m46, InterfaceC75853dk interfaceC75853dk, C49Q c49q, InterfaceC75873dm interfaceC75873dm, C1D4 c1d4, Set set, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        boolean z2;
        C0M4 c0m47 = c0m45;
        C19U c19uA01 = C19U.A01((MobileConfigContextTracker) C272118f.A01(65801));
        C272118f.A01(65933);
        c19uA01.A00.setCurrentVersion(BuildConfig.VERSION_NAME);
        c0m4.get();
        File filesDir = context instanceof Application ? context.getFilesDir() : context.getApplicationContext().getFilesDir();
        C1Ao c1Ao = new C1Ao();
        c1Ao.A00 = null;
        c1Ao.A01 = new C27681Ap(filesDir, c0m43, i);
        AssetManager assets = context.getAssets();
        C27701Ar c27701Ar = new InterfaceC88874Ck() { // from class: X.1Ar
            public final /* synthetic */ int A00;
            public final /* synthetic */ InterfaceC75873dm A02;

            public C27701Ar(InterfaceC75873dm interfaceC75873dm2, int i2) {
                i = i2;
                interfaceC75873dm = interfaceC75873dm2;
            }

            @Override // p000X.InterfaceC88874Ck
            public MobileConfigManagerHolderImpl AIz(File file, String str) {
                return ((C27671An) c0m4.get()).A00(interfaceC75873dm, str, i);
            }
        };
        if (new Random().nextInt(60) == 0) {
            int iA06 = (int) AnonymousClass001.A06();
            int iA00 = C0w6.A00(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2"), 0);
            if (iA00 == 0) {
                C0w6.A01(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2"), iA06 - ((int) (Math.random() * 2592000.0d)));
            } else if (iA00 + 2592000 <= iA06) {
                C0w6.A01(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2"), iA06);
                z = true;
            }
            z = false;
        } else {
            z = false;
        }
        AbstractC272018e.A05(66103);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        if (C16320gt.A01(contextA0H).A34 && new Random().nextInt(2) == 0) {
            int iA062 = (int) AnonymousClass001.A06();
            int iA002 = C0w6.A00(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2_advanced"), 0);
            if (iA002 == 0) {
                C0w6.A01(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2_advanced"), iA062 - ((int) (Math.random() * 86400.0d)));
            } else if (iA002 + 86400 <= iA062) {
                C0w6.A01(context, AbstractC10760Rg.A0Z("mc_ratelimit_", "api2_advanced"), iA062);
                z2 = true;
            }
            z2 = false;
        } else {
            z2 = false;
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
        int[][] iArr = AbstractC27721At.A00;
        boolean z3 = C18P.A1Q(65917);
        InterfaceC75853dk interfaceC75853dk2 = interfaceC75853dk != null ? interfaceC75853dk : null;
        C0M4 c0m48 = c0m46 != null ? c0m46 : null;
        EnumC27731Au enumC27731Au = (EnumC27731Au) AbstractC272018e.A05(16394);
        String str = enumC27731Au != EnumC27731Au.NONE ? enumC27731Au.value : "";
        C27751Aw c27751Aw = new C27751Aw();
        if (c0m45 == null) {
            c0m47 = c0m43;
        }
        C27761Ax c27761Ax = new C27761Ax();
        c27761Ax.A00 = new C27781Az(new C63462u4(c0m47, 2));
        c27761Ax.A01 = new C27781Az(new C62302s0(c0m44, 28));
        c27761Ax.A02 = iArr;
        C1B0 c1b0 = new C1B0(assets, interfaceC75853dk2, c19uA01, c27701Ar, c27751Aw, c1Ao, c27761Ax, c1d4, lightweightQuickPerformanceLogger, filesDir, str, set, c0m42, c0m43, c0m48, iArr, i2, true, z, z2, z3);
        if (c49q instanceof C27631Aj) {
            ((C27631Aj) c49q).A00 = c1b0;
        }
        return c1b0;
    }
}
