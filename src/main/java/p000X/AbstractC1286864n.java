package p000X;

import android.net.Uri;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.64n */
/* loaded from: classes4.dex */
public abstract class AbstractC1286864n {
    public static final void A00(Uri uri, View view, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, Object obj) {
        C24750yX.A0G(view, 4);
        A04(view, interfaceC60151UAv, c53f, C5LL.A01(uri, null), obj);
    }

    @NeverInline
    public static final void A01(Uri uri, View view, C53F c53f, Object obj) {
        C18P.A1J(c53f, view);
        A05(view, c53f, C5LL.A01(uri, null), obj);
    }

    public static final void A02(View view) {
        C24750yX.A0G(view, 0);
        C7n7 c7n7A00 = AbstractC33491c8.A00(view);
        if (c7n7A00 != null) {
            c7n7A00.AsU().C8z(c7n7A00);
            C1075053c.A01().Cmq(c7n7A00);
            c7n7A00.D3u(null);
        }
    }

    public static final void A03(View view, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj) {
        C24750yX.A0G(interfaceC162197iL, 0);
        C24750yX.A0G(c53f, 1);
        C24750yX.A0G(view, 4);
        AbstractC33491c8.A02(view, interfaceC60151UAv, c53f, interfaceC162197iL, obj);
    }

    public static final void A04(View view, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj) {
        C24750yX.A0G(interfaceC162197iL, 0);
        AbstractC33491c8.A02(view, interfaceC60151UAv, c53f, interfaceC162197iL, obj);
    }

    public static final void A05(View view, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj) {
        C24750yX.A0G(interfaceC162197iL, 0);
        C24750yX.A0G(c53f, 1);
        C24750yX.A0G(view, 3);
        AbstractC33491c8.A02(view, null, c53f, interfaceC162197iL, obj);
    }

    public static final void A06(View view, InterfaceC162197iL interfaceC162197iL, Object obj) {
        AbstractC93754aD.A1K(interfaceC162197iL, view);
        AbstractC33491c8.A02(view, null, C53F.A0P, interfaceC162197iL, obj);
    }
}
