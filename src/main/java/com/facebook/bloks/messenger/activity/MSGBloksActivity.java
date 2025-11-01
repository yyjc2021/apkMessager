package com.facebook.bloks.messenger.activity;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.hosting.screenqueries.MSGBloksScreenQueryBottomSheetHostFragment;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36523HXa;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC47010Mad;
import p000X.AbstractC48466N6g;
import p000X.AbstractC48468N6i;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C09Z;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.C34354GJp;
import p000X.C34810Gfh;
import p000X.C36453HTn;
import p000X.C41161r5;
import p000X.C44B;
import p000X.C48627NDb;
import p000X.C48951Ndv;
import p000X.C49946O5f;
import p000X.C4CL;
import p000X.C93774aF;
import p000X.EnumC46564MFr;
import p000X.HTZ;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC36265HLr;
import p000X.InterfaceC83863v3;
import p000X.LD7;
import p000X.LDW;
import p000X.LE7;
import p000X.LFN;
import p000X.LFR;
import p000X.LGO;
import p000X.N4H;
import p000X.N4M;
import p000X.NP3;

/* loaded from: classes9.dex */
public class MSGBloksActivity extends FbFragmentActivity implements InterfaceC83863v3, C44B, InterfaceC36265HLr, InterfaceC33671cR {
    public C41161r5 A00;

