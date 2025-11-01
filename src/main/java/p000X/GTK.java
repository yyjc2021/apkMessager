package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GTK implements DialogInterface.OnCancelListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32692FXd A02;
    public final /* synthetic */ String A03;

    public GTK(FbUserSession fbUserSession, C32692FXd c32692FXd, String str, long j) {
        this.A02 = c32692FXd;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A00 = j;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C273418w.A0G(this.A02.A01);
        String str = this.A03;
        long j = this.A00;
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (C0JZ.A00(c56332fOA06)) {
            ECJ.A0y(c56332fOA06, "new_friend_bump_opt_out_dialog_negative_cta_clicked", str, j);
        }
    }
}
