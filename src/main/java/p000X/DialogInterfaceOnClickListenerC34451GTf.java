package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GTf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34451GTf implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C34054G2e A04;
    public final /* synthetic */ String A05;

    public DialogInterfaceOnClickListenerC34451GTf(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34054G2e c34054G2e, String str, long j) {
        this.A04 = c34054G2e;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A03 = threadKey;
        this.A01 = context;
        this.A05 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C34054G2e c34054G2e = this.A04;
        C34133G8k c34133G8k = (C34133G8k) C273418w.A0D(c34054G2e.A00);
        FbUserSession fbUserSession = this.A02;
        long j = this.A00;
        ThreadKey threadKey = this.A03;
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c34133G8k.A00), "mwb_forwarding_limit_reached_dialog_learn_more"), 168);
        if (C0JZ.A00(c56332fOA0I)) {
            ECL.A0H(c56332fOA0I, threadKey, j);
        }
        AbstractC42681u7.A02(null, null, new C29026Dlo(c34054G2e, fbUserSession, this.A01, this.A05, null, 14), AbstractC93754aD.A10(), 3);
        dialogInterface.dismiss();
    }
}
