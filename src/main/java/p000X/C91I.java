package p000X;

import android.content.Context;
import com.facebook.screenshot.ScreenRecordContentObserver;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.91I */
/* loaded from: classes5.dex */
public final class C91I implements C45X {
    public final Context A00;
    public final Context A01;
    public final C273418w A02;
    public final L77 A03;
    public final ScreenRecordContentObserver A04;
    public final OYU A05;
    public final Set A06;

    public C91I() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A00 = contextA0H;
        this.A01 = contextA0H;
        this.A04 = (ScreenRecordContentObserver) C272118f.A01(131260);
        this.A05 = (OYU) C272118f.A01(131229);
        this.A03 = (L77) C272118f.A01(65777);
        this.A02 = C273518x.A00(131233);
        this.A06 = AbstractC165607oQ.A1B();
    }

    @Override // p000X.C45X
    public String BEC() {
        return "CallScreenRecordDetector";
    }

    @Override // p000X.C45X
    @NeverInline
    public void init() {
        C0DX.A09(-2123122938, C0DX.A03(1954270112));
    }
}
