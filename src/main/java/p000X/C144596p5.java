package p000X;

import android.content.Context;
import android.provider.Settings;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6p5 */
/* loaded from: classes4.dex */
public final class C144596p5 implements InterfaceC22031AeT {
    public final C28051Cd A00;

    public C144596p5() {
        C4JC c4jcA06 = AbstractC28041Cc.A05.A06("motion_reduction_preference");
        C24750yX.A0C(c4jcA06);
        this.A00 = (C28051Cd) c4jcA06;
    }

    public final EnumC144606p6 A00() {
        EnumC144606p6 enumC144606p6 = (EnumC144606p6) EnumC144606p6.A00.get(Integer.valueOf(((FbSharedPreferences) C272118f.A01(65663)).Atr(this.A00, EnumC144606p6.A05.value)));
        return enumC144606p6 == null ? EnumC144606p6.A06 : enumC144606p6;
    }

    @Override // p000X.InterfaceC22031AeT
    public boolean BZK(Context context) {
        C24750yX.A0G(context, 0);
        int iOrdinal = A00().ordinal();
        return iOrdinal == 2 || (iOrdinal != 1 && iOrdinal == 3 && Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
    }
}
