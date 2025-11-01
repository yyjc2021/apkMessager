package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27969DGr implements ViewModelProvider.Factory {
    public final FbUserSession A00;

    @NeverInline
    public C27969DGr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23124Axb.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A00;
        C23124Axb c23124Axb = new C23124Axb();
        c23124Axb.A00 = fbUserSession;
        C0VW c0vwA16 = AbstractC22357AkI.A16(false);
        c23124Axb.A02 = c0vwA16;
        C27846D9n c27846D9n = (C27846D9n) AbstractC272018e.A05(83145);
        c23124Axb.A01 = c27846D9n;
        C0BC c0bcA01 = C0BB.A01(new C29055DmI(4, null), c27846D9n.A05, c0vwA16);
        c23124Axb.A03 = AbstractC07350Aj.A02(new BTN((List) C17700kr.A00, 15, false), ViewModelKt.getViewModelScope(c23124Axb), c0bcA01, C07320Ag.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23124Axb;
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
