package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import java.util.AbstractCollection;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* renamed from: X.3VF */
/* loaded from: classes2.dex */
public final class C3VF implements C4LW {

    /* renamed from: $t */
    public final int f327$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C3VF(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f327$t = i;
        this.A03 = obj2;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f327$t != 0) {
            C24750yX.A0G(th, 0);
            C45611zV c45611zV = (C45611zV) this.A03;
            C45611zV.A00(c45611zV).A06();
            if (th instanceof TimeoutException) {
                C62162rm c62162rmA02 = C45611zV.A02(c45611zV);
                if (this.A01 == C0RG.A0Y) {
                    C62162rm.A05(c62162rmA02, "timeout");
                }
                C62172rn c62172rnA03 = C45611zV.A03(c45611zV);
                C62172rn.A01(c62172rnA03).flowEndFail(this.A00, "TIMEOUT_ERROR", null);
                return;
            }
            if (th instanceof CancellationException) {
                C62162rm c62162rmA022 = C45611zV.A02(c45611zV);
                if (this.A01 == C0RG.A0Y) {
                    C273418w.A0C(c62162rmA022.A00).markerEnd(263198927, (short) 4);
                }
                C62172rn c62172rnA032 = C45611zV.A03(c45611zV);
                long j = this.A00;
                C62172rn.A01(c62172rnA032).flowMarkPoint(j, "POINT_CANCEL_FLOW");
                C62172rn.A01(c62172rnA032).flowEndCancel(j, CancelReason.SYSTEM_CANCELLED);
                return;
            }
            C62162rm c62162rmA023 = C45611zV.A02(c45611zV);
            Object obj = this.A01;
            String message = th.getMessage();
            if (obj == C0RG.A0Y) {
                C62162rm.A05(c62162rmA023, message);
            }
            C62172rn c62172rnA033 = C45611zV.A03(c45611zV);
            C62172rn.A01(c62172rnA033).flowEndFail(this.A00, "ERROR", th.getMessage());
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        String strA00;
        if (this.f327$t == 0) {
            C1P2 c1p2 = (C1P2) this.A01;
            int size = c1p2.A02().size();
            C1081555x c1081555x = (C1081555x) c1p2.A03.get();
            AbstractCollection abstractCollection = (AbstractCollection) this.A02;
            int size2 = abstractCollection.size();
            Number number = (Number) this.A03;
            long j = this.A00;
            C2R7 c2r7 = new C2R7("offline_mode_queue_processing_finished");
            c2r7.A0E("pigeon_reserved_keyword_module", "offline");
            c2r7.A0D("time_taken_ms", c1081555x.A03.now() - j);
            c2r7.A0C("requests_submitted", size2);
            c2r7.A0C("requests_dropped", c1081555x.A00);
            c2r7.A0C("requests_still_pending", size);
            c2r7.A0C("requests_total", abstractCollection.size());
            switch (number.intValue()) {
                case 0:
                    strA00 = "COLD_START";
                    break;
                case 1:
                    strA00 = "CONNECTIVITY_CHANGED";
                    break;
                default:
                    strA00 = AnonymousClass000.A00(176);
                    break;
            }
            c2r7.A0E("trigger", strA00);
            C66342zO.A00(c1081555x.A01).A03(c2r7);
            c1081555x.A00 = 0;
        }
    }
}
