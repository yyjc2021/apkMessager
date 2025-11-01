package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.task.service.TaskNetworkService;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2u, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42315K2u implements ViewModelProvider.Factory {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public AnonymousClass473 A02;
    public C40982JaC A03;

    public static HT5 A00() {
        C41972Jsm c41972Jsm = new C41972Jsm(null, null, C43707Kjp.A00, C43708Kjq.A00);
        HT5 ht5 = new HT5();
        ht5.A05 = null;
        ht5.A02 = null;
        ht5.A01 = null;
        ht5.A07 = null;
        ht5.A06 = null;
        ht5.A03 = null;
        ht5.A04 = null;
        ht5.A00 = c41972Jsm;
        ht5.A08 = false;
        return ht5;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Context context = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        C40982JaC c40982JaC = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        if (TaskViewModel.A0A == null) {
            TaskViewModel.A0A = AbstractC22355AkG.A11(A00());
        }
        if (TaskViewModel.A09 == null) {
            TaskViewModel.A09 = AbstractC07270Ab.A00(KPP.A00);
        }
        C0WC c0wcA11 = TaskViewModel.A0A;
        if (c0wcA11 == null) {
            c0wcA11 = AbstractC22355AkG.A11(A00());
        }
        C0WC c0wcA00 = TaskViewModel.A09;
        if (c0wcA00 == null) {
            c0wcA00 = AbstractC07270Ab.A00(KPP.A00);
        }
        C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        C24750yX.A0G(c79wA00, 3);
        TaskNetworkService taskNetworkService = new TaskNetworkService();
        taskNetworkService.A00 = context;
        taskNetworkService.A02 = anonymousClass473;
        taskNetworkService.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TaskRepository taskRepository = new TaskRepository();
        taskRepository.A00 = context;
        taskRepository.A01 = anonymousClass473;
        taskRepository.A02 = taskNetworkService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        C40933JYn c40933JYnA00 = JHM.A00(anonymousClass473, c40982JaC.A00);
        C24750yX.A0G(c40933JYnA00, 4);
        C22384Akk c22384Akk = new C22384Akk();
        c22384Akk.A02 = c40982JaC;
        c22384Akk.A00 = interfaceC12540aG;
        c22384Akk.A01 = c40933JYnA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1N(c0wcA11, 4, c0wcA00);
        TaskViewModel taskViewModel = new TaskViewModel();
        taskViewModel.A01 = anonymousClass473;
        taskViewModel.A04 = c40982JaC;
        taskViewModel.A00 = lifecycleCoroutineScope;
        taskViewModel.A06 = c0wcA11;
        taskViewModel.A05 = c0wcA00;
        taskViewModel.A03 = taskRepository;
        taskViewModel.A02 = c22384Akk;
        taskViewModel.A08 = c0wcA11;
        taskViewModel.A07 = c0wcA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return taskViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
