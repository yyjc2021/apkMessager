package com.facebook.xapp.messaging.threadview.renderer.photo.components;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36438HSt;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1299469t;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1GB;
import p000X.C1g4;
import p000X.C24750yX;
import p000X.C38681IUw;
import p000X.C41681s6;
import p000X.C42314K2t;
import p000X.C42704KHy;
import p000X.C5WY;
import p000X.C5WZ;
import p000X.C7Xo;
import p000X.Hr7;
import p000X.IJJ;
import p000X.InterfaceC44356KvJ;
import p000X.InterfaceC44358KvL;
import p000X.InterfaceC90234Iy;
import p000X.KIA;
import p000X.KIB;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class FullScreenPhotoFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public C41681s6 A01;
    public ThreadKey A02;
    public C5WZ A04;
    public FullScreenPhotoParams A06;
    public Hr7 A07;
    public boolean A08;
    public InterfaceC44358KvL A05 = new KIA(this);
    public InterfaceC44356KvJ A03 = new C42704KHy();
    public final C7Xo A09 = new C7Xo();

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(1943285038);
        super.onCreate(bundle);
        this.A00 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        A0q(0, R.style.Theme.Black.NoTitleBar);
        this.A01 = AbstractC22357AkI.A0I(this);
        if (bundle != null) {
            if (bundle.getParcelable("photo_params") != null) {
                this.A06 = (FullScreenPhotoParams) bundle.getParcelable("photo_params");
            }
            if (bundle.getBoolean("screenshot_params")) {
                this.A08 = bundle.getBoolean("screenshot_params");
            }
        }
        Hr7 hr7 = (Hr7) new ViewModelProvider(this, new C42314K2t()).get(Hr7.class);
        this.A07 = hr7;
        if (bundle != null) {
            if (hr7 == null) {
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (hr7.A00 == null) {
                A0z();
            }
            C0DX.A08(1103618370, iA02);
            return;
        }
        str = "viewModel";
        if (hr7 != null) {
            hr7.A02 = this.A04;
            hr7.A00 = this.A02;
            hr7.A03 = this.A06;
            InterfaceC44356KvJ interfaceC44356KvJ = this.A03;
            C24750yX.A0G(interfaceC44356KvJ, 0);
            hr7.A01 = interfaceC44356KvJ;
            C0DX.A08(1103618370, iA02);
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        C1GB c1gbA0P;
        int iA02 = C0DX.A02(520848451);
        FullScreenPhotoParams fullScreenPhotoParams = this.A06;
        if (fullScreenPhotoParams != null) {
            C41681s6 c41681s6 = this.A01;
            LinkedHashMap linkedHashMapA10 = null;
            if (c41681s6 == null) {
                str = "componentContext";
            } else {
                C38681IUw c38681IUw = new C38681IUw();
                IJJ ijj = new IJJ(c38681IUw, c41681s6, 0, 0);
                str = "fbUserSession";
                ijj.A03 = new String[]{"actionSelectedListener", "fbUserSession", "fragment", "isAiGenerated", "photoId", "photoMimeType", "photoUri"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                ijj.A02 = bitSetA1D;
                ijj.A01 = c38681IUw;
                ijj.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    c38681IUw.A01 = fbUserSession;
                    bitSetA1D.set(1);
                    c38681IUw.A05 = new KIB(this);
                    c38681IUw.A00 = this;
                    bitSetA1D.set(2);
                    c38681IUw.A0B = fullScreenPhotoParams.A07;
                    c38681IUw.A06 = fullScreenPhotoParams.A01;
                    bitSetA1D.set(4);
                    c38681IUw.A07 = fullScreenPhotoParams.A02;
                    bitSetA1D.set(5);
                    c38681IUw.A08 = fullScreenPhotoParams.A03;
                    bitSetA1D.set(6);
                    c38681IUw.A09 = fullScreenPhotoParams.A04;
                    C5WZ c5wz = this.A04;
                    boolean z = (c5wz == null || (c5wz.B09(C1299469t.A00) == null && c5wz.B09(C5WY.A00) == null)) ? false : true;
                    C38681IUw c38681IUw2 = ijj.A01;
                    c38681IUw2.A0C = z;
                    BitSet bitSet = ijj.A02;
                    bitSet.set(3);
                    Hr7 hr7 = this.A07;
                    str = "viewModel";
                    if (hr7 != null) {
                        c38681IUw2.A03 = hr7.A01;
                        bitSet.set(0);
                        c38681IUw2.A0D = fullScreenPhotoParams.A06;
                        c38681IUw2.A0E = fullScreenPhotoParams.A05;
                        Bundle bundle2 = fullScreenPhotoParams.A00;
                        if (bundle2 != null) {
                            linkedHashMapA10 = C18N.A10();
                            Set<String> setKeySet = bundle2.keySet();
                            C24750yX.A0C(setKeySet);
                            Iterator<String> it = setKeySet.iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                Object obj = bundle2.get(strA0h);
                                if (obj != null) {
                                    linkedHashMapA10.put(strA0h, obj);
                                }
                            }
                        }
                        C38681IUw c38681IUw3 = ijj.A01;
                        c38681IUw3.A0A = linkedHashMapA10;
                        Hr7 hr72 = this.A07;
                        if (hr72 != null) {
                            c38681IUw3.A04 = hr72.A02;
                            c38681IUw3.A02 = hr72.A00;
                            AbstractC88894Cm.A05(ijj.A02, ijj.A03, 7);
                            ijj.A0D();
                            c1gbA0P = ijj.A01;
                            C24750yX.A0C(c1gbA0P);
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C18960nH.A0G("FullScreenPhotoFragment", "Fullscreen photo fragment has null params");
        c1gbA0P = AbstractC22352AkD.A0P();
        C41681s6 c41681s62 = this.A01;
        if (c41681s62 == null) {
            C24750yX.A0O("componentContext");
            throw C0RU.createAndThrow();
        }
        LithoView lithoViewA0h = AbstractC36438HSt.A0h(c1gbA0P, c41681s62);
        AbstractC22359AkK.A19(lithoViewA0h);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(requireContext());
        frameLayoutA08.addView(lithoViewA0h);
        C0DX.A08(1779519309, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1426754224);
        if (this.A08) {
            C7Xo c7Xo = this.A09;
            Dialog dialog = this.mDialog;
            c7Xo.A00.A00(dialog != null ? dialog.getWindow() : null);
        }
        super.onResume();
        C0DX.A08(-1398644137, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        FullScreenPhotoParams fullScreenPhotoParams = this.A06;
        if (fullScreenPhotoParams != null) {
            bundle.putParcelable("photo_params", fullScreenPhotoParams);
        }
        bundle.putBoolean("screenshot_params", this.A08);
    }
}
