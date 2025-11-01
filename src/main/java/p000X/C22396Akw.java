package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.socialstickers.p026ui.settings.AvatarUsabilitySettingActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Akw */
/* loaded from: classes6.dex */
public final class C22396Akw extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f876$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22396Akw(Object obj, int i) {
        super(0);
        this.f876$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C22396Akw(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0184  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        Parcelable parcelable;
        B4F b4f;
        boolean z;
        String str;
        String str2;
        String str3;
        C2JG c2jg;
        Object objA00;
        CJI cji;
        QuickPerformanceLogger quickPerformanceLogger;
        int i2;
        String str4;
        int i3;
        QuickPerformanceLogger quickPerformanceLogger2;
        StringBuilder sbA0k;
        String str5;
        switch (this.f876$t) {
            case 0:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                abstractC22375Akb.A09 = true;
                i3 = abstractC22375Akb.A01;
                if (i3 <= 5) {
                    quickPerformanceLogger2 = abstractC22375Akb.A0D;
                    sbA0k = AnonymousClass001.A0k();
                    str5 = "mqtt_connected_";
                    sbA0k.append(str5);
                    sbA0k.append(i3);
                    quickPerformanceLogger2.markerPoint(729355407, sbA0k.toString());
                }
                return C0Es.A00;
            case 1:
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) this.A00;
                if (!abstractC22375Akb2.A0B) {
                    abstractC22375Akb2.A0D.markerDrop(729355407);
                    return C0Es.A00;
                }
                quickPerformanceLogger = abstractC22375Akb2.A0D;
                i2 = 729355407;
                str4 = "msys_bootstrap_end";
                quickPerformanceLogger.markerPoint(i2, str4);
                return C0Es.A00;
            case 2:
                AbstractC22375Akb abstractC22375Akb3 = (AbstractC22375Akb) this.A00;
                i3 = abstractC22375Akb3.A03;
                if (i3 <= 5) {
                    quickPerformanceLogger2 = abstractC22375Akb3.A0D;
                    sbA0k = AnonymousClass001.A0k();
                    str5 = "mws_send_message_failure_";
                    sbA0k.append(str5);
                    sbA0k.append(i3);
                    quickPerformanceLogger2.markerPoint(729355407, sbA0k.toString());
                }
                return C0Es.A00;
            case 3:
                AbstractC22375Akb abstractC22375Akb4 = (AbstractC22375Akb) this.A00;
                int i4 = abstractC22375Akb4.A03;
                if (i4 <= 5) {
                    abstractC22375Akb4.A0D.markerPoint(729355407, AbstractC10760Rg.A0V("mws_send_message_success_", i4));
                }
                AbstractC22375Akb.A01(abstractC22375Akb4, new C22392Aks(abstractC22375Akb4, 47));
                return C0Es.A00;
            case 4:
                quickPerformanceLogger = ((AbstractC22375Akb) this.A00).A0D;
                i2 = 729355407;
                str4 = "slimsys_end";
                quickPerformanceLogger.markerPoint(i2, str4);
                return C0Es.A00;
            case 5:
                return Boolean.valueOf(((C25042BpX) this.A00).A02.A07());
            case 6:
                C82503sC c82503sC = ((C25042BpX) this.A00).A02;
                C54003QlR c54003QlRA01 = c82503sC.A01();
                int iA03 = c54003QlRA01 != null ? c54003QlRA01.A03() : 1;
                return Float.valueOf(iA03 == 0 ? 0.0f : (c82503sC.A01() != null ? r0.A04() : 0) / iA03);
            case 7:
                return C25042BpX.A05((C25042BpX) this.A00);
            case 8:
                B51 b51 = (B51) this.A00;
                LithoView lithoView = b51.A04;
                if (lithoView == null) {
                    str = "contentView";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                lithoView.A11(new C24867Bmi());
                C0K4 c0k4 = b51.A0I;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
                C22429AlT.A0D(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 27);
                AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c0k4.getValue();
                C22429AlT.A0D(avatarDetailActivityViewModel, ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), avatarDetailActivityViewModel.A0H ? 25 : 26);
                ((C27626Cys) C273418w.A0D(b51.A0D)).A02(C0Q.A00, ((AvatarDetailActivityViewModel) c0k4.getValue()).A0H);
                return C0Es.A00;
            case 9:
                AbstractC22359AkK.A1C(((B51) this.A00).A0E.A00);
                return C0Es.A00;
            case 10:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 11:
                return this.A00;
            case 12:
                return AbstractC22353AkE.A0t(this.A00);
            case 13:
                return AbstractC22360AkL.A0I(this.A00);
            case 14:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return bundle.getParcelable("avatar_detail_thread_key");
                }
                return null;
            case 15:
                Parcelable parcelable2 = AbstractC22353AkE.A0E(this.A00).getParcelable("avatar_detail_user_key");
                C24750yX.A0K(parcelable2, "null cannot be cast to non-null type com.facebook.user.model.UserKey");
                return parcelable2;
            case 16:
                AbstractC272018e.A05(82629);
                B51 b512 = (B51) this.A00;
                return C27682Czr.A00(AbstractC22355AkG.A07(b512), AbstractC165607oQ.A0C(b512.A0F), (UserKey) b512.A0H.getValue());
            case 17:
                return ((CSC) AbstractC29061Hl.A06(((PoseRepository) this.A00).A00, 82577)).A01.getValue();
            case 18:
                FBCask fBCask = (FBCask) C272118f.A01(131131);
                M1Y m1y = AbstractC26634Cgz.A00;
                C24750yX.A0D(m1y);
                File fileA04 = fBCask.A04(((CSC) this.A00).A00, m1y);
                boolean zExists = fileA04.exists();
                parcelable = fileA04;
                if (!zExists) {
                    fileA04.mkdirs();
                    return fileA04;
                }
                return parcelable;
            case 19:
                AvatarDetailActivityViewModel avatarDetailActivityViewModel2 = (AvatarDetailActivityViewModel) ((C25118Bql) this.A00).A03.A00.A0I.getValue();
                if (!avatarDetailActivityViewModel2.A0H) {
                    str2 = "AvatarDetailActivityViewModel";
                    str3 = "EditAvatar: Cannot modify peer avatar";
                    C18960nH.A0F(str2, str3);
                    return C0Es.A00;
                }
                C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                Application application = avatarDetailActivityViewModel2.application;
                C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                JU8 ju8 = new JU8();
                ju8.A04 = "edit_button";
                ju8.A07 = AbstractC56223RyW.A00(30);
                c41961JsW.A03(application, new JYF(ju8));
                return C0Es.A00;
            case 20:
                B51 b513 = ((C25118Bql) this.A00).A03.A00;
                Context contextRequireContext = b513.requireContext();
                EnumC25912CJk enumC25912CJk = EnumC25912CJk.A02;
                Intent intentA0E = C18N.A0E(contextRequireContext, AvatarUsabilitySettingActivity.class);
                intentA0E.putExtra("extra_entry_point", enumC25912CJk);
                AbstractC10200Or.A09(b513.requireContext(), intentA0E);
                return C0Es.A00;
            case 21:
                C53G c53gA0P = AbstractC165627oS.A0P();
                AbstractC165607oQ.A1J(c53gA0P, AbstractC165637oT.A05((C479229a) this.A00, 16.0d));
                return AbstractC22352AkD.A0G(c53gA0P);
            case 22:
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(((C479229a) this.A00).A06, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                c1287564uA0K.A07(anonymousClass277, 2.0f);
                c1287564uA0K.A08(anonymousClass277, -1);
                c1287564uA0K.A02(15.0f);
                return c1287564uA0K.A01();
            case 23:
                c2jg = ((C24905BnK) this.A00).A01.A00;
                objA00 = c2jg.A00();
                cji = CJI.A02;
                if (objA00 == cji) {
                    cji = CJI.A03;
                }
                c2jg.A03(cji);
                return C0Es.A00;
            case 24:
                c2jg = ((C24905BnK) this.A00).A01.A00;
                objA00 = c2jg.A00();
                cji = CJI.A04;
                if (objA00 == cji) {
                }
                c2jg.A03(cji);
                return C0Es.A00;
            case 25:
                AvatarDetailActivityViewModel avatarDetailActivityViewModel3 = (AvatarDetailActivityViewModel) ((C24905BnK) this.A00).A01.A02.A03.A00.A0I.getValue();
                BT6 bt6 = (BT6) avatarDetailActivityViewModel3.A0E.getValue();
                Object obj = bt6 != null ? bt6.A02 : null;
                if (avatarDetailActivityViewModel3.A0H && obj != null) {
                    C29046Dm8.A00(obj, avatarDetailActivityViewModel3, ViewModelKt.getViewModelScope(avatarDetailActivityViewModel3), 9);
                    return C0Es.A00;
                }
                str2 = "AvatarDetailActivityViewModel";
                str3 = "TakePhoto: Cannot take a photo from a peer avatar details";
                C18960nH.A0F(str2, str3);
                return C0Es.A00;
            case 26:
            case 46:
                return AbstractC29061Hl.A06(AbstractC165627oS.A0L().A05((Fragment) this.A00), 82831);
            case 27:
                B50 b50 = (B50) this.A00;
                b50.requireContext();
                return ((C145216qE) b50.A07.getValue()).A00(new DW0(b50));
            case 28:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66203);
            case 29:
                return AbstractC165617oR.A0l((Fragment) this.A00, 82473);
            case 30:
                FbUserSession fbUserSession = ((B50) this.A00).A00;
                if (fbUserSession != null) {
                    return AbstractC29061Hl.A06(fbUserSession, 82831);
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case 31:
                Parcelable parcelable3 = AbstractC22353AkE.A0E(this.A00).getParcelable("photo_uri");
                parcelable = parcelable3;
                if (parcelable3 == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            case 32:
                B50 b502 = (B50) this.A00;
                C23126Axd c23126Axd = b502.A02;
                if (c23126Axd == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession2 = b502.A00;
                if (fbUserSession2 != null) {
                    c23126Axd.A00(b502.requireContext(), (Uri) b502.A08.getValue(), fbUserSession2, b502.requireArguments().getBoolean("from_gallery"));
                    return C0Es.A00;
                }
                C18N.A1A();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                B50 b503 = (B50) this.A00;
                str = "viewModel";
                if (!b503.A03) {
                    C23126Axd c23126Axd2 = b503.A02;
                    if (c23126Axd2 != null) {
                        FbUserSession fbUserSession3 = b503.A00;
                        if (fbUserSession3 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        c23126Axd2.A00(b503.requireContext(), (Uri) b503.A08.getValue(), fbUserSession3, b503.requireArguments().getBoolean("from_gallery"));
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C22396Akw c22396Akw = new C22396Akw(b503, 32);
                b503.A06.getValue();
                Context contextRequireContext2 = b503.requireContext();
                MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(b503.A0A);
                C24750yX.A0I(contextRequireContext2, migColorSchemeA0d);
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext2, migColorSchemeA0d);
                c23061AwO.A0M(2132031082);
                c23061AwO.A05(2132031079);
                DDF.A04(c23061AwO, c22396Akw, 21, 2132031081);
                c23061AwO.A0B(DC7.A00, 2132031080);
                c23061AwO.A03();
                C0M4 c0m4 = b503.A04.A00;
                c0m4.get();
                if (b503.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                if (C18N.A1X(C1CO.A03(), 72343376866846616L)) {
                    C27433Cv1 c27433Cv1 = (C27433Cv1) C273418w.A0D(b503.A05);
                    EnumC81693qi enumC81693qi = EnumC81693qi.A1a;
                    c0m4.get();
                    FbUserSession fbUserSession4 = b503.A00;
                    if (fbUserSession4 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession4), 72343376866977690L);
                    C23126Axd c23126Axd3 = b503.A02;
                    if (c23126Axd3 != null) {
                        c27433Cv1.A00(enumC81693qi, zA1X, AbstractC22359AkK.A1U(c23126Axd3.A01));
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 34:
                B50.A02((B50) this.A00, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 82838;
                return AbstractC93744aC.A0f((C1Ae) this.A00, i);
            case 36:
                i = 82832;
                return AbstractC93744aC.A0f((C1Ae) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 82833;
                return AbstractC93744aC.A0f((C1Ae) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 82837;
                return AbstractC93744aC.A0f((C1Ae) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                b4f = (B4F) this.A00;
                z = true;
                B4F.A01(b4f, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                b4f = (B4F) this.A00;
                z = false;
                B4F.A01(b4f, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                FbUserSession fbUserSession5 = ((B4F) this.A00).A01;
                if (fbUserSession5 != null) {
                    return C1C7.A05(fbUserSession5, 82831);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return AbstractC22358AkJ.A0u(((C2C0) this.A00).A05, 114883);
            case 44:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case 45:
                C2C0 c2c0 = (C2C0) this.A00;
                C113475Ty c113475Ty = new C113475Ty((C113465Tw) c2c0.A0C.getValue());
                c113475Ty.A09(C2C0.A0G);
                c113475Ty.A05 = true;
                c113475Ty.A0A(c2c0.A07);
                return c113475Ty;
            case 47:
                return AbstractC22359AkK.A0K().A00(((Fragment) this.A00).getContext());
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C27345Ct4 c27345Ct4 = (C27345Ct4) this.A00;
                C6F9 c6f9 = c27345Ct4.A07;
                if (c6f9 != null) {
                    c6f9.stop();
                }
                C6F9 c6f92 = c27345Ct4.A06;
                if (c6f92 != null) {
                    c6f92.A01();
                }
                C23021Ava c23021Ava = c27345Ct4.A04;
                Drawable drawable = c27345Ct4.A01;
                C24750yX.A0G(drawable, 0);
                c23021Ava.A02 = drawable;
                drawable.setBounds(c23021Ava.getBounds());
                c23021Ava.A02.setCallback(c23021Ava);
                c23021Ava.invalidateSelf();
                C6F9 c6f93 = c27345Ct4.A06;
                if (c6f93 != null) {
                    c6f93.start();
                }
                return C0Es.A00;
            case 49:
                C1075453g c1075453g = (C1075453g) this.A00;
                c1075453g.A01(AbstractC22362AkN.A0w(c1075453g));
                return C0Es.A00;
        }
    }
}
