package p000X;

import com.facebook.common.util.TriState;
import java.util.concurrent.Executor;

/* renamed from: X.95Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95Y extends C4JS {
    public C4AG A00;
    public C41681s6 A01;
    public final Executor A02;

    public C95Y(C41681s6 c41681s6, Executor executor) {
        C24750yX.A0G(executor, 2);
        this.A01 = c41681s6;
        this.A02 = executor;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        if (c4ag.BXc()) {
            C2D2 c2d2 = (C2D2) c4ag.BAr();
            if (c2d2 != null) {
                c2d2.close();
            }
            C41681s6 c41681s6 = this.A01;
            TriState triStateValueOf = TriState.valueOf(AnonymousClass001.A1S(c2d2));
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(triStateValueOf, 0), "updateState:ThreadViewVideoComponent.onUpdateThumbnailCached");
            }
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
    }
}
