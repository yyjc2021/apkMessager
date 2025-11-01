package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.sync.service.SyncOperationParamsUtil$FullRefreshParams;
import com.google.common.base.Preconditions;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gg0 */
/* loaded from: classes7.dex */
public final class C34826Gg0 implements C4G0 {
    public FbUserSession A00;
    public LZQ A01;
    public C35717Gzl A02;
    public FEf A03;
    public C35729Gzx A04;
    public FEi A05;
    public C96624fn A06;
    public C96544ff A07;
    public Integer A08;
    public InterfaceC12750aj A09;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        FEf fEf;
        FullRefreshReason fullRefreshReason;
        if (!this.A06.A00()) {
            return OperationResult.A02(EnumC37701k2.CANCELLED);
        }
        boolean zA1Y = C18P.A1Y(this.A09);
        String str = c1nl.A06;
        Preconditions.checkState(zA1Y, "Payments sync protocol disabled, but got a %s operation", str);
        if (C18M.A00(179).equals(str)) {
            C5RC c5rc = (C5RC) c1nl.A00.getSerializable("connectionFreshness");
            if (c5rc == null) {
                c5rc = C5RC.ENSURE;
            }
            FEf fEf2 = this.A03;
            int iIntValue = this.A08.intValue();
            return fEf2.A02(c1nl.A02, this.A02, c5rc, iIntValue);
        }
        if (!C18M.A00(528).equals(str)) {
            if (!C18M.A00(527).equals(str)) {
                throw AbstractC10760Rg.A04("Unknown operation type: ", str);
            }
            C35839H4d c35839H4d = (C35839H4d) c1nl.A00.getSerializable("syncPayload");
            for (C56615SLq c56615SLq : c35839H4d.deltas) {
                if (c56615SLq.setField_ == 8) {
                    C59213TkH c59213TkH = (C59213TkH) C56615SLq.A00(c56615SLq, 8);
                    if (c59213TkH.fetchTransferFbId == null && c59213TkH.fetchPaymentMethods == null) {
                        fEf = this.A03;
                        fullRefreshReason = new FullRefreshReason(FLA.DELTA_FORCED_FETCH_NO_ARGS, AbstractC10760Rg.A0W("firstDeltaSequenceId = ", c35839H4d.firstDeltaSeqId.longValue()));
                    }
                }
            }
            try {
                C35729Gzx c35729Gzx = this.A04;
                C32948Ffo c32948Ffo = c35729Gzx.A04;
                FLP flp = FLP.PAYMENTS_QUEUE_TYPE;
                List list = c35839H4d.deltas;
                long jLongValue = c35839H4d.firstDeltaSeqId.longValue();
                InterfaceC36359HPk interfaceC36359HPk = c35729Gzx.A03;
                C35723Gzr c35723Gzr = c35729Gzx.A01;
                c32948Ffo.A00(FbTraceNode.A03, c35729Gzx.A00, c35723Gzr, c35729Gzx.A02, interfaceC36359HPk, c35729Gzx, flp, list, jLongValue);
                return OperationResult.A00;
            } catch (Exception e) {
                FEi fEi = this.A05;
                String str2 = ((FbUserSessionImpl) this.A00).A02;
                int iIntValue2 = this.A08.intValue();
                return fEi.A00(c1nl.A02, this.A02, e, str2, iIntValue2);
            }
        }
        Bundle bundle = c1nl.A00;
        Parcelable parcelable = bundle.getParcelable("fullRefreshReason");
        Preconditions.checkNotNull(parcelable);
        String string = bundle.getString("syncTokenToReplace");
        SyncOperationParamsUtil$FullRefreshParams syncOperationParamsUtil$FullRefreshParams = new SyncOperationParamsUtil$FullRefreshParams();
        syncOperationParamsUtil$FullRefreshParams.A00 = (FullRefreshReason) parcelable;
        syncOperationParamsUtil$FullRefreshParams.A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!AbstractC29281Ij.A0B(syncOperationParamsUtil$FullRefreshParams.A01, this.A01.A01(AbstractC33639Fsy.A0A))) {
            return OperationResult.A00;
        }
        fEf = this.A03;
        fullRefreshReason = syncOperationParamsUtil$FullRefreshParams.A00;
        return fEf.A03(c1nl.A02, fullRefreshReason);
    }
}
