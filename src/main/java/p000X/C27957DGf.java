package p000X;

import android.content.Context;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGf */
/* loaded from: classes6.dex */
public final class C27957DGf implements ViewModelProvider.Factory {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public boolean A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23120AxW.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        C27418Cui c27418Cui = (C27418Cui) AbstractC272018e.A05(83172);
        AbstractC272018e.A05(101331);
        ThreadKey threadKey = this.A02;
        FbUserSession fbUserSession = this.A01;
        C23112AxO c23112AxO = new C23112AxO(this.A00, fbUserSession, threadKey, C0RG.A00);
        boolean z = this.A03;
        AbstractC165637oT.A1P(threadKey, c27418Cui, fbUserSession);
        C23120AxW c23120AxW = new C23120AxW();
        c23120AxW.A03 = threadKey;
        c23120AxW.A04 = c27418Cui;
        c23120AxW.A02 = fbUserSession;
        c23120AxW.A01 = Transformations.map(c23112AxO, new C22409Al9(12, c23120AxW, z));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23120AxW;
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
