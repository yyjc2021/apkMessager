package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5W extends C8r3 {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5W(FbUserSession fbUserSession, Context context) {
        super("HaloScreenSharingPresenter");
        C18P.A1I(fbUserSession, context);
        this.A02 = context;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66074);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 68187);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        boolean zA1Y = AbstractC22359AkK.A1Y(((C8MN) C273418w.A0D(this.A01)).A01.A01);
        if (A0V().isPresent()) {
            BW1 bw1 = new BW1();
            bw1.A00 = zA1Y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0a(bw1);
        }
    }
}
