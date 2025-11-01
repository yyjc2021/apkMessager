package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.sync.analytics.FullRefreshReason;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.Fek */
/* loaded from: classes7.dex */
public abstract class AbstractC32916Fek {
    public C5RB A00;
    public GE1 A01;
    public C96554fg A02;
    public C112885Qy A03;

    public OperationResult A00(CallerContext callerContext, HRA hra, Exception exc, String str, int i) {
        if (exc instanceof FQJ) {
            FQJ fqj = (FQJ) exc;
            this.A02.A00(GDR.A00(this.A01.A08.A03(), str));
            long jAvV = hra.AvV();
            long j = fqj.mReceivedSequenceId;
            if (jAvV == j) {
                hra.D57(new FullRefreshReason(FLA.MISSED_DELTA, String.format("queueEntityId: %s, syncApiVersion: %d, exception msg: %s", str, Integer.valueOf(i), fqj.getMessage())), true);
            } else {
                hra.D0V(j);
            }
            return this.A01.A02(callerContext, hra, C5RC.ENSURE, i);
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        for (Throwable cause = exc; cause != null; cause = cause.getCause()) {
            arrayListA0u.add(cause);
        }
        Iterator it = Collections.unmodifiableList(arrayListA0u).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Throwable th = (Throwable) it.next();
            if (th.getCause() instanceof C79183m8) {
                ApiErrorResult apiErrorResultAnZ = ((C79183m8) th.getCause()).AnZ();
                if (apiErrorResultAnZ == null || apiErrorResultAnZ.A00() != 190 || apiErrorResultAnZ.mErrorSubCode != 491) {
                    break;
                }
            }
        }
        C5RB c5rb = this.A00;
        FLP flpA03 = this.A01.A08.A03();
        c5rb.A00.A04(AbstractC71243Pk.A01, StringFormatUtil.formatStrLocaleSafe("Uncaught sync exception on %s queue!!! - %s", flpA03.apiString, exc));
        C18N.A0I(c5rb.A01).softReport(AbstractC93724aA.A00(1627), AbstractC10760Rg.A0Z("Exception in delta handling. queue_type = ", flpA03.apiString), exc);
        C112885Qy c112885Qy = this.A03;
        long jAvd = hra.Avd();
        if (jAvd != -1 && jAvd + 300000 > C18P.A0D(c112885Qy.A00)) {
            hra.D57(FullRefreshReason.A07, true);
            return OperationResult.A04(C3K8.A01(exc), exc);
        }
        GE1 ge1 = this.A01;
        FLA fla = FLA.UNCAUGHT_EXCEPTION;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("exception = ");
        sbA0k.append(exc.getMessage());
        AnonymousClass001.A1D(exc, "\n", sbA0k);
        sbA0k.append("\n");
        return ge1.A03(callerContext, new FullRefreshReason(fla, AnonymousClass001.A0e(AbstractC059703u.A00(exc), sbA0k)));
    }
}
