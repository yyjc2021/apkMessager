package com.facebook.messaging.profile.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC474926y;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GB;
import p000X.C23200Ays;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C2SV;
import p000X.C2SW;
import p000X.C2SY;
import p000X.C2Sd;
import p000X.C32104Ez2;
import p000X.C34218GDb;
import p000X.C34550GbN;
import p000X.C35254Gon;
import p000X.C41681s6;
import p000X.C44241wy;
import p000X.C51982Sb;
import p000X.C62112rg;
import p000X.EBN;
import p000X.ECF;
import p000X.EnumC28011By;
import p000X.EnumC44251wz;
import p000X.GFS;
import p000X.HTD;
import p000X.InterfaceC30148EAi;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ProfileBottomSheetFragment extends MigBottomSheetDialogFragment implements InterfaceC30148EAi {
    public InterfaceC875145m A00;
    public ThreadSummary A01;
    public ProfileBottomSheetFragmentParams A02;
    public MigColorScheme A03;
    public boolean A04;
    public Bundle A05;
    public final C273418w A06 = C27791Ba.A01(this, 100128);
    public final C273418w A09 = C27791Ba.A01(this, 68269);
    public final C273418w A08 = C27791Ba.A01(this, 100125);
    public final C273418w A07 = AbstractC22354AkF.A0A();
    public final EBN A0A = new C35254Gon(this, 3);

    /* JADX WARN: Removed duplicated region for block: B:51:0x0199  */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        User userA00;
        EnumC28011By enumC28011By;
        ParcelableSecondaryData parcelableSecondaryData;
        String str;
        MigColorScheme migColorScheme;
        ThreadKey threadKey;
        C24750yX.A0G(c41681s6, 0);
        if (!this.A04) {
            return AbstractC474926y.A00(c41681s6).A00;
        }
        Bundle bundleRequireArguments = requireArguments();
        if (this.A02 == null) {
            Parcelable parcelable = bundleRequireArguments.getParcelable("profile_fragment_params");
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A02 = (ProfileBottomSheetFragmentParams) parcelable;
        }
        if (this.A01 == null) {
            this.A01 = ECF.A0o(bundleRequireArguments, "profile_ts_data_model_params");
        }
        if (this.A05 == null) {
            this.A05 = C18N.A0G();
        }
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = this.A02;
        if (profileBottomSheetFragmentParams == null || (userA00 = profileBottomSheetFragmentParams.A00()) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadSummary threadSummary = this.A01;
        Long lA12 = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165607oQ.A12(threadKey);
        long jA00 = GFS.A00(profileBottomSheetFragmentParams.A01, threadSummary, profileBottomSheetFragmentParams.A04);
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = this.A02;
        if (profileBottomSheetFragmentParams2 != null) {
            enumC28011By = profileBottomSheetFragmentParams2.A01;
            parcelableSecondaryData = profileBottomSheetFragmentParams2.A04;
        } else {
            enumC28011By = null;
            parcelableSecondaryData = null;
        }
        Long lA01 = GFS.A01(enumC28011By, this.A01, parcelableSecondaryData);
        C0M4 c0m4 = this.A06.A00;
        C34218GDb c34218GDb = (C34218GDb) c0m4.get();
        String str2 = userA00.A17;
        ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams3 = this.A02;
        c34218GDb.A03(lA12, Long.valueOf(jA00), lA01, str2, profileBottomSheetFragmentParams3 != null ? profileBottomSheetFragmentParams3.A05 : null);
        C34218GDb c34218GDb2 = (C34218GDb) c0m4.get();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(this.fbUserSession, 0), C18M.A00(1872));
        String str3 = c34218GDb2.A03;
        if (str3 == null || c34218GDb2.A04 == null || !c62112rgA0A.isSampled()) {
            this.A03 = AbstractC22361AkM.A0V(this);
            C2SW c2sw = new C2SW();
            c2sw.A01 = 1;
            c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
            C51982Sb c51982SbACS = c2sw.ACS();
            requireActivity().BH4().A1M(new C34550GbN(this, 4), getViewLifecycleOwner(), "request_key_cancel_friend_request_click");
            requireActivity().BH4().A1M(new C34550GbN(this, 3), getViewLifecycleOwner(), AbstractC22351AkC.A00(710));
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            AbstractC22352AkD.A1I(c41681s6);
            C32104Ez2 c32104Ez2 = new C32104Ez2();
            str = "colorScheme";
            c32104Ez2.A03 = this.fbUserSession;
            c32104Ez2.A0C = str2;
            c32104Ez2.A01 = getParentFragmentManager();
            c32104Ez2.A04 = this.A00;
            c32104Ez2.A06 = this.A01;
            c32104Ez2.A0A = userA00;
            migColorScheme = this.A03;
            if (migColorScheme != null) {
                c32104Ez2.A09 = migColorScheme;
                c32104Ez2.A08 = this.A0A;
                c32104Ez2.A00 = this.A05;
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams4 = this.A02;
                c32104Ez2.A05 = profileBottomSheetFragmentParams4 != null ? profileBottomSheetFragmentParams4.A01 : null;
                c32104Ez2.A0B = profileBottomSheetFragmentParams4 != null ? profileBottomSheetFragmentParams4.A04 : null;
                c32104Ez2.A02 = this;
                c32104Ez2.A07 = this;
                c2SdA05.A2W(c32104Ez2);
                c2SdA05.A19((int) Math.floor(((HTD) C272118f.A01(67301)).A05() * 0.95d));
                c2SdA05.A0M();
                c2SdA05.A0p(C0CS.A01(requireContext(), ((HTD) C272118f.A01(67301)).A07()));
                c2SdA05.A2Y(c51982SbACS);
                c2SdA05.A1C((int) Math.floor(((HTD) C272118f.A01(67301)).A05() * 0.95d));
                C23200Ays c23200Ays = new C23200Ays();
                c23200Ays.A00 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2SdA05.A2R(c23200Ays);
                return c2SdA05.A2N();
            }
        } else {
            C62112rg.A07(c62112rgA0A, "entry_point", C34218GDb.A00(str3));
            String str4 = c34218GDb2.A05;
            if (str4 == null) {
                str = "sessionId";
            } else {
                AbstractC93734aB.A1L(c62112rgA0A, str4);
                String str5 = c34218GDb2.A04;
                if (str5 != null) {
                    c62112rgA0A.A6X("target_profile_id", C18O.A0c(str5));
                    c62112rgA0A.A6X("thread_id", Long.valueOf(AbstractC93754aD.A0A(c34218GDb2.A02)));
                    c62112rgA0A.A6X("community_id", Long.valueOf(AbstractC93754aD.A0A(c34218GDb2.A00)));
                    Long l = c34218GDb2.A01;
                    c62112rgA0A.A6X("group_id", Long.valueOf(l != null ? l.longValue() : 0L));
                    c62112rgA0A.Beo();
                }
                this.A03 = AbstractC22361AkM.A0V(this);
                C2SW c2sw2 = new C2SW();
                c2sw2.A01 = 1;
                c2sw2.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
                C51982Sb c51982SbACS2 = c2sw2.ACS();
                requireActivity().BH4().A1M(new C34550GbN(this, 4), getViewLifecycleOwner(), "request_key_cancel_friend_request_click");
                requireActivity().BH4().A1M(new C34550GbN(this, 3), getViewLifecycleOwner(), AbstractC22351AkC.A00(710));
                C2Sd c2SdA052 = C2SV.A05(c41681s6);
                AbstractC22352AkD.A1I(c41681s6);
                C32104Ez2 c32104Ez22 = new C32104Ez2();
                str = "colorScheme";
                c32104Ez22.A03 = this.fbUserSession;
                c32104Ez22.A0C = str2;
                c32104Ez22.A01 = getParentFragmentManager();
                c32104Ez22.A04 = this.A00;
                c32104Ez22.A06 = this.A01;
                c32104Ez22.A0A = userA00;
                migColorScheme = this.A03;
                if (migColorScheme != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30148EAi
    public void BnG() {
        Dialog dialog;
        Window window;
        View decorView;
        Context context = getContext();
        if (context == null || (dialog = this.mDialog) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || decorView.getParent() == null) {
            return;
        }
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A0g(context).A03(decorView, migColorScheme, AbstractC22354AkF.A0x(this, 2132020903));
    }

    @Override // p000X.InterfaceC30148EAi
    public void BtB() {
        Dialog dialog;
        Window window;
        View decorView;
        Context context = getContext();
        if (context == null || (dialog = this.mDialog) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || decorView.getParent() == null) {
            return;
        }
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A0g(context).A03(decorView, migColorScheme, AbstractC22354AkF.A0x(this, 2132020895));
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BtH() {
    }

    @Override // p000X.InterfaceC30148EAi
    public void C77() {
        Dialog dialog;
        Window window;
        View decorView;
        Context context = getContext();
        if (context == null || (dialog = this.mDialog) == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        if (decorView.getParent() != null) {
            MigColorScheme migColorScheme = this.A03;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A0g(context).A03(decorView, migColorScheme, AbstractC22354AkF.A0x(this, 2132020904));
        }
        ((C34218GDb) C273418w.A0D(this.A06)).A01(this.fbUserSession, "ADD_FRIEND");
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void CTW() {
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1828012238);
        super.onCreate(bundle);
        if (bundle != null) {
            this.A04 = true;
            this.A01 = ECF.A0o(bundle, "profile_ts_data_model_params");
            this.A02 = (ProfileBottomSheetFragmentParams) bundle.getParcelable("profile_fragment_params");
            this.A05 = (Bundle) bundle.getParcelable("profile_bundle");
        }
        C0DX.A08(341918594, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("profile_fragment_params", this.A02);
        bundle.putParcelable("profile_ts_data_model_params", this.A01);
        bundle.putParcelable("profile_bundle", this.A05);
    }
}
