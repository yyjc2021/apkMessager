package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.dtmf.gen.DtmfModel;

/* renamed from: X.8xB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189978xB {
    public final FbUserSession A00;
    public final C273418w A02;
    public final UB3 A04;
    public final UB5 A05;
    public final C0K4 A09;
    public final C273418w A01 = C273318u.A00(67836);
    public final C273418w A03 = C273318u.A00(68171);
    public final C0K4 A07 = AbstractC165627oS.A19(this, 16);
    public final C0K4 A08 = AbstractC165627oS.A19(this, 17);
    public final C0K4 A0A = AbstractC165627oS.A19(this, 18);
    public final C0K4 A06 = AbstractC165627oS.A19(this, 15);
    public final C0K4 A0B = AbstractC165627oS.A19(this, 19);

    public C189978xB(Context context, FbUserSession fbUserSession, UB3 ub3, UB5 ub5) {
        this.A00 = fbUserSession;
        this.A04 = ub3;
        this.A05 = ub5;
        this.A09 = AnonymousClass016.A01(new C90W(12, context, this));
        this.A02 = AbstractC165607oQ.A0S(fbUserSession);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC22125Ag9 A00() {
        InterfaceC22125Ag9 interfaceC22125Ag9;
        VideoChatLink videoChatLink;
        C0K4 c0k4;
        C0M4 c0m4 = this.A01.A00;
        C125315v5 c125315v5 = (C125315v5) c0m4.get();
        C0M4 c0m42 = this.A02.A00;
        ThreadKey threadKey = AbstractC165627oS.A0u(c0m42).A05;
        FbUserSession fbUserSession = this.A00;
        if (c125315v5.A01(fbUserSession, threadKey)) {
            DtmfModel dtmfModel = (DtmfModel) AbstractC186988qx.A04(DtmfModel.CONVERTER, AbstractC165637oT.A0k(((C92P) this.A09.getValue()).A00));
            if (dtmfModel != null && dtmfModel.dialpadEnabled) {
                c0k4 = this.A08;
            } else if (((C125315v5) c0m4.get()).A01(fbUserSession, AbstractC165627oS.A0u(c0m42).A05)) {
                c0k4 = this.A07;
            } else {
                C92P c92p = (C92P) this.A09.getValue();
                C190388xs c190388xs = (C190388xs) c92p.A02.getValue();
                interfaceC22125Ag9 = (!((C189988xC) C273418w.A0D(c190388xs.A04)).A01(AbstractC165637oT.A0k(c190388xs.A05)) || (C8R2.A08(AbstractC186988qx.A00(c92p.A00.A00)).size() <= 2 && ((videoChatLink = AbstractC165627oS.A0j(c92p.A01).A01) == null || !videoChatLink.A0b))) ? (AbstractC165627oS.A0u(c0m42).A0Q || ((C8BV) C273418w.A0D(this.A03)).A01(fbUserSession, C0RG.A04)) ? (S0Z) this.A0A.getValue() : (C59147TjB) this.A06.getValue() : (C59148TjC) this.A0B.getValue();
            }
            interfaceC22125Ag9 = (C59149TjD) c0k4.getValue();
        }
        return interfaceC22125Ag9;
    }
}
