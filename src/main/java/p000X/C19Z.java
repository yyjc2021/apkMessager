package p000X;

import android.content.Context;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;

/* renamed from: X.19Z */
/* loaded from: classes2.dex */
public final class C19Z extends C0K2 implements C0LY {
    public final C0M4 A00;
    public final C0M4 A01;

    public C19Z() {
        super(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
        this.A01 = new C271818c(114757);
        this.A00 = new C271818c(99608);
    }

    public boolean A00() {
        C1BN.A0D(FbInjector.A00());
        return C18N.A1X(C1CO.A08(), 36316787469332146L);
    }

    public boolean A01() {
        C1BN.A0D(FbInjector.A00());
        return C18N.A1X(C1CO.A08(), 36316787462778484L);
    }

    public boolean A02() {
        C1BN.A0D(FbInjector.A00());
        return C18N.A1X(C1CO.A08(), 36316787469266609L);
    }

    public boolean A03() {
        Context context = super.A01;
        C24750yX.A0G(context, 0);
        C16390h0 c16390h0A01 = C16320gt.A01(context);
        return EndToEnd.A05() || (EndToEnd.isRunningEndToEndTest() && c16390h0A01.A6b) || c16390h0A01.A6b;
    }
}
