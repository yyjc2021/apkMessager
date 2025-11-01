package p000X;

import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RUF implements Runnable {
    public static final String __redex_internal_original_name = "UploadProtocol$TransferProgressListener$onCompletion$1";
    public final /* synthetic */ C53928Qj7 A00;
    public final /* synthetic */ R4Y A01;
    public final /* synthetic */ C54066QnY A02;

    public RUF(C53928Qj7 c53928Qj7, R4Y r4y, C54066QnY c54066QnY) {
        this.A02 = c54066QnY;
        this.A01 = r4y;
        this.A00 = c53928Qj7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54066QnY c54066QnY = this.A02;
        InterfaceC55943Rsu interfaceC55943Rsu = c54066QnY.A07;
        if (interfaceC55943Rsu == null) {
            C54066QnY.A03(this.A00, this.A01.A01, c54066QnY);
            return;
        }
        Integer num = C0RG.A01;
        C53769Qah c53769Qah = this.A01.A01;
        C53928Qj7 c53928Qj7 = this.A00;
        C24750yX.A0G(num, 2);
        RC9 rc9 = new RC9();
        rc9.A02 = num;
        rc9.A01 = c53769Qah;
        rc9.A00 = c53928Qj7;
        rc9.A03 = AbstractC50863Ofy.A19(c54066QnY);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ExecutorService executorService = c54066QnY.A0K;
        C24750yX.A0G(executorService, 2);
        RC8 rc8 = new RC8();
        rc8.A00 = rc9;
        rc8.A01 = executorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52402Pmi c52402Pmi = c54066QnY.A05;
        if (c52402Pmi == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC55943Rsu.CvU(c53928Qj7, c52402Pmi, rc8, c53769Qah);
    }
}
