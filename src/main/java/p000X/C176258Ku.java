package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Ku */
/* loaded from: classes5.dex */
public final class C176258Ku extends C8r3 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC21970AdT A04;
    public final C0K4 A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176258Ku(FbUserSession fbUserSession, Context context) {
        super("CallBackgroundPresenter");
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = C273318u.A01(context, 68627);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A05 = C187138rF.A01(this, 44);
        this.A04 = new C91M(this, 1);
    }
}
