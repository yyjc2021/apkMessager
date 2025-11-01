package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class EZ2 extends AbstractC45222La6 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ Fff A03;

    public EZ2(FbUserSession fbUserSession, ThreadSummary threadSummary, Fff fff, int i) {
        this.A03 = fff;
        this.A01 = fbUserSession;
        this.A02 = threadSummary;
        this.A00 = i;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Fff fff = this.A03;
        if (ECG.A1Z(C273418w.A0B(((C32928FfJ) C273418w.A0D(fff.A05)).A03), C1DM.A3K)) {
            ((GQW) C273418w.A0D(fff.A06)).A02();
        }
        ThreadSummary threadSummary = this.A02;
        String strA00 = C2PO.A00(threadSummary);
        String strA01 = C2PO.A01(threadSummary);
        C273418w.A0G(fff.A03);
        C82653sT.A06(strA01, strA00, this.A00);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        AbstractC165617oR.A1T(ECH.A0e(this.A03.A07), 2132022332);
    }
}
