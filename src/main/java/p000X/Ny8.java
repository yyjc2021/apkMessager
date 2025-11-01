package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner.UnsendWarningBanner;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class Ny8 implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f2952$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public Ny8(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2952$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        if (this.f2952$t == 0) {
            C24750yX.A0G(c28051Cd, 1);
            C28051Cd c28051Cd2 = (C28051Cd) this.A01;
            if (C24750yX.areEqual(c28051Cd2, c28051Cd)) {
                C0WC c0wc = (C0WC) this.A02;
                Object objBMb = ((FbSharedPreferences) this.A03).BMb(c28051Cd2);
                if (!(objBMb instanceof Boolean) || objBMb == null) {
                    objBMb = this.A00;
                }
                c0wc.D60(objBMb);
                return;
            }
            return;
        }
        UnsendWarningBanner unsendWarningBanner = (UnsendWarningBanner) this.A03;
        ThreadSummary threadSummary = (ThreadSummary) this.A01;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        C82Y c82y = unsendWarningBanner.A05;
        if (c82y.A02(unsendWarningBanner.A01)) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c82y.A00);
            C28051Cd c28051Cd3 = C1DM.A4D;
            if (fbSharedPreferencesA0B.Ac7(C5S3.A04(threadKey), false)) {
                UnsendWarningBanner.A00((Context) this.A00, unsendWarningBanner.A01, threadSummary, (LC1) this.A02, unsendWarningBanner);
                return;
            }
        }
        ((LC1) this.A02).A00();
    }
}
