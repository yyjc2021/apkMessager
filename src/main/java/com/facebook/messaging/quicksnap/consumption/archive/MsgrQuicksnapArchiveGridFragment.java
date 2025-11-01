package com.facebook.messaging.quicksnap.consumption.archive;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22364AkP;
import p000X.AbstractC81593qX;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.B1X;
import p000X.B1Y;
import p000X.C03R;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C22490AmU;
import p000X.C22589Ao8;
import p000X.C23082Awn;
import p000X.C23093Awz;
import p000X.C24750yX;
import p000X.C25133Br0;
import p000X.C26986Cmo;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28187DPl;
import p000X.C29672DwR;
import p000X.C29707Dx0;
import p000X.C2H6;
import p000X.C56332fO;
import p000X.C93774aF;
import p000X.CNM;
import p000X.CNa;
import p000X.CRS;
import p000X.EnumC26015CNp;
import p000X.EnumC26021CNv;
import p000X.InterfaceC165107nL;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapArchiveGridFragment extends SlidingSheetFullScreenDialogFragment {
    public LithoView A00;
    public InterfaceC165107nL A01;
    public Function1 A02;
    public Function1 A03;
    public final FbUserSession A04;
    public final C273418w A05 = AbstractC22354AkF.A0W(this);
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C0K4 A0A;
    public final C0K4 A0B;

    public MsgrQuicksnapArchiveGridFragment() {
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 15);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29672DwR.A00(C29672DwR.A00(this, 22), 23));
        this.A0A = AbstractC22352AkD.A0C(C29672DwR.A00(c0k4A00, 24), c29672DwRA00, new C22490AmU(42, c0k4A00, (Object) null), AbstractC93734aB.A1G(C23082Awn.class));
        this.A04 = C18P.A0L(this);
        this.A08 = C273318u.A00(164105);
        C08O c08oA1G = AbstractC93734aB.A1G(C23093Awz.class);
        this.A0B = AbstractC22352AkD.A0C(C29672DwR.A00(this, 20), C29672DwR.A00(this, 21), new C22490AmU(41, this, (Object) null), c08oA1G);
        this.A07 = C273318u.A00(49152);
        this.A06 = C273518x.A00(66230);
        this.A09 = C273318u.A00(82752);
    }

    public static final C03R A06(MsgrQuicksnapArchiveGridFragment msgrQuicksnapArchiveGridFragment) {
        int iA04;
        int i = AbstractC93744aC.A05(msgrQuicksnapArchiveGridFragment).getDisplayMetrics().widthPixels;
        Resources resourcesA05 = AbstractC93744aC.A05(msgrQuicksnapArchiveGridFragment);
        C24750yX.A0C(resourcesA05);
        int iA042 = AbstractC81593qX.A04(resourcesA05, 150.0f);
        Resources resourcesA052 = AbstractC93744aC.A05(msgrQuicksnapArchiveGridFragment);
        C24750yX.A0C(resourcesA052);
        int iA043 = i - (AbstractC81593qX.A04(resourcesA052, 12.0f) * 2);
        int i2 = 3;
        do {
            Resources resourcesA053 = AbstractC93744aC.A05(msgrQuicksnapArchiveGridFragment);
            C24750yX.A0C(resourcesA053);
            iA04 = (iA043 - (AbstractC81593qX.A04(resourcesA053, 12.0f) * (i2 - 1))) / i2;
            if (iA04 <= iA042) {
                break;
            }
            i2++;
        } while (i2 <= 10);
        return C18N.A17(Integer.valueOf(i2), AbstractC22352AkD.A0f(AbstractC165617oR.A07(iA04)));
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Window window;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1747044787);
        this.A00 = new LithoView(getContext(), (AttributeSet) null);
        Context contextRequireContext = requireContext();
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setOrientation(1);
        C0M4 c0m4 = this.A05.A00;
        AbstractC22364AkP.A0q(linearLayout, c0m4);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            ((C93774aF) C273418w.A0D(this.A07)).A02(window, AbstractC22354AkF.A0i(c0m4));
        }
        this.A01 = AbstractC22359AkK.A0p().A00(contextRequireContext);
        this.A03 = new C29707Dx0(1, contextRequireContext, this);
        this.A02 = new C29707Dx0(2, contextRequireContext, this);
        C0M4 c0m42 = this.A09.A00;
        C26986Cmo c26986Cmo = (C26986Cmo) c0m42.get();
        CNa cNa = CNa.QUICKSNAP_ARCHIVE;
        EnumC26021CNv enumC26021CNv = EnumC26021CNv.NA;
        EnumC26015CNp enumC26015CNp = EnumC26015CNp.QUICKSNAP_ARCHIVE;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26986Cmo.A00), "messenger_quicksnap_archive_impression_event"), 116);
        if (C0JZ.A00(c56332fO)) {
            B1Y b1y = new B1Y();
            AbstractC22352AkD.A1A(enumC26015CNp, b1y);
            B1X b1x = new B1X();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, b1x);
            AbstractC22362AkN.A1D(CNM.ONE_PX_IMPRESSION, c56332fO, b1x, b1y);
        }
        C03R c03rA06 = A06(this);
        int iA04 = AbstractC22357AkI.A04(c03rA06);
        long j = ((C2H6) c03rA06.second).A00;
        long j2 = C25133Br0.A0D;
        FbUserSession fbUserSession = this.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
        C273418w.A0G(this.A08);
        C0X0 parentFragmentManager = getParentFragmentManager();
        CRS crs = new CRS();
        crs.A00 = parentFragmentManager;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 16);
        Function1 function1 = this.A03;
        if (function1 == null) {
            str = "quicksnapArchiveUrisToSave";
        } else {
            Function1 function12 = this.A02;
            if (function12 != null) {
                C29672DwR c29672DwRA002 = C29672DwR.A00(this, 17);
                C26986Cmo c26986Cmo2 = (C26986Cmo) c0m42.get();
                C23082Awn c23082Awn = (C23082Awn) this.A0A.getValue();
                C18Q.A0W(fbUserSession, arrayListA0t, migColorSchemeA0i);
                AbstractC22357AkI.A1Q(c26986Cmo2, 12, c23082Awn);
                C25133Br0 c25133Br0 = new C25133Br0();
                c25133Br0.A03 = fbUserSession;
                c25133Br0.A08 = arrayListA0t;
                c25133Br0.A07 = migColorSchemeA0i;
                c25133Br0.A01 = j;
                c25133Br0.A00 = iA04;
                c25133Br0.A02 = c0x0A0C;
                c25133Br0.A04 = crs;
                c25133Br0.A0A = c29672DwRA00;
                c25133Br0.A0C = function1;
                c25133Br0.A0B = function12;
                c25133Br0.A09 = c29672DwRA002;
                c25133Br0.A06 = c26986Cmo2;
                c25133Br0.A05 = c23082Awn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA01 = LithoView.A01(contextRequireContext, c25133Br0);
                this.A00 = lithoViewA01;
                linearLayout.addView(lithoViewA01);
                C22589Ao8.A09(this, AbstractC22355AkG.A0D(this), 49);
                C0DX.A08(514749685, iA05);
                return linearLayout;
            }
            str = "quicksnapArchiveIdsToDelete";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-686574591);
        super.onDestroyView();
        C23093Awz c23093Awz = (C23093Awz) this.A0B.getValue();
        c23093Awz.A00.D60(C28187DPl.A00);
        this.A00 = null;
        C0DX.A08(1225021059, iA02);
    }
}
