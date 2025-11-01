package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class G9G {
    public final C273418w A00 = C18N.A0L();
    public final C1YA A01 = (C1YA) C272118f.A01(67656);

    public final boolean A00() {
        boolean zA00 = this.A01.A00();
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
        User userA0Y = C18P.A0Y();
        C28081Cg c28081Cg = C28061Ce.A01;
        C28051Cd c28051Cd = C1DM.A1Y;
        C24750yX.A0G(c28051Cd, 0);
        return fbSharedPreferencesA0B.Ac7(c28081Cg.A03(C28081Cg.A00(c28051Cd, c28081Cg), ECH.A0y(userA0Y)), AnonymousClass001.A1N(zA00 ? 1 : 0));
    }
}
