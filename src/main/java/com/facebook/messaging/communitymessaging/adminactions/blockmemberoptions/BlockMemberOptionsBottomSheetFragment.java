package com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC22356AkH;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C26300Cb9;
import p000X.D8d;
import p000X.InterfaceC83863v3;

/* loaded from: classes6.dex */
public final class BlockMemberOptionsBottomSheetFragment extends MigBottomSheetDialogFragment implements InterfaceC83863v3 {
    public static final C26300Cb9 A07 = new C26300Cb9();
    public long A00;
    public long A01;
    public D8d A02;
    public MigColorScheme A03;
    public User A04;
    public ParcelableSecondaryData A05;
    public Long A06;

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_block_member";
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-872256882);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("user");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1070596015, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A04 = (User) parcelable;
        this.A06 = AbstractC22356AkH.A0j(bundleRequireArguments, "communityId");
        this.A00 = bundleRequireArguments.getLong("groupId");
        this.A01 = bundleRequireArguments.getLong("threadId");
        this.A05 = (ParcelableSecondaryData) bundleRequireArguments.getParcelable("extraData");
        C0DX.A08(1440892853, iA02);
    }
}
