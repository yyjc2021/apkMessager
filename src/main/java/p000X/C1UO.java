package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1UO */
/* loaded from: classes2.dex */
public final class C1UO {
    public FuI A00;
    public boolean A01;
    public boolean A02;
    public final C273418w A03 = C273518x.A00(65663);

    public final void A00(boolean z) {
        this.A01 = z;
        C18N.A1I(C273418w.A0A(this.A03), C1UP.A02, z);
        FuI fuI = this.A00;
        if (fuI != null) {
            fuI.A00.A1d();
        }
    }

    public final boolean A01() {
        if (!this.A02) {
            this.A01 = ((FbSharedPreferences) this.A03.A00.get()).Ac7(C1UP.A02, false);
            this.A02 = true;
        }
        return this.A01;
    }
}
