package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JkV */
/* loaded from: classes8.dex */
public final class C41615JkV {
    public static final String A03 = AbstractC10760Rg.A0Z("Survey Remix:", "SimonTransformer");
    public static final EnumC40023Iyn[] A04 = {EnumC40023Iyn.RADIO, EnumC40023Iyn.MESSAGE, EnumC40023Iyn.TEXT, EnumC40023Iyn.CHECKBOX, EnumC40023Iyn.RATINGMATRIX, EnumC40023Iyn.LIKERT, EnumC40023Iyn.ICONSCALE, EnumC40023Iyn.DROPDOWN};
    public static final C28051Cd A05 = C18N.A0S(AbstractC28041Cc.A02, "structured_survey/intern_dev_mode_enabled");
    public boolean A00;
    public final Context A01;
    public final C35261ff A02;

    public C41615JkV() {
        C271818c c271818cA0F = AbstractC93744aC.A0F();
        this.A01 = FbInjector.A00();
        this.A02 = (C35261ff) C272118f.A01(16661);
        c271818cA0F.get();
        this.A00 = ((FbSharedPreferences) c271818cA0F.get()).Ac7(A05, false);
    }
}
