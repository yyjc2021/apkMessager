package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DDI implements DialogInterface.OnDismissListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CV3 A01;
    public final /* synthetic */ C122265pH A02;
    public final /* synthetic */ String A03;

    public DDI(FbUserSession fbUserSession, CV3 cv3, C122265pH c122265pH, String str) {
        this.A01 = cv3;
        this.A00 = fbUserSession;
        this.A02 = c122265pH;
        this.A03 = str;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        CV3 cv3 = this.A01;
        C273418w.A0G(cv3.A03);
        if (C18N.A1X(C1CO.A03(), 72341349642804033L)) {
            C477828k.A00(cv3.A00, cv3.A04, this.A02.A06, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", this.A03, null);
        }
    }
}
