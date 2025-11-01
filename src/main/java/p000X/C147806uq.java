package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;

/* renamed from: X.6uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147806uq implements EC8 {
    public final FbUserSession A00;
    public final BlueServiceOperationFactory A01;
    public final ExecutorService A02;
    public final boolean A03;
    public final Function A04;

    public C147806uq(FbUserSession fbUserSession, BlueServiceOperationFactory blueServiceOperationFactory, ExecutorService executorService, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(blueServiceOperationFactory, 2);
        C24750yX.A0G(executorService, 3);
        this.A00 = fbUserSession;
        this.A01 = blueServiceOperationFactory;
        this.A02 = executorService;
        this.A03 = z;
        this.A04 = C147816ur.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        C1EZ c1ez;
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        final C1ER c1erA01 = C1EO.A01(new Bundle(), this.A00, CallerContext.A0B("BSORecentEmojiSupplier"), blueServiceOperationFactory, "fetch_recent_emoji", 1, -1990625430);
        C24750yX.A0C(c1erA01);
        if (this.A03) {
            final SettableFuture settableFuture = new SettableFuture();
            this.A02.execute(new Runnable() { // from class: X.7yV
                public static final String __redex_internal_original_name = "BSORecentEmojiSupplier$getBlueServiceOperationFuture$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1EZ c1ezA00 = C1ER.A00(c1erA01, false);
                    C24750yX.A0C(c1ezA00);
                    settableFuture.setFuture(c1ezA00);
                }
            });
            c1ez = settableFuture;
        } else {
            C1EZ c1ezA00 = C1ER.A00(c1erA01, true);
            C24750yX.A0F(c1ezA00);
            c1ez = c1ezA00;
        }
        return C2AA.A02(this.A04, c1ez, this.A02);
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void Co0(Object obj) {
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void add(Object obj) {
        C24750yX.A0G(obj, 0);
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        C1ER c1erA00 = C1EO.A00(AbstractC071909t.A00(AbstractC93754aD.A1b("emoji", obj)), this.A00, CallerContext.A0B("BSORecentEmojiSupplier"), blueServiceOperationFactory, C18M.A00(16), -1057071641);
        C24750yX.A0C(c1erA00);
        if (this.A03) {
            this.A02.execute(new O9C(c1erA00));
        } else {
            C24750yX.A0F(C1ER.A00(c1erA00, true));
        }
    }
}
