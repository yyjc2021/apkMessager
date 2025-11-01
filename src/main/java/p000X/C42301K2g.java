package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42301K2g implements ViewModelProvider.Factory {
    public MetaAIPsiQueryModel A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        MetaAIPsiQueryModel metaAIPsiQueryModel = this.A00;
        C24750yX.A0G(metaAIPsiQueryModel, 1);
        C37462Hr8 c37462Hr8 = new C37462Hr8();
        C0VW c0vwA10 = AbstractC22352AkD.A10(metaAIPsiQueryModel);
        c37462Hr8.A00 = c0vwA10;
        c37462Hr8.A02 = c0vwA10;
        C0VW c0vwA00 = AbstractC07270Ab.A00(C39592Iri.A00);
        c37462Hr8.A01 = c0vwA00;
        c37462Hr8.A03 = c0vwA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37462Hr8;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
