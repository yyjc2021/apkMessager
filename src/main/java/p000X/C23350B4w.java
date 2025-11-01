package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4w */
/* loaded from: classes6.dex */
public final class C23350B4w extends C62082rd implements C4AH {
    public static final C27387Cu9 A0H = new C27387Cu9();
    public static final String __redex_internal_original_name = "ChannelImageSelectorFragment";
    public int A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public E6N A03;
    public C27109Cp0 A04;
    public String A06;
    public boolean A07;
    public FbUserSession A08;
    public String A0A;
    public final C273418w A0B;
    public final C28077DKw A0F;
    public final ImmutableList A0G;
    public ImmutableList A09 = C18N.A0c();
    public ImmutableList A05 = C18N.A0c();
    public final C273418w A0D = C273518x.A00(82551);
    public final C273418w A0C = AbstractC22354AkF.A0V(this);
    public final C273418w A0E = C273318u.A00(69522);

    public C23350B4w() {
        C273418w c273418wA00 = C273518x.A00(82529);
        this.A0B = c273418wA00;
        this.A0G = ((C27589CyA) C273418w.A0D(c273418wA00)).A01();
        this.A0F = new C28077DKw(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C23350B4w c23350B4w) {
        boolean z;
        String str;
        FbUserSession fbUserSession = c23350B4w.A08;
        if (fbUserSession != null) {
            C22602AoL c22602AoLA01 = C22602AoL.A01(c23350B4w, 37);
            LithoView lithoView = c23350B4w.A02;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23350B4w.A0C);
                C28261DSh c28261DShA00 = C28261DSh.A00(c23350B4w, 54);
                C28077DKw c28077DKw = c23350B4w.A0F;
                boolean z2 = c23350B4w.A07;
                int i = c23350B4w.A00;
                CJL cjl = (c23350B4w.A06 == null && c23350B4w.A05.isEmpty()) ? CJL.A02 : CJL.A03;
                String str2 = c23350B4w.A06;
                ImmutableList immutableList = c23350B4w.A05;
                E6N e6n = c23350B4w.A03;
                if (e6n == null) {
                    str = "defaultChannelImage";
                } else {
                    C27109Cp0 c27109Cp0 = c23350B4w.A04;
                    if (c27109Cp0 != null) {
                        ImmutableList immutableList2 = c23350B4w.A0G;
                        C209289xI c209289xI = (C209289xI) C273418w.A0D(c23350B4w.A0E);
                        if (C24750yX.areEqual(c23350B4w.A06, c23350B4w.A0A)) {
                            z = C24750yX.areEqual(c23350B4w.A09, c23350B4w.A05) ? false : true;
                        }
                        C28944DjK c28944DjK = new C28944DjK(c22602AoLA01);
                        C18P.A1I(fbUserSession, migColorSchemeA0o);
                        AbstractC93744aC.A1L(c28077DKw, 5, immutableList);
                        AbstractC22360AkL.A1R(immutableList2, c209289xI);
                        C24857BmY c24857BmY = new C24857BmY();
                        c24857BmY.A02 = fbUserSession;
                        c24857BmY.A09 = migColorSchemeA0o;
                        c24857BmY.A01 = 2132020007;
                        c24857BmY.A0A = c28261DShA00;
                        c24857BmY.A03 = c28077DKw;
                        c24857BmY.A0G = z2;
                        c24857BmY.A00 = i;
                        c24857BmY.A04 = cjl;
                        c24857BmY.A0E = str2;
                        c24857BmY.A0D = immutableList;
                        c24857BmY.A06 = e6n;
                        c24857BmY.A07 = c27109Cp0;
                        c24857BmY.A0C = immutableList2;
                        c24857BmY.A08 = c209289xI;
                        c24857BmY.A0F = z;
                        c24857BmY.A05 = c28944DjK;
                        c24857BmY.A0B = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A10(c24857BmY);
                        return;
                    }
                    str = "channelImagePresets";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        A01(this);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        int[] intArray;
        this.A08 = C18P.A0L(this);
        this.A00 = bundle != null ? bundle.getInt("selected_tab_index") : 0;
        this.A07 = bundle != null ? bundle.getBoolean("show_custom_picker") : false;
        this.A0A = requireArguments().getString("initial_emoji");
        int[] intArray2 = requireArguments().getIntArray("initial_gradient_colors");
        if (intArray2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A09 = ImmutableList.copyOf((Collection) AbstractC061004r.A0B(intArray2));
        if (bundle != null) {
            this.A06 = bundle.getString("selected_emoji");
            intArray = bundle.getIntArray("selected_gradient_colors");
        } else {
            this.A06 = requireArguments().getString("initial_emoji");
            intArray = requireArguments().getIntArray("initial_gradient_colors");
        }
        this.A05 = ImmutableList.copyOf(intArray != null ? AbstractC061004r.A0B(intArray) : ImmutableList.m410of());
        FbUserSession fbUserSession = this.A08;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        Serializable serializable = requireArguments().getSerializable("arg_creation_chat_type");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.plugins.interfaces.channelimageediting.ChannelImageProviderInterfaceSpec.CreationChatType");
        TMW tmwA00 = TMW.A00(contextRequireContext, fbUserSession, (CJM) serializable, null, false);
        E6N e6nA02 = tmwA00.A02();
        if (e6nA02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = e6nA02;
        boolean zA02 = ((C22937Au9) C273418w.A0D(this.A0D)).A02();
        C27109Cp0 c27109Cp0A03 = tmwA00.A03();
        if (zA02) {
            if (c27109Cp0A03 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            if (c27109Cp0A03 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            c27109Cp0A03 = new C27109Cp0(c27109Cp0A03.A00, ((C27589CyA) C273418w.A0D(this.A0B)).A00());
        }
        this.A04 = c27109Cp0A03;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (getChildFragmentManager().A0T() <= 0) {
            return false;
        }
        getChildFragmentManager().A0v();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-237428336);
        this.A02 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        frameLayoutA0K.addView(lithoView);
        C0DX.A08(91189692, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("selected_tab_index", this.A00);
        bundle.putBoolean("show_custom_picker", this.A07);
        bundle.putString("selected_emoji", this.A06);
        bundle.putIntArray("selected_gradient_colors", AbstractC12100Xa.A18(this.A05));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        AbstractC1072652a.A01(view);
    }
}
