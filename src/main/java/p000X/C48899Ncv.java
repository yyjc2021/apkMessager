package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.proxygen.LigerSamplePolicy;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ncv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48899Ncv implements ViewModelProvider.Factory {
    public InterfaceC50569OZe A00;
    public RecentTabsDataProvider A01;
    public NGS A02;
    public Function1 A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C45045LLn.class)) {
            throw C18P.A0d(cls, AbstractC22351AkC.A00(45), AnonymousClass001.A0k());
        }
        InterfaceC50569OZe interfaceC50569OZe = this.A00;
        RecentTabsDataProvider recentTabsDataProvider = this.A01;
        NGS ngs = this.A02;
        Function1 function1 = this.A03;
        C18P.A1I(interfaceC50569OZe, recentTabsDataProvider);
        C18O.A1M(ngs, 3, function1);
        C45045LLn c45045LLn = new C45045LLn();
        c45045LLn.A00 = interfaceC50569OZe;
        c45045LLn.A01 = recentTabsDataProvider;
        c45045LLn.A02 = ngs;
        c45045LLn.A03 = function1;
        LVE lve = LVE.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(lve);
        c45045LLn.A06 = c0vwA00;
        c45045LLn.A07 = AbstractC07350Aj.A02(lve, ViewModelKt.getViewModelScope(c45045LLn), c0vwA00, new C07410As(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
        c45045LLn.A05 = AbstractC07270Ab.A00(recentTabsDataProvider.A02);
        AbstractC42681u7.A02(null, null, new C44832L7p(c45045LLn, null, 45), ViewModelKt.getViewModelScope(c45045LLn), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c45045LLn;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
