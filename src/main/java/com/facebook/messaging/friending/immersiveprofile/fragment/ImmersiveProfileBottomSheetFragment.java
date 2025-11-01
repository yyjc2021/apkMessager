package com.facebook.messaging.friending.immersiveprofile.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C5S9;
import p000X.EnumC131656Hr;

/* loaded from: classes6.dex */
public final class ImmersiveProfileBottomSheetFragment extends MigBottomSheetDialogFragment {
    public EnumC131656Hr A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public User A03;
    public final ExecutorService A09 = (ExecutorService) C272118f.A01(16421);
    public final UserFlowLogger A08 = (UserFlowLogger) C272118f.A01(65687);
    public final C273418w A07 = C273318u.A00(68278);
    public final C273418w A05 = C273318u.A00(82505);
    public final C273418w A04 = C273518x.A00(66944);
    public final C273418w A06 = C273518x.A00(82539);

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A14() {
        super.A14();
        ((C5S9) C273418w.A0D(this.A06)).A00(this.fbUserSession);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        EnumC131656Hr enumC131656HrValueOf;
        int iA02 = C0DX.A02(143502647);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A02 = AbstractC22361AkM.A0V(this);
        Parcelable parcelable = bundleRequireArguments.getParcelable("user_object");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-494260165, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A03 = (User) parcelable;
        ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundleRequireArguments);
        if (threadKeyA0T == null) {
            User user = this.A03;
            if (user == null) {
                C24750yX.A0O("user");
                throw C0RU.createAndThrow();
            }
            threadKeyA0T = ThreadKey.A0N(AbstractC22358AkJ.A0B(user), AbstractC76803hP.A01(this.fbUserSession));
        }
        this.A01 = threadKeyA0T;
        String string = bundleRequireArguments.getString("entry_point");
        if (string == null || (enumC131656HrValueOf = EnumC131656Hr.valueOf(string)) == null) {
            enumC131656HrValueOf = EnumC131656Hr.A0v;
        }
        this.A00 = enumC131656HrValueOf;
        C0DX.A08(1998139355, iA02);
    }
}
