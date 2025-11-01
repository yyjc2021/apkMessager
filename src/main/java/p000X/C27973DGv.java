package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27973DGv implements ViewModelProvider.Factory {

    /* renamed from: $t */
    public final int f1211$t;
    public final Object A00;

    public C27973DGv(FbUserSession fbUserSession, int i) {
        this.f1211$t = i;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C23125Axc c23125Axc;
        int i = this.f1211$t;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        if (i != 0) {
            C23134Axl c23134Axl = new C23134Axl();
            c23134Axl.A00 = fbUserSession;
            C0VW c0vwA10 = AbstractC22352AkD.A10(new BTN((DefaultConstructorMarker) null, (InterfaceC60216UDy) null, 2, 14, false));
            c23134Axl.A03 = c0vwA10;
            c23134Axl.A04 = AbstractC22352AkD.A0z(c0vwA10);
            c23134Axl.A01 = C273318u.A00(82538);
            c23134Axl.A02 = (ExecutorService) C272118f.A01(16421);
            c23125Axc = c23134Axl;
        } else {
            C23125Axc c23125Axc2 = new C23125Axc();
            c23125Axc2.A00 = fbUserSession;
            C26925Clo c26925Clo = new C26925Clo(c23125Axc2);
            c23125Axc2.A01 = c26925Clo;
            U5H u5h = U5H.A01;
            C0VW c0vwA00 = AbstractC07270Ab.A00(u5h);
            c23125Axc2.A04 = c0vwA00;
            c23125Axc2.A06 = AbstractC22352AkD.A0z(c0vwA00);
            C0VW c0vwA002 = AbstractC07270Ab.A00(u5h);
            c23125Axc2.A03 = c0vwA002;
            c23125Axc2.A05 = AbstractC22352AkD.A0z(c0vwA002);
            C27354CtI c27354CtI = (C27354CtI) AbstractC272018e.A05(82673);
            c23125Axc2.A02 = c27354CtI;
            c27354CtI.A07.add(c26925Clo);
            c23125Axc = c23125Axc2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23125Axc;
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
