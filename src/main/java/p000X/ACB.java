package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class ACB implements InterfaceC21950Ad9 {

    /* renamed from: $t */
    public final int f769$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ACB(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f769$t = i;
        this.A00 = obj5;
        this.A01 = obj3;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A04 = obj;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        if (this.f769$t == 0) {
            C120385ls c120385ls = (C120385ls) this.A00;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            InboxAdsData inboxAdsData = (InboxAdsData) this.A02;
            C0X0 c0x0 = (C0X0) this.A03;
            return C120385ls.A01((Context) this.A04, c0x0, fbUserSession, inboxAdsData, c120385ls, EnumC113335Tj.A0l, menuDialogItem.A02);
        }
        C24750yX.A0G(menuDialogItem, 0);
        int i = menuDialogItem.A02;
        if (i != 0) {
            if (i == 1) {
                AbstractC27820D5w.A01((Context) this.A00, ((C201219gh) this.A04).A01, (User) this.A02, AbstractC76793hO.A00(182));
            }
            return true;
        }
        ((C201219gh) this.A04).A00((C0X0) this.A01, (ThreadKey) this.A03, null);
        return true;
    }
}
