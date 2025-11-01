package com.facebook.messaging.communitymessaging.adminactions.removemessageoptions;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165597oP;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C35254Gon;
import p000X.EBN;

/* loaded from: classes6.dex */
public final class ProfileMoreActionsBottomSheet extends MigBottomSheetDialogFragment {
    public MemberActionsState A00;
    public ThreadSummary A01;
    public MigColorScheme A02;
    public User A03;
    public final EBN A04 = new C35254Gon(this, 1);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(748961228);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("user");
        if (parcelable != null) {
            this.A03 = (User) parcelable;
            Parcelable parcelable2 = bundleRequireArguments.getParcelable("thread_summary");
            if (parcelable2 != null) {
                this.A01 = (ThreadSummary) parcelable2;
                Parcelable parcelable3 = bundleRequireArguments.getParcelable(AbstractC165597oP.A00(604));
                if (parcelable3 != null) {
                    this.A00 = (MemberActionsState) parcelable3;
                    C0DX.A08(-1223198916, iA02);
                    return;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1398495097;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 314822637;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1522485321;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
