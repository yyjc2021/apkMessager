package p000X;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes7.dex */
public final class GTU implements DialogInterface.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C27330Cso A02;
    public final /* synthetic */ String A03;

    public GTU(FbUserSession fbUserSession, ThreadKey threadKey, C27330Cso c27330Cso, String str) {
        this.A02 = c27330Cso;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A01 = threadKey;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C24750yX.A0G(dialogInterface, 0);
        C27330Cso c27330Cso = this.A02;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        ThreadKey threadKey = this.A01;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("DeleteMessagesParams", new DeleteMessagesParams(threadKey, new SingletonImmutableSet(str), C0RG.A00));
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, null, c27330Cso.A01, "delete_messages", 1515915239);
        c1erA00.A0A = true;
        C1ER.A00(c1erA00, true);
        dialogInterface.dismiss();
    }
}
