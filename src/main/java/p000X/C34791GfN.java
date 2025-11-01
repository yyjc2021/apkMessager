package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfN */
/* loaded from: classes7.dex */
public final class C34791GfN implements InterfaceC162087iA {
    public final C0M4 A02 = ECK.A0P();
    public final C0M4 A01 = C271818c.A00(16414);
    public final C0M4 A00 = C271918d.A00(99143);
    public final C0M4 A03 = C271818c.A00(98433);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        if (!c51k.A01()) {
            return false;
        }
        int iA01 = ((C56Z) this.A03.get()).A01();
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) this.A02.get();
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), c51k.A00(), CallerContext.A09(C34663GdH.class, "ProfileBadgeSwitchAccountSummaryLoggerConditionalWorker"), blueServiceOperationFactory, "update_unseen_counts", -256320008), true);
        C1E6.A0C(this.A01, new H8L(iA01, 2, c51k, this), c1ezA00);
        try {
            C1FZ.A00(c1ezA00);
            return true;
        } catch (ExecutionException e) {
            C18960nH.A0H("ProfileBadgeSwitchAccountSummaryLoggerConditionalWorker", "Error with switch account summary logger: %s", e);
            return false;
        }
    }
}
