package com.facebook.messaging.profile.bottomsheet.dialog;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import p000X.AbstractC08260Ek;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C22583Ao2;
import p000X.C24750yX;
import p000X.C2KL;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.EnumC81693qi;
import p000X.InterfaceC30122E9i;

/* loaded from: classes6.dex */
public final class UnfriendBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public C2KN A00;
    public C2KO A01;
    public C22583Ao2 A02;
    public InterfaceC30122E9i A03;
    public User A04;
    public String A05;
    public String A06;
    public boolean A07;

    public static final void A06(EnumC81693qi enumC81693qi, UnfriendBottomSheetDialogFragment unfriendBottomSheetDialogFragment) {
        C2KO c2ko;
        C2KN c2kn;
        C22583Ao2 c22583Ao2 = unfriendBottomSheetDialogFragment.A02;
        if (c22583Ao2 == null || (c2ko = unfriendBottomSheetDialogFragment.A01) == null || (c2kn = unfriendBottomSheetDialogFragment.A00) == null) {
            return;
        }
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KS c2ks = C2KS.A06;
        boolean z = unfriendBottomSheetDialogFragment.A07;
        String str = unfriendBottomSheetDialogFragment.A05;
        if (str == null) {
            C24750yX.A0O("loadedUserId");
            throw C0RU.createAndThrow();
        }
        c22583Ao2.A03(enumC81693qi, c2kn, c2ko, c2ks, c2kl, Long.parseLong(str), z);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1474724184);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("arg_loaded_user");
        Parcelable.Creator creator = User.CREATOR;
        C24750yX.A0D(creator);
        Object objA01 = AbstractC08260Ek.A01(creator, parcelable, User.class);
        if (objA01 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-613352718, iA02);
            throw illegalStateExceptionA0O;
        }
        User user = (User) objA01;
        this.A04 = user;
        if (user != null) {
            Name name = user.A0a;
            this.A06 = String.valueOf(name != null ? name.displayName : null);
            User user2 = this.A04;
            if (user2 != null) {
                this.A05 = user2.A17;
                C0DX.A08(2048970085, iA02);
                return;
            }
        }
        C24750yX.A0O("loadedUser");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        User user = this.A04;
        if (user == null) {
            C24750yX.A0O("loadedUser");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("arg_loaded_user", new OpaqueParcelable(user));
    }
}
