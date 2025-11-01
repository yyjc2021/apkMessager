package p000X;

import android.app.Application;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29693Dwm extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1523$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29693Dwm(Object obj, int i) {
        super(0);
        this.f1523$t = i;
        this.A00 = obj;
    }

    public static Object A00(C29693Dwm c29693Dwm) {
        AbstractC272018e.A05(82469);
        return c29693Dwm.A00;
    }

    public static C0K4 A01(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29693Dwm(obj, i));
    }

    public static C29693Dwm A02(Object obj, int i) {
        return new C29693Dwm(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f6  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        B5Y b5y;
        boolean z;
        B5Y b5y2;
        AbstractC27651CzM abstractC27651CzM;
        Function1 function1;
        boolean z2;
        Application applicationA0C;
        Application applicationA0C2;
        C0K4 c0k4;
        FbUserSession fbUserSessionA0C;
        EnumC25885CIf enumC25885CIfA01;
        switch (this.f1523$t) {
            case 0:
                B5T b5t = (B5T) A00(this);
                FragmentActivity activity = b5t.getActivity();
                if (activity == null || (applicationA0C2 = activity.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                fbUserSessionA0C = AbstractC165607oQ.A0C(b5t.A04);
                enumC25885CIfA01 = EnumC25885CIf.A03;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 1:
            case 2:
            case 4:
            case 5:
                ((ImageView) this.A00).setImageDrawable(null);
                return C0Es.A00;
            case 3:
                PopupWindow popupWindow = (PopupWindow) ((C03G) this.A00).element;
                if (popupWindow == null) {
                    return null;
                }
                popupWindow.dismiss();
                return C0Es.A00;
            case 6:
            case 12:
            case 17:
            case 21:
            case 25:
            case 28:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 7:
            case 13:
            case 14:
            case 18:
            case 22:
            case 26:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 46:
            default:
                return AbstractC22359AkK.A0G(this.A00);
            case 8:
                B5X b5x = (B5X) A00(this);
                FragmentActivity activity2 = b5x.getActivity();
                if (activity2 == null || (applicationA0C2 = activity2.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                fbUserSessionA0C = AbstractC165607oQ.A0C(b5x.A08);
                enumC25885CIfA01 = B5X.A01(b5x);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 9:
                C25203BsF c25203BsF = (C25203BsF) this.A00;
                function1 = c25203BsF.A07;
                z2 = c25203BsF.A0B;
                AbstractC165617oR.A1Z(function1, !z2);
                return C0Es.A00;
            case 10:
                C25203BsF c25203BsF2 = (C25203BsF) this.A00;
                if (!c25203BsF2.A0F) {
                    function1 = c25203BsF2.A08;
                    z2 = c25203BsF2.A0E;
                    AbstractC165617oR.A1Z(function1, !z2);
                }
                return C0Es.A00;
            case 11:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 15:
                B5B b5b = (B5B) A00(this);
                FragmentActivity activity3 = b5b.getActivity();
                if (activity3 == null || (applicationA0C2 = activity3.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5b.A07;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 16:
                AbstractC272018e.A05(82643);
                B5B b5b2 = (B5B) this.A00;
                FragmentActivity activity4 = b5b2.getActivity();
                if (activity4 == null || (applicationA0C = activity4.getApplication()) == null) {
                    applicationA0C = AbstractC22360AkL.A0C();
                }
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(b5b2.A07);
                C18P.A1I(applicationA0C, fbUserSessionA0C2);
                C23157Ay9 c23157Ay9 = new C23157Ay9(applicationA0C);
                c23157Ay9.A00 = applicationA0C;
                c23157Ay9.A01 = fbUserSessionA0C2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23157Ay9;
            case 19:
                AbstractC22353AkE.A1B((Fragment) this.A00);
                return C0Es.A00;
            case 20:
                B5F b5f = (B5F) A00(this);
                FragmentActivity activity5 = b5f.getActivity();
                if (activity5 == null || (applicationA0C2 = activity5.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5f.A05;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 23:
                B3n b3n = (B3n) A00(this);
                FragmentActivity activity6 = b3n.getActivity();
                if (activity6 == null || (applicationA0C2 = activity6.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b3n.A04;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 24:
                return ((C25107Bqa) this.A00).A04;
            case 27:
                B5N b5n = (B5N) A00(this);
                FragmentActivity activity7 = b5n.getActivity();
                if (activity7 == null || (applicationA0C2 = activity7.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                fbUserSessionA0C = AbstractC165607oQ.A0C(b5n.A05);
                enumC25885CIfA01 = B5N.A01(b5n);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 30:
                B59 b59 = (B59) A00(this);
                FragmentActivity activity8 = b59.getActivity();
                if (activity8 == null || (applicationA0C2 = activity8.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b59.A05;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 32:
                b5y2 = (B5Y) this.A00;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(b5y2.A0E);
                C22438Alc.A00(viewModelA0J, null, ViewModelKt.getViewModelScope(viewModelA0J), 2, true);
                abstractC27651CzM = b5y2.A03;
                if (abstractC27651CzM != null) {
                    abstractC27651CzM.A0A();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                b5y2 = (B5Y) this.A00;
                ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(b5y2.A0E);
                C29037Dlz.A01(viewModelA0J2, ViewModelKt.getViewModelScope(viewModelA0J2), 10);
                abstractC27651CzM = b5y2.A03;
                if (abstractC27651CzM != null) {
                }
                return C0Es.A00;
            case 34:
                B5Y b5y3 = (B5Y) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(b5y3.A0B);
                C0K4 c0k42 = b5y3.A0E;
                String strA08 = AiBotCreationViewModel.A08(c0k42);
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
                String strA07 = AiBotCreationViewModel.A07(c0k42);
                C62112rg c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_upload_media_upload_failed", strA08);
                }
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                AbstractC26261CaW.A00(num, 400888951);
                B5Y.A01(b5y3);
                C34820Gfu c34820Gfu = b5y3.A01;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                B5Y.A03(b5y3, 2132023716, 2132023717);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Integer num2 = C0RG.A0C;
                C24750yX.A0G(num2, 0);
                AbstractC26261CaW.A00(num2, 400888951);
                C34820Gfu c34820Gfu2 = ((B5Y) this.A00).A01;
                if (c34820Gfu2 != null) {
                    c34820Gfu2.DDQ();
                }
                return C0Es.A00;
            case 36:
                b5y = (B5Y) this.A00;
                z = true;
                B5Y.A04(b5y, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                b5y = (B5Y) this.A00;
                z = false;
                B5Y.A04(b5y, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                B5Y b5y4 = (B5Y) A00(this);
                FragmentActivity activity9 = b5y4.getActivity();
                if (activity9 == null || (applicationA0C2 = activity9.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5y4.A0D;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC12100Xa.A0g(((C25199BsA) this.A00).A09);
            case 44:
                B5L b5l = (B5L) A00(this);
                FragmentActivity activity10 = b5l.getActivity();
                if (activity10 == null || (applicationA0C2 = activity10.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                fbUserSessionA0C = AbstractC165607oQ.A0C(b5l.A05);
                enumC25885CIfA01 = B5L.A01(b5l);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
            case 47:
                B5S b5s = (B5S) A00(this);
                FragmentActivity activity11 = b5s.getActivity();
                if (activity11 == null || (applicationA0C2 = activity11.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5s.A08;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                enumC25885CIfA01 = EnumC25885CIf.A02;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, enumC25885CIfA01);
        }
    }
}
