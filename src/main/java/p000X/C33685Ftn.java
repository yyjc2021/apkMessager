package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftn */
/* loaded from: classes7.dex */
public final class C33685Ftn {
    public final C32803FcH A00;

    public C33685Ftn(Context context, InterfaceC187048r6 interfaceC187048r6, C1927196v c1927196v, Capabilities capabilities, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32803FcH c32803FcH = new C32803FcH();
        c32803FcH.A02 = C1Y9.A02;
        c32803FcH.A00 = -1;
        c32803FcH.A04 = C1YE.A01;
        c32803FcH.A01 = context;
        c32803FcH.A05 = c1927196v;
        c32803FcH.A06 = capabilities;
        c32803FcH.A03 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32803FcH;
    }
}
