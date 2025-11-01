package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveGridFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwR */
/* loaded from: classes6.dex */
public final class C29672DwR extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1502$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29672DwR(Object obj, int i) {
        super(0);
        this.f1502$t = i;
        this.A00 = obj;
    }

    public static C29672DwR A00(Object obj, int i) {
        return new C29672DwR(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        ViewPager2 viewPager2;
        Function0 function0;
        C2JG c2jg;
        Function1 function1;
        C09Z c09z;
        C0WF c0wf;
        C27952DGa c27952DGa;
        switch (this.f1502$t) {
            case 0:
            case 8:
            case 22:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return this.A00;
            case 1:
            case 9:
            case 23:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
            case 10:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                QrCodeFragment qrCodeFragment = (QrCodeFragment) this.A00;
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(qrCodeFragment);
                FbUserSession fbUserSession = qrCodeFragment.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0G(migColorSchemeA0V, 1);
                C27952DGa c27952DGa2 = new C27952DGa();
                c27952DGa2.A01 = migColorSchemeA0V;
                c27952DGa2.A00 = fbUserSession;
                c27952DGa = c27952DGa2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27952DGa;
            case 4:
                return C22690Apq.A00(this.A00, 7);
            case 5:
                ((C25164BrV) this.A00).A01.CPv();
                return C0Es.A00;
            case 6:
                return DFH.A01(this.A00, 101);
            case 7:
                FbUserSession fbUserSession2 = ((MsgrQuicksnapArchiveCardViewerFragment) this.A00).A07;
                C24750yX.A0G(fbUserSession2, 1);
                DGR dgr = new DGR();
                dgr.A00 = fbUserSession2;
                c27952DGa = dgr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27952DGa;
            case 11:
                C25133Br0 c25133Br0 = (C25133Br0) this.A00;
                long j = C25133Br0.A0D;
                function0 = c25133Br0.A09;
                function0.invoke();
                return C0Es.A00;
            case 12:
                C25133Br0 c25133Br02 = (C25133Br0) this.A00;
                long j2 = C25133Br0.A0D;
                c0wf = c25133Br02.A05.A0A;
                return c0wf.getValue();
            case 13:
                C25133Br0 c25133Br03 = (C25133Br0) this.A00;
                long j3 = C25133Br0.A0D;
                c0wf = c25133Br03.A05.A0B;
                return c0wf.getValue();
            case 14:
                C25133Br0 c25133Br04 = (C25133Br0) this.A00;
                long j4 = C25133Br0.A0D;
                c0wf = c25133Br04.A05.A0C;
                return c0wf.getValue();
            case 15:
                FbUserSession fbUserSession3 = ((MsgrQuicksnapArchiveGridFragment) this.A00).A04;
                C24750yX.A0G(fbUserSession3, 1);
                DGS dgs = new DGS();
                dgs.A00 = fbUserSession3;
                c27952DGa = dgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27952DGa;
            case 16:
            case 18:
                MsgrQuicksnapArchiveGridFragment msgrQuicksnapArchiveGridFragment = (MsgrQuicksnapArchiveGridFragment) this.A00;
                C26986Cmo c26986Cmo = (C26986Cmo) C273418w.A0D(msgrQuicksnapArchiveGridFragment.A09);
                CNa cNa = CNa.QUICKSNAP_ARCHIVE;
                EnumC26021CNv enumC26021CNv = EnumC26021CNv.QUICKSNAP_ARCHIVE_HEADER;
                EnumC26015CNp enumC26015CNp = EnumC26015CNp.BUTTON;
                EnumC26020CNu enumC26020CNu = EnumC26020CNu.CANCEL_BUTTON;
                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26986Cmo.A00), "messenger_quicksnap_archive_click_event"), 115);
                c09z = msgrQuicksnapArchiveGridFragment;
                if (C0JZ.A00(c56332fO)) {
                    B1V b1v = new B1V();
                    b1v.A01(enumC26015CNp, "type");
                    AbstractC22355AkG.A19(enumC26020CNu, new B1U(), b1v);
                    B1T b1t = new B1T();
                    AbstractC22358AkJ.A15(cNa, enumC26021CNv, b1t);
                    AbstractC22362AkN.A1D(CNM.SINGLE_CLICK, c56332fO, b1t, b1v);
                    c09z = msgrQuicksnapArchiveGridFragment;
                }
                c09z.A0z();
                return C0Es.A00;
            case 17:
            case 19:
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return C0Es.A00;
            case 20:
            case 49:
                return AbstractC22359AkK.A0G(this.A00);
            case 21:
                return ((Fragment) this.A00).requireActivity().getDefaultViewModelProviderFactory();
            case 25:
                return AbstractC27707D0s.A01(((C479229a) this.A00).A06, 8.0f);
            case 26:
                Integer num = C0RG.A00;
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                D50 d50 = new D50(num2, num, 0, 200);
                EnumC25909CJh enumC25909CJh = EnumC25909CJh.A05;
                I1H i1h = HTO.A00;
                long j5 = ((C24851BmS) this.A00).A02;
                return new C38590IRg(i1h.A0T(j5).A0U(j5), d50, enumC25909CJh, 0);
            case 27:
                c2jg = (C2JG) this.A00;
                function1 = E15.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 28:
                c2jg = (C2JG) this.A00;
                function1 = E16.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 29:
                C24851BmS c24851BmS = (C24851BmS) this.A00;
                C27844D9j c27844D9j = c24851BmS.A08;
                long j6 = c24851BmS.A05;
                String str = ((MsgrQuicksnapMedia) c24851BmS.A06.A01).A02;
                if (str != null) {
                    Long.parseLong(str);
                }
                C24750yX.A0G(c24851BmS.A0B, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27844D9j.A01(null, CNa.QUICKSNAP_VIEWER, EnumC26021CNv.QUICKSNAP_VIEWER, EnumC26015CNp.QUICKSNAP, c27844D9j, j6);
                return C0Es.A00;
            case 30:
                function0 = ((C24845BmM) this.A00).A0B;
                function0.invoke();
                return C0Es.A00;
            case 31:
                return new C26982Cmk((C2JG) this.A00);
            case 32:
                C1075453g c1075453g = (C1075453g) this.A00;
                c1075453g.A01(AbstractC22362AkN.A0w(c1075453g));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25249Bt2 c25249Bt2 = (C25249Bt2) this.A00;
                C26989Cmr c26989Cmr = c25249Bt2.A01;
                TNG tng = c25249Bt2.A00;
                C24750yX.A0G(tng, 0);
                c26989Cmr.A00.remove(tng);
                return C0Es.A00;
            case 34:
                C25249Bt2 c25249Bt22 = (C25249Bt2) this.A00;
                C26989Cmr c26989Cmr2 = c25249Bt22.A01;
                TNG tng2 = c25249Bt22.A00;
                C24750yX.A0G(tng2, 0);
                c26989Cmr2.A00.add(tng2);
                return AbstractC22352AkD.A0K(A00(c25249Bt22, 33));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C25249Bt2) this.A00).A00.A01 = false;
                return C0Es.A00;
            case 36:
                FbUserSession fbUserSession4 = ((MsgrQuicksnapViewerFragment) this.A00).A0C;
                C24750yX.A0G(fbUserSession4, 1);
                DGT dgt = new DGT();
                dgt.A00 = fbUserSession4;
                c27952DGa = dgt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27952DGa;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A00;
                View view = msgrQuicksnapViewerFragment.mView;
                if (view != null && (viewPager2 = (ViewPager2) view.findViewById(R.id._name_removed__res_0x7f0b1284)) != null) {
                    MsgrQuicksnapViewerFragment.A09(viewPager2, msgrQuicksnapViewerFragment);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Fragment fragment = (Fragment) this.A00;
                AbstractC272018e.A05(147954);
                C0X0 c0x0 = fragment.mFragmentManager;
                if (c0x0 == null) {
                    throw C18N.A0j();
                }
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = new MsgrQuicksnapComposerFragment();
                msgrQuicksnapComposerFragment.A03 = null;
                AbstractC22359AkK.A1B(msgrQuicksnapComposerFragment, c0x0, "MsgrQuicksnapComposerFragment");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                MsgrQuicksnapViewerFragment.A0C((MsgrQuicksnapViewerFragment) this.A00, true);
                return C0Es.A00;
            case 44:
                C32960Fg4 c32960Fg4 = new C32960Fg4();
                c32960Fg4.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27356CtK c27356CtK = (C27356CtK) this.A00;
                C273418w.A0G(c27356CtK.A02);
                return C24750yX.A07(new C35323Gq5(c27356CtK.A01, c32960Fg4));
            case 45:
                AbstractC272018e.A05(99232);
                C27356CtK c27356CtK2 = (C27356CtK) this.A00;
                FbUserSession fbUserSession5 = c27356CtK2.A01;
                Context context = c27356CtK2.A00;
                GLC glc = new GLC(c27356CtK2.A03, "quicksnap_user_search");
                glc.A01(c27356CtK2.A04);
                glc.A02((Iterable) c27356CtK2.A05.getValue());
                return C34259GFd.A00(context, fbUserSession5, glc);
            case 46:
                AbstractC165617oR.A1Z(((C24412BfN) this.A00).A02, !r0.A03);
                return C0Es.A00;
            case 47:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                return Boolean.valueOf(bundle != null ? AbstractC165627oS.A1V(bundle.getBoolean("is_first_creation_flow_key") ? 1 : 0) : false);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                MsgrQuicksnapAudiencePickerFragment.A06((MsgrQuicksnapAudiencePickerFragment) this.A00);
                return C0Es.A00;
        }
    }
}
