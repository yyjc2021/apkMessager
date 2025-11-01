package p000X;

import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.InK */
/* loaded from: classes8.dex */
public final class C39337InK extends AbstractC39338InL {
    public C4AG A00;
    public SettableFuture A01;

    public static C39337InK A00(C4AG c4ag) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C39337InK c39337InK = new C39337InK();
        ((AbstractC39338InL) c39337InK).A00 = settableFutureA0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39337InK.A00 = c4ag;
        c39337InK.A01 = settableFutureA0f;
        c4ag.DDv(new C37844Hyj(c39337InK, 0), C1E5.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39337InK;
    }

    @Override // p000X.C45Z, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        this.A00.AGF();
        return super.cancel(z);
    }
}
