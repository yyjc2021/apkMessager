package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.My5 */
/* loaded from: classes9.dex */
public final class C48253My5 {
    public C34820Gfu A00;

    public final void A00(Context context, FbUserSession fbUserSession, OWU owu, int i, long j) throws NumberFormatException {
        C93814aK c93814aKA00 = ((C186188pa) AbstractC272018e.A05(65538)).A00(context);
        C273418w c273418wA01 = C273318u.A01(context, 131704);
        C48886Nci c48886Nci = new C48886Nci(1, c273418wA01, c93814aKA00, this, owu);
        C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(context, 82473)).A01(context, i);
        this.A00 = c34820GfuA01;
        c34820GfuA01.ABM();
        c93814aKA00.A02();
        C46892MUz c46892MUz = (C46892MUz) C273418w.A0D(c273418wA01);
        c46892MUz.A01 = c48886Nci;
        c46892MUz.A00.observeForever(c48886Nci);
        ((C52742Wq) AbstractC93754aD.A0m(c46892MUz.A02, fbUserSession, 65699)).A0D(new L7P(fbUserSession, c46892MUz, 7), j, Long.parseLong((String) c46892MUz.A05.getValue()));
    }
}
