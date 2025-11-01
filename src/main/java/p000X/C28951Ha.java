package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.perftest.PerfTestConfig;
import com.facebook.common.perftest.base.PerfTestConfigBase;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1Ha */
/* loaded from: classes2.dex */
public final class C28951Ha implements AnonymousClass455, C4GU {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public Runnable A00;
    public final PerfTestConfig A01;
    public final C27661Am A02;
    public final FbSharedPreferences A03;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A05;
        C4JC c4jcA06 = c28051Cd.A06("perfmarker_to_logcat");
        C24750yX.A0C(c4jcA06);
        A04 = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("perfmarker_to_logcat_json");
        C24750yX.A0C(c4jcA062);
        A05 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("perfmarker_send_all");
        C24750yX.A0C(c4jcA063);
        A06 = (C28051Cd) c4jcA063;
    }

    public C28951Ha() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        PerfTestConfig perfTestConfig = (PerfTestConfig) C272118f.A01(16474);
        C27661Am c27661Am = (C27661Am) C272118f.A01(65933);
        this.A03 = fbSharedPreferences;
        this.A01 = perfTestConfig;
        this.A02 = c27661Am;
    }

    @Override // p000X.AnonymousClass455
    public boolean BVD() {
        return PerfTestConfigBase.A02;
    }

    @Override // p000X.AnonymousClass455
    public boolean BYp() {
        return this.A02 != null && 1 == BuildConstants.A00();
    }

    @Override // p000X.AnonymousClass455
    public TriState BZk() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        return ((c16390h0A01.ABV ? c16390h0A01.A8b : this.A03.Ac7(A04, false)) || ((Boolean) AnonymousClass016.A01(C1K1.A00).getValue()).booleanValue()) ? TriState.YES : TriState.NO;
    }

    @Override // p000X.AnonymousClass455
    public TriState BZl() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        return ((c16390h0A01.ABV ? c16390h0A01.A8c : this.A03.Ac7(A05, false)) || ((Boolean) AnonymousClass016.A01(C1K3.A00).getValue()).booleanValue()) ? TriState.YES : TriState.NO;
    }

    @Override // p000X.AnonymousClass455
    public boolean Bag() {
        return AbstractC28351Dx.A01;
    }

    @Override // p000X.AnonymousClass455
    public TriState Bb8() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        return ((c16390h0A01.ABV ? c16390h0A01.A8a : this.A03.Ac7(A06, false)) || ((Boolean) AnonymousClass016.A01(C1KM.A00).getValue()).booleanValue()) ? TriState.YES : TriState.NO;
    }

    @Override // p000X.AnonymousClass455
    public void D5v(Runnable runnable) {
        this.A00 = runnable;
        FbSharedPreferences fbSharedPreferences = this.A03;
        fbSharedPreferences.CmX(this, A04);
        fbSharedPreferences.CmX(this, A05);
        fbSharedPreferences.CmX(this, A06);
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
        }
    }
}
