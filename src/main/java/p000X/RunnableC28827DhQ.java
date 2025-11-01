package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.DhQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28827DhQ implements Runnable {
    public static final String __redex_internal_original_name = "GenericXmaYoutubePlayerThumbnailComponent$logThumbnailClickXMAEvent$1";
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C1075453g A01;
    public final /* synthetic */ C1926296l A02;

    public RunnableC28827DhQ(C41681s6 c41681s6, C1075453g c1075453g, C1926296l c1926296l) {
        this.A02 = c1926296l;
        this.A00 = c41681s6;
        this.A01 = c1075453g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5w7 c5w7 = (C5w7) C272118f.A01(66024);
        C1926296l c1926296l = this.A02;
        int i = C1926296l.A04;
        FbUserSession fbUserSession = c1926296l.A00;
        Message message = c1926296l.A02.A03;
        C24750yX.A0B(message);
        c5w7.A0K(this.A00.A0C, fbUserSession, message, EnumC125845w6.A0Z.toString());
        D31 d31 = (D31) AbstractC22352AkD.A0m(this.A01);
        if (d31 != null) {
            C273418w.A0C(d31.A00).markerEnd(385616191, AnonymousClass001.A01(d31.A01.BMe(D31.A02[1])), (short) 2);
        }
    }
}
