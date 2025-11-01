package com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import p000X.AbstractC08260Ek;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C29263Dpo;

/* loaded from: classes6.dex */
public final class BanMemberFromChatBottomSheet extends MigBottomSheetDialogFragment {
    public ThreadKey A00;
    public ThreadSummary A01;
    public User A02;
    public final C0K4 A03 = AnonymousClass016.A01(C29263Dpo.A00);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object parcelable;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        ThreadKey threadKeyA0a;
        Object parcelable2;
        int iA02 = C0DX.A02(838997898);
        super.onCreate(bundle);
        if (bundle != null) {
            if (Build.VERSION.SDK_INT > 33) {
                parcelable2 = bundle.getParcelable("user", User.class);
                if (parcelable2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            } else {
                parcelable2 = bundle.getParcelable("user");
                if (parcelable2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            Parcelable.Creator creator = User.CREATOR;
            C24750yX.A0D(creator);
            parcelable = (Parcelable) AbstractC08260Ek.A01(creator, (Parcelable) parcelable2, User.class);
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1496503703;
            }
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        Bundle bundleRequireArguments = requireArguments();
        if (Build.VERSION.SDK_INT > 33) {
            parcelable = bundleRequireArguments.getParcelable("user", User.class);
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            parcelable = bundleRequireArguments.getParcelable("user");
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        this.A02 = (User) parcelable;
        if (bundle == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle, "threadKey")) == null) {
            Parcelable parcelable3 = requireArguments().getParcelable("threadKey");
            if (parcelable3 == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1425456557;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            threadKeyA0a = (ThreadKey) parcelable3;
        }
        this.A00 = threadKeyA0a;
        C0DX.A08(1669462018, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        User user = this.A02;
        String str = "user";
        if (user != null) {
            AbstractC22363AkO.A0x(bundle, user, "user");
            ThreadKey threadKey = this.A00;
            str = "threadKey";
            if (threadKey != null) {
                bundle.putParcelable("threadKey", threadKey);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
