package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes6.dex */
public final class DUG implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f1360$t;
    public final Object A00;
    public final Object A01;

    public DUG(Object obj, Object obj2, int i) {
        this.f1360$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        Runnable runnableC28789Dgo;
        switch (this.f1360$t) {
            case 0:
                C24750yX.A0G(c28051Cd, 1);
                runnableC28789Dgo = new RunnableC28789Dgo((C2JG) this.A01, c28051Cd, (D4R) this.A00);
                break;
            case 1:
                C24750yX.A0G(c28051Cd, 1);
                runnableC28789Dgo = new RunnableC28790Dgp((C2JG) this.A01, c28051Cd, (D8I) this.A00);
                break;
            default:
                C18O.A1K(fbSharedPreferences, 0, c28051Cd);
                AbstractC22355AkG.A1P((C2JG) this.A00, fbSharedPreferences.Ac7(c28051Cd, false));
                return;
        }
        AbstractC70243Kc.A00(runnableC28789Dgo);
    }
}
