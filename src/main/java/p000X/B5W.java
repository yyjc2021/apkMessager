package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.e2ee.EncryptedBlob;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B5W extends C62082rd implements C0LR {
    public static final C27416Cug A0C = new C27416Cug();
    public static final String __redex_internal_original_name = "SharedAlbumViewerFragment";
    public FbUserSession A00;
    public LithoView A01;
    public CVi A02;
    public HU6 A03;
    public InterfaceC875145m A04;
    public C78 A05;
    public InterfaceC165107nL A06;
    public final C273418w A09 = C273318u.A00(164117);
    public final C273418w A07 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C27791Ba.A01(this, 83137);
    public final C273418w A0B = C273318u.A02(this, 68195);
    public final C273418w A0A = C273318u.A00(49243);

    private final SharedAlbumArgs A01() {
        Bundle bundle = this.mArguments;
        if (bundle == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Parcelable parcelable = bundle.getParcelable("SharedAlbumViewerFragment.shared_album_args");
        if (parcelable != null) {
            return (SharedAlbumArgs) parcelable;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    public final void A1X(BQU bqu) {
        C24750yX.A0G(bqu, 0);
        SharedAlbumArgs sharedAlbumArgsA01 = A01();
        C78 c78 = this.A05;
        if (c78 != null) {
            c78.A0B = bqu;
            LithoView lithoView = this.A01;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                ThreadKey threadKey = sharedAlbumArgsA01.A01;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A07);
                C78 c782 = this.A05;
                if (c782 != null) {
                    boolean z = c782.A0F;
                    C273418w.A0G(this.A0B);
                    if (this.A00 != null) {
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36320811846615924L);
                        C24750yX.A0J(threadKey, migColorSchemeA0o);
                        C24698Bjz c24698Bjz = new C24698Bjz();
                        c24698Bjz.A00 = fbUserSession;
                        c24698Bjz.A01 = threadKey;
                        c24698Bjz.A04 = migColorSchemeA0o;
                        c24698Bjz.A03 = bqu;
                        c24698Bjz.A02 = c782;
                        c24698Bjz.A05 = z;
                        c24698Bjz.A06 = zA1X;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24698Bjz);
                        return;
                    }
                }
                C24750yX.A0O("viewerListener");
            }
            C24750yX.A0O("fbUserSession");
        } else {
            C24750yX.A0O("viewerListener");
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-49065803);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0718, viewGroup, false);
        this.A01 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b146f);
        C273418w.A0G(this.A09);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        SharedAlbumArgs sharedAlbumArgsA01 = A01();
        C24750yX.A0G(sharedAlbumArgsA01, 3);
        CVi cVi = new CVi();
        cVi.A03 = fbUserSession;
        cVi.A00 = contextRequireContext;
        cVi.A06 = sharedAlbumArgsA01;
        long j = sharedAlbumArgsA01.A00;
        C27367CtX c27367CtX = new C27367CtX();
        c27367CtX.A01 = contextRequireContext;
        c27367CtX.A00 = j;
        c27367CtX.A04 = AbstractC22354AkF.A0F();
        c27367CtX.A05 = AbstractC165607oQ.A0J();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c27367CtX.A03 = mutableLiveDataA0A;
        c27367CtX.A02 = mutableLiveDataA0A;
        c27367CtX.A06 = new BT0(3, null, false, 8, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        cVi.A07 = c27367CtX;
        cVi.A05 = C273318u.A01(contextRequireContext, 68195);
        cVi.A04 = C273518x.A00(284);
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(new C23961BSy(null, 1, 7, false));
        cVi.A02 = mutableLiveDataA0B;
        LiveData liveData = c27367CtX.A02;
        C22446Alm c22446Alm = new C22446Alm(cVi, 28);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C22687Apn c22687Apn = new C22687Apn(7, liveData, mutableLiveDataA0B, c22446Alm, mediatorLiveData);
        DGL.A01(liveData, mediatorLiveData, C22540AnK.A01(c22687Apn, 45), 105);
        DGL.A01(mutableLiveDataA0B, mediatorLiveData, C22540AnK.A01(c22687Apn, 46), 105);
        cVi.A01 = mediatorLiveData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = cVi;
        this.A06 = ((C51p) C273418w.A0D(this.A0A)).A01(this);
        C0DX.A08(-1868636664, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(-2138624267);
        super.onDestroyView();
        CVi cVi = this.A02;
        if (cVi == null) {
            str = "presenter";
        } else {
            C27367CtX c27367CtX = cVi.A07;
            C25751CBp c25751CBp = c27367CtX.A07;
            if (c25751CBp != null) {
                c25751CBp.DGk();
            }
            c27367CtX.A09 = false;
            c27367CtX.A08 = false;
            c27367CtX.A0A = false;
            c27367CtX.A06 = new BT0(3, null, false, 8, null);
            this.A01 = null;
            C78 c78 = this.A05;
            if (c78 == null) {
                str = "viewerListener";
            } else {
                c78.A0B = null;
                HU6 hu6 = this.A03;
                if (hu6 != null) {
                    hu6.A03();
                    C0DX.A08(769037738, iA02);
                    return;
                }
                str = "keyboardStateHelper";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        int iA02 = C0DX.A02(1670316950);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C0M4 c0m4 = this.A07.A00;
            AbstractC43401vU.A03(window, AbstractC22354AkF.A0i(c0m4).BHB());
            C43411vV.A03(window, c0m4.get() instanceof DarkColorScheme);
            C43411vV.A02(window, AbstractC22354AkF.A0i(c0m4).BHB());
        }
        C0DX.A08(697793696, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC44921yC.A00(view);
        SharedAlbumArgs sharedAlbumArgsA01 = A01();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            InterfaceC875145m interfaceC875145m = this.A04;
            if (interfaceC875145m == null) {
                str = "contentViewManager";
            } else {
                C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
                C26117CSo c26117CSo = (C26117CSo) C273418w.A0D(this.A08);
                CVi cVi = this.A02;
                if (cVi == null) {
                    str = "presenter";
                } else {
                    InterfaceC165107nL interfaceC165107nL = this.A06;
                    if (interfaceC165107nL != null) {
                        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 58);
                        C22605AoO c22605AoOA01 = C22605AoO.A01(view, 21);
                        C18O.A1O(sharedAlbumArgsA01, 3, c26117CSo);
                        C78 c78 = new C78();
                        ((AbstractC26194CXw) c78).A00 = "SharedAlbumViewerFragment.listener";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c78.A02 = fbUserSession;
                        c78.A00 = view;
                        c78.A07 = sharedAlbumArgsA01;
                        c78.A03 = interfaceC875145m;
                        c78.A01 = c0x0A09;
                        c78.A08 = c26117CSo;
                        c78.A0A = cVi;
                        c78.A0C = interfaceC165107nL;
                        c78.A0E = c22433AlXA0v;
                        c78.A0D = c22605AoOA01;
                        c78.A09 = new C27612Cya(view, sharedAlbumArgsA01);
                        c78.A04 = C273318u.A00(83174);
                        c78.A06 = C273318u.A01(AbstractC93734aB.A0B(view), 66735);
                        c78.A05 = C273518x.A00(66230);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A05 = c78;
                        LithoView lithoView = this.A01;
                        if (lithoView != null) {
                            HU6 hu6 = new HU6(lithoView.getRootView());
                            this.A03 = hu6;
                            DW7.A00(hu6, this, 8);
                        }
                        AbstractC1072652a.A01(view);
                        CVi cVi2 = this.A02;
                        String str2 = "presenter";
                        if (cVi2 != null) {
                            FbUserSession fbUserSession2 = this.A00;
                            if (fbUserSession2 == null) {
                                str2 = "fbUserSession";
                            } else {
                                C27367CtX c27367CtX = cVi2.A07;
                                if (!c27367CtX.A09) {
                                    c27367CtX.A09 = true;
                                    c27367CtX.A08 = true;
                                    BT0 bt0 = new BT0(3, null, false, 8, null);
                                    c27367CtX.A06 = bt0;
                                    C27367CtX.A00(fbUserSession2, bt0, c27367CtX);
                                }
                                CVi cVi3 = this.A02;
                                if (cVi3 != null) {
                                    DGL.A00(this, cVi3.A01, C22540AnK.A01(this, 39), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    str = "permissionManager";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
