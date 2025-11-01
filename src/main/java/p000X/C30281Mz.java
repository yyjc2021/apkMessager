package p000X;

import android.os.RemoteException;
import com.facebook.fbservice.service.ICompletionHandler;
import com.facebook.fbservice.service.OperationResult;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30281Mz {
    public final /* synthetic */ C30271My A00;
    public final /* synthetic */ C1El A01;

    public C30281Mz(C30271My c30271My, C1El c1El) {
        this.A01 = c1El;
        this.A00 = c30271My;
    }

    public void A00(OperationResult operationResult) {
        C1El c1El = this.A01;
        C30271My c30271My = this.A00;
        synchronized (c1El) {
            List list = c30271My.A05;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((ICompletionHandler) it.next()).CIY(operationResult);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }
    }
}
