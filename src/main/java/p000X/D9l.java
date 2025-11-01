package p000X;

import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D9l {
    public final InterfaceC30141EAb A00;
    public final C26161CUr A01;
    public final C27180CqB A02;
    public final C27586Cy7 A03;
    public final C27544Cx5 A04;

    public D9l(InterfaceC30141EAb interfaceC30141EAb, EAN ean, C26161CUr c26161CUr, C27586Cy7 c27586Cy7) {
        ScheduledExecutorService scheduledExecutorService = c27586Cy7.A01;
        C27544Cx5 c27544Cx5 = new C27544Cx5();
        c27544Cx5.A04 = false;
        c27544Cx5.A02 = scheduledExecutorService;
        c27544Cx5.A00 = ean;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C27180CqB c27180CqB = new C27180CqB();
        this.A00 = interfaceC30141EAb;
        this.A01 = c26161CUr;
        this.A03 = c27586Cy7;
        this.A04 = c27544Cx5;
        this.A02 = c27180CqB;
        c27544Cx5.A01 = new RunnableC28646DeV(this);
    }

    public static AbstractC25801CDn A00(OxInstallSdkException oxInstallSdkException, D9l d9l) {
        AbstractC25801CDn c25808CDu;
        ErrorType errorType = oxInstallSdkException.mErrorType;
        int iOrdinal = errorType.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            c25808CDu = new C25808CDu(d9l.A01);
            c25808CDu.A00 = errorType;
        } else {
            C26161CUr c26161CUr = d9l.A01;
            ErrorType errorType2 = ErrorType.INTERNAL_UNRECOVERABLE;
            c25808CDu = new C25809CDv(c26161CUr);
            c25808CDu.A00 = errorType2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25808CDu;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(D9l d9l) {
        boolean z;
        C27544Cx5 c27544Cx5 = d9l.A04;
        C27180CqB c27180CqB = d9l.A02;
        if (!c27180CqB.A01.isEmpty()) {
            z = c27180CqB.A00 instanceof EC6 ? false : true;
        }
        c27544Cx5.A01(Boolean.valueOf(z).booleanValue());
    }

    public static void A02(D9l d9l, InterfaceC30055E6s interfaceC30055E6s) {
        C27180CqB c27180CqB = d9l.A02;
        if (interfaceC30055E6s == null || !interfaceC30055E6s.equals(c27180CqB.A00)) {
            c27180CqB.A00 = interfaceC30055E6s;
            if (interfaceC30055E6s != null) {
                Iterator it = c27180CqB.A01.iterator();
                while (it.hasNext()) {
                    ((C27037Cno) it.next()).A00.DGA(interfaceC30055E6s);
                }
            }
        }
        if (interfaceC30055E6s instanceof C25806CDs) {
            c27180CqB.A01.clear();
        }
        A01(d9l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[Catch: OxInstallSdkException -> 0x00dc, TryCatch #1 {OxInstallSdkException -> 0x00dc, blocks: (B:6:0x0010, B:8:0x0018, B:10:0x0022, B:15:0x004e, B:16:0x005e, B:18:0x0064, B:28:0x009b, B:26:0x0089, B:22:0x0071, B:23:0x007a, B:24:0x007d, B:25:0x0086, B:27:0x008d, B:29:0x00a1, B:30:0x00a7, B:31:0x00ad, B:32:0x00b3, B:33:0x00b9, B:34:0x00bf, B:39:0x00d4, B:40:0x00db, B:11:0x0036, B:12:0x0038, B:14:0x0040, B:37:0x00cb), top: B:52:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.CDn, X.DU2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() {
        C25807CDt c25807CDt;
        CVB cvb;
        C26130CTb c26130CTbA02;
        InterfaceC30055E6s interfaceC30055E6s;
        InterfaceC30055E6s c25803CDp;
        int iIntValue;
        C26161CUr c26161CUr = this.A01;
        C50d c50dA00 = C50c.A00(c26161CUr.A00);
        if (c50dA00.A01 || c50dA00.A02) {
            if (c50dA00.A02) {
                ErrorType errorType = ErrorType.INTERNAL_UNRECOVERABLE;
                ?? c25809CDv = new C25809CDv(c26161CUr);
                c25809CDv.A00 = errorType;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25807CDt = c25809CDv;
            } else {
                c25807CDt = new C25807CDt(c26161CUr);
            }
            A02(this, c25807CDt);
            return;
        }
        try {
            if (this.A00.BYQ()) {
                cvb = c26161CUr.A04;
                c26130CTbA02 = cvb.A03.A02.A01;
                if (c26130CTbA02 == null) {
                    c26130CTbA02 = new C26130CTb();
                    c26130CTbA02.A02 = "";
                    c26130CTbA02.A00 = -1;
                    c26130CTbA02.A01 = -1L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else {
                cvb = c26161CUr.A04;
                try {
                    CUK cuk = cvb.A03.A02;
                    c26130CTbA02 = cuk.A01;
                    if (c26130CTbA02 == null) {
                        c26130CTbA02 = cvb.A00.A02(cuk.A02.A00());
                        cuk.A01 = c26130CTbA02;
                    }
                } catch (OxInstallSdkException e) {
                    cvb.A02.softReport("OxygenInstallSDK_UNEXPECTED_STATE_EXCEPTION", e);
                    throw e;
                }
            }
            try {
                C26160CUq c26160CUqA03 = cvb.A00.A03(cvb.A03.A02.A02.A00());
                CUK cuk2 = c26161CUr.A02;
                if (!cuk2.A03 || ((iIntValue = c26160CUqA03.A04.intValue()) != 6 && iIntValue != 8)) {
                    cuk2.A03 = false;
                    switch (c26160CUqA03.A04.intValue()) {
                        case 0:
                        case 1:
                            c25803CDp = new C25804CDq(c26130CTbA02, c26161CUr);
                            break;
                        case 2:
                            c25803CDp = new C25811CDx(c26161CUr);
                            break;
                        case 3:
                            long j = c26160CUqA03.A00;
                            long j2 = c26160CUqA03.A01;
                            C25812CDy c25812CDy = new C25812CDy(c26161CUr);
                            c25812CDy.A00 = j;
                            c25812CDy.A01 = j2;
                            interfaceC30055E6s = c25812CDy;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25803CDp = interfaceC30055E6s;
                            break;
                        case 4:
                            c25803CDp = new C25810CDw(c26161CUr);
                            break;
                        case 5:
                            c25803CDp = new C25805CDr(c26161CUr);
                            break;
                        case 6:
                            c25803CDp = new C25803CDp(c26130CTbA02, c26161CUr);
                            break;
                        case 7:
                            c25803CDp = new C25806CDs(c26161CUr);
                            break;
                        case 8:
                            ErrorType errorType2 = c26160CUqA03.A02;
                            C25802CDo c25802CDo = new C25802CDo(c26130CTbA02, c26161CUr);
                            c25802CDo.A00 = errorType2;
                            interfaceC30055E6s = c25802CDo;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25803CDp = interfaceC30055E6s;
                            break;
                        default:
                            ErrorType errorType3 = ErrorType.INTERNAL_UNRECOVERABLE;
                            C25809CDv c25809CDv2 = new C25809CDv(c26161CUr);
                            ((AbstractC25801CDn) c25809CDv2).A00 = errorType3;
                            interfaceC30055E6s = c25809CDv2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25803CDp = interfaceC30055E6s;
                            break;
                    }
                }
                A02(this, c25803CDp);
            } catch (OxInstallSdkException e2) {
                cvb.A02.softReport("OxygenInstallSDK_UNEXPECTED_STATE_EXCEPTION", e2);
                throw e2;
            }
        } catch (OxInstallSdkException e3) {
            A02(this, A00(e3, this));
        }
    }
}
