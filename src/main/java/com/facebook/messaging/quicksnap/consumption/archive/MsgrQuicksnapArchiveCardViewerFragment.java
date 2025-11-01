package com.facebook.messaging.quicksnap.consumption.archive;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22364AkP;
import p000X.AbstractC42831uN;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.B1X;
import p000X.B1Y;
import p000X.B1Z;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18O;
import p000X.C18P;
import p000X.C22380Akg;
import p000X.C22490AmU;
import p000X.C22550AnU;
import p000X.C22589Ao8;
import p000X.C22615AoZ;
import p000X.C23079Awk;
import p000X.C24750yX;
import p000X.C25059Bpo;
import p000X.C26986Cmo;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29672DwR;
import p000X.C29974E3p;
import p000X.C56332fO;
import p000X.C93774aF;
import p000X.CNM;
import p000X.CNa;
import p000X.EnumC26015CNp;
import p000X.EnumC26021CNv;
import p000X.FKT;
import p000X.InterfaceC165107nL;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapArchiveCardViewerFragment extends SlidingSheetFullScreenDialogFragment {
    public MsgrQuicksnapArchive A00;
    public InterfaceC165107nL A01;
    public String A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;
    public LithoView A06;
    public final C0K4 A0C;
    public final C273418w A08 = AbstractC22354AkF.A0W(this);
    public final C273418w A0B = C273318u.A00(82752);
    public final C273418w A0A = C273318u.A00(49152);
    public final C273418w A09 = C273518x.A00(66230);
    public final FbUserSession A07 = C18P.A0L(this);

    public MsgrQuicksnapArchiveCardViewerFragment() {
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 7);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29672DwR.A00(C29672DwR.A00(this, 8), 9));
        this.A0C = AbstractC22352AkD.A0C(C29672DwR.A00(c0k4A00, 10), c29672DwRA00, new C22490AmU(40, c0k4A00, (Object) null), AbstractC93734aB.A1G(C23079Awk.class));
    }

    public static final void A06(LinearLayout linearLayout, MsgrQuicksnapArchiveCardViewerFragment msgrQuicksnapArchiveCardViewerFragment, MsgrQuicksnapArchive msgrQuicksnapArchive) {
        String str;
        MsgrQuicksnapArchive msgrQuicksnapArchive2 = msgrQuicksnapArchive;
        Context contextRequireContext = msgrQuicksnapArchiveCardViewerFragment.requireContext();
        View view = msgrQuicksnapArchiveCardViewerFragment.A06;
        if (view != null) {
            linearLayout.removeView(view);
        }
        if (msgrQuicksnapArchive == null) {
            MsgrQuicksnapArchive msgrQuicksnapArchive3 = MsgrQuicksnapArchive.A09;
            msgrQuicksnapArchive2 = new MsgrQuicksnapArchive(FKT.A03, new MsgrQuicksnapMedia("", "", 0, 0), "", "", "", AnonymousClass001.A0t(), AnonymousClass001.A0t(), 0L, false);
        }
        long j = C25059Bpo.A07;
        FbUserSession fbUserSession = msgrQuicksnapArchiveCardViewerFragment.A07;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapArchiveCardViewerFragment.A08);
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(msgrQuicksnapArchiveCardViewerFragment);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(msgrQuicksnapArchiveCardViewerFragment, 103);
        Function1 function1 = msgrQuicksnapArchiveCardViewerFragment.A04;
        if (function1 == null) {
            str = "quicksnapArchiveUriToSave";
        } else {
            Function1 function12 = msgrQuicksnapArchiveCardViewerFragment.A03;
            if (function12 != null) {
                C18P.A1J(fbUserSession, migColorSchemeA0o);
                C25059Bpo c25059Bpo = new C25059Bpo();
                c25059Bpo.A01 = fbUserSession;
                c25059Bpo.A02 = msgrQuicksnapArchive2;
                c25059Bpo.A03 = migColorSchemeA0o;
                c25059Bpo.A00 = c0x0A0C;
                c25059Bpo.A04 = c22615AoZA0w;
                c25059Bpo.A06 = function1;
                c25059Bpo.A05 = function12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA01 = LithoView.A01(contextRequireContext, c25059Bpo);
                msgrQuicksnapArchiveCardViewerFragment.A06 = lithoViewA01;
                linearLayout.addView(lithoViewA01);
                return;
            }
            str = "quicksnapArchiveIdToDelete";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        MsgrQuicksnapMedia msgrQuicksnapMedia;
        String str;
        Window window;
        int iA02 = C0DX.A02(951439233);
        Context contextRequireContext = requireContext();
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setOrientation(1);
        C0M4 c0m4 = this.A08.A00;
        AbstractC22364AkP.A0q(linearLayout, c0m4);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            ((C93774aF) C273418w.A0D(this.A0A)).A02(window, AbstractC22354AkF.A0i(c0m4));
        }
        C26986Cmo c26986Cmo = (C26986Cmo) C273418w.A0D(this.A0B);
        MsgrQuicksnapArchive msgrQuicksnapArchive = this.A00;
        Long lA0c = null;
        if (msgrQuicksnapArchive != null && (msgrQuicksnapMedia = msgrQuicksnapArchive.A02) != null && (str = msgrQuicksnapMedia.A02) != null) {
            lA0c = C18O.A0c(str);
        }
        CNa cNa = CNa.QUICKSNAP_ARCHIVE;
        EnumC26021CNv enumC26021CNv = EnumC26021CNv.NA;
        EnumC26015CNp enumC26015CNp = EnumC26015CNp.QUICKSNAP;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26986Cmo.A00), "messenger_quicksnap_archive_impression_event"), 116);
        if (C0JZ.A00(c56332fO)) {
            B1Y b1y = new B1Y();
            AbstractC22352AkD.A1A(enumC26015CNp, b1y);
            if (lA0c != null) {
                B1Z b1z = new B1Z();
                b1z.A06("story_id", lA0c);
                b1y.A02(b1z, "story");
            }
            B1X b1x = new B1X();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, b1x);
            AbstractC22362AkN.A1D(CNM.ONE_PX_IMPRESSION, c56332fO, b1x, b1y);
        }
        C0K4 c0k4 = this.A0C;
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
        String str2 = this.A02;
        if (str2 == null) {
            C24750yX.A0O("quicksnapArchiveId");
            throw C0RU.createAndThrow();
        }
        AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
        C22550AnU.A0D(viewModelA0J, str2, AbstractC42831uN.A03(abstractC63382trA14, AbstractC22353AkE.A15(viewModelA0J, abstractC63382trA14, 1)), 34);
        this.A01 = AbstractC22359AkK.A0p().A00(contextRequireContext);
        this.A04 = C29974E3p.A00(this, contextRequireContext, 48);
        this.A03 = C29974E3p.A00(this, contextRequireContext, 49);
        A06(linearLayout, this, this.A00);
        C22380Akg.A09(linearLayout, this, AbstractC22355AkG.A0E(this), 47);
        ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(c0k4);
        C22589Ao8.A09(viewModelA0J2, ViewModelKt.getViewModelScope(viewModelA0J2), 48);
        C0DX.A08(-1253557203, iA02);
        return linearLayout;
    }
}
