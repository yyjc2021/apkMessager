package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DUE implements C4GU {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C196369Nf A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public DUE(C2JG c2jg, C196369Nf c196369Nf, boolean z) {
        this.A00 = c2jg;
        this.A01 = c196369Nf;
        this.A02 = z;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C2JG c2jg = this.A00;
        C196369Nf c196369Nf = this.A01;
        AbstractC22355AkG.A1P(c2jg, C196369Nf.A05(c196369Nf, c196369Nf.A06, this.A02));
    }
}
