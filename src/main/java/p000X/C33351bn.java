package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1bn */
/* loaded from: classes2.dex */
public final class C33351bn {
    public static final C28051Cd A05 = new C28051Cd("MESSAGING_REGION_HINT");
    public static final C28051Cd A06 = new C28051Cd("MESSAGING_REGION_HINT_TIME");
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C33351bn() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A03 = C273518x.A00(65939);
        this.A04 = C273518x.A00(65663);
        this.A01 = C273518x.A00(131160);
        this.A02 = C273518x.A00(66098);
    }
}
