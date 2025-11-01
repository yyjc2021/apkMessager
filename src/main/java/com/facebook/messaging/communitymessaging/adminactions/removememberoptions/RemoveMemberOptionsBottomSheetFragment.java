package com.facebook.messaging.communitymessaging.adminactions.removememberoptions;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C26303CbC;
import p000X.D8d;
import p000X.InterfaceC83863v3;

/* loaded from: classes6.dex */
public final class RemoveMemberOptionsBottomSheetFragment extends MigBottomSheetDialogFragment implements InterfaceC83863v3 {
    public static final C26303CbC A07 = new C26303CbC();
    public long A00;
    public long A01;
    public long A02;
    public D8d A03;
    public MigColorScheme A04;
    public User A05;
    public ParcelableSecondaryData A06;

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_remove_member";
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1350473282);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("arg_user");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-865483388, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A05 = (User) parcelable;
        this.A00 = bundleRequireArguments.getLong("arg_community_id");
        this.A01 = bundleRequireArguments.getLong("arg_group_id");
        this.A02 = bundleRequireArguments.getLong("arg_thread_id");
        this.A06 = (ParcelableSecondaryData) bundleRequireArguments.getParcelable("arg_extra_data");
        C0DX.A08(-805182381, iA02);
    }
}
