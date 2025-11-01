package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.CyX */
/* loaded from: classes6.dex */
public final class C27609CyX {
    public boolean A01;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A07 = AbstractC22354AkF.A0K();
    public final C273418w A06 = AbstractC22354AkF.A0M();
    public final C273418w A05 = AbstractC22354AkF.A0F();
    public final C23J A02 = AbstractC22352AkD.A0D(C38.A00);
    public String A00 = "";

    public C27609CyX(FbUserSession fbUserSession, Context context) {
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66213);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 82320);
    }

    public final void A00() {
        this.A01 = true;
        AbstractC22357AkI.A0G(this.A05).A01(this.A02, C3A.A00);
        C27991DHn.A00(AbstractC22358AkJ.A0M(this.A04).A0D(CLS.A0E), this, 15);
    }

    public final void A01(boolean z) {
        this.A01 = true;
        AbstractC22357AkI.A0G(this.A05).A01(this.A02, C3A.A00);
        AbstractC22357AkI.A0T(this.A07).A09("RECOVERY_CODE_SETUP_API_START");
        C22A.A04(AbstractC22358AkJ.A0M(this.A04), AbstractC22361AkM.A0s(this.A06)).A04(new C27978DHa(this, z));
    }
}
