package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.environment.contextmenu.menuitem.forward.ForwardMenuItemExtraData;

/* loaded from: classes5.dex */
public final class AEN implements InterfaceC22005Ae2 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ C21239ADu A03;
    public final /* synthetic */ ForwardMenuItemExtraData A04;

    public AEN(Context context, FbUserSession fbUserSession, Message message, C21239ADu c21239ADu, ForwardMenuItemExtraData forwardMenuItemExtraData) {
        this.A03 = c21239ADu;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = forwardMenuItemExtraData;
        this.A02 = message;
    }

    @Override // p000X.InterfaceC22005Ae2
    public void CU8() {
        C21239ADu c21239ADu = this.A03;
        C21239ADu.A00(this.A00, this.A02, c21239ADu, this.A04);
    }
}
