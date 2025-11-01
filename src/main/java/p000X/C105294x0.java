package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.4x0 */
/* loaded from: classes4.dex */
public final class C105294x0 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02 = C273518x.A00(98421);
    public final Context A03;
    public final C1Ae A04;

    public C105294x0(C1Ae c1Ae) {
        this.A04 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A03 = context;
        this.A01 = C27791Ba.A00(context, 131210);
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }
}
