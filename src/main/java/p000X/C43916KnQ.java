package p000X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KnQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43916KnQ extends C0RQ implements Function1 {
    public static final C43916KnQ A00 = new C43916KnQ();

    public C43916KnQ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("results_visibility");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA02.A03(anonymousClass488);
        c51932RwA02.A01(0.0f);
        AbstractC36436HSr.A1E(new AccelerateInterpolator(), c51932RwA02, 200);
        c51932RwA02.A03(anonymousClass488);
        c51932RwA02.A02(0.0f);
        AbstractC36436HSr.A1E(new DecelerateInterpolator(), c51932RwA02, 200);
        return c51932RwA02;
    }
}
