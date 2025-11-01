package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27966DGo implements ViewModelProvider.Factory {
    public MetaAIDigestFetchService A00;

    public static C27966DGo A00() {
        MetaAIDigestFetchService metaAIDigestFetchService = (MetaAIDigestFetchService) AbstractC272018e.A05(82587);
        AbstractC272018e.A05(147665);
        C24750yX.A0G(metaAIDigestFetchService, 1);
        C27966DGo c27966DGo = new C27966DGo();
        c27966DGo.A00 = metaAIDigestFetchService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27966DGo;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23127Axe.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        MetaAIDigestFetchService metaAIDigestFetchService = this.A00;
        C23127Axe c23127Axe = new C23127Axe();
        c23127Axe.A01 = metaAIDigestFetchService;
        C0VW c0vwA00 = AbstractC07270Ab.A00(DKP.A00);
        c23127Axe.A04 = c0vwA00;
        c23127Axe.A07 = AbstractC22352AkD.A0z(c0vwA00);
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        c23127Axe.A02 = c07370AoA00;
        c23127Axe.A05 = new C07380Ap(null, c07370AoA00);
        C0VW c0vwA10 = AbstractC22352AkD.A10(0);
        c23127Axe.A03 = c0vwA10;
        c23127Axe.A06 = AbstractC22352AkD.A0z(c0vwA10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23127Axe;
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
