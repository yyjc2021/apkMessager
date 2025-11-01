package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C22438Alc;
import p000X.C22458Aly;
import p000X.C22L;
import p000X.C24750yX;
import p000X.C26831CkG;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C27371Cte;
import p000X.C27640CzA;
import p000X.C29671DwQ;
import p000X.C29966E3h;
import p000X.C42299K2e;
import p000X.C4D0;
import p000X.CK8;
import p000X.DGL;
import p000X.InterfaceC50462OTv;
import p000X.NL1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class EbSetupMoreOptionFragment extends BaseFragment implements InterfaceC50462OTv {
    public C27640CzA A00;
    public GoogleAuthController A01;
    public GoogleDriveViewData A02;
    public C27371Cte A04;
    public NL1 A05;
    public C22L A06;
    public C4D0 A07;
    public C4D0 A08;
    public boolean A09;
    public CK8 A03 = CK8.A04;
    public final C0K4 A0A = AnonymousClass016.A00(C0RG.A0C, C29671DwQ.A00(this, 35));

    public static final void A07(EbSetupMoreOptionFragment ebSetupMoreOptionFragment, boolean z) {
        C4D0 c4d0 = ebSetupMoreOptionFragment.A07;
        if (c4d0 == null) {
            C24750yX.A0O("viewBoundBackgroundScope");
            throw C0RU.createAndThrow();
        }
        C22438Alc.A00(ebSetupMoreOptionFragment, null, c4d0, 13, z);
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        GoogleDriveViewData googleDriveViewData = this.A02;
        if (googleDriveViewData == null) {
            C24750yX.A0O("googleDriveViewData");
            throw C0RU.createAndThrow();
        }
        getViewLifecycleOwner().getLifecycle().addObserver(new C42299K2e(googleDriveViewData, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0119, code lost:
    
        r0 = r8.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x011b, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x011d, code lost:
    
        p000X.DGL.A00(r8, r0.A00, p000X.C29966E3h.A00(r8, 33), 66);
        r0 = r8.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012c, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012e, code lost:
    
        p000X.DGL.A00(r8, r0.A02, p000X.C29966E3h.A00(r8, 34), 66);
        r8.A02 = new com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData(requireContext(), com.facebook.messaging.encryptedbackups.basefragment.BaseFragment.A02(r8, 147753), p000X.EnumC25963CLj.A05, p000X.C0RG.A01);
        r8.A01 = (com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController) p000X.AbstractC272018e.A05(82338);
        r8.A00 = (p000X.C27640CzA) p000X.AbstractC165617oR.A0l(r8, 82282);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0165, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0169, code lost:
    
        p000X.AbstractC22352AkD.A11();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0170, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0171, code lost:
    
        p000X.AbstractC22352AkD.A11();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0178, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        String string;
        Bundle bundle2;
        CK8 ck8;
        String string2;
        super.A1S(bundle);
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null) {
            this.A09 = bundle3.getBoolean("IS_FROM_SETTING", false);
            String string3 = bundle3.getString("PREFERRED_OPTION");
            if (string3 != null) {
                CK8[] ck8ArrValues = CK8.values();
                int length = ck8ArrValues.length;
                for (int i = 0; i < length; i++) {
                    ck8 = ck8ArrValues[i];
                    if (C24750yX.areEqual(ck8.name(), string3)) {
                        break;
                    }
                }
                bundle2 = bundle3.getBundle("com.facebook.fragment.BUNDLE_EXTRAS");
                if (bundle2 != null || (string2 = bundle2.getString("PREFERRED_OPTION")) == null) {
                    ck8 = CK8.A04;
                    this.A03 = ck8;
                } else {
                    CK8[] ck8ArrValues2 = CK8.values();
                    int length2 = ck8ArrValues2.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        ck8 = ck8ArrValues2[i2];
                        if (C24750yX.areEqual(ck8.name(), string2)) {
                            break;
                        }
                    }
                    ck8 = CK8.A04;
                    this.A03 = ck8;
                }
            } else {
                bundle2 = bundle3.getBundle("com.facebook.fragment.BUNDLE_EXTRAS");
                if (bundle2 != null) {
                    ck8 = CK8.A04;
                    this.A03 = ck8;
                }
            }
        }
        C22L c22l = (C22L) C272118f.A01(67421);
        C24750yX.A0G(c22l, 0);
        this.A06 = c22l;
        this.A05 = AbstractC22359AkK.A0b();
        Context contextA02 = AbstractC22354AkF.A02(this, 82374);
        FbUserSession fbUserSessionA1b = A1b();
        C27371Cte c27371Cte = new C27371Cte();
        c27371Cte.A01 = fbUserSessionA1b;
        c27371Cte.A03 = AbstractC22354AkF.A0E();
        c27371Cte.A08 = AbstractC22354AkF.A0K();
        c27371Cte.A04 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82186);
        c27371Cte.A06 = AbstractC22354AkF.A0F();
        c27371Cte.A07 = C273318u.A00(67914);
        c27371Cte.A05 = C273318u.A00(82263);
        c27371Cte.A00 = AbstractC22352AkD.A0A();
        c27371Cte.A02 = AbstractC22352AkD.A0D(CK8.A04);
        c27371Cte.A09 = C273318u.A00(82133);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c27371Cte;
        boolean z = this.A09;
        CK8 ck82 = this.A03;
        boolean zA1T = C18O.A1T(this.mFragmentManager.A0T());
        C24750yX.A0G(ck82, 1);
        c27371Cte.A0B = z;
        c27371Cte.A0A = zA1T;
        AbstractC22357AkI.A0G(c27371Cte.A06).A01(c27371Cte.A02, ck82);
        String str = "";
        if (bundle != null && (string = bundle.getString("SELECTED_OPTION", "")) != null) {
            str = string;
        }
        CK8[] ck8ArrValues3 = CK8.values();
        int length3 = ck8ArrValues3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                break;
            }
            CK8 ck83 = ck8ArrValues3[i3];
            if (C24750yX.areEqual(ck83.name(), str)) {
                C27371Cte c27371Cte2 = this.A04;
                if (c27371Cte2 == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                AbstractC22357AkI.A0G(c27371Cte2.A06).A01(c27371Cte2.A02, ck83);
            } else {
                i3++;
            }
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        C27371Cte c27371Cte = this.A04;
        if (c27371Cte == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22357AkI.A0T(c27371Cte.A08).A09("SETUP_ADVANCED_SETUP_CANCEL_CLICK");
        if (c27371Cte.A0A) {
            return false;
        }
        AbstractC22357AkI.A0T(c27371Cte.A08).A07("back btn pressed");
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C27371Cte c27371Cte = this.A04;
        if (c27371Cte == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        bundle.putString("SELECTED_OPTION", c27371Cte.A02.getValue().toString());
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        C27371Cte c27371Cte = this.A04;
        if (c27371Cte != null) {
            AbstractC22357AkI.A0T(c27371Cte.A08).A09("SETUP_ADVANCED_SETUP_SCREEN_IMPRESSION");
            AbstractC22357AkI.A0T(c27371Cte.A08).A0A("AdvancedFragment");
            super.onViewCreated(view, bundle);
            this.A08 = AbstractC22356AkH.A13(getViewLifecycleOwner());
            this.A07 = AbstractC22358AkJ.A11(getViewLifecycleOwner());
            GoogleAuthController googleAuthController = this.A01;
            if (googleAuthController == null) {
                str = "googleAuthController";
            } else {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
                GoogleDriveViewData googleDriveViewData = this.A02;
                str = "googleDriveViewData";
                if (googleDriveViewData != null) {
                    C26831CkG c26831CkG = (C26831CkG) googleDriveViewData.A0O.getValue();
                    C4D0 c4d0 = this.A07;
                    if (c4d0 == null) {
                        str = "viewBoundBackgroundScope";
                    } else {
                        googleAuthController.A07(fragmentActivityRequireActivity, lifecycle, c26831CkG, "AdvancedFragment", c4d0);
                        GoogleDriveViewData googleDriveViewData2 = this.A02;
                        if (googleDriveViewData2 != null) {
                            AbstractC22362AkN.A1C(this, new C22458Aly(this, null, 3), googleDriveViewData2.A0Q);
                            GoogleDriveViewData googleDriveViewData3 = this.A02;
                            if (googleDriveViewData3 != null) {
                                DGL.A00(this, googleDriveViewData3.A06, C29966E3h.A00(this, 36), 66);
                                return;
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            AbstractC22352AkD.A11();
        }
        throw C0RU.createAndThrow();
    }
}
