package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Ra */
/* loaded from: classes5.dex */
public final class C197279Ra extends C8r3 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final InterfaceC22110Afs A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197279Ra(FbUserSession fbUserSession, Context context) {
        super("ParticipantOverflowPresenter");
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = new ADL(this, 1);
        this.A02 = AbstractC165607oQ.A0M();
    }
}
