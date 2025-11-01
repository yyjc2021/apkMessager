package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.DBh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27867DBh implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2w4 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ InterfaceC30068E7f A04;
    public final /* synthetic */ N15 A05;
    public final /* synthetic */ User A06;
    public final /* synthetic */ String A07;

    public DialogInterfaceOnClickListenerC27867DBh(C2w4 c2w4, FbUserSession fbUserSession, C273418w c273418w, InterfaceC30068E7f interfaceC30068E7f, N15 n15, User user, String str, int i) {
        this.A02 = fbUserSession;
        this.A06 = user;
        this.A00 = i;
        this.A01 = c2w4;
        this.A07 = str;
        this.A05 = n15;
        this.A04 = interfaceC30068E7f;
        this.A03 = c273418w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C27486Cvv c27486Cvv = (C27486Cvv) C273418w.A0D(this.A03);
        String str = this.A06.A17;
        C24750yX.A0C(str);
        c27486Cvv.A01(this.A01, str, this.A07, "confirmed", this.A00);
        this.A05.A00();
        InterfaceC30068E7f interfaceC30068E7f = this.A04;
        if (interfaceC30068E7f != null) {
            interfaceC30068E7f.C8P();
            EB2 eb2 = ((DNY) interfaceC30068E7f).A00.A0A;
            if (eb2 != null) {
                eb2.BnZ();
            }
        }
    }
}
