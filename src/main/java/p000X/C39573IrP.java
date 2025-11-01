package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;

/* renamed from: X.IrP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39573IrP extends AbstractC37459Hr4 {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public C273418w A02;
    public PeopleSummaryParams A03;
    public PeopleSummaryRepository A04;
    public String A05;
    public C0WC A06;
    public C0WF A07;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        short s;
        InterfaceC44186KsU interfaceC44186KsU = ((C41764Jn9) this.A06.getValue()).A02;
        if (interfaceC44186KsU instanceof KOJ) {
            s = 3;
        } else if (interfaceC44186KsU instanceof KOH) {
            s = 2;
        } else {
            if (!(interfaceC44186KsU instanceof KOG) && !(interfaceC44186KsU instanceof KOI)) {
                throw C18N.A16();
            }
            s = 4;
        }
        C41848JqT c41848JqT = (C41848JqT) C273418w.A0D(this.A02);
        C273418w.A0C(c41848JqT.A01).markerEnd(591797041, c41848JqT.A00, s);
    }
}
