package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27971DGt implements ViewModelProvider.Factory {
    public final ThirdPartyAppsSettingsRepository A00;
    public final Integer A01;

    @NeverInline
    public C27971DGt(ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository, Integer num) {
        C18P.A1I(thirdPartyAppsSettingsRepository, num);
        this.A00 = thirdPartyAppsSettingsRepository;
        this.A01 = num;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = this.A00;
        Integer num = this.A01;
        C23151Ay3 c23151Ay3 = new C23151Ay3();
        c23151Ay3.A01 = thirdPartyAppsSettingsRepository;
        c23151Ay3.A02 = num;
        C0VW c0vwA00 = AbstractC07270Ab.A00(C23151Ay3.A08);
        c23151Ay3.A04 = c0vwA00;
        c23151Ay3.A06 = AbstractC22352AkD.A0z(c0vwA00);
        C0VW c0vwA002 = AbstractC07270Ab.A00(C28084DLe.A00);
        c23151Ay3.A03 = c0vwA002;
        c23151Ay3.A05 = AbstractC22352AkD.A0z(c0vwA002);
        c23151Ay3.A00 = -1;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = c23151Ay3.A01;
            ((C23K) C273418w.A0D(thirdPartyAppsSettingsRepository2.A04)).A00(thirdPartyAppsSettingsRepository2.A08);
            C29054DmG.A04(c23151Ay3, null, ViewModelKt.getViewModelScope(c23151Ay3), 19);
        } else if (iIntValue == 1) {
            c0vwA00.D60(C28089DLj.A00);
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            C0WF c0wf = c23151Ay3.A06;
            if ((c0wf.getValue() instanceof C28089DLj) || (c0wf.getValue() instanceof BVD)) {
                C23151Ay3.A01(c23151Ay3, false);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23151Ay3;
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
