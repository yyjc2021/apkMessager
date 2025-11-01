package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2s */
/* loaded from: classes8.dex */
public final class C42313K2s implements ViewModelProvider.Factory {
    public Application A00;
    public AnonymousClass473 A01;
    public J1B A02;
    public MetaAILoggingParams A03;
    public Integer A04;
    public boolean A05;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        boolean z = this.A05;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(application, anonymousClass473);
        int iA04 = AbstractC93754aD.A04(application, anonymousClass473, 1);
        FeedbackRepository feedbackRepository = new FeedbackRepository();
        feedbackRepository.A00 = application;
        feedbackRepository.A01 = anonymousClass473;
        feedbackRepository.A02 = metaAIFeedbackNetworkService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        J1B j1b = this.A02;
        Integer num = this.A04;
        MetaAILoggingParams metaAILoggingParams = this.A03;
        C41803Jns c41803JnsA00 = JHN.A00(anonymousClass473, metaAILoggingParams);
        C24750yX.A0G(j1b, iA04);
        C24750yX.A0G(num, 4);
        AbstractC93754aD.A1M(metaAILoggingParams, c41803JnsA00);
        C41618JkY c41618JkY = new C41618JkY();
        c41618JkY.A01 = j1b;
        c41618JkY.A03 = num;
        c41618JkY.A02 = metaAILoggingParams;
        c41618JkY.A00 = c41803JnsA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37463HrA c37463HrA = new C37463HrA();
        c37463HrA.A08 = z;
        c37463HrA.A02 = feedbackRepository;
        c37463HrA.A00 = application;
        c37463HrA.A01 = c41618JkY;
        c37463HrA.A03 = j1b;
        C40940JYu c40940JYu = new C40940JYu();
        c40940JYu.A00 = null;
        c40940JYu.A01 = "WriteWithAIFeedbackBottomSheet";
        C0VW c0vwA11 = AbstractC22355AkG.A11(c40940JYu);
        c37463HrA.A04 = c0vwA11;
        c37463HrA.A06 = AbstractC22352AkD.A0z(c0vwA11);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C42870KOs.A00);
        c37463HrA.A05 = c0vwA00;
        c37463HrA.A07 = c0vwA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37463HrA;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
