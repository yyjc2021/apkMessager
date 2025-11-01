package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;

/* renamed from: X.2oC */
/* loaded from: classes2.dex */
public final class C60172oC implements CallerContextable {
    public static final String __redex_internal_original_name = "FbAppModuleDownloader";
    public final C056302e A00;
    public final C273418w A01;
    public final C60262oM A02;
    public final C60182oD A03;
    public final C02I A04;
    public final C056302e A05;

    public C60172oC(int i) {
    }

    public C60172oC() {
        Context contextA00;
        this.A01 = C273518x.A00(65733);
        this.A04 = (C02I) C272118f.A01(65599);
        this.A03 = (C60182oD) C272118f.A01(16882);
        C056302e c056302e = (C056302e) C272118f.A01(66309);
        this.A05 = c056302e;
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        C60212oG c60212oG = (C60212oG) C272118f.A01(16901);
        C273418w c273418wA00 = C273518x.A00(49259);
        this.A02 = new C60262oM(contextA00, c60212oG, (OZF) C272118f.A01(65870), c60192oE, (C60222oI) C272118f.A01(16903), c273418wA00, "voltron");
        this.A00 = c056302e;
    }
}
