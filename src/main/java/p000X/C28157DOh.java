package p000X;

import android.os.Bundle;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DOh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28157DOh implements HNC {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ InterfaceC30122E9i A01;
    public final /* synthetic */ String A02;

    public C28157DOh(C0X0 c0x0, InterfaceC30122E9i interfaceC30122E9i, String str) {
        this.A02 = str;
        this.A01 = interfaceC30122E9i;
        this.A00 = c0x0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNC
    public void Bwj(ImmutableList immutableList) {
        Name name;
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty() || (name = ((User) immutableList.get(0)).A0a) == null || name.displayName == null) {
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        User user = (User) AbstractC93744aC.A0g(immutableList, 0);
        String str = this.A02;
        C24750yX.A0I(user, str);
        Bundle bundleA05 = AbstractC22361AkM.A05("arg_minor_surface", null, C18N.A17("arg_loaded_user", user), C18N.A17("arg_friending_channel", str), C18N.A17("arg_major_surface", null));
        AcceptFriendRequestBottomSheetDialogFragment acceptFriendRequestBottomSheetDialogFragment = new AcceptFriendRequestBottomSheetDialogFragment();
        acceptFriendRequestBottomSheetDialogFragment.setArguments(bundleA05);
        acceptFriendRequestBottomSheetDialogFragment.A03 = this.A01;
        acceptFriendRequestBottomSheetDialogFragment.A06 = null;
        acceptFriendRequestBottomSheetDialogFragment.A04 = null;
        acceptFriendRequestBottomSheetDialogFragment.A0x(this.A00, "ContextualProfileFriendshipStatusResource");
    }
}
