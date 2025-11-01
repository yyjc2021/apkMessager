package p000X;

import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.DfX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28710DfX implements Runnable {
    public static final String __redex_internal_original_name = "InsightsDashboardEntryPointItemSupplierImplementation$fetchPendingReportedFlaggedCount$1$1$onSuccess$1";
    public final /* synthetic */ InsightsDashboardEntryPointItemSupplierImplementation A00;
    public final /* synthetic */ Integer A01;

    public RunnableC28710DfX(InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation, Integer num) {
        this.A00 = insightsDashboardEntryPointItemSupplierImplementation;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = this.A00;
        AtomicReference atomicReference = insightsDashboardEntryPointItemSupplierImplementation.A0A;
        C23919BQw c23919BQw = (C23919BQw) atomicReference.get();
        int i = c23919BQw != null ? c23919BQw.A00 : 0;
        int iIntValue = this.A01.intValue();
        C23919BQw c23919BQw2 = new C23919BQw();
        c23919BQw2.A00 = i;
        c23919BQw2.A01 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (C1GT.A00(atomicReference, atomicReference.get(), c23919BQw2)) {
            insightsDashboardEntryPointItemSupplierImplementation.A07.A00(AbstractC56223RyW.A00(21), "onSubscribe");
        }
    }
}
