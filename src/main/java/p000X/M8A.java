package p000X;

import com.google.android.gms.common.Feature;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8A extends AbstractC63332tk {
    public static final C33511cA A00;
    public static final L7I A01;
    public static final C1c2 A02;

    static {
        C1c2 c1c2 = new C1c2();
        A02 = c1c2;
        C46471M7j c46471M7j = new C46471M7j();
        A01 = c46471M7j;
        A00 = new C33511cA(c46471M7j, c1c2, "SmsRetriever.API");
    }

    @NeverInline
    public final AnonymousClass416 A04() {
        LGG lggA00 = LGF.A00();
        O2S o2s = new O2S();
        o2s.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2s;
        lggA00.A03 = new Feature[]{AbstractC47625MlU.A02};
        return LGG.A00(this, lggA00, 1567, 1);
    }
}
