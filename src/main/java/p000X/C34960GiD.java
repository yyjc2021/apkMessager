package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;

/* renamed from: X.GiD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34960GiD implements E7B {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EVt A01;
    public final /* synthetic */ ProfileFragmentParams A02;

    public C34960GiD(FbUserSession fbUserSession, EVt eVt, ProfileFragmentParams profileFragmentParams) {
        this.A01 = eVt;
        this.A00 = fbUserSession;
        this.A02 = profileFragmentParams;
    }

    @Override // p000X.E7B
    public AbstractC874845h ALj(C44101wk c44101wk) {
        Capabilities capabilitiesA01;
        String str;
        C32114EzE c32114EzE = new C32114EzE();
        c32114EzE.A03 = this.A00;
        ProfileFragmentParams profileFragmentParams = this.A02;
        User userA00 = profileFragmentParams.A00();
        c32114EzE.A0C = userA00.A17;
        EVt eVt = this.A01;
        c32114EzE.A01 = eVt.requireParentFragment().getParentFragmentManager();
        c32114EzE.A05 = eVt.A06;
        ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
        ThreadKey threadKeyA0T = (profileFragmentParamsA01 == null || (str = profileFragmentParamsA01.A05) == null) ? null : ECG.A0T(str);
        if (eVt.A01 == null || threadKeyA0T == null || eVt.A06 == null) {
            capabilitiesA01 = null;
        } else {
            C5TE c5te = (C5TE) AbstractC272018e.A05(67367);
            Context context = eVt.A01;
            FbUserSession fbUserSession = eVt.A04;
            Preconditions.checkNotNull(fbUserSession);
            capabilitiesA01 = c5te.A01(context, fbUserSession, threadKeyA0T, eVt.A06, null, null);
        }
        c32114EzE.A09 = capabilitiesA01;
        c32114EzE.A08 = userA00;
        ProfileFragmentParams profileFragmentParamsA012 = EVt.A01(eVt);
        Preconditions.checkNotNull(profileFragmentParamsA012, "profileFragmentParams should never be null");
        c32114EzE.A0B = profileFragmentParamsA012.A01().A02;
        MigColorScheme migColorSchemeA0v = profileFragmentParams.A01;
        if (migColorSchemeA0v == null) {
            migColorSchemeA0v = ECF.A0v(eVt.A0N);
        }
        c32114EzE.A07 = migColorSchemeA0v;
        c32114EzE.A06 = eVt.A08;
        c32114EzE.A00 = eVt.A02;
        ProfileFragmentParams profileFragmentParamsA013 = EVt.A01(eVt);
        Preconditions.checkNotNull(profileFragmentParamsA013, "profileFragmentParams should never be null");
        c32114EzE.A04 = profileFragmentParamsA013.A00;
        ProfileFragmentParams profileFragmentParamsA014 = EVt.A01(eVt);
        Preconditions.checkNotNull(profileFragmentParamsA014, "profileFragmentParams should never be null");
        c32114EzE.A0A = profileFragmentParamsA014.A03;
        c32114EzE.A02 = eVt.getViewLifecycleOwner();
        return c32114EzE;
    }
}
