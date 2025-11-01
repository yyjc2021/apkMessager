package p000X;

import com.facebook.messaging.dialog.MenuDialogItem;

/* loaded from: classes5.dex */
public final class AC8 implements InterfaceC21950Ad9 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ AnonymousClass848 A01;

    public AC8(AnonymousClass848 anonymousClass848, long j) {
        this.A01 = anonymousClass848;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        C24750yX.A0G(menuDialogItem, 0);
        if (menuDialogItem.A02 != 1) {
            C18960nH.A0E("PollXmaPlanningActionsCtaHandler", "Invalid menu item id.");
            return false;
        }
        AnonymousClass848 anonymousClass848 = this.A01;
        anonymousClass848.A03.CL8(anonymousClass848.A01, anonymousClass848.A02, this.A00);
        return true;
    }
}
