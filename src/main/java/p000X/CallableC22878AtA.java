package p000X;

import android.content.Context;
import java.util.concurrent.Callable;

/* renamed from: X.AtA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class CallableC22878AtA implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C49632Go A01;
    public final /* synthetic */ C36667HbG A02;
    public final /* synthetic */ HTZ A03;

    public CallableC22878AtA(C49632Go c49632Go, C36667HbG c36667HbG, HTZ htz, long j) {
        this.A03 = htz;
        this.A01 = c49632Go;
        this.A02 = c36667HbG;
        this.A00 = j;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        if (AbstractC40851qU.A01.Bc3()) {
            HY0.A00();
        }
        C36653Hb2 c36653Hb2 = C36667HbG.A04;
        C49632Go c49632Go = this.A01;
        Context context = c49632Go.A04;
        C36652Hb1 c36652Hb1 = new C36652Hb1(this.A03, null, null);
        Object obj = c49632Go.A05;
        return c36653Hb2.A02(context, this.A02, c36652Hb1, obj, AbstractC36654Hb3.A00((C118825ig) obj), c49632Go.A03, this.A00);
    }
}
