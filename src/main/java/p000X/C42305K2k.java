package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2k, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42305K2k implements ViewModelProvider.Factory {
    public Application A00;
    public AnonymousClass473 A01;
    public C40971Ja0 A02;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        C40971Ja0 c40971Ja0 = this.A02;
        C42017Jtt c42017Jtt = new C42017Jtt(c40971Ja0);
        C79W c79wA00 = AbstractC99564kv.A00(application, anonymousClass473, C0RG.A00);
        S0M s0m = (S0M) AbstractC29061Hl.A06(anonymousClass473, 66310);
        C24750yX.A0C(s0m);
        C24750yX.A0G(c79wA00, 3);
        WriteWithAINetworkService writeWithAINetworkService = new WriteWithAINetworkService();
        writeWithAINetworkService.A00 = application;
        writeWithAINetworkService.A03 = anonymousClass473;
        writeWithAINetworkService.A02 = c79wA00;
        writeWithAINetworkService.A01 = s0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        WriteSuggestionsRepository writeSuggestionsRepository = new WriteSuggestionsRepository();
        writeSuggestionsRepository.A00 = application;
        writeSuggestionsRepository.A02 = anonymousClass473;
        writeSuggestionsRepository.A03 = c42017Jtt;
        writeSuggestionsRepository.A04 = writeWithAINetworkService;
        writeSuggestionsRepository.A01 = new C15490fM(TimeUnit.MINUTES, 100, 30L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41862Jqi c41862Jqi = new C41862Jqi(anonymousClass473, c40971Ja0);
        C24750yX.A0G(c40971Ja0, 3);
        WriteWithAICreationViewModel writeWithAICreationViewModel = new WriteWithAICreationViewModel();
        writeWithAICreationViewModel.A00 = application;
        writeWithAICreationViewModel.A01 = anonymousClass473;
        writeWithAICreationViewModel.A06 = c40971Ja0;
        writeWithAICreationViewModel.A03 = c42017Jtt;
        writeWithAICreationViewModel.A04 = writeSuggestionsRepository;
        writeWithAICreationViewModel.A02 = c41862Jqi;
        C40946JZb c40946JZb = c40971Ja0.A02;
        String str = c40946JZb.A02;
        InterfaceC44627Kzl interfaceC44627KzlA01 = AbstractC41151Jd0.A01(c40946JZb);
        int i = c40971Ja0.A00;
        boolean z = c40971Ja0.A0J;
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA09 = 0;
        while (iA09 < i) {
            KPU kpu = new KPU();
            kpu.A00 = iA09;
            iA09 = ECK.A09(kpu, arrayListA0u, iA09);
        }
        C39701ItT c39701ItT = new C39701ItT(null, null, null, arrayListA0u, z);
        C41751Jmw c41751Jmw = c40971Ja0.A04;
        C41757Jn2 c41757Jn2 = new C41757Jn2(C17700kr.A00, c41751Jmw.A02, true, true);
        boolean z2 = false;
        C41745Jmq c41745Jmq = new C41745Jmq(c41751Jmw.A01, true);
        C41746Jmr c41746Jmr = new C41746Jmr(null, true);
        C18O.A1N(interfaceC44627KzlA01, 1, c39701ItT);
        C40959JZo c40959JZo = new C40959JZo();
        c40959JZo.A04 = interfaceC44627KzlA01;
        c40959JZo.A06 = str;
        c40959JZo.A07 = null;
        c40959JZo.A05 = null;
        c40959JZo.A01 = c39701ItT;
        c40959JZo.A02 = c41757Jn2;
        c40959JZo.A00 = c41745Jmq;
        c40959JZo.A08 = true;
        c40959JZo.A03 = c41746Jmr;
        c40959JZo.A09 = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c40959JZo);
        writeWithAICreationViewModel.A0A = c0vwA11;
        writeWithAICreationViewModel.A0D = c0vwA11;
        if (c40971Ja0.A05 == C0RG.A0u) {
            z2 = true;
        }
        writeWithAICreationViewModel.A0G = z2;
        C0VW c0vwA00 = AbstractC07270Ab.A00(writeWithAICreationViewModel.A08());
        writeWithAICreationViewModel.A09 = c0vwA00;
        writeWithAICreationViewModel.A0C = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(KPY.A00);
        writeWithAICreationViewModel.A08 = c0vwA002;
        writeWithAICreationViewModel.A0B = c0vwA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return writeWithAICreationViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
