package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GIw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34340GIw {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C34166GAh A04;
    public MigColorScheme A05;

    public static final InterfaceC163557ke A00(C34340GIw c34340GIw, UBW ubw, C5D0 c5d0, int i, boolean z) {
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A03 = c5d0;
        c1083656wA0c.A08(ECG.A0v(c34340GIw.A00, i));
        c1083656wA0c.A05(c34340GIw.A05);
        c1083656wA0c.A0C = z;
        c1083656wA0c.A02(C57A.A09.A00(ubw, null));
        return AbstractC22353AkE.A0W(c1083656wA0c);
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2) {
        ((C185128nE) AbstractC29061Hl.A06(fbUserSession, 67152)).A04(new C209629xy(FOQ.A02, FOP.A02, null, str2, str, "external", AnonymousClass001.A0x(), 0));
    }
}
