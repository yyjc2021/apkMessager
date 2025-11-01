package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4M extends C62082rd {
    public static final String __redex_internal_original_name = "CategoryOrganizationFragment";
    public InterfaceC875145m A00;
    public ThreadKey A02;
    public ParcelableSecondaryData A03;
    public String A04;
    public FbUserSession A05;
    public LithoView A06;
    public BTS A01 = new BTS();
    public final C273418w A09 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C273518x.A00(82456);
    public final C273418w A07 = C273318u.A00(147694);
    public final Observer A0A = new DGJ(this, 2);
    public final C26788CjZ A0B = new C26788CjZ(this);

    public static final void A01(B4M b4m) {
        LithoView lithoView = b4m.A06;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
            C25345Bv7 c25345Bv7 = new C25345Bv7();
            BXD bxd = new BXD(c25345Bv7, c41681s6A0O, 0, 0);
            bxd.A03 = new String[]{"callerContext", "categoryOrganizationUiModel", "colorScheme", "fbUserSession", "fragmentManager", "listener", "titleRes", "upListener"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(8);
            bxd.A02 = bitSetA1D;
            bxd.A01 = c25345Bv7;
            bxd.A00 = c41681s6A0O;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = b4m.A05;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                c25345Bv7.A02 = fbUserSession;
                bitSetA1D.set(3);
                C0M4 c0m4 = b4m.A09.A00;
                bxd.A01.A06 = AbstractC22354AkF.A0i(c0m4);
                bxd.A02.set(2);
                AbstractC22353AkE.A1G(bxd, AbstractC22354AkF.A0i(c0m4));
                bxd.A2E(true);
                C25345Bv7 c25345Bv72 = bxd.A01;
                c25345Bv72.A00 = 2132019924;
                BitSet bitSet = bxd.A02;
                bitSet.set(6);
                c25345Bv72.A07 = C28261DSh.A00(b4m, 55);
                bitSet.set(7);
                c25345Bv72.A05 = b4m.A0B;
                bitSet.set(5);
                c25345Bv72.A03 = CallerContext.A0B(__redex_internal_original_name);
                bitSet.set(0);
                C0X0 childFragmentManager = b4m.getChildFragmentManager();
                C25345Bv7 c25345Bv73 = bxd.A01;
                c25345Bv73.A01 = childFragmentManager;
                BitSet bitSet2 = bxd.A02;
                bitSet2.set(4);
                c25345Bv73.A04 = b4m.A01;
                bitSet2.set(1);
                AbstractC88894Cm.A05(bitSet2, bxd.A03, 8);
                bxd.A0D();
                C25345Bv7 c25345Bv74 = bxd.A01;
                C24750yX.A0C(c25345Bv74);
                LithoView lithoView2 = b4m.A06;
                if (lithoView2 != null) {
                    lithoView2.A10(c25345Bv74);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        A01(this);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = C18P.A0L(this);
        if (bundle == null) {
            bundle = requireArguments();
        }
        Parcelable parcelable = bundle.getParcelable("thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (ThreadKey) parcelable;
        this.A03 = (ParcelableSecondaryData) bundle.getParcelable("extra_data");
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        if (!threadKey.A1K()) {
            throw C18N.A0k();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(707753984);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A06 = lithoViewA0Q;
        C0DX.A08(147402215, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("thread_key", threadKey);
        bundle.putParcelable("extra_data", this.A03);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CommunityExtraData communityExtraData;
        String str;
        String str2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        ParcelableSecondaryData parcelableSecondaryData = this.A03;
        if (parcelableSecondaryData == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null || (str = communityExtraData.A07) == null) {
            throw AnonymousClass001.A0P(C18M.A00(27));
        }
        this.A04 = str;
        C273418w.A0G(this.A08);
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            str2 = "threadKey";
        } else {
            String str3 = this.A04;
            if (str3 == null) {
                str2 = "groupId";
            } else {
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    Transformations.map(C34240GEj.A00(fbUserSession, null, threadKey, str3, false, true), C29961E3c.A00(this, 43)).observe(this, this.A0A);
                    A01(this);
                    return;
                }
                str2 = "fbUserSession";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
