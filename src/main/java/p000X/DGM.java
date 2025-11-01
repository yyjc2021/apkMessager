package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGM implements ViewModelProvider.Factory {
    public MetaAIDigestFetchService A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23119AxV.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        MetaAIDigestFetchService metaAIDigestFetchService = this.A00;
        C24750yX.A0G(metaAIDigestFetchService, 1);
        C23119AxV c23119AxV = new C23119AxV();
        c23119AxV.A00 = metaAIDigestFetchService;
        C0VW c0vwA16 = AbstractC22357AkI.A16(false);
        c23119AxV.A01 = c0vwA16;
        c23119AxV.A03 = AbstractC22352AkD.A0z(c0vwA16);
        C0VW c0vwA10 = AbstractC22352AkD.A10(CL4.A04);
        c23119AxV.A02 = c0vwA10;
        c23119AxV.A04 = AbstractC22352AkD.A0z(c0vwA10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23119AxV;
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
