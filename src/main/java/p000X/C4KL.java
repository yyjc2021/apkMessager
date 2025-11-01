package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.4KL */
/* loaded from: classes3.dex */
public final class C4KL {
    public static final C36591i1 A08 = C36591i1.A00("efficiency", "system_trim_memory");
    public long A00;
    public long A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final C1Ae A07;

    public C4KL(C1Ae c1Ae) {
        this.A07 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A06 = context;
        this.A03 = C27791Ba.A00(context, 131196);
        this.A05 = C273518x.A00(65723);
        this.A04 = C273518x.A00(131160);
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }
}
