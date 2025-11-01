package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfP */
/* loaded from: classes7.dex */
public final class C34792GfP implements InterfaceC162087iA, CallerContextable {
    public static final String __redex_internal_original_name = "UpdateAccountRecoveryIdConditionalWorker";
    public final BlueServiceOperationFactory A00 = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        String str;
        String str2;
        if (!c51k.A01()) {
            return false;
        }
        BlueServiceOperationFactory blueServiceOperationFactory = this.A00;
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), c51k.A00(), CallerContext.A06(C34792GfP.class), blueServiceOperationFactory, C18M.A00(602), -1691291826), true);
        Boolean bool = false;
        if (c1ezA00 != null) {
            try {
                C1FZ.A00(c1ezA00);
            } catch (CancellationException e) {
                e = e;
                str = __redex_internal_original_name;
                str2 = "CancellationException";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            } catch (ExecutionException e2) {
                e = e2;
                str = __redex_internal_original_name;
                str2 = "ExecutionException";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            } catch (Exception e3) {
                e = e3;
                str = __redex_internal_original_name;
                str2 = "Error";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            }
        }
        bool = true;
        return bool.booleanValue();
    }
}
