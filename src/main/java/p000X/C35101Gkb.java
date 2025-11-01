package p000X;

import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gkb */
/* loaded from: classes7.dex */
public final class C35101Gkb implements InterfaceC21950Ad9 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C33743Fus A01;
    public final /* synthetic */ C32680FVw A02;
    public final /* synthetic */ UserKey A03;

    public C35101Gkb(C33743Fus c33743Fus, C32680FVw c32680FVw, UserKey userKey, long j) {
        this.A02 = c32680FVw;
        this.A01 = c33743Fus;
        this.A03 = userKey;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC21950Ad9
    public boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        int i = menuDialogItem.A02;
        if (i == 0) {
            C33743Fus c33743Fus = this.A01;
            UserKey userKey = this.A03;
            FriendsTabFragment friendsTabFragment = c33743Fus.A00.A00;
            EA8 ea8 = friendsTabFragment.mListener;
            if (ea8 == null) {
                return true;
            }
            ea8.CIR(ECG.A0S((C51S) friendsTabFragment.A17.get(), userKey), NavigationTrigger.A03(AbstractC93724aA.A00(84)));
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                return i == 3 || i == 4;
            }
            ((C57772iK) this.A01.A00.A00.A0A.get()).A00(this.A03);
            return true;
        }
        C33743Fus c33743Fus2 = this.A01;
        long j = this.A00;
        FriendsTabFragment friendsTabFragment2 = c33743Fus2.A00.A00;
        friendsTabFragment2.A1Y(friendsTabFragment2.A1X(), j);
        return true;
    }
}
