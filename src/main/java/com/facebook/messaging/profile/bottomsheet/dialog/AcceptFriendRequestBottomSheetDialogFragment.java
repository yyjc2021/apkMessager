package com.facebook.messaging.profile.bottomsheet.dialog;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.io.Serializable;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C22583Ao2;
import p000X.C24750yX;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C34218GDb;
import p000X.InterfaceC30122E9i;
import p000X.InterfaceC30148EAi;

/* loaded from: classes6.dex */
public final class AcceptFriendRequestBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public C2KN A00;
    public C2KO A01;
    public C22583Ao2 A02;
    public InterfaceC30122E9i A03;
    public InterfaceC30148EAi A04;
    public User A05;
    public C34218GDb A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1453345888);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("arg_loaded_user");
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.user.model.User");
        this.A05 = (User) parcelable;
        String string = requireArguments().getString("arg_friending_channel");
        if (string == null) {
            string = "";
        }
        this.A07 = string;
        Serializable serializable = requireArguments().getSerializable("arg_major_surface");
        this.A00 = serializable instanceof C2KN ? (C2KN) serializable : null;
        Serializable serializable2 = requireArguments().getSerializable("arg_minor_surface");
        this.A01 = serializable2 instanceof C2KO ? (C2KO) serializable2 : null;
        User user = this.A05;
        if (user == null) {
            C24750yX.A0O("loadedUser");
            throw C0RU.createAndThrow();
        }
        Name name = user.A0a;
        this.A08 = String.valueOf(name != null ? name.displayName : null);
        C0DX.A08(870864429, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        User user = this.A05;
        if (user == null) {
            C24750yX.A0O("loadedUser");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("arg_loaded_user", user);
    }
}
