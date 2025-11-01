package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27962DGk implements ViewModelProvider.Factory {
    public Application A00;
    public C2ON A01;
    public AnonymousClass473 A02;
    public CKS A03;
    public WeakReference A04;
    public C0WF A05;
    public C0WF A06;
    public boolean A07;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        C0WF c0wf = this.A05;
        C0WF c0wf2 = this.A06;
        WeakReference weakReference = this.A04;
        C2ON c2on = this.A01;
        boolean z = this.A07;
        CKS cks = this.A03;
        C18P.A1I(application, anonymousClass473);
        AbstractC22361AkM.A0y(3, c0wf, c0wf2, weakReference);
        C24750yX.A0G(cks, 9);
        C23152Ay4 c23152Ay4 = new C23152Ay4();
        c23152Ay4.A00 = application;
        c23152Ay4.A02 = anonymousClass473;
        c23152Ay4.A08 = c0wf;
        c23152Ay4.A0A = c0wf2;
        c23152Ay4.A06 = weakReference;
        c23152Ay4.A01 = c2on;
        c23152Ay4.A0B = z;
        C0VW c0vwA10 = AbstractC22352AkD.A10(cks);
        c23152Ay4.A07 = c0vwA10;
        c23152Ay4.A09 = c0vwA10;
        c23152Ay4.A03 = JHN.A00(anonymousClass473, null);
        AbstractC42681u7.A02(null, null, new C43329KdW(c23152Ay4, null, 43), ViewModelKt.getViewModelScope(c23152Ay4), 3);
        AbstractC42681u7.A02(null, null, new C43329KdW(c23152Ay4, null, 44), ViewModelKt.getViewModelScope(c23152Ay4), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23152Ay4;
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
