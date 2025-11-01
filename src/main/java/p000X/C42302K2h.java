package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2h */
/* loaded from: classes8.dex */
public final class C42302K2h implements ViewModelProvider.Factory {
    public Application A00;
    public C42021Jtx A01;
    public AiStudioHomeParams A02;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AiStudioHomeParams aiStudioHomeParams = this.A02;
        C42021Jtx c42021Jtx = this.A01;
        int iA04 = AbstractC93754aD.A04(application, aiStudioHomeParams, 1);
        C24750yX.A0G(c42021Jtx, 3);
        C37445Hqm c37445Hqm = new C37445Hqm(application);
        c37445Hqm.A00 = application;
        c37445Hqm.A02 = aiStudioHomeParams;
        c37445Hqm.A01 = c42021Jtx;
        c37445Hqm.A03 = AbstractC165607oQ.A1B();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, AbstractC22358AkJ.A08());
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A03;
        U5H u5h = U5H.A01;
        C24750yX.A0G(u5h, iA04);
        JZX jzx = new JZX();
        jzx.A02 = enumC39956Ixd;
        jzx.A04 = u5h;
        jzx.A03 = u5h;
        jzx.A00 = 0;
        jzx.A05 = true;
        jzx.A01 = c29xA00;
        C0VW c0vwA11 = AbstractC22355AkG.A11(jzx);
        c37445Hqm.A04 = c0vwA11;
        c37445Hqm.A05 = AbstractC22352AkD.A0z(c0vwA11);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37445Hqm, null, 9), ViewModelKt.getViewModelScope(c37445Hqm), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37445Hqm, null, 10), ViewModelKt.getViewModelScope(c37445Hqm), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37445Hqm;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
