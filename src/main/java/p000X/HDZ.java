package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;

/* loaded from: classes7.dex */
public final class HDZ implements Runnable {
    public static final String __redex_internal_original_name = "AccountRowViewHolder$unseenCountListener$1$onSharedPreferenceChanged$1";
    public final /* synthetic */ C32136Eza A00;
    public final /* synthetic */ FbSharedPreferences A01;
    public final /* synthetic */ C28051Cd A02;

    public HDZ(C32136Eza c32136Eza, FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        this.A00 = c32136Eza;
        this.A02 = c28051Cd;
        this.A01 = fbSharedPreferences;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32136Eza c32136Eza = this.A00;
        List list = C44C.A0J;
        C28051Cd c28051Cd = c32136Eza.A0D;
        if (c28051Cd != null) {
            C28051Cd c28051Cd2 = this.A02;
            if (C24750yX.areEqual(c28051Cd2, c28051Cd)) {
                C32136Eza.A00(c32136Eza, C18N.A05(this.A01, c28051Cd2));
            }
        }
    }
}
