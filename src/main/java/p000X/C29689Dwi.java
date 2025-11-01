package p000X;

import android.content.pm.PackageManager;
import androidx.fragment.app.Fragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwi */
/* loaded from: classes6.dex */
public final class C29689Dwi extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1519$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29689Dwi(Object obj, int i) {
        super(0);
        this.f1519$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29689Dwi(obj, i));
    }

    public static C29689Dwi A01(Object obj, int i) {
        return new C29689Dwi(obj, i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws PackageManager.NameNotFoundException {
        Fragment fragment;
        switch (this.f1519$t) {
            case 1:
            case 2:
                return ((Fragment) this.A00).requireParentFragment().requireParentFragment();
            case 3:
            case 5:
            case 9:
            case 11:
            case 15:
            case 17:
            case 23:
            case 25:
            case 27:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 44:
            case 46:
                return AbstractC22353AkE.A0t(this.A00);
            case 4:
            case 6:
            case 10:
            case 12:
            case 16:
            case 18:
            case 22:
            case 24:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 45:
            case 47:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 7:
            case 8:
            case 19:
            case 20:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                fragment = (Fragment) this.A00;
                break;
            case 13:
            case 14:
                fragment = ((CVX) this.A00).A03;
                break;
            case 28:
                Fragment fragment2 = (Fragment) this.A00;
                C60112o6 c60112o6A00 = new C60002nv(fragment2.requireContext(), fragment2.requireContext().getPackageManager()).A00.A00();
                return Integer.valueOf(c60112o6A00 != null ? c60112o6A00.A01 : -1);
            case 29:
                CHM chm = (CHM) this.A00;
                OpenAppConfig openAppConfig = ((C23133Axk) chm.A05.getValue()).A01;
                C24750yX.A0G(openAppConfig, 2);
                C27316CsW c27316CsW = new C27316CsW();
                c27316CsW.A01 = chm;
                c27316CsW.A02 = openAppConfig;
                c27316CsW.A03 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27316CsW;
            case 30:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 31:
                CHM chm2 = (CHM) this.A00;
                return AbstractC26542CfQ.A00(chm2.A12(), chm2 instanceof CDA ? (InterfaceC30141EAb) ((CDA) chm2).A06.getValue() : chm2.A01, chm2.A13());
            case 32:
                BSZ bszA11 = ((CHM) this.A00).A11();
                C24750yX.A0G(bszA11, 0);
                return AbstractC22362AkN.A08(C23133Axk.class, C18N.A10(), new C29977E3s(bszA11, 8));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return this.A00;
        }
        return fragment.requireParentFragment();
    }
}
