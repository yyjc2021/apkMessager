package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DBY implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1156$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DBY(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1156$t = i;
        this.A03 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.f1156$t != 0) {
            C34133G8k c34133G8k = (C34133G8k) C273418w.A0D(((C34054G2e) this.A02).A00);
            long j = this.A00;
            ThreadKey threadKey = (ThreadKey) this.A03;
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c34133G8k.A00), "mwb_forwarding_limit_reached_dialog_ok"), 169);
            if (C0JZ.A00(c56332fO)) {
                c56332fO.A0B("limit", Long.valueOf(j));
                c56332fO.A00.A69("limit_type", 4);
                c56332fO.A08(AbstractC156197Uf.A00(threadKey), "thread_type");
                c56332fO.Beo();
            }
            dialogInterface.dismiss();
            return;
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        MessengerQPMoreDetailsActivity messengerQPMoreDetailsActivity = (MessengerQPMoreDetailsActivity) this.A03;
        Context context = (Context) this.A01;
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        long j2 = this.A00;
        if (i >= 0) {
            String[] strArr = messengerQPMoreDetailsActivity.A04;
            if (i < strArr.length) {
                String str = strArr[i];
                context.getResources();
                if (C24750yX.areEqual(str, C18N.A0t(context, 2132035312))) {
                    C27801Bb c27801Bb = new C27801Bb(context, 82513);
                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                    G8N g8n = (G8N) c27801Bb.get();
                    String strValueOf = String.valueOf(j2);
                    String strA06 = AbstractC29281Ij.A06("_", "messenger_profile", str2, strValueOf);
                    C24750yX.A0C(strA06);
                    g8n.A01(context, fbUserSession, strValueOf, str2, strA06);
                } else if (C24750yX.areEqual(str, C18N.A0t(context, 2132021541))) {
                    AbstractC272018e.A05(82507);
                    FbUserSession fbUserSession2 = messengerQPMoreDetailsActivity.A02;
                    if (fbUserSession2 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    DAB.A02(fbUserSession2, C22463Am3.A00(context, messengerQPMoreDetailsActivity, 21), messengerQPMoreDetailsActivity.A00, j2);
                } else {
                    if (!C24750yX.areEqual(str, C18N.A0t(context, 2132019753))) {
                        return;
                    }
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = messengerQPMoreDetailsActivity.A01;
                    if (dialogInterfaceC37358Hog != null) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                }
                messengerQPMoreDetailsActivity.finish();
            }
        }
    }
}
