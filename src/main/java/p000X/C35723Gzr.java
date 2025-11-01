package p000X;

import com.facebook.payments.p2p.messenger.utils.sync.delta.PaymentsPrefetchedSyncData;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gzr */
/* loaded from: classes7.dex */
public final class C35723Gzr implements HOQ {
    public C49191Niy A00;

    @Override // p000X.HOQ
    public /* bridge */ /* synthetic */ Object ARj(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C56615SLq c56615SLq = (C56615SLq) ((C34199GCc) it.next()).A02;
            if (c56615SLq.setField_ == 8) {
                C59213TkH c59213TkH = (C59213TkH) C56615SLq.A00(c56615SLq, 8);
                Long l = c59213TkH.fetchTransferFbId;
                if (l != null) {
                    this.A00.A01(String.valueOf(l));
                } else {
                    Boolean bool = c59213TkH.fetchPaymentMethods;
                    if (bool != null && bool.booleanValue()) {
                        this.A00.A00();
                    }
                }
            }
        }
        return new PaymentsPrefetchedSyncData();
    }
}
