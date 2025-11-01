package p000X;

import android.content.Context;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebookpay.addresstypeahead.repositoryimpl.AddressTypeaheadRepositoryImpl;
import com.facebookpay.expresscheckout.repositoryimpl.ECPRepositoryImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.4dV */
/* loaded from: classes4.dex */
public final class C95434dV implements InterfaceC12750aj {
    public Context A00;
    public String A01;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        L84 l84 = new L84(2);
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        C24750yX.A0G(quickPerformanceLogger, 2);
        O1H o1h = new O1H();
        o1h.A00 = interfaceC12540aGA0K;
        o1h.A01 = quickPerformanceLogger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(userFlowLogger, 1);
        C7QP c7qp = new C7QP();
        c7qp.A00 = userFlowLogger;
        c7qp.A01 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        O1I o1i = new O1I();
        o1i.A00 = interfaceC12540aGA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = this.A01;
        C24750yX.A0G(str, 0);
        C160047ep c160047ep = new C160047ep();
        c160047ep.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12750aj interfaceC12750ajA00 = C95274dB.A00((InterfaceC12750aj) c160047ep);
        C155867Sk c155867Sk = new C155867Sk();
        c155867Sk.A07 = l84;
        c155867Sk.A01 = o1h;
        c155867Sk.A03 = c7qp;
        c155867Sk.A06 = o1i;
        c155867Sk.A08 = interfaceC12750ajA00;
        c155867Sk.A05 = new ECPRepositoryImpl();
        c155867Sk.A00 = new AddressTypeaheadRepositoryImpl();
        c155867Sk.A02 = o1h;
        c155867Sk.A04 = c7qp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c155867Sk;
    }
}
