package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2n */
/* loaded from: classes8.dex */
public final class C42308K2n implements ViewModelProvider.Factory {
    public C42021Jtx A00;
    public C27550CxI A01;
    public EnumC39809IvG A02;
    public JSL A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        EnumC39809IvG enumC39809IvG = this.A02;
        C42021Jtx c42021Jtx = this.A00;
        C27550CxI c27550CxI = this.A01;
        JSL jsl = this.A03;
        C24750yX.A0G(enumC39809IvG, 3);
        AbstractC93764aE.A14(c42021Jtx, c27550CxI, jsl);
        C37461Hr6 c37461Hr6 = new C37461Hr6();
        c37461Hr6.A00 = c42021Jtx;
        c37461Hr6.A01 = c27550CxI;
        c37461Hr6.A02 = jsl;
        C41777JnN c41777JnN = jsl.A01;
        boolean z = c41777JnN.A09;
        boolean z2 = c41777JnN.A08;
        C40302J8x c40302J8x = c41777JnN.A00;
        String str = c41777JnN.A04;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41777JnN(c40302J8x, c41777JnN.A01, null, c41777JnN.A03, str, null, null, c41777JnN.A07, z, z2, c41777JnN.A0A));
        c37461Hr6.A03 = c0vwA10;
        c37461Hr6.A04 = AbstractC22352AkD.A0z(c0vwA10);
        AbstractC42681u7.A02(null, null, new C36497HVq(c37461Hr6, null, 30), ViewModelKt.getViewModelScope(c37461Hr6), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37461Hr6, null, 13), ViewModelKt.getViewModelScope(c37461Hr6), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37461Hr6;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
