package p000X;

import android.app.Application;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2l */
/* loaded from: classes8.dex */
public final class C42306K2l implements ViewModelProvider.Factory {
    public Application A00;
    public LifecycleCoroutineScope A01;
    public AnonymousClass473 A02;
    public C40347JAq A03;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C40347JAq c40347JAq = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        AbstractC93764aE.A13(c40347JAq, lifecycleCoroutineScope, application);
        C24750yX.A0G(anonymousClass473, 3);
        C40138J2c c40138J2c = new C40138J2c();
        Integer num = C0RG.A00;
        C79W c79wA00 = AbstractC99564kv.A00(application, anonymousClass473, num);
        C24750yX.A0G(c79wA00, 3);
        C40201J4p c40201J4p = new C40201J4p();
        c40201J4p.A00 = application;
        c40201J4p.A02 = anonymousClass473;
        c40201J4p.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c40138J2c.A00 = c40201J4p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37460Hr5 c37460Hr5 = new C37460Hr5();
        c37460Hr5.A01 = anonymousClass473;
        c37460Hr5.A02 = c40347JAq;
        c37460Hr5.A00 = lifecycleCoroutineScope;
        c37460Hr5.A03 = c40138J2c;
        String str = c40347JAq.A01;
        C24750yX.A0G(str, 2);
        J9I j9i = new J9I();
        j9i.A01 = false;
        j9i.A00 = str;
        C0VW c0vwA11 = AbstractC22355AkG.A11(j9i);
        c37460Hr5.A08 = c0vwA11;
        c37460Hr5.A0A = c0vwA11;
        c37460Hr5.A04 = new C41611JkR(anonymousClass473);
        String str2 = c40347JAq.A02;
        String str3 = c40347JAq.A03;
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        C40314J9j c40314J9j = new C40314J9j();
        c40314J9j.A02 = true;
        c40314J9j.A00 = str2;
        c40314J9j.A01 = str3;
        C0VW c0vwA112 = AbstractC22355AkG.A11(c40314J9j);
        c37460Hr5.A07 = c0vwA112;
        c37460Hr5.A09 = c0vwA112;
        C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
        c37460Hr5.A06 = c07370AoA00;
        c37460Hr5.A05 = c07370AoA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37460Hr5;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
