package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVl extends C62082rd {
    public static final G6N A0O = new G6N();
    public static final String __redex_internal_original_name = "CommunityNotificationSettingsFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public ThreadKey A03;
    public String A04;
    public String A05;
    public boolean A06;
    public LiveData A07;
    public LithoView A08;
    public C33029Fih A09;
    public C32920Feq A0A;
    public C32926FfB A0B;
    public ParcelableSecondaryData A0C;
    public boolean A0D;
    public final C273418w A0E = AbstractC22354AkF.A0V(this);
    public final C273418w A0F = C273318u.A00(101068);
    public final C273418w A0H = C273318u.A00(101066);
    public final C273418w A0G = C273318u.A00(101059);
    public final C273418w A0K = C273318u.A02(this, 67054);
    public final C273418w A0I = C273318u.A02(this, 67056);
    public final C273418w A0J = C273518x.A00(81983);
    public final String A0M = "update";
    public final String A0L = "cancel";
    public C31747Erm A02 = new C31747Erm(null, false);
    public final C33726Fub A0N = new C33726Fub(this);

    public static final long A01(EVl eVl) {
        Long lA0j;
        ThreadKey threadKey = eVl.A03;
        if (threadKey == null || (lA0j = AbstractC165617oR.A0j(threadKey)) == null) {
            throw AnonymousClass001.A0O();
        }
        return lA0j.longValue();
    }

    public static final void A02(EVl eVl) {
        C32920Feq c32920Feq = eVl.A0A;
        if (c32920Feq != null) {
            long jA01 = A01(eVl);
            Context contextRequireContext = eVl.requireContext();
            Map map = c32920Feq.A04;
            Long lValueOf = Long.valueOf(jA01);
            map.remove(lValueOf);
            c32920Feq.A03.remove(lValueOf);
            c32920Feq.A00(contextRequireContext, jA01);
            LiveData liveData = eVl.A07;
            if (liveData != null) {
                liveData.removeObservers(eVl);
                C32920Feq c32920Feq2 = eVl.A0A;
                if (c32920Feq2 != null) {
                    LiveData liveDataA00 = c32920Feq2.A00(eVl.requireContext(), A01(eVl));
                    eVl.A07 = liveDataA00;
                    if (liveDataA00 != null) {
                        ECG.A1C(eVl, liveDataA00, new C29968E3j(eVl, 5), 12);
                        return;
                    }
                }
                C24750yX.A0O("settingsLiveDataFactory");
            }
            C24750yX.A0O("communityWithSettingsLiveData");
        } else {
            C24750yX.A0O("settingsLiveDataFactory");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A03(EVl eVl, C31747Erm c31747Erm, int i) {
        LithoView lithoView = eVl.A08;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            GwU gwUA00 = GwU.A00(eVl, 6);
            if (eVl.A09 == null) {
                str = "communityNotificationSettingsContentBuilder";
            } else {
                FbUserSession fbUserSession = eVl.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C24750yX.A0F(c41681s6);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(eVl.A0E);
                    C33726Fub c33726Fub = eVl.A0N;
                    C18O.A1N(migColorSchemeA0o, 3, c31747Erm);
                    ArrayList arrayListA0v = AbstractC22355AkG.A0v(c33726Fub, 6);
                    arrayListA0v.add(new IFC(2132020483, 3, 2));
                    arrayListA0v.add(new IFC(2132020480, 0, 2));
                    arrayListA0v.add(new IFC(2132020481, 1, 2));
                    arrayListA0v.add(new IFC(2132020482, 2, 2));
                    BTF btf = new BTF(i, 4, arrayListA0v);
                    C31929Evv c31929Evv = new C31929Evv();
                    c31929Evv.A00 = fbUserSession;
                    c31929Evv.A04 = migColorSchemeA0o;
                    c31929Evv.A05 = gwUA00;
                    c31929Evv.A02 = c33726Fub;
                    c31929Evv.A03 = c31747Erm;
                    c31929Evv.A01 = btf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean z = eVl.A0D;
                    LithoView lithoView2 = eVl.A08;
                    if (z) {
                        if (lithoView2 != null) {
                            lithoView2.A11(c31929Evv);
                            return;
                        }
                    } else if (lithoView2 != null) {
                        AbstractC165627oS.A1J(ComponentTree.A01(c31929Evv, c41681s6), lithoView2, false);
                        eVl.A0D = true;
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        CommunityExtraData communityExtraDataA0a;
        this.A00 = AbstractC22359AkK.A0I(this);
        if (bundle == null) {
            bundle = requireArguments();
        }
        Parcelable parcelable = bundle.getParcelable("thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = (ThreadKey) parcelable;
        ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) bundle.getParcelable("extra_data");
        this.A0C = parcelableSecondaryData;
        String str2 = null;
        if (parcelableSecondaryData != null && (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData)) != null) {
            str2 = communityExtraDataA0a.A07;
        }
        this.A05 = str2;
        this.A09 = (C33029Fih) AbstractC272018e.A05(101062);
        FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
        C273418w.A0G(this.A0F);
        this.A0B = GEa.A00(requireContext(), fbUserSessionA0I, A01(this));
        C32920Feq c32920Feq = (C32920Feq) AbstractC29061Hl.A06(fbUserSessionA0I, 101063);
        this.A0A = c32920Feq;
        if (c32920Feq == null) {
            str = "settingsLiveDataFactory";
        } else {
            LiveData liveDataA00 = c32920Feq.A00(requireContext(), A01(this));
            this.A07 = liveDataA00;
            if (liveDataA00 != null) {
                ECG.A1C(this, liveDataA00, new C29968E3j(this, 4), 12);
                return;
            }
            str = "communityWithSettingsLiveData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-904363914);
        LithoView lithoViewA0J = ECI.A0J(this);
        this.A08 = lithoViewA0J;
        C0M4 c0m4 = this.A0E.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
        C29Y c29y = C29X.A02;
        lithoViewA0J.A11(new C24981BoY(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(AbstractC22354AkF.A0i(c0m4))), enumC45781zm, migColorSchemeA0i, EnumC49622Gn.CENTER, null));
        LithoView lithoView = this.A08;
        if (lithoView != null) {
            lithoView.setOnTouchListener(ViewOnTouchListenerC34515Gan.A00);
            LithoView lithoView2 = this.A08;
            if (lithoView2 != null) {
                C0DX.A08(597078358, iA02);
                return lithoView2;
            }
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-300184064);
        super.onResume();
        A02(this);
        C0DX.A08(-753288701, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ECF.A1K(bundle, this.A03);
        bundle.putParcelable("extra_data", this.A0C);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