    private Fragment A1A() {
        List listA11 = AbstractC22353AkE.A11(BH4());
        if (listA11.isEmpty()) {
            return null;
        }
        return (Fragment) listA11.get(AnonymousClass001.A05(listA11));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        this.A00.A06();
        ((C34354GJp) AbstractC272018e.A05(100994)).A00(this, AbstractC36438HSt.A0Z(this));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C41161r5 c41161r5;
        Fragment fragmentA00;
        super.A31(bundle);
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        this.A00 = C41161r5.A02((ViewGroup) requireViewById(R.id.content), BH4(), new C34810Gfh(this, 0));
        if (getIntent().getBooleanExtra(C18M.A00(1231), false)) {
            overridePendingTransition(0, 0);
        }
        String strA05 = "MSGBloksScreenFragment_default_screen_id";
        if (BH4().A0a("MSGBloksScreenFragment_default_screen_id") == null) {
            Bundle bundleA0B = AbstractC22356AkH.A0B(this);
            if (bundleA0B == null) {
                throw AnonymousClass001.A0P("Bloks Activity must be initialized with a non-null extras bundle prepared by SurfaceCore.");
            }
            int i = bundleA0B.getInt("target_fragment", 0);
            if (i == 0) {
                C49946O5f c49946O5fA00 = N4M.A00(bundleA0B);
                C0OO.A00(c49946O5fA00);
                MigColorScheme migColorScheme = c49946O5fA00.A03;
                if (migColorScheme != null) {
                    Window window = getWindow();
                    if (window != null) {
                        ((C93774aF) AbstractC272018e.A05(49152)).A02(window, migColorScheme);
                    }
                } else {
                    ((C36453HTn) C1C7.A04(fbUserSessionA0Z, 115244)).A01(this);
                }
                c41161r5 = this.A00;
                N4M.A01(bundleA0B, c49946O5fA00);
                fragmentA00 = AbstractC47010Mad.A00(bundleA0B, 100, false);
                HTZ htz = c49946O5fA00.A06;
                if (htz != null) {
                    strA05 = LFN.A05(htz);
                }
            } else {
                if (i == 1) {
                    if (bundle == null) {
                        ((C36453HTn) C1C7.A04(fbUserSessionA0Z, 115244)).A01(this);
                        this.A00.DA5(AbstractC48466N6g.A00(bundleA0B, EnumC46564MFr.A02), AbstractC44810L6p.A0h(bundleA0B, "screen_id"));
                        return;
                    }
                    return;
                }
                if (i != 2) {
                    if (i == 3) {
                        if (bundle == null) {
                            C48627NDb c48627NDb = (C48627NDb) N4H.A01(bundleA0B, C48627NDb.class, "shared_element_transition");
                            if (c48627NDb != null) {
                                Window window2 = getWindow();
                                if (window2 != null) {
                                    AbstractC44811L6q.A0w(window2, 0);
                                }
                                Window window3 = getWindow();
                                if (window3 != null) {
                                    window3.setEnterTransition(c48627NDb.A00);
                                    window3.setExitTransition(c48627NDb.A01);
                                    window3.setSharedElementEnterTransition(c48627NDb.A02);
                                    window3.setSharedElementExitTransition(c48627NDb.A03);
                                    postponeEnterTransition();
                                }
                            }
                            if (!bundleA0B.getBoolean(AnonymousClass000.A00(21))) {
                                ((C36453HTn) C1C7.A04(fbUserSessionA0Z, 115244)).A01(this);
                            }
                            this.A00.DA5(AbstractC48466N6g.A00(bundleA0B, EnumC46564MFr.A03), AbstractC44810L6p.A0h(bundleA0B, "screen_id"));
                            return;
                        }
                        return;
                    }
                    if (i == 4) {
                        if (bundle == null) {
                            BH4().A1I(new C23073Awe(this, 0), false);
                            C48951Ndv c48951NdvA01 = C48951Ndv.A0B.A01(bundleA0B);
                            MSGBloksScreenQueryBottomSheetHostFragment mSGBloksScreenQueryBottomSheetHostFragment = new MSGBloksScreenQueryBottomSheetHostFragment();
                            mSGBloksScreenQueryBottomSheetHostFragment.setArguments(bundleA0B);
                            mSGBloksScreenQueryBottomSheetHostFragment.A0x(BH4(), c48951NdvA01.A07);
                            return;
                        }
                        return;
                    }
                    if (i == 5 && bundle == null) {
                        String string = bundleA0B.getString("screen_id");
                        String string2 = bundleA0B.getString("initial_keyboard_mode");
                        Integer numA00 = string2 != null ? AbstractC48468N6i.A00(string2) : C0RG.A0C;
                        C49946O5f c49946O5fA002 = N4M.A00(bundleA0B);
                        LGO lgoA02 = LGO.A02(bundleA0B);
                        if (lgoA02 == null) {
                            throw AnonymousClass001.A0P("BloksSurfaceProps must be non null to open layered design");
                        }
                        NP3.A06(AbstractC48466N6g.A00(bundleA0B, EnumC46564MFr.A02), this, lgoA02, c49946O5fA002.A04, c49946O5fA002, new LE7(null, numA00, 0), string);
                        return;
                    }
                    return;
                }
                if (bundle != null) {
                    return;
                }
                C48951Ndv c48951NdvA012 = C48951Ndv.A0B.A01(bundleA0B);
                c41161r5 = this.A00;
                fragmentA00 = new LFR();
                fragmentA00.setArguments(bundleA0B);
                strA05 = c48951NdvA012.A07;
            }
            c41161r5.DA5(fragmentA00, strA05);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        LifecycleOwner lifecycleOwnerA1A = A1A();
        return lifecycleOwnerA1A == null ? StrictModeDI.empty : lifecycleOwnerA1A instanceof InterfaceC83863v3 ? ((InterfaceC83863v3) lifecycleOwnerA1A).AYw() : XplatRemoteAsset.UNKNOWN;
    }

    @Override // p000X.C44B
    public Map Ail() {
        Map mapAil;
        HashMap mapA0w = AnonymousClass001.A0w();
        LifecycleOwner lifecycleOwnerA1A = A1A();
        if ((lifecycleOwnerA1A instanceof C4CL) && (mapAil = ((C44B) lifecycleOwnerA1A).Ail()) != null) {
            mapA0w.putAll(mapAil);
        }
        return mapA0w;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        if (getIntent().getBooleanExtra(C18M.A00(402), false)) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InputMethodManager inputMethodManager;
        AbstractC08940Hq.A00(this);
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (inputMethodManager = (InputMethodManager) getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
        if (this.A00.A07()) {
            return;
        }
        Fragment fragmentA1A = A1A();
        if (fragmentA1A instanceof C09Z) {
            ((C09Z) fragmentA1A).A0z();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Fragment fragmentA1A = A1A();
        if (fragmentA1A != null) {
            BH4().A0z(bundle, fragmentA1A, "MSGBloksScreenFragment_default_screen_id");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1222451879);
        super.onStart();
        Fragment fragmentA1A = A1A();
        if (fragmentA1A instanceof LDW) {
            Preconditions.checkNotNull(fragmentA1A);
            LD7 ld7 = ((LDW) fragmentA1A).A04;
            if (ld7 == null) {
                C24750yX.A0O("bloksHost");
                throw C0RU.createAndThrow();
            }
            C18P.A11(requireViewById(R.id.content), ((AbstractC36523HXa) ld7).A02.A01);
        }
        C0DX.A07(-76997332, iA00);
    }
}
