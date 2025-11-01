package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26382CcY;
import p000X.AbstractC43061un;
import p000X.AbstractC62132rj;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.AnonymousClass189;
import p000X.AnonymousClass223;
import p000X.C0B1;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1DM;
import p000X.C1DO;
import p000X.C22448Alo;
import p000X.C22452Als;
import p000X.C22458Aly;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27528Cwk;
import p000X.C29677DwW;
import p000X.C469124m;
import p000X.C48c;
import p000X.C4D0;
import p000X.C5LG;
import p000X.C78603ky;
import p000X.DMR;
import p000X.EnumC22467Am7;
import p000X.EnumC25999CMt;
import p000X.InterfaceC90164Io;

/* loaded from: classes6.dex */
public final class EbTransientAutoRestoreFragment extends EncryptedBackupsBaseFragment {
    public EbTransientAutoRestoreViewModel A00;
    public C4D0 A01;

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        C22452Als c22452AlsA00 = C22452Als.A00(this, 3);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C22452Als.A00(C22452Als.A00(this, 0), 1));
        this.A00 = (EbTransientAutoRestoreViewModel) AbstractC22358AkJ.A0w(C22452Als.A00(c0k4A00, 2), c22452AlsA00, C29677DwW.A00(c0k4A00, null, 33), AbstractC93734aB.A1G(EbTransientAutoRestoreViewModel.class));
        if (A1a().getBoolean("is_from_deep_link")) {
            C469124m c469124m = ((BaseFragment) this).A03;
            if (c469124m != null) {
                c469124m.A02();
            } else {
                C24750yX.A0O("vdStatusRepo");
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC43061un.A00(getViewLifecycleOwner(), ((EncryptedBackupsBaseFragment) this).A05);
        EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = this.A00;
        if (ebTransientAutoRestoreViewModel == null) {
            str = "viewModel";
        } else {
            EnumC25999CMt enumC25999CMt = ebTransientAutoRestoreViewModel.A0E;
            EnumC25999CMt enumC25999CMt2 = EnumC25999CMt.A0L;
            if (enumC25999CMt == enumC25999CMt2) {
                C78603ky c78603ky = (C78603ky) C272118f.A01(82167);
                FbUserSession fbUserSession = ebTransientAutoRestoreViewModel.A01;
                C24750yX.A0G(fbUserSession, 0);
                C0M4 c0m4 = c78603ky.A01.A00;
                InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m4);
                C1DO c1doA03 = AbstractC62132rj.A03();
                if (C18N.A1V(c1doA03, interfaceC90164IoA01, 36315726617782330L)) {
                    AbstractC22354AkF.A1X(C273418w.A0A(c78603ky.A00), C1DM.A6N, true);
                }
                if (C18N.A1V(c1doA03, AnonymousClass223.A01(c0m4), 36315726621386834L)) {
                    AbstractC22354AkF.A1X(C273418w.A0A(c78603ky.A00), C1DM.A6M, true);
                }
                C273418w.A0G(AbstractC22357AkI.A0V(ebTransientAutoRestoreViewModel.A06).A01);
                C5LG.A00(fbUserSession);
                C27528Cwk c27528Cwk = (C27528Cwk) C273418w.A0D(ebTransientAutoRestoreViewModel.A04);
                C273418w.A0G(c27528Cwk.A02);
                if (C5LG.A00(fbUserSession) && c27528Cwk.A00() == null) {
                    C48c c48cA0A = C273418w.A0A(c27528Cwk.A01);
                    c48cA0A.CkB(C1DM.A6J, C273418w.A00(c27528Cwk.A00));
                    c48cA0A.commitImmediately();
                }
            }
            DMR dmrA0T = AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09);
            FbUserSession fbUserSession2 = ebTransientAutoRestoreViewModel.A01;
            dmrA0T.A04((EnumC25999CMt) ebTransientAutoRestoreViewModel.A0F.getValue(), EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).isFbpUx ? C0RG.A0N : EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).isHighFrictionRestore ? C0RG.A0C : C0RG.A01);
            AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A07(ebTransientAutoRestoreViewModel.A0G.getValue() == EnumC22467Am7.A02 ? C0RG.A0Y : EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).isFbpUx ? C0RG.A0N : (!EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).isHighFrictionRestore || EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).canShowSkip) ? ((EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).isHighFrictionRestore && EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).canShowSkip) || enumC25999CMt == enumC25999CMt2) ? C0RG.A01 : C0RG.A0C : C0RG.A00);
            AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A08("RESTORE_INTRODUCTION_SCREEN_IMPRESSION");
            AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A09(AbstractC22361AkM.A0s(ebTransientAutoRestoreViewModel.A0B));
            AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A03(fbUserSession2, "ANNOTATION_RESTORE_VARIANT", EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel).name());
            C4D0 c4d0 = this.A01;
            if (c4d0 != null) {
                C22448Alo.A02(this, c4d0, 11);
                if (A1n()) {
                    A1q().A03(getViewLifecycleOwner(), C22452Als.A00(this, 4));
                }
                AbstractC26382CcY.A00(this, true);
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel2 = this.A00;
                if (ebTransientAutoRestoreViewModel2 != null) {
                    AnonymousClass189 anonymousClass189A0c = AbstractC22355AkG.A0c(new C22458Aly(this, null, 5), ebTransientAutoRestoreViewModel2.A0J);
                    C4D0 c4d02 = this.A01;
                    if (c4d02 != null) {
                        C0B1.A03(c4d02, anonymousClass189A0c);
                        return;
                    }
                }
                str = "viewModel";
            }
            str = "viewBackgroundScope";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
