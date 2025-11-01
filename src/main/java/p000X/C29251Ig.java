package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1Ig */
/* loaded from: classes2.dex */
public final class C29251Ig extends C4Cr implements C4GU {
    public final C273418w A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C29251Ig() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        super(contextA00, (C1D3) C272118f.A01(16469));
        this.A00 = C273518x.A00(65574);
        ((FbSharedPreferences) C272118f.A01(65663)).CmX(this, C1D9.A00);
    }

    public final void A02() {
        String string = this.A01.A04().toString();
        C24750yX.A0C(string);
        if (string.length() != 0) {
            ((HT1) this.A00.A00.get()).A06(C05D.A00(string));
            A01(string);
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C1BN.A09();
        A02();
    }
}
