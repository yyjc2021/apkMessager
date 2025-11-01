package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.DBf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27865DBf implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2w4 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ InterfaceC30068E7f A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ String A06;

    public DialogInterfaceOnClickListenerC27865DBf(C2w4 c2w4, FbUserSession fbUserSession, C273418w c273418w, InterfaceC30068E7f interfaceC30068E7f, User user, String str, int i) {
        this.A02 = fbUserSession;
        this.A05 = user;
        this.A00 = i;
        this.A01 = c2w4;
        this.A06 = str;
        this.A04 = interfaceC30068E7f;
        this.A03 = c273418w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        EB2 eb2;
        C27486Cvv c27486Cvv = (C27486Cvv) C273418w.A0D(this.A03);
        String str = this.A05.A17;
        C24750yX.A0C(str);
        c27486Cvv.A01(this.A01, str, this.A06, "cancel", this.A00);
        InterfaceC30068E7f interfaceC30068E7f = this.A04;
        if (interfaceC30068E7f == null || (eb2 = ((DNY) interfaceC30068E7f).A00.A0A) == null) {
            return;
        }
        eb2.BnZ();
    }
}
