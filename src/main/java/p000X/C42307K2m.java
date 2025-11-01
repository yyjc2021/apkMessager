package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2m */
/* loaded from: classes8.dex */
public final class C42307K2m implements ViewModelProvider.Factory {
    public Application A00;
    public C42021Jtx A01;
    public AiStudioHomeParams A02;
    public JSL A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AiStudioHomeParams aiStudioHomeParams = this.A02;
        C42021Jtx c42021Jtx = this.A01;
        JSL jsl = this.A03;
        C18P.A1I(application, aiStudioHomeParams);
        C18O.A1M(c42021Jtx, 3, jsl);
        C37448Hqp c37448Hqp = new C37448Hqp(application);
        c37448Hqp.A00 = application;
        c37448Hqp.A02 = aiStudioHomeParams;
        c37448Hqp.A01 = c42021Jtx;
        c37448Hqp.A03 = jsl;
        C41772JnI c41772JnI = jsl.A00;
        boolean zA1W = C18O.A1W(aiStudioHomeParams.A04, EnumC39808IvF.A04);
        EnumC39956Ixd enumC39956Ixd = c41772JnI.A04;
        InterfaceC60216UDy interfaceC60216UDy = c41772JnI.A07;
        InterfaceC60216UDy interfaceC60216UDy2 = c41772JnI.A06;
        int i = c41772JnI.A03;
        int i2 = c41772JnI.A02;
        int i3 = c41772JnI.A00;
        String str = c41772JnI.A05;
        int i4 = c41772JnI.A01;
        C24750yX.A0G(enumC39956Ixd, 0);
        C18P.A1I(interfaceC60216UDy, interfaceC60216UDy2);
        C41772JnI c41772JnIA00 = C41772JnI.A00(enumC39956Ixd, interfaceC60216UDy, interfaceC60216UDy2, i, i2);
        c41772JnIA00.A08 = zA1W;
        c41772JnIA00.A00 = i3;
        c41772JnIA00.A05 = str;
        c41772JnIA00.A01 = i4;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c41772JnIA00);
        c37448Hqp.A04 = c0vwA11;
        c37448Hqp.A05 = AbstractC22352AkD.A0z(c0vwA11);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37448Hqp, null, 7), ViewModelKt.getViewModelScope(c37448Hqp), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37448Hqp, null, 8), ViewModelKt.getViewModelScope(c37448Hqp), 3);
        AbstractC42681u7.A02(null, null, new C22438Alc(c37448Hqp, null, 21, false), ViewModelKt.getViewModelScope(c37448Hqp), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37448Hqp;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
