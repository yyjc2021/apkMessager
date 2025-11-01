package p000X;

import android.os.Bundle;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DOk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28160DOk implements HNC {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ C2KN A01;
    public final /* synthetic */ InterfaceC30122E9i A02;
    public final /* synthetic */ DAU A03;
    public final /* synthetic */ boolean A04;

    public C28160DOk(C0X0 c0x0, C2KN c2kn, InterfaceC30122E9i interfaceC30122E9i, DAU dau, boolean z) {
        this.A01 = c2kn;
        this.A03 = dau;
        this.A04 = z;
        this.A02 = interfaceC30122E9i;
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
        Bundle bundleA00 = AbstractC071909t.A00(AbstractC93754aD.A1b("arg_loaded_user", AbstractC93744aC.A0g(immutableList, 0)));
        UnfriendBottomSheetDialogFragment unfriendBottomSheetDialogFragment = new UnfriendBottomSheetDialogFragment();
        unfriendBottomSheetDialogFragment.setArguments(bundleA00);
        C2KN c2kn = this.A01;
        C22583Ao2 c22583Ao2 = this.A03.A01;
        C24750yX.A0G(c22583Ao2, 0);
        unfriendBottomSheetDialogFragment.A02 = c22583Ao2;
        C24750yX.A0G(c2kn, 0);
        unfriendBottomSheetDialogFragment.A00 = c2kn;
        C2KO c2koA00 = C3E5.A00(c2kn);
        C24750yX.A0G(c2koA00, 0);
        unfriendBottomSheetDialogFragment.A01 = c2koA00;
        unfriendBottomSheetDialogFragment.A07 = this.A04;
        unfriendBottomSheetDialogFragment.A03 = this.A02;
        unfriendBottomSheetDialogFragment.A0x(this.A00, "ContextualProfileFriendshipStatusResource");
    }
}
