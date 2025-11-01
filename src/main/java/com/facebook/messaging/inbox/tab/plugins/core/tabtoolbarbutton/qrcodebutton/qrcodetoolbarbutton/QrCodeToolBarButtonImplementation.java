package com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.qrcodebutton.qrcodetoolbarbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import p000X.AbstractC22351AkC;
import p000X.AbstractC45751zj;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C45911zz;
import p000X.EnumC34131dQ;
import p000X.GRh;
import p000X.InterfaceC875145m;

/* loaded from: classes7.dex */
public final class QrCodeToolBarButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC875145m A02;

    public QrCodeToolBarButtonImplementation(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m) {
        C18P.A1J(context, fbUserSession);
        this.A00 = context;
        this.A02 = interfaceC875145m;
        this.A01 = fbUserSession;
    }

    public final C45911zz A00() {
        Context context = this.A00;
        String string = context.getString(2132031266);
        if (string != null) {
            return new C45911zz(null, null, AbstractC45751zj.A00(context, this.A01, EnumC34131dQ.A6X), null, null, null, string, "QRCodeButton");
        }
        C2N6.A07(string, "contentDescription");
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        ((GRh) C272118f.A01(101295)).A04(this.A01, C0RG.A01, null, true);
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m.Baj()) {
            QrCodeFragment.A0D.A00(interfaceC875145m, null, AbstractC22351AkC.A00(601));
        }
    }
}
