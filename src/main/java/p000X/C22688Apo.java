package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.text.InputFilter;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.primitive.video.ViewOwnerTracker;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.security.detectkitv2.m4a.DetectController;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.webrtc.ContextUtils;

/* renamed from: X.Apo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22688Apo extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1001$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22688Apo(int i, Object obj, Object obj2) {
        super(0);
        this.f1001$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static void A00(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, C42028Ju8 c42028Ju8) {
        if (c62112rg.isSampled()) {
            c62112rg.A7h(abstractC09640Lv, "event_data");
            c62112rg.A7f("product", "editor");
            c62112rg.A5g("client_timestamp_ms", Double.valueOf(C42028Ju8.A00(c42028Ju8)));
            c62112rg.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        NoteBubbleStyle noteBubbleStyle;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        BWO bwo;
        int i;
        C39051IfN c39051IfN;
        C46408Lzd c46408Lzd;
        int iA00;
        Object obj;
        Set set;
        Object obj2;
        ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY;
        List list;
        boolean z;
        boolean z2;
        InterfaceC44543KyP interfaceC44543KyPA01;
        C49312Nlr c49312Nlr;
        Object obj3;
        Context contextA00;
        switch (this.f1001$t) {
            case 0:
                ((C2JG) this.A00).A03(((C24651BjE) this.A01).A04);
                return null;
            case 1:
                C24705Bk6 c24705Bk6 = (C24705Bk6) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c479229a.A06, 66205);
                String str = (String) AbstractC12100Xa.A0a(c24705Bk6.A05, 0);
                if (str != null) {
                    C79943nU c79943nU = C79943nU.A00;
                    noteBubbleStyle = new NoteBubbleStyle(null, C0RG.A00, AbstractC16250gj.A1H(Integer.valueOf(c79943nU.A02(str, 0.6f)), Integer.valueOf(c79943nU.A02(str, 0.9f)), Integer.valueOf(migColorSchemeA0d.BHB())));
                } else {
                    noteBubbleStyle = null;
                }
                C29X c29x = C81613qa.A0C;
                return new C81613qa(c24705Bk6.A00, null, null, c24705Bk6.A01, noteBubbleStyle, C28u.CENTER, EnumC49622Gn.CENTER, false, C0RG.A00, null, C29976E3r.A01(c24705Bk6, 0), new C22449Alp(22, c479229a, c24705Bk6));
            case 2:
                HU6 hu6 = ((C24825Bm2) this.A01).A0A;
                if (hu6 != null) {
                    hu6.A05((DW7) this.A00);
                }
                return C0Es.A00;
            case 3:
                DW7 dw7 = new DW7(this.A00, 11);
                C24825Bm2 c24825Bm2 = (C24825Bm2) this.A01;
                HU6 hu62 = c24825Bm2.A0A;
                if (hu62 != null) {
                    hu62.A04(dw7);
                }
                return AbstractC22352AkD.A0K(new C22688Apo(2, dw7, c24825Bm2));
            case 4:
                C463322a c463322a = (C463322a) this.A00;
                obj = this.A01;
                C24750yX.A0G(obj, 0);
                set = c463322a.A00;
                set.remove(obj);
                return C0Es.A00;
            case 5:
            case 7:
                C03G c03g = (C03G) this.A00;
                if (c03g.element != null) {
                    TextView textView = (TextView) this.A01;
                    InputFilter[] filters = textView.getFilters();
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(filters);
                    for (InputFilter inputFilter : filters) {
                        if (inputFilter != c03g.element) {
                            arrayListA0y.add(inputFilter);
                        }
                    }
                    textView.setFilters((InputFilter[]) arrayListA0y.toArray(new InputFilter[0]));
                }
                return C0Es.A00;
            case 6:
                obj2 = ((C03G) this.A00).element;
                if (obj2 != null && (viewOnFocusChangeListenerC22900AtY = (ViewOnFocusChangeListenerC22900AtY) this.A01) != null) {
                    list = viewOnFocusChangeListenerC22900AtY.A00;
                    list.remove(obj2);
                }
                return C0Es.A00;
            case 8:
            case 9:
                obj2 = ((C03G) this.A01).element;
                if (obj2 != null) {
                    list = ((C36894Hf4) this.A00).A01.A02;
                    list.remove(obj2);
                }
                return C0Es.A00;
            case 10:
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                TextView textView2 = (TextView) this.A01;
                c36894Hf4.A06 = C18O.A0y(Integer.valueOf(textView2.getSelectionStart()), textView2.getSelectionEnd());
                C22899AtX c22899AtX = c36894Hf4.A03;
                if (c22899AtX == null) {
                    throw AnonymousClass001.A0O();
                }
                c36894Hf4.A00 = c22899AtX.A0H;
                return C0Es.A00;
            case 11:
                ((ViewOnAttachStateChangeListenerC54165QxU) this.A00).A03();
                AbstractC22352AkD.A1R(this.A01);
                return C0Es.A00;
            case 12:
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) this.A00;
                ViewGroup viewGroup = (ViewGroup) this.A01;
                C24750yX.A0G(viewGroup, 0);
                if (viewOnAttachStateChangeListenerC54165QxU.A07) {
                    viewOnAttachStateChangeListenerC54165QxU.A07 = false;
                    R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
                    if (r97 != null) {
                        r97.A00 = null;
                        r97.A02.AO4(viewGroup);
                    }
                }
                viewGroup.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC54165QxU);
                ViewOwnerTracker viewOwnerTracker = viewOnAttachStateChangeListenerC54165QxU.A01;
                if (viewOwnerTracker != null) {
                    viewOwnerTracker.A0D();
                }
                return C0Es.A00;
            case 13:
            case 14:
                Object objInvoke = this.A01;
                if (objInvoke == null) {
                    Object obj4 = ((C03G) this.A00).element;
                    if (obj4 != null) {
                        return obj4;
                    }
                    throw AnonymousClass001.A0O();
                }
                return objInvoke;
            case 15:
                C36624HaZ c36624HaZ = null;
                InterfaceC44543KyP interfaceC44543KyP = null;
                InterfaceC44543KyP interfaceC44543KyP2 = (InterfaceC44543KyP) this.A01;
                if (interfaceC44543KyP2 != null) {
                    c36624HaZ = (C36624HaZ) this.A00;
                    z = true;
                    interfaceC44543KyP = interfaceC44543KyP2;
                } else {
                    z = false;
                }
                NEW r1 = NEW.A00;
                String str2 = (String) NMy.A03.A0S();
                FragmentActivity fragmentActivity = str2 == null ? null : (FragmentActivity) r1.A00(str2);
                if (fragmentActivity == null) {
                    throw AnonymousClass001.A0P("No active consent flow is opened!");
                }
                Fragment fragmentA0a = fragmentActivity.BH4().A0a("consent_bottom_sheet");
                if (fragmentA0a == null) {
                    throw AnonymousClass001.A0P("No active bottom sheet is opened!");
                }
                if (z) {
                    AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyP);
                }
                AbstractC22359AkK.A1D(fragmentA0a, fragmentActivity.BH4());
                return C0Es.A00;
            case 16:
                C36624HaZ c36624HaZ2 = null;
                InterfaceC44543KyP interfaceC44543KyP3 = null;
                InterfaceC44543KyP interfaceC44543KyP4 = (InterfaceC44543KyP) this.A01;
                if (interfaceC44543KyP4 != null) {
                    c36624HaZ2 = (C36624HaZ) this.A00;
                    z2 = true;
                    interfaceC44543KyP3 = interfaceC44543KyP4;
                } else {
                    z2 = false;
                }
                NEW r12 = NEW.A00;
                String str3 = (String) NMy.A03.A0S();
                FragmentActivity fragmentActivity2 = str3 == null ? null : (FragmentActivity) r12.A00(str3);
                if (fragmentActivity2 == null) {
                    throw AnonymousClass001.A0P("No active consent flow is opened!");
                }
                C09Z c09z = (C09Z) fragmentActivity2.BH4().A0a("consent_dialog");
                if (c09z == null) {
                    throw AnonymousClass001.A0P("No active dialog is opened!");
                }
                if (z2) {
                    AbstractC36680HbT.A00(c36624HaZ2, C44871L9k.A01, interfaceC44543KyP3);
                }
                c09z.A0z();
                return C0Es.A00;
            case 17:
                List list2 = ((C44871L9k) this.A00).A00;
                if (list2.size() > 4 && (interfaceC44543KyPA01 = LDQ.A01(list2.get(4))) != null) {
                    C36443HSz c36443HSz = new C36443HSz();
                    c36443HSz.A04(false, 0);
                    AbstractC36680HbT.A00((C36624HaZ) this.A01, c36443HSz.A01(), interfaceC44543KyPA01);
                }
                return C0Es.A00;
            case 18:
                C25507Bxj.A09((C41681s6) this.A00, (EB9) this.A01);
                return C0Es.A00;
            case 19:
                C27049Co0 c27049Co0 = (C27049Co0) this.A01;
                obj = this.A00;
                C24750yX.A0G(obj, 0);
                set = c27049Co0.A00;
                set.remove(obj);
                return C0Es.A00;
            case 20:
                C27049Co0 c27049Co02 = (C27049Co0) AbstractC165627oS.A12(AbstractC22353AkE.A0A(this.A01), 83277);
                C22464Am4 c22464Am4 = new C22464Am4(this.A00, 47);
                c27049Co02.A00.add(c22464Am4);
                return AbstractC22352AkD.A0K(new C22688Apo(19, c22464Am4, c27049Co02));
            case 21:
                return new C22713AqE(this.A00, 9);
            case 22:
                ((FbFragmentActivity) this.A00).Co8((HTe) this.A01);
                return C0Es.A00;
            case 23:
                RsysSdkImpl rsysSdkImpl = (RsysSdkImpl) this.A01;
                ContextUtils.initialize(rsysSdkImpl.A00.getApplicationContext());
                return ((Function1) this.A00).invoke(rsysSdkImpl.A03);
            case 24:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 25:
                ((NOJ) C272118f.A01(132741)).A03 = new C47846MpH((C2JG) this.A00);
                return AbstractC165627oS.A0S(26);
            case 26:
                if (!((DetectController) this.A01).A01) {
                    return C17700kr.A00;
                }
                try {
                    return (List) C5I4.A03.A00(C18O.A0k(C1CO.A08(), 36886042427066011L), new C2WP(C5IV.A01));
                } catch (Exception unused) {
                    return AbstractC16250gj.A1H("0cae99152ff4bbe9acf1b5aec9776dd1831427680c3204e5c4719811c13bd652", "80cfccd77e2fdd9df004c1da3342b9ae7bfc8d186d135403f5877e5b73074067", "c8d28503437b41c847680650b98c676f2aee17e86ab516a34a4d22c95417d048");
                }
            case 27:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                Context contextA002 = AnonymousClass039.A00(c41681s6.A0C, FbFragmentActivity.class);
                if (contextA002 != null) {
                    AbstractC272018e.A05(132830);
                    C38689IVe.A07(c41681s6, "instant_avatars_cta_button", true);
                    JYF jyfA00 = AbstractC26576Cfz.A00(c41681s6);
                    FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA002);
                    c49312Nlr = (C49312Nlr) C28231Dh.A01(contextA002, 132829);
                    C24750yX.A0G(fbUserSessionA08, 0);
                    c49312Nlr.A03 = null;
                    ((AbstractC36448HTg) C273418w.A0D(c49312Nlr.A09)).A09(c49312Nlr.A02);
                    C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(c49312Nlr.A06);
                    String str4 = jyfA00.A07;
                    C24750yX.A0C(str4);
                    c42028Ju8.A01 = new AvatarScubaLoggerParams(jyfA00.A04, str4, XplatRemoteAsset.UNKNOWN, jyfA00.A06);
                    C273418w.A0G(c49312Nlr.A08);
                    C273418w.A0G(c49312Nlr.A06);
                }
                return C0Es.A00;
            case 28:
                obj3 = this.A00;
                C41681s6 c41681s62 = (C41681s6) obj3;
                contextA00 = AnonymousClass039.A00(c41681s62.A0C, FbFragmentActivity.class);
                if (contextA00 != null) {
                    C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                    C38689IVe.A07(c41681s62, "autogen_cta_button", false);
                    c41961JsW.A03(contextA00, AbstractC26576Cfz.A00(c41681s62));
                }
                return C0Es.A00;
            case 29:
                C38689IVe.A07((C41681s6) this.A00, "no_button", false);
                return C0Es.A00;
            case 30:
                Object obj5 = this.A01;
                boolean zA1X = C18N.A1X(C1CO.A08(), 36320068816879592L);
                obj3 = this.A00;
                if (zA1X) {
                    C41681s6 c41681s622 = (C41681s6) obj3;
                    contextA00 = AnonymousClass039.A00(c41681s622.A0C, FbFragmentActivity.class);
                    if (contextA00 != null) {
                    }
                } else {
                    C41681s6 c41681s63 = (C41681s6) obj3;
                    Context contextA003 = C41681s6.A00(c41681s63);
                    C22688Apo c22688Apo = new C22688Apo(28, c41681s63, obj5);
                    C22688Apo c22688Apo2 = new C22688Apo(29, c41681s63, obj5);
                    HT8 ht8 = new HT8(contextA003);
                    ht8.A0M(2132024230);
                    ht8.A05(2132024229);
                    ht8.A04();
                    DDF.A04(ht8, c22688Apo, 139, 2132024228);
                    DDF.A02(ht8, c22688Apo2, 140, 2132024227);
                }
                return C0Es.A00;
            case 31:
                C41681s6 c41681s64 = (C41681s6) this.A00;
                Context context = c41681s64.A0C;
                Context contextA004 = AnonymousClass039.A00(context, FbFragmentActivity.class);
                if (contextA004 != null) {
                    AbstractC272018e.A05(132830);
                    C24750yX.A0C(context);
                    C42028Ju8 c42028Ju82 = (C42028Ju8) C28231Dh.A01(context, 115562);
                    context.getApplicationContext().getPackageName();
                    C23239AzX c23239AzX = new C23239AzX();
                    c23239AzX.A07("raw_referrer_surface", "messenger_sticker_tab");
                    A00(c23239AzX, C18O.A0A(C42028Ju8.A01(c42028Ju82), "avatars_core_experience_instant_avatars_entry_point_impression"), c42028Ju82);
                    JYF jyfA002 = AbstractC26576Cfz.A00(c41681s64);
                    c49312Nlr = (C49312Nlr) C28231Dh.A01(contextA004, 132829);
                    C42028Ju8 c42028Ju83 = (C42028Ju8) C273418w.A0D(c49312Nlr.A06);
                    String str5 = jyfA002.A07;
                    C24750yX.A0C(str5);
                    c42028Ju83.A01 = new AvatarScubaLoggerParams(jyfA002.A04, str5, XplatRemoteAsset.UNKNOWN, jyfA002.A06);
                    AbstractC93754aD.A14(c49312Nlr.A00);
                    C273418w.A0G(c49312Nlr.A08);
                    C273418w.A0G(c49312Nlr.A06);
                }
                return C0Es.A00;
            case 32:
                Context contextA005 = C41681s6.A00((C41681s6) this.A00);
                C42028Ju8 c42028Ju84 = (C42028Ju8) C28231Dh.A01(contextA005, 115562);
                contextA005.getApplicationContext().getPackageName();
                C23238AzW c23238AzW = new C23238AzW();
                c23238AzW.A07("raw_referrer_surface", "messenger_sticker_tab");
                A00(c23238AzW, C18O.A0A(C42028Ju8.A01(c42028Ju84), "avatars_core_experience_instant_avatars_entry_point_exit"), c42028Ju84);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                C38689IVe.A06((C41681s6) this.A00, (FbUserSession) this.A01, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("richVideoPlayerEventBus");
            case 36:
                boolean z3 = ((BtX) this.A01).A04.A03.A2C;
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00;
                if (z3) {
                    abstractC36482HUz.A0L();
                } else {
                    abstractC36482HUz.A0R();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C23011AvP.A00(C25828CFs.A00, (C23011AvP) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                boolean z4 = false;
                if (((C24653BjG) this.A01).A05 && (bwo = (BWO) this.A00) != null && C18O.A1Y(bwo.A01, true)) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                LithoView lithoViewA0N = AbstractC22356AkH.A0N((Context) this.A00);
                ((ViewGroup) this.A01).addView(lithoViewA0N);
                return lithoViewA0N;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((C2JG) this.A00).A03(((C25115Bqi) this.A01).A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((Handler) this.A00).removeCallbacks((Runnable) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC26582Cg7.A00((InterfaceC144396ol) this.A01, (C137236bs) this.A00, null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C23193Ayl(this.A00, 4);
            case 44:
                C24928Bnh c24928Bnh = (C24928Bnh) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(c24928Bnh.A00.A01, null);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A0J = true;
                AbstractC22352AkD.A1F(c53gA0E);
                AbstractC165607oQ.A1J(c53gA0E, AbstractC165637oT.A05(c479229a2, 12.0d));
                ((HTF) c53gA0E).A07 = C8AF.A00(AbstractC165637oT.A05(c479229a2, 64.0d));
                ((HTF) c53gA0E).A0E = true;
                C2CA c2ca = new C2CA();
                c2ca.A07 = false;
                c2ca.A08 = true;
                ((HTF) c53gA0E).A06 = new C2C8(c2ca);
                C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                C53E c53eA06 = C53C.A06(c479229a2.A06);
                c53eA06.A2T(C24928Bnh.A03);
                c53eA06.A2R(c53fA0G);
                c53eA06.A0V(1.0f);
                c53eA06.A2S(interfaceC162197iLA01);
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A01;
                AbstractC22361AkM.A1D(c53eA06, C61692qy.A01(AbstractC22362AkN.A0d(AbstractC165647oU.A0Q(C61672qw.A00(null, num, 1.0f, 1), C0RG.A00, num, 100.0f, 0), c479229a2, 2132018758, 0), num, "android.widget.ImageView", 0), C0RG.A1G, new C22611AoV(c24928Bnh, 26), 2);
                return AbstractC165617oR.A0E(c53eA06);
            case 45:
                C24157BbG c24157BbG = (C24157BbG) this.A01;
                C479229a c479229a3 = (C479229a) this.A00;
                List list3 = (List) c24157BbG.A00.A00;
                int size = list3.size();
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        if (((BQA) it.next()).A04 && (i2 = i2 + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                    if (i2 != 0) {
                        i = R.plurals._name_removed__res_0x7f1200cb;
                        if (i2 == size) {
                            i = R.plurals._name_removed__res_0x7f1200cd;
                        }
                    } else {
                        i = R.plurals._name_removed__res_0x7f1200cc;
                    }
                }
                return AbstractC10760Rg.A0Z(AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c479229a3.A06), size, i), "  \u2219");
            case 46:
                C2JG c2jg = (C2JG) this.A00;
                if (AbstractC22352AkD.A0j(c2jg).length() == 0) {
                    ((C9NJ) this.A01).A04.A00 = new C206509qq(c2jg);
                }
                return AbstractC22352AkD.A0K(C29675DwU.A00(this.A01, 21));
            case 47:
                IO6 io6 = (IO6) this.A01;
                J0S j0s = io6.A08;
                if ((j0s instanceof C39051IfN) && (c39051IfN = (C39051IfN) j0s) != null && (c46408Lzd = c39051IfN.A00) != null) {
                    C479229a c479229a4 = (C479229a) this.A00;
                    C41998JtT c41998JtT = io6.A09;
                    Context contextA006 = AbstractC480329m.A00(c479229a4);
                    AbstractC272018e.A05(69398);
                    FbUserSession fbUserSession = c41998JtT.A09;
                    QuickPromotionDefinition quickPromotionDefinitionA00 = N63.A00(contextA006, fbUserSession, c46408Lzd);
                    if (quickPromotionDefinitionA00 != null) {
                        NM5.A02(((HTL) AbstractC272018e.A07(contextA006, 448)).A1H(contextA006, fbUserSession, AbstractC47223MeW.A00(contextA006, c46408Lzd), quickPromotionDefinitionA00.A05(), quickPromotionDefinitionA00, "12057"), null, null);
                    }
                }
                return AbstractC165627oS.A0S(29);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                D46 d46 = D46.A00;
                FbUserSession fbUserSession2 = ((IO6) this.A01).A04;
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                C24750yX.A0G(fbUserSession2, 0);
                AbstractC272018e.A05(83239);
                if (C18N.A1X(C1CO.A03(), 72341319577639690L)) {
                    boolean zA1P = AnonymousClass001.A1P(AbstractC22358AkJ.A04(contextA09), 2);
                    Resources resources = contextA09.getResources();
                    int i3 = R.integer._name_removed__res_0x7f0c000a;
                    if (zA1P) {
                        i3 = R.integer._name_removed__res_0x7f0c0039;
                    }
                    iA00 = resources.getInteger(i3);
                } else {
                    iA00 = d46.A00(contextA09, fbUserSession2);
                }
                return Integer.valueOf(iA00);
            case 49:
                return new C37551Hsk(C141816kF.A00(((IO6) this.A01).A04));
        }
    }
}
