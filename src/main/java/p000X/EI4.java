package p000X;

import android.content.Context;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class EI4 extends AbstractC34186GBk {
    public TextView A00;
    public final HQ5 A01;
    public final InterfaceC36391HQq A02;
    public final C43961wV A03;
    public final FbUserSession A04;

    public EI4(ViewStub viewStub, FbUserSession fbUserSession, HQ5 hq5, InterfaceC36391HQq interfaceC36391HQq) {
        AbstractC22360AkL.A1N(fbUserSession, viewStub);
        this.A04 = fbUserSession;
        Context contextA0H = C18P.A0H();
        this.A01 = hq5;
        this.A02 = interfaceC36391HQq;
        C43961wV c43961wVA00 = C43961wV.A00(viewStub);
        this.A03 = c43961wVA00;
        contextA0H.getResources();
        c43961wVA00.A02 = new C35866H5e(this, 5);
    }
}
