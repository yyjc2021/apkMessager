package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGQ implements ViewModelProvider.Factory {
    public FbUserSession A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23148Ay0.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C23148Ay0 c23148Ay0 = new C23148Ay0();
        c23148Ay0.A00 = fbUserSession;
        c23148Ay0.A01 = AbstractC29061Hl.A02(fbUserSession, 82326);
        c23148Ay0.A02 = AbstractC29061Hl.A02(fbUserSession, 82343);
        C21D c21d = (C21D) C1C7.A02(null, fbUserSession, 82500);
        c23148Ay0.A06 = c21d;
        c23148Ay0.A03 = C273318u.A00(82503);
        C22440Alf c22440AlfA00 = C22440Alf.A00(c23148Ay0, ((AnonymousClass533) C273418w.A0D(c23148Ay0.A02)).A04, 15);
        c23148Ay0.A07 = c22440AlfA00;
        C0WC c0wc = ((AnonymousClass533) C273418w.A0D(c23148Ay0.A02)).A02;
        c23148Ay0.A09 = c0wc;
        C0BC c0bcA01 = C0BB.A01(new C29055DmI(3, null), c22440AlfA00, c0wc);
        c23148Ay0.A0A = AbstractC07350Aj.A02(new BTN((List) C17700kr.A00, 8, false), ViewModelKt.getViewModelScope(c23148Ay0), c0bcA01, new C07410As(0L));
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BTN(C18N.A0c(), false));
        c23148Ay0.A08 = c0vwA10;
        c23148Ay0.A0B = AbstractC22352AkD.A0z(c0vwA10);
        c23148Ay0.A05 = new DNN(c23148Ay0, 4);
        DNL dnl = new DNL(c23148Ay0, 5);
        c23148Ay0.A04 = dnl;
        c21d.A08(dnl);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23148Ay0;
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
