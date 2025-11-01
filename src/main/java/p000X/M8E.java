package p000X;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.TelemetryData;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8E extends AbstractC63332tk implements OVM {
    public static final C33511cA A00;
    public static final L7I A01;
    public static final C1c2 A02;

    static {
        C1c2 c1c2 = new C1c2();
        A02 = c1c2;
        C46473M7l c46473M7l = new C46473M7l();
        A01 = c46473M7l;
        A00 = new C33511cA(c46473M7l, c1c2, "ClientTelemetry.API");
    }

    @Override // p000X.OVM
    public final AnonymousClass416 Bey(TelemetryData telemetryData) {
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC47597Ml1.A00};
        lggA00.A02 = false;
        O2R o2r = new O2R();
        o2r.A00 = telemetryData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2r;
        return AbstractC63332tk.A00(this, lggA00.A01(), 2);
    }
}
