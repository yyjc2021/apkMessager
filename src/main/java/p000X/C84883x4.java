package p000X;

import android.content.Context;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.3x4 */
/* loaded from: classes3.dex */
public final class C84883x4 implements InterfaceC89814Gv {
    public static final double A03;
    public static final ImmutableSet A04;
    public final Context A01;
    public final C84893x5 A02 = (C84893x5) C272118f.A01(65979);
    public final C273418w A00 = C273518x.A00(32893);

    static {
        String string = AbstractC84813wv.A01().toString();
        C24750yX.A0C(string);
        A03 = Double.parseDouble(string);
        A04 = new SingletonImmutableSet("nt_context");
    }

    public C84883x4() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
    }

    public final C58472je A00() {
        C58472je c58472jeA00 = AbstractC84903x6.A00();
        c58472jeA00.A0A("styles_id", "f120dca679661913f8c3201dfabaad01");
        c58472jeA00.A08("pixel_ratio", Double.valueOf(A03));
        c58472jeA00.A0A("bloks_version", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
        this.A00.A00.get();
        if (EndToEnd.isRunningEndToEndTest()) {
            c58472jeA00.A07("is_e2e_test", true);
        }
        c58472jeA00.A07("using_white_navbar", true);
        C28051Cd c28051Cd = AbstractC84983xE.A00;
        c58472jeA00.A07("is_push_on", Boolean.valueOf(((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC84983xE.A00, true)));
        return c58472jeA00;
    }

    @Override // p000X.InterfaceC89814Gv
    public ImmutableSet B4L() {
        return A04;
    }

    @Override // p000X.InterfaceC89814Gv
    public Object B4M(String str) {
        return A00();
    }
}
