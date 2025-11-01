package p000X;

import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.quickpromotion.ThreadActionSystemBanner;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.NrX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49618NrX implements E8G {

    /* renamed from: $t */
    public final int f2900$t;
    public final Object A00;

    public C49618NrX(Object obj, int i) {
        this.f2900$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E8G
    public void onDismiss() {
        switch (this.f2900$t) {
            case 0:
                ((LC1) this.A00).A00();
                break;
            case 1:
                C273418w.A0G(((ThreadActionSystemBanner) this.A00).A03);
                C28061Ce c28061Ce = C41H.A04;
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C28061Ce c28061Ce2 = C41H.A03;
                C18O.A1H(fbSharedPreferencesA0W.edit(), c28061Ce2, C18N.A05(fbSharedPreferencesA0W, c28061Ce2));
                break;
            default:
                NM5 nm5 = ((MVj) this.A00).A01;
                if (nm5 != null) {
                    nm5.A06(null);
                    break;
                }
                break;
        }
    }
}
