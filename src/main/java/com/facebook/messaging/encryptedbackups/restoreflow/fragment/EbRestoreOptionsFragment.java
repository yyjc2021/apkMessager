package com.facebook.messaging.encryptedbackups.restoreflow.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62132rj;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C07370Ao;
import p000X.C0Am;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22378Ake;
import p000X.C22448Alo;
import p000X.C22458Aly;
import p000X.C22571Anq;
import p000X.C23961BSy;
import p000X.C23J;
import p000X.C24750yX;
import p000X.C26854Cke;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27445CvE;
import p000X.C77473il;
import p000X.CKL;
import p000X.CW3;
import p000X.CZK;
import p000X.Cr3;
import p000X.DGL;
import p000X.DMR;
import p000X.E3Y;
import p000X.EnumC26000CMu;
import p000X.GTB;
import p000X.InterfaceC50462OTv;
import p000X.LE5;
import p000X.NL1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbRestoreOptionsFragment extends BaseFragment implements InterfaceC50462OTv {
    public DMR A00;
    public CW3 A01;
    public CZK A02;
    public GTB A03;
    public C77473il A04;
    public C26854Cke A05;
    public Cr3 A06;
    public NL1 A07;
    public final C27445CvE A08 = new C27445CvE(this);

    public static final void A07(EbRestoreOptionsFragment ebRestoreOptionsFragment, String str) {
        Intent intentA01;
        if (!ebRestoreOptionsFragment.A1n()) {
            if (ebRestoreOptionsFragment.A07 != null) {
                intentA01 = NL1.A01(str, ebRestoreOptionsFragment.A1a());
                ebRestoreOptionsFragment.A1Y(intentA01);
                return;
            }
            C24750yX.A0O("intentBuilder");
            throw C0RU.createAndThrow();
        }
        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
            ebRestoreOptionsFragment.A1i();
        }
        if (ebRestoreOptionsFragment.A07 != null) {
            intentA01 = NL1.A00(ebRestoreOptionsFragment.A1a(), ebRestoreOptionsFragment.A1b(), ebRestoreOptionsFragment, str);
            if (intentA01 == null) {
                return;
            }
            ebRestoreOptionsFragment.A1Y(intentA01);
            return;
        }
        C24750yX.A0O("intentBuilder");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        CKL ckl;
        Object next;
        super.A1S(bundle);
        Context contextA02 = AbstractC22354AkF.A02(this, 164180);
        FbUserSession fbUserSessionA1b = A1b();
        CZK czk = new CZK();
        czk.A00 = fbUserSessionA1b;
        CKL ckl2 = CKL.A09;
        czk.A01 = AbstractC22352AkD.A0D(ckl2);
        czk.A07 = C273318u.A01(contextA02, 82133);
        czk.A04 = AbstractC22354AkF.A0F();
        czk.A08 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82162);
        C273418w c273418wA0E = AbstractC22354AkF.A0E();
        czk.A03 = c273418wA0E;
        czk.A02 = C273518x.A00(67221);
        czk.A05 = C273518x.A00(82196);
        czk.A06 = C273518x.A00(82226);
        boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(c273418wA0E), 36315726626695303L);
        CKL[] cklArr = new CKL[6];
        cklArr[0] = CKL.A06;
        if (zA1V) {
            cklArr[1] = CKL.A07;
            ckl = CKL.A03;
        } else {
            cklArr[1] = CKL.A03;
            ckl = CKL.A07;
        }
        cklArr[2] = ckl;
        cklArr[3] = CKL.A04;
        cklArr[4] = CKL.A05;
        cklArr[5] = CKL.A02;
        List listA1H = AbstractC16250gj.A1H(cklArr);
        czk.A0A = listA1H;
        Set setA01 = czk.A01();
        Iterator it = listA1H.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (setA01.contains(next)) {
                    break;
                }
            }
        }
        CKL ckl3 = (CKL) next;
        czk.A09 = ckl3;
        if (ckl3 == null) {
            C18960nH.A0E("EbRestoreOptionViewData", AnonymousClass001.A0Z(ckl3, "initialSelectedOption ", AnonymousClass001.A0k()));
        }
        C23J c23j = czk.A01;
        CKL ckl4 = czk.A09;
        if (ckl4 == null) {
            ckl4 = ckl2;
        }
        c23j.setValue(ckl4);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = czk;
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 147770);
        CW3 cw3 = new CW3();
        cw3.A01 = fbUserSessionA02;
        cw3.A00 = C18N.A0D();
        cw3.A06 = AbstractC22354AkF.A0B();
        cw3.A05 = C273518x.A00(82196);
        cw3.A03 = C273318u.A00(132730);
        cw3.A04 = AbstractC22354AkF.A0O();
        cw3.A02 = AbstractC93754aD.A0Q(66203);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C23961BSy(false, 1));
        cw3.A09 = c0vwA10;
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        cw3.A08 = c07370AoA00;
        cw3.A0A = c0vwA10;
        cw3.A07 = c07370AoA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = cw3;
        this.A03 = AbstractC22359AkK.A0W();
        DMR dmr = (DMR) C272118f.A01(82196);
        C24750yX.A0G(dmr, 0);
        this.A00 = dmr;
        this.A07 = AbstractC22359AkK.A0b();
        this.A04 = AbstractC22358AkJ.A0d();
        this.A05 = (C26854Cke) C272118f.A01(82164);
        this.A06 = new Cr3(BaseFragment.A02(this, 147773));
        if (!A1e().A0E()) {
            CW3 cw32 = this.A01;
            if (cw32 == null) {
                C24750yX.A0O("passkeyRestoreViewData");
                throw C0RU.createAndThrow();
            }
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            EbPasskeyRestoreApi ebPasskeyRestoreApi = (EbPasskeyRestoreApi) C273418w.A0D(cw32.A03);
            C24750yX.A0G(cw32.A01, 0);
            fragmentActivityRequireActivity.getLifecycle().addObserver(new LE5(ebPasskeyRestoreApi, 3));
            ebPasskeyRestoreApi.A03 = new C22571Anq(fragmentActivityRequireActivity);
        }
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        CZK czk = this.A02;
        if (czk == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22356AkH.A0T(czk.A05).A08("RESTORE_OPTIONS_SCREEN_ACTION_BACK");
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putString("SELECTED_OPTION", "");
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        CZK czk = this.A02;
        String str = "viewData";
        if (czk != null) {
            AbstractC22356AkH.A0T(czk.A05).AV3("RESTORE_OPTIONS_SCREEN_IMPRESSION");
            CZK czk2 = this.A02;
            if (czk2 != null) {
                DGL.A00(getViewLifecycleOwner(), czk2.A01, E3Y.A00(this, 34), 74);
                CZK czk3 = this.A02;
                if (czk3 != null) {
                    if (czk3.A09 == null) {
                        C77473il c77473il = this.A04;
                        if (c77473il == null) {
                            str = "cooldownHelper";
                        } else {
                            c77473il.A00();
                            A07(this, EnumC26000CMu.A15.key);
                            if (!A1e().A0E()) {
                            }
                        }
                    } else {
                        if (!A1e().A0E()) {
                            return;
                        }
                        CW3 cw3 = this.A01;
                        str = "passkeyRestoreViewData";
                        if (cw3 != null) {
                            AbstractC22362AkN.A1C(this, new C22448Alo(this, null, 38), cw3.A0A);
                            CW3 cw32 = this.A01;
                            if (cw32 != null) {
                                AbstractC22362AkN.A1C(this, new C22458Aly(this, null, 34), cw32.A07);
                                CW3 cw33 = this.A01;
                                if (cw33 != null) {
                                    AbstractC22356AkH.A1X(C22378Ake.A0I(requireContext(), cw33, null, 6), AbstractC22355AkG.A0D(this), cw33.A07);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
