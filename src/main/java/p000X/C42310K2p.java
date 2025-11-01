package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42310K2p implements ViewModelProvider.Factory {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public AnonymousClass473 A02;
    public PeopleSummaryParams A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        PeopleSummaryParams peopleSummaryParams = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        C18P.A1I(peopleSummaryParams, lifecycleCoroutineScope);
        C18O.A1M(context, 3, anonymousClass473);
        C39573IrP c39573IrP = new C39573IrP();
        ((AbstractC37459Hr4) c39573IrP).A00 = anonymousClass473;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39573IrP.A03 = peopleSummaryParams;
        c39573IrP.A01 = lifecycleCoroutineScope;
        c39573IrP.A00 = context;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41764Jn9(KOI.A00, null, context.getString(2132026669), null, 40, 0));
        c39573IrP.A06 = c0vwA10;
        c39573IrP.A07 = c0vwA10;
        String strA0i = C18P.A0i();
        c39573IrP.A05 = strA0i;
        c39573IrP.A02 = C273318u.A00(115540);
        PeopleSummaryRepository peopleSummaryRepository = new PeopleSummaryRepository();
        peopleSummaryRepository.A01 = anonymousClass473;
        peopleSummaryRepository.A00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39573IrP.A04 = peopleSummaryRepository;
        C41848JqT c41848JqT = (C41848JqT) C273418w.A0D(c39573IrP.A02);
        String str = peopleSummaryParams.A02;
        C24750yX.A0G(str, 0);
        c41848JqT.A00 = AbstractC17160jp.A00();
        C273418w.A0C(c41848JqT.A01).markerStart(591797041, c41848JqT.A00);
        C41848JqT.A01(c41848JqT, "contact_id", str);
        C41848JqT.A01(c41848JqT, "creation_session_id", strA0i);
        AbstractC42681u7.A02(null, null, new C36564HYr(c39573IrP, null, 20), lifecycleCoroutineScope, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39573IrP;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
