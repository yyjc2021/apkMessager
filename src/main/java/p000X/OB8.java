package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;

/* loaded from: classes9.dex */
public final class OB8 implements Runnable {
    public static final String __redex_internal_original_name = "BlueServiceOperation$2";
    public final /* synthetic */ NOz A00;
    public final /* synthetic */ OperationResult A01;

    public OB8(NOz nOz, OperationResult operationResult) {
        this.A00 = nOz;
        this.A01 = operationResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        N1H n1h;
        NOz nOz = this.A00;
        if (nOz.A0L) {
            return;
        }
        OperationResult operationResult = this.A01;
        if (operationResult.success) {
            nOz.A0B = EnumC46567MFu.COMPLETED;
            nOz.A0G = null;
            OWE owe = nOz.A0C;
            if (owe != null) {
                owe.DDQ();
            }
            if (nOz.A0J) {
                NOz.A03(nOz);
            }
            N1H n1h2 = nOz.A0A;
            if (n1h2 != null) {
                n1h2.A01(operationResult);
                return;
            }
            return;
        }
        ServiceException serviceException = new ServiceException(operationResult);
        nOz.A0B = EnumC46567MFu.COMPLETED;
        nOz.A0G = null;
        OWE owe2 = nOz.A0C;
        if (owe2 != null) {
            owe2.DDQ();
        }
        C48B c48b = (C48B) AnonymousClass039.A00(nOz.A00, C48B.class);
        boolean zBQw = c48b != null ? c48b.BQw(serviceException) : false;
        if (nOz.A0J) {
            NOz.A03(nOz);
        }
        if (zBQw || (n1h = nOz.A0A) == null) {
            return;
        }
        n1h.A02(serviceException);
    }
}
