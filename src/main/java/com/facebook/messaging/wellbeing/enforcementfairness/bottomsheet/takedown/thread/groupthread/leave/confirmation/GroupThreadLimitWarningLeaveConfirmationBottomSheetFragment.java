package com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.leave.confirmation;

import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C118965iu;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30379EKm;
import p000X.C31926Evs;
import p000X.C34361GJw;
import p000X.C41681s6;
import p000X.ED7;
import p000X.EnumC134146Rn;
import p000X.FOV;
import p000X.GAJ;
import p000X.GQJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment extends MigBottomSheetDialogFragment {
    public EnumC134146Rn A00;
    public GAJ A01;
    public int A02 = -1;
    public ThreadSummary A03;
    public GroupThreadLimitWarningLeaveConfirmationModel A04;
    public GQJ A05;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C273418w c273418wA00 = C273318u.A00(100614);
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        GroupThreadLimitWarningLeaveConfirmationModel groupThreadLimitWarningLeaveConfirmationModel = this.A04;
        if (groupThreadLimitWarningLeaveConfirmationModel == null) {
            C24750yX.A0O("model");
            throw C0RU.createAndThrow();
        }
        C30379EKm c30379EKm = new C30379EKm(this, 22);
        ED7 ed7 = new ED7(36, c273418wA00, this);
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C31926Evs c31926Evs = new C31926Evs();
        c31926Evs.A00 = fbUserSession;
        c31926Evs.A02 = migColorSchemeA1U;
        c31926Evs.A01 = groupThreadLimitWarningLeaveConfirmationModel;
        c31926Evs.A03 = c30379EKm;
        c31926Evs.A04 = ed7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31926Evs;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[PHI: r0
      0x0039: PHI (r0v3 java.lang.Object) = (r0v1 java.lang.Object), (r0v32 java.lang.Object) binds: [B:10:0x002f, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Object parcelable;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Object parcelable2;
        ThreadSummary threadSummary;
        int iA02 = C0DX.A02(457588488);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            parcelable = bundleRequireArguments.getParcelable("model", GroupThreadLimitWarningLeaveConfirmationModel.class);
            if (parcelable != null) {
                this.A04 = (GroupThreadLimitWarningLeaveConfirmationModel) parcelable;
                C118965iu c118965iu = (C118965iu) AbstractC272018e.A05(131613);
                if (i2 < 33) {
                    parcelable2 = bundleRequireArguments.getParcelable("thread_summary");
                    if (parcelable2 == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = -905753137;
                    }
                    threadSummary = (ThreadSummary) parcelable2;
                    this.A03 = threadSummary;
                    if (threadSummary != null) {
                    }
                    C24750yX.A0O("threadSummary");
                    throw C0RU.createAndThrow();
                }
                parcelable2 = bundleRequireArguments.getParcelable("thread_summary", ThreadSummary.class);
                if (parcelable2 == null) {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -1212616518;
                }
                threadSummary = (ThreadSummary) parcelable2;
                this.A03 = threadSummary;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    boolean zA15 = threadKey.A15();
                    FbUserSession fbUserSession = this.fbUserSession;
                    this.A00 = zA15 ? c118965iu.A00(fbUserSession, threadKey.A01) : c118965iu.A01(fbUserSession, threadKey.A0w());
                    this.A02 = bundleRequireArguments.getInt("thread_warning_entry_point");
                    AbstractC272018e.A05(100612);
                    FbUserSession fbUserSession2 = this.fbUserSession;
                    ThreadSummary threadSummary2 = this.A03;
                    if (threadSummary2 != null) {
                        ThreadKey threadKey2 = threadSummary2.A0i;
                        int i3 = this.A02;
                        C18P.A1I(fbUserSession2, threadKey2);
                        GAJ gaj = new GAJ();
                        gaj.A01 = fbUserSession2;
                        gaj.A02 = threadKey2;
                        gaj.A00 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = gaj;
                        C34361GJw c34361GJw = (C34361GJw) C272118f.A01(100618);
                        ThreadSummary threadSummary3 = this.A03;
                        if (threadSummary3 != null) {
                            this.A05 = c34361GJw.A01(AbstractC22352AkD.A0b(threadSummary3));
                            C0DX.A08(1135032109, iA02);
                            return;
                        }
                    }
                }
                C24750yX.A0O("threadSummary");
                throw C0RU.createAndThrow();
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 552616226;
        } else {
            parcelable = bundleRequireArguments.getParcelable("model");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1170879545;
            }
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        FOV fov;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        EnumC134146Rn enumC134146Rn = this.A00;
        if (enumC134146Rn != null) {
            GAJ gaj = this.A01;
            if (gaj == null) {
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(this.fbUserSession, 0);
            if (enumC134146Rn.A00()) {
                fov = FOV.A0V;
            } else if (enumC134146Rn.A01()) {
                fov = FOV.A0a;
            }
            GAJ.A00(fov, gaj);
        }
        GQJ gqj = this.A05;
        if (gqj != null) {
            gqj.A02();
        }
    }
}
