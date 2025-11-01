package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.7JA */
/* loaded from: classes4.dex */
public abstract class C7JA extends AbstractC878046y {
    public static final C127595zm A00(C45U c45u) {
        Uri uri = C127595zm.A07;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C127595zm c127595zm = new C127595zm();
        c127595zm.A02 = c1AeA0D;
        c127595zm.A04 = AbstractC165607oQ.A0O();
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c127595zm.A05 = C273318u.A03(interfaceC76673fl, 49734);
        c127595zm.A03 = C273318u.A03(interfaceC76673fl, 100728);
        Context contextA00 = FbInjector.A00();
        c127595zm.A00 = contextA00;
        c127595zm.A06 = contextA00.getPackageName();
        c127595zm.A01 = TriState.UNSET;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c127595zm;
    }

    public static final C127585zl A01(C45U c45u) {
        Uri uri = C127585zl.A07;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C127585zl c127585zl = new C127585zl();
        c127585zl.A03 = c1AeA0D;
        c127585zl.A04 = AbstractC165607oQ.A0O();
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c127585zl.A01 = (C127425zQ) AbstractC272018e.A09(interfaceC76673fl, 49734);
        c127585zl.A05 = (String) AbstractC272018e.A09(interfaceC76673fl, 100728);
        Context contextA09 = ECI.A09(interfaceC76673fl);
        c127585zl.A00 = contextA09;
        c127585zl.A06 = contextA09.getPackageName();
        c127585zl.A02 = TriState.UNSET;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c127585zl;
    }

    public static final C127605zn A02(C45U c45u) {
        Uri uri = C127605zn.A07;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C127605zn c127605zn = new C127605zn();
        c127605zn.A04 = c1AeA0D;
        c127605zn.A05 = AbstractC165607oQ.A0O();
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c127605zn.A01 = (C127425zQ) AbstractC272018e.A09(interfaceC76673fl, 49734);
        c127605zn.A03 = (C02P) AbstractC93734aB.A11();
        Context contextA09 = ECI.A09(interfaceC76673fl);
        c127605zn.A00 = contextA09;
        c127605zn.A06 = contextA09.getPackageName();
        c127605zn.A02 = TriState.UNSET;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c127605zn;
    }
}
