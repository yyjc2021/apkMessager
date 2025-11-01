package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGU implements ViewModelProvider.Factory {
    public AbstractC34228GDo A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23122AxY.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        AbstractC34228GDo abstractC34228GDo = this.A00;
        C24750yX.A0G(abstractC34228GDo, 1);
        C23122AxY c23122AxY = new C23122AxY();
        c23122AxY.A00 = abstractC34228GDo;
        C17700kr c17700kr = C17700kr.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(c17700kr);
        c23122AxY.A01 = c0vwA00;
        c23122AxY.A04 = AbstractC22352AkD.A0z(c0vwA00);
        C0VW c0vwA002 = AbstractC07270Ab.A00(c17700kr);
        c23122AxY.A03 = c0vwA002;
        c23122AxY.A06 = c0vwA002;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C31771EsO());
        c23122AxY.A02 = c0vwA10;
        c23122AxY.A05 = AbstractC22352AkD.A0z(c0vwA10);
        AbstractC42681u7.A02(null, null, new C22556Anb(c23122AxY, null, 15), ViewModelKt.getViewModelScope(c23122AxY), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23122AxY;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
