package p000X;

import android.content.Context;
import android.database.ContentObserver;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CtC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27350CtC {
    public ContentObserver A00;
    public Function0 A01;
    public final Context A02;
    public final AtomicInteger A03;
    public final C0K4 A04;
    public final C4D0 A05;
    public final InterfaceC17500kW A06;
    public final C0WC A07;

    public C27350CtC(Context context, C4D0 c4d0) {
        C24750yX.A0G(c4d0, 2);
        this.A05 = c4d0;
        this.A02 = AbstractC22353AkE.A08(context);
        this.A04 = AbstractC22363AkO.A0t(C0RG.A0C, this, 24);
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A07 = c0vwA00;
        this.A03 = new AtomicInteger(0);
        this.A06 = new AnonymousClass189(new C29056DmN(this, null, 13), new AnonymousClass189((Function2) new C22689App(this, null, 34), (InterfaceC17500kW) c0vwA00, 1), 0);
    }
}
