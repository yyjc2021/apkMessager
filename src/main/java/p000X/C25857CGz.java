package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* renamed from: X.CGz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25857CGz extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C27305CsL A03;
    public ThreadKey A04;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        UserKey userKeyA0P = AbstractC93744aC.A0P(this.A04.A02);
        C2BR c2br = (C2BR) C273318u.A05(this.A00, 66826);
        C24750yX.A0F(userKeyA0P);
        C2BT c2btA01 = c2br.A01(userKeyA0P);
        C273418w.A0J(this.A02, C28534DcO.A00(this, 57), c2btA01.A00());
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        C27305CsL c27305CsL = this.A03;
        if (c27305CsL != null) {
            InterfaceC880948m interfaceC880948m = c27305CsL.A04;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c27305CsL.A04 = null;
        }
    }
}
