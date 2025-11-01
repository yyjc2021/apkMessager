package p000X;

import android.app.Application;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2r, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42312K2r implements ViewModelProvider.Factory {
    public Application A00;
    public LifecycleCoroutineScope A01;
    public JXL A02;
    public AnonymousClass473 A03;
    public C40953JZi A04;
    public JSO A05;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C40953JZi c40953JZi = this.A04;
        JXL jxl = this.A02;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A03;
        JSO jso = this.A05;
        C24750yX.A0G(c40953JZi, 0);
        AbstractC22363AkO.A1U(jxl, lifecycleCoroutineScope, application, anonymousClass473);
        C24750yX.A0G(jso, 5);
        Integer num = C0RG.A00;
        C79W c79wA00 = AbstractC99564kv.A00(application, anonymousClass473, num);
        C24750yX.A0G(c79wA00, 3);
        C40200J4o c40200J4o = new C40200J4o();
        c40200J4o.A00 = application;
        c40200J4o.A02 = anonymousClass473;
        c40200J4o.A01 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40199J4n c40199J4n = new C40199J4n();
        c40199J4n.A00 = application;
        c40199J4n.A01 = anonymousClass473;
        c40199J4n.A02 = c40200J4o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C37464HrD c37464HrD = new C37464HrD();
        c37464HrD.A03 = c40953JZi;
        c37464HrD.A02 = jxl;
        c37464HrD.A01 = lifecycleCoroutineScope;
        c37464HrD.A00 = application;
        c37464HrD.A04 = c40199J4n;
        c37464HrD.A05 = jso;
        JZW jzw = c40953JZi.A03;
        boolean z = jzw.A04;
        boolean z2 = jzw.A02;
        Integer num2 = jzw.A00;
        Integer num3 = jzw.A01;
        KLK klk = KLK.A00;
        C24750yX.A0G(klk, 1);
        JZO jzo = new JZO();
        jzo.A00 = klk;
        jzo.A04 = z;
        jzo.A03 = z2;
        jzo.A01 = num2;
        jzo.A02 = num3;
        C0VW c0vwA11 = AbstractC22355AkG.A11(jzo);
        c37464HrD.A08 = c0vwA11;
        c37464HrD.A0A = c0vwA11;
        boolean z3 = false;
        C07370Ao c07370AoA00 = C0Am.A00(num, 0, 0);
        c37464HrD.A07 = c07370AoA00;
        c37464HrD.A06 = c07370AoA00;
        boolean z4 = jzw.A03;
        JZD jzd = new JZD();
        jzd.A03 = z4;
        jzd.A02 = false;
        jzd.A00 = null;
        jzd.A01 = null;
        C0VW c0vwA112 = AbstractC22355AkG.A11(jzd);
        c37464HrD.A09 = c0vwA112;
        c37464HrD.A0B = c0vwA112;
        if (c40953JZi.A01 != null) {
            z3 = true;
        }
        c37464HrD.A0C = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37464HrD;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
