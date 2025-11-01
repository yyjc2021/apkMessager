package com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC08010Dg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC42831uN;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass177;
import p000X.BSW;
import p000X.C08O;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C22411AlB;
import p000X.C22433AlX;
import p000X.C22595AoE;
import p000X.C22603AoM;
import p000X.C22615AoZ;
import p000X.C22690Apq;
import p000X.C23061AwO;
import p000X.C23093Awz;
import p000X.C23110AxH;
import p000X.C24750yX;
import p000X.C24846BmN;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27950DFy;
import p000X.C28188DPm;
import p000X.C29098Dn7;
import p000X.C29672DwR;
import p000X.C57162hE;
import p000X.C90W;
import p000X.C93774aF;
import p000X.D2V;
import p000X.DD6;
import p000X.DDF;
import p000X.DFY;
import p000X.DW7;
import p000X.HU6;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapAudiencePickerFragment extends SlidingSheetFullScreenDialogFragment {
    public LithoView A00;
    public HU6 A01;
    public final C273418w A02;
    public final C273418w A03 = C273318u.A00(82757);
    public final C273418w A04;
    public final C57162hE A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final FbUserSession A0A;
    public final Function2 A0B;

    public MsgrQuicksnapAudiencePickerFragment() {
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, new C29098Dn7(this));
        this.A06 = AnonymousClass016.A00(num, C29672DwR.A00(this, 47));
        C08O c08oA1G = AbstractC93734aB.A1G(C23093Awz.class);
        this.A08 = AbstractC22352AkD.A0C(C29672DwR.A00(this, 49), new C22603AoM(this, 0), new C90W(1, null, this), c08oA1G);
        this.A04 = AbstractC22354AkF.A0V(this);
        this.A0A = C18P.A0L(this);
        C0K4 c0k4A00 = C22603AoM.A00(num, new C22603AoM(this, 1), 2);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23110AxH.class);
        this.A09 = AbstractC22352AkD.A0C(new C22603AoM(c0k4A00, 3), new C90W(3, c0k4A00, this), new C90W(2, null, c0k4A00), c08oA1G2);
        this.A05 = AbstractC22352AkD.A0Q();
        this.A0B = C22595AoE.A00(this, 24);
        this.A02 = C273318u.A00(49152);
    }

    public static final boolean A06(MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment) {
        if (((BSW) ((C23110AxH) msgrQuicksnapAudiencePickerFragment.A09.getValue()).A0I.getValue()).A01 == C0RG.A00) {
            msgrQuicksnapAudiencePickerFragment.A0z();
            return false;
        }
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(msgrQuicksnapAudiencePickerFragment.requireContext(), msgrQuicksnapAudiencePickerFragment.A04);
        c23061AwOA0U.A0M(2132027491);
        c23061AwOA0U.A05(2132027490);
        DDF.A04(c23061AwOA0U, msgrQuicksnapAudiencePickerFragment, 119, 2132027489);
        c23061AwOA0U.A0B(DD6.A00, 2132027488);
        AbstractC22355AkG.A17(c23061AwOA0U);
        return true;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment
    public boolean A1R() {
        return A06(this);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Set setA0x;
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList;
        Integer num;
        BSW bsw;
        int iA02 = C0DX.A02(-1066874735);
        super.onCreate(bundle);
        C23110AxH c23110AxH = (C23110AxH) this.A09.getValue();
        FbUserSession fbUserSession = this.A0A;
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList2 = (MsgrQuicksnapAudienceList) this.A07.getValue();
        boolean zA1Z = C18P.A1Z(this.A06);
        C24750yX.A0G(fbUserSession, 0);
        if (c23110AxH.A00 == null) {
            if (msgrQuicksnapAudienceList2 == null) {
                setA0x = C18170lm.A00;
            } else {
                List list = msgrQuicksnapAudienceList2.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((MsgrQuicksnapAudience) it.next()).A00);
                }
                setA0x = AbstractC12100Xa.A0x(arrayListA1R);
            }
            c23110AxH.A03 = setA0x;
            InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23110AxH.A0G, setA0x);
            c23110AxH.A00 = fbUserSession;
            Set set = c23110AxH.A03;
            if (set != null) {
                if (msgrQuicksnapAudienceList2 == null) {
                    msgrQuicksnapAudienceList = null;
                } else {
                    List list2 = msgrQuicksnapAudienceList2.A04;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj : list2) {
                        if (set.contains(((MsgrQuicksnapAudience) obj).A00)) {
                            arrayListA0t.add(obj);
                        } else {
                            arrayListA0t2.add(obj);
                        }
                    }
                    ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t2, arrayListA0t);
                    String str = msgrQuicksnapAudienceList2.A02;
                    String str2 = msgrQuicksnapAudienceList2.A00;
                    String str3 = msgrQuicksnapAudienceList2.A03;
                    boolean z = msgrQuicksnapAudienceList2.A05;
                    String str4 = msgrQuicksnapAudienceList2.A01;
                    C24750yX.A0G(str, 0);
                    C18Q.A0W(arrayListA0e, str2, str3);
                    msgrQuicksnapAudienceList = new MsgrQuicksnapAudienceList(str, str2, str3, str4, arrayListA0e, z);
                }
                c23110AxH.A02 = msgrQuicksnapAudienceList;
                Set set2 = c23110AxH.A03;
                if (set2 != null) {
                    if (msgrQuicksnapAudienceList2 != null) {
                        String str5 = msgrQuicksnapAudienceList2.A00;
                        String str6 = msgrQuicksnapAudienceList2.A03;
                        int size = set2.size();
                        boolean z2 = msgrQuicksnapAudienceList2.A05;
                        num = C0RG.A00;
                        bsw = new BSW(num, str5, str6, "", size, false, false, z2);
                    } else {
                        String str7 = (String) AbstractC12100Xa.A0S(D2V.A00, AbstractC08010Dg.A00);
                        num = C0RG.A00;
                        bsw = new BSW(num, str7, "", "", 0, true, false, zA1Z);
                    }
                    c23110AxH.A01 = bsw;
                    AbstractC22352AkD.A1W(c23110AxH.A0E, interfaceC09350KgA0z, bsw);
                    AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(num);
                    C22411AlB.A0G(c23110AxH, interfaceC09350KgA0z, AbstractC42831uN.A03(abstractC63382trA02, AbstractC22353AkE.A15(c23110AxH, abstractC63382trA02, 1)), 6);
                    AbstractC63382tr abstractC63382trA022 = AbstractC43031uk.A02(num);
                    C22411AlB.A0G(c23110AxH, interfaceC09350KgA0z, AbstractC42831uN.A03(abstractC63382trA022, AbstractC22353AkE.A15(c23110AxH, abstractC63382trA022, 1)), 7);
                }
            }
            C24750yX.A0O("initialSelectedUsers");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-519211675, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 153484951);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            ((C93774aF) C273418w.A0D(this.A02)).A02(window, AbstractC165627oS.A0o(this.A04));
        }
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A0A;
        C0M4 c0m4 = this.A04.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        C0K4 c0k4 = this.A09;
        C0WF c0wf = ((C23110AxH) c0k4.getValue()).A0H;
        C0WF c0wf2 = ((C23110AxH) c0k4.getValue()).A0J;
        C0WF c0wf3 = ((C23110AxH) c0k4.getValue()).A0I;
        C57162hE c57162hE = this.A05;
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c0k4.getValue(), 105);
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 48);
        Function2 function2 = this.A0B;
        C22690Apq c22690ApqA01 = C22690Apq.A01(this, 29);
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c0k4.getValue(), 50);
        C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(c0k4.getValue(), 51);
        C22433AlX c22433AlXA0v3 = AbstractC22352AkD.A0v(this, 52);
        C22433AlX c22433AlXA0v4 = AbstractC22352AkD.A0v(c0k4.getValue(), 53);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(migColorSchemeA0i, c0wf, c0wf2, c0wf3, c57162hE);
        C24750yX.A0G(function2, 9);
        C24846BmN c24846BmN = new C24846BmN();
        c24846BmN.A00 = fbUserSession;
        c24846BmN.A02 = migColorSchemeA0i;
        c24846BmN.A0B = c0wf;
        c24846BmN.A0C = c0wf2;
        c24846BmN.A0D = c0wf3;
        c24846BmN.A01 = c57162hE;
        c24846BmN.A04 = c22615AoZA0w;
        c24846BmN.A03 = c29672DwRA00;
        c24846BmN.A0A = function2;
        c24846BmN.A05 = c22690ApqA01;
        c24846BmN.A08 = c22433AlXA0v;
        c24846BmN.A06 = c22433AlXA0v2;
        c24846BmN.A07 = c22433AlXA0v3;
        c24846BmN.A09 = c22433AlXA0v4;
        LithoView lithoViewA0M = AbstractC22364AkP.A0M(contextRequireContext, this, c24846BmN);
        this.A00 = lithoViewA0M;
        lithoViewA0M.setOnTouchListener(new DFY(this, 5));
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        AbstractC22364AkP.A0q(frameLayoutA0K, c0m4);
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        frameLayoutA0K.addView(lithoView);
        C0B9.A00(frameLayoutA0K, C27950DFy.A00);
        C0DX.A08(253639798, iA05);
        return frameLayoutA0K;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1695321106);
        Bundle bundleA0G = C18N.A0G();
        C0K4 c0k4 = this.A09;
        bundleA0G.putBoolean("audience_changed_result_data", ((C23110AxH) c0k4.getValue()).A04);
        bundleA0G.putBoolean("is_audience_creation_result_data", ((C23110AxH) c0k4.getValue()).A05);
        AbstractC22354AkF.A14(bundleA0G, this, "audience_changed_request_key");
        super.onDestroy();
        C0DX.A08(1585528251, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(336122430);
        super.onDestroyView();
        C23093Awz c23093Awz = (C23093Awz) this.A08.getValue();
        c23093Awz.A00.D60(C28188DPm.A00);
        C0DX.A08(1459669268, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        HU6 hu6 = new HU6(view);
        this.A01 = hu6;
        DW7.A00(hu6, this, 7);
        C22411AlB.A0G(this, null, AbstractC22355AkG.A0D(this), 5);
    }
}
