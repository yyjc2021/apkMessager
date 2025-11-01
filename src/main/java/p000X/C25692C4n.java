package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Locale;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.C4n */
/* loaded from: classes6.dex */
public final class C25692C4n extends EW8 {
    public static final String __redex_internal_original_name = "MontagePYMKFragment";
    public View A01;
    public EnumC131656Hr A02;
    public LithoView A03;
    public C21D A04;
    public C26151CUg A05;
    public C26939Cm2 A06;
    public MontageViewerControlsContainer A07;
    public MontageProgressIndicatorView A08;
    public MigColorScheme A09;
    public String A0A;
    public View A0B;
    public View A0C;
    public FbUserSession A0D;
    public C41161r5 A0E;
    public LithoView A0F;
    public final Handler A0H = AbstractC22358AkJ.A0H();
    public final C273418w A0I = AbstractC93734aB.A0d();
    public final C273418w A0J = C273318u.A00(100821);
    public final C273418w A0G = C273518x.A00(82512);
    public final C33823FwK A0K = (C33823FwK) C272118f.A01(101115);
    public long A00 = -1;

    public static final void A01(C25692C4n c25692C4n) {
        c25692C4n.A1e();
        C33823FwK c33823FwK = c25692C4n.A0K;
        if (c25692C4n.A0D == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(AbstractC93744aC.A0L(c33823FwK.A00), 36324840525092800L)) {
            ((EW8) c25692C4n).A00 = 0L;
            ((EW8) c25692C4n).A01 = 0L;
            EW8.A06(c25692C4n);
        }
        MontageProgressIndicatorView montageProgressIndicatorView = c25692C4n.A08;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A02();
        }
        c25692C4n.A1f(10000L);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        this.A0D = C18P.A0L(this);
        this.A09 = AbstractC22361AkM.A0W(this);
        EnumC131656Hr enumC131656HrValueOf = null;
        int i = C18N.A1X(AbstractC93744aC.A0L(this.A0K.A00), 36324840525420483L) ? 82501 : 82500;
        FbUserSession fbUserSession = this.A0D;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        this.A04 = (C21D) C1C7.A02(null, fbUserSession, i);
        Bundle bundle2 = this.mArguments;
        this.A0A = bundle2 != null ? bundle2.getString("param_origin") : null;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = bundle3.getLong("abs_position");
        Bundle bundle4 = this.mArguments;
        if (bundle4 != null && (string = bundle4.getString("entry_point")) != null) {
            Locale locale = Locale.ENGLISH;
            C24750yX.A0D(locale);
            String upperCase = string.toUpperCase(locale);
            C24750yX.A0C(upperCase);
            enumC131656HrValueOf = EnumC131656Hr.valueOf(upperCase);
        }
        this.A02 = enumC131656HrValueOf;
    }

    @Override // p000X.EW8
    public long A1X() {
        return 10000L;
    }

    @Override // p000X.EW8
    public Handler A1Y() {
        return this.A0H;
    }

    @Override // p000X.EW8
    public View A1Z() {
        return this.A01;
    }

    @Override // p000X.EW8
    public InterfaceC17960lN A1a() {
        return (InterfaceC17960lN) C273418w.A0D(this.A0I);
    }

    @Override // p000X.EW8
    public HXO A1b() {
        return (HXO) C273418w.A0D(this.A0J);
    }

    @Override // p000X.EW8
    public MontageViewerControlsContainer A1c() {
        return this.A07;
    }

    @Override // p000X.EW8
    public MontageProgressIndicatorView A1d() {
        return this.A08;
    }

    @Override // p000X.EW8
    public void A1g(View view) {
        String str;
        MontageProgressIndicatorView montageProgressIndicatorView = new MontageProgressIndicatorView(AbstractC93734aB.A0B(view), false, false);
        this.A08 = montageProgressIndicatorView;
        montageProgressIndicatorView.setPosition(0, 1);
        MontageProgressIndicatorView montageProgressIndicatorView2 = this.A08;
        if (montageProgressIndicatorView2 != null) {
            montageProgressIndicatorView2.A06(10000L);
        }
        MontageProgressIndicatorView montageProgressIndicatorView3 = this.A08;
        if (montageProgressIndicatorView3 != null) {
            montageProgressIndicatorView3.A02();
        }
        ((ViewGroup) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b125e)).addView(this.A08);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0eb4);
        this.A0C = viewA07;
        MigColorScheme migColorScheme = this.A09;
        if (migColorScheme == null) {
            str = "colorScheme";
        } else {
            C18P.A11(viewA07, migColorScheme);
            MontageViewerControlsContainer montageViewerControlsContainer = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b125a);
            this.A07 = montageViewerControlsContainer;
            if (montageViewerControlsContainer != null) {
                montageViewerControlsContainer.A04 = false;
                montageViewerControlsContainer.A02 = false;
                montageViewerControlsContainer.A02(false);
            }
            this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
            this.A0F = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0590);
            this.A03 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b1491);
            this.A0B = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0de2);
            C33823FwK c33823FwK = this.A0K;
            if (this.A0D != null) {
                if (C18N.A1X(AbstractC93744aC.A0L(c33823FwK.A00), 36324840525354946L)) {
                    this.A0E = C41161r5.A03((ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0eb4), getChildFragmentManager(), null, false);
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof MontagePYMKContextMenuFragment) {
            ((MontagePYMKContextMenuFragment) fragment).A00 = new C26898ClN(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-334569698);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(requireContext()).inflate(C01932._name_removed__res_0x7f1e04a9, viewGroup, false);
        C0DX.A08(111312496, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2121946156);
        super.onDestroy();
        C41161r5 c41161r5 = this.A0E;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A0E = null;
        C0DX.A08(-1226980266, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(152692030);
        super.onDestroyView();
        this.A0C = null;
        this.A08 = null;
        this.A01 = null;
        this.A0F = null;
        this.A03 = null;
        this.A07 = null;
        C26151CUg c26151CUg = this.A05;
        if (c26151CUg != null) {
            LiveData liveData = c26151CUg.A01;
            LifecycleOwner lifecycleOwner = c26151CUg.A00;
            liveData.removeObservers(lifecycleOwner);
            AbstractC22353AkE.A0I(c26151CUg.A02).removeObservers(lifecycleOwner);
            AbstractC22353AkE.A0I(c26151CUg.A03).removeObservers(lifecycleOwner);
        }
        this.A05 = null;
        this.A0B = null;
        C0DX.A08(680710798, iA02);
    }

    @Override // p000X.EW8, androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1113043650);
        super.onResume();
        C33823FwK c33823FwK = this.A0K;
        if (this.A0D == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(AbstractC93744aC.A0L(c33823FwK.A00), 36324840525354946L) && !AbstractC165607oQ.A1a(AbstractC22353AkE.A11(getChildFragmentManager()))) {
            A1e();
        }
        C0DX.A08(-354132155, iA02);
    }

    @Override // p000X.EW8, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C33823FwK c33823FwK = this.A0K;
        String str = "fbUserSession";
        if (this.A0D != null) {
            if (C18N.A1X(AbstractC93744aC.A0L(c33823FwK.A00), 36324840525354946L)) {
                getChildFragmentManager().A1I(new C23073Awe(this, 5), false);
            }
            C26151CUg c26151CUg = new C26151CUg();
            c26151CUg.A00 = this;
            Integer num = C0RG.A0C;
            C0K4 c0k4A00 = AnonymousClass016.A00(num, C29312Dqb.A00);
            c26151CUg.A04 = c0k4A00;
            c26151CUg.A01 = AbstractC22353AkE.A0I(c0k4A00);
            c26151CUg.A02 = AnonymousClass016.A00(num, C29310DqZ.A00);
            c26151CUg.A03 = AnonymousClass016.A00(num, C29311Dqa.A00);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05 = c26151CUg;
            LithoView lithoView = this.A0F;
            if (lithoView != null) {
                C21D c21d = this.A04;
                if (c21d == null) {
                    str = "pymkRepository";
                } else {
                    MigColorScheme migColorScheme = this.A09;
                    if (migColorScheme == null) {
                        str = "colorScheme";
                    } else {
                        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
                        FbUserSession fbUserSession = this.A0D;
                        if (fbUserSession != null) {
                            String str2 = this.A0A;
                            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 87);
                            long j = this.A00;
                            EnumC131656Hr enumC131656Hr = this.A02;
                            C25220BsX c25220BsX = new C25220BsX();
                            c25220BsX.A04 = c21d;
                            c25220BsX.A05 = c26151CUg;
                            c25220BsX.A06 = migColorScheme;
                            c25220BsX.A01 = c0x0A0C;
                            c25220BsX.A03 = fbUserSession;
                            c25220BsX.A07 = str2;
                            c25220BsX.A08 = c22615AoZA0w;
                            c25220BsX.A00 = j;
                            c25220BsX.A02 = enumC131656Hr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A10(c25220BsX);
                        }
                    }
                }
            }
            LithoView lithoView2 = this.A03;
            if (lithoView2 != null) {
                long j2 = C24903BnI.A04;
                MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC165617oR.A0l(this, 66205);
                C29678DwX c29678DwX = new C29678DwX(27, this, c26151CUg);
                C24750yX.A0G(migColorScheme2, 1);
                C24903BnI c24903BnI = new C24903BnI();
                c24903BnI.A00 = migColorScheme2;
                c24903BnI.A01 = c29678DwX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView2.A10(c24903BnI);
            }
            E3Z e3zA00 = E3Z.A00(this, 10);
            DGL.A00(c26151CUg.A00, AbstractC22353AkE.A0I(c26151CUg.A02), e3zA00, 83);
            E3Z e3zA002 = E3Z.A00(this, 11);
            DGL.A00(c26151CUg.A00, AbstractC22353AkE.A0I(c26151CUg.A03), e3zA002, 83);
            View view2 = this.A0B;
            if (view2 != null) {
                DFH.A02(view2, this, 12);
                return;
            }
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
