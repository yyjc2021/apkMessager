package p000X;

import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfB */
/* loaded from: classes7.dex */
public final class C34779GfB implements InterfaceC162087iA {
    public final BlueServiceOperationFactory A00 = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        String str;
        String str2;
        if (!c51k.A01()) {
            return false;
        }
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), c51k.A00(), null, this.A00, C18M.A00(604), 1038974101), true);
        Boolean bool = false;
        if (c1ezA00 != null) {
            try {
                C1FZ.A00(c1ezA00);
            } catch (CancellationException e) {
                e = e;
                str = "FetchContactsCoefficientConditionalWorker";
                str2 = "CancellationException";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            } catch (ExecutionException e2) {
                e = e2;
                str = "FetchContactsCoefficientConditionalWorker";
                str2 = "ExecutionException";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            } catch (Exception e3) {
                e = e3;
                str = "FetchContactsCoefficientConditionalWorker";
                str2 = "Error";
                C18960nH.A0H(str, str2, e);
                return bool.booleanValue();
            }
        }
        bool = true;
        return bool.booleanValue();
    }
}
