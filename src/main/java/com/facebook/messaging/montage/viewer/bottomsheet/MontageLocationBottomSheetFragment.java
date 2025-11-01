package com.facebook.messaging.montage.viewer.bottomsheet;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageStoryLocationData;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165627oS;
import p000X.AbstractC18130li;
import p000X.AbstractC22353AkE;
import p000X.AbstractC474926y;
import p000X.AnonymousClass001;
import p000X.AnonymousClass273;
import p000X.AnonymousClass277;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1GB;
import p000X.C22721AqR;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C28u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C41681s6;
import p000X.C56812gb;
import p000X.C56822gc;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.C61692qy;

/* loaded from: classes7.dex */
public final class MontageLocationBottomSheetFragment extends MigBottomSheetDialogFragment {
    public DialogInterface.OnDismissListener A00;
    public MontageActorInfo A01;
    public MontageStoryLocationData A02;
    public MigColorScheme A03;
    public UserKey A04;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C26u c26uA01;
        C24750yX.A0G(c41681s6, 0);
        this.A03 = A1U();
        MontageStoryLocationData montageStoryLocationData = this.A02;
        String str = "montageStoryLocationData";
        if (montageStoryLocationData != null) {
            String str2 = montageStoryLocationData.A04;
            String str3 = montageStoryLocationData.A05;
            String str4 = montageStoryLocationData.A00;
            if (str4 == null || AbstractC18130li.A0Q(str4)) {
                c26uA01 = null;
            } else {
                c26uA01 = C26D.A01(c41681s6, null, 0);
                MigColorScheme migColorScheme = this.A03;
                if (migColorScheme != null) {
                    C29Y c29y = C29X.A02;
                    c26uA01.A2P(new C22721AqR(C61682qx.A00(C61672qw.A00(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), C0RG.A0N, 80.0f, 0), C0RG.A0A, 0, AbstractC165627oS.A0B()), migColorScheme, 0));
                    C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str4, 0);
                    c2heA0f.A2V();
                    c2heA0f.A0s(12.0f);
                    MigColorScheme migColorScheme2 = this.A03;
                    if (migColorScheme2 != null) {
                        c2heA0f.A2p(migColorScheme2);
                        c2heA0f.A2Z();
                        c26uA01.A2O(c2heA0f);
                    }
                }
                C24750yX.A0O("colorscheme");
            }
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2h(2132027329);
            c2heA05.A2U();
            C28u c28u = C28u.CENTER;
            c2heA05.A1o(c28u);
            c2heA05.A0v(12.0f);
            MigColorScheme migColorScheme3 = this.A03;
            if (migColorScheme3 != null) {
                c2heA05.A2p(migColorScheme3);
                c2heA05.A2Y();
                c26uA012.A2O(c2heA05);
                MigColorScheme migColorScheme4 = this.A03;
                if (migColorScheme4 != null) {
                    C29Y c29y2 = C29X.A02;
                    Integer num = C0RG.A00;
                    c26uA012.A2P(new C22721AqR(C61672qw.A00(C61692qy.A01(null, num, c28u, 1), C0RG.A0N, 80.0f, 0), migColorScheme4, 0));
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2Q(c28u);
                    anonymousClass273A01.A0P();
                    FbUserSession fbUserSession = this.fbUserSession;
                    UserKey userKey = this.A04;
                    if (userKey == null) {
                        str = "userKey";
                    } else {
                        C56812gb c56812gb = new C56812gb(null, C24750yX.A07(userKey));
                        MigColorScheme migColorScheme5 = this.A03;
                        if (migColorScheme5 != null) {
                            anonymousClass273A01.A2P(new C56822gc(fbUserSession, C61692qy.A01(null, num, c28u, 1), migColorScheme5, c56812gb, Float.valueOf(56.0f), null, null, null, 1, 0, false, false));
                            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                            c26uA013.A1t(AnonymousClass277.START, 12.0f);
                            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                            MontageActorInfo montageActorInfo = this.A01;
                            if (montageActorInfo == null) {
                                str = "montageActorInfo";
                            } else {
                                c2heA052.A2q(montageActorInfo.A02);
                                c2heA052.A2U();
                                MigColorScheme migColorScheme6 = this.A03;
                                if (migColorScheme6 != null) {
                                    c2heA052.A2p(migColorScheme6);
                                    c2heA052.A2Y();
                                    c26uA013.A2O(c2heA052);
                                    C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, str2, 0);
                                    c2heA0f2.A2V();
                                    MigColorScheme migColorScheme7 = this.A03;
                                    if (migColorScheme7 != null) {
                                        c2heA0f2.A2p(migColorScheme7);
                                        c2heA0f2.A2d();
                                        c26uA013.A2O(c2heA0f2);
                                        C2HE c2heA0f3 = AbstractC22353AkE.A0f(c41681s6, str3, 0);
                                        c2heA0f3.A2V();
                                        MigColorScheme migColorScheme8 = this.A03;
                                        if (migColorScheme8 != null) {
                                            c2heA0f3.A2p(migColorScheme8);
                                            c2heA0f3.A2Z();
                                            c26uA013.A2O(c2heA0f3);
                                            anonymousClass273A01.A2O(c26uA013);
                                            c26uA012.A2O(anonymousClass273A01);
                                            c26uA012.A2O(c26uA01);
                                            return c26uA012.A00;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
            }
            C24750yX.A0O("colorscheme");
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        MontageActorInfo montageActorInfo;
        UserKey userKey;
        int iA02 = C0DX.A02(1183854160);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        MontageStoryLocationData montageStoryLocationData = bundle2 != null ? (MontageStoryLocationData) bundle2.getParcelable("montage_location_attribution") : null;
        if (montageStoryLocationData != null) {
            this.A02 = montageStoryLocationData;
            Bundle bundle3 = this.mArguments;
            if (bundle3 == null || (montageActorInfo = (MontageActorInfo) bundle3.getParcelable("montage_actor_info")) == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1371558663;
            } else {
                this.A01 = montageActorInfo;
                Bundle bundle4 = this.mArguments;
                if (bundle4 != null && (userKey = (UserKey) bundle4.getParcelable("montage_user_key")) != null) {
                    this.A04 = userKey;
                    C0DX.A08(-443399841, iA02);
                    return;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 74318668;
                }
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 7929641;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
