package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.CxF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27548CxF {
    public final C273418w A01;
    public final C273418w A04;
    public final FbUserSession A06;
    public final C273418w A03 = AbstractC22354AkF.A0F();
    public final C23J A00 = AbstractC22352AkD.A0D(C31.A00);
    public final C273418w A05 = AbstractC22354AkF.A0K();
    public final C273418w A02 = AbstractC22354AkF.A0E();

    public C27548CxF(FbUserSession fbUserSession, Context context) {
        this.A06 = fbUserSession;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66213);
        this.A04 = C273318u.A01(context, 67914);
    }

    public final void A00() {
        C30 c30 = C30.A00;
        AbstractC22357AkI.A0T(this.A05).A0C("SET_OPTED_OUT", c30.A00);
        AbstractC22357AkI.A0G(this.A03).A01(this.A00, c30);
        if (AbstractC22357AkI.A0V(this.A02).A09()) {
            AbstractC22358AkJ.A0M(this.A01).A0J(C0RG.A0u);
        }
        C27991DHn.A00(C22A.A03(AbstractC22358AkJ.A0M(this.A01), CL2.A04), this, 11);
    }
}
