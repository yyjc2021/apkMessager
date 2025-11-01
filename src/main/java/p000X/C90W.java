package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Vibrator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionList;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListHeader;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.RedactedString;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import com.facebook.rsys.turnallocation.msys.gen.TurnAllocationMsysProxy;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.90W */
/* loaded from: classes5.dex */
public final class C90W extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f615$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C90W(int i, Object obj, Object obj2) {
        super(0);
        this.f615$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x01ac  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        Function0 function0;
        Handler handlerA0I;
        Runnable as8;
        C8JB c8jbA0h;
        C8JC c8jc;
        EffectItem effectItemA01;
        C92Q c92q;
        String str;
        boolean z;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        ViewModelProvider.Factory defaultViewModelProviderFactory;
        Object objInvoke;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        Object objInvoke2;
        switch (this.f615$t) {
            case 1:
            case 6:
                Function0 function02 = (Function0) this.A00;
                return (function02 == null || (objInvoke = function02.invoke()) == null) ? ((Fragment) this.A01).requireActivity().getDefaultViewModelCreationExtras() : objInvoke;
            case 2:
            case 7:
            case 9:
            case 10:
            case 27:
            case 47:
            default:
                Function0 function03 = (Function0) this.A00;
                if (function03 != null && (objInvoke2 = function03.invoke()) != null) {
                    return objInvoke2;
                }
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) AbstractC165607oQ.A14(this.A01);
                return (!(viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwner) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
            case 3:
            case 28:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ViewModelStoreOwner viewModelStoreOwner2 = (ViewModelStoreOwner) AbstractC165607oQ.A14(this.A00);
                return (!(viewModelStoreOwner2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwner2) == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? ((Fragment) this.A01).getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            case 4:
                AbstractC272018e.A05(147953);
                FbUserSession fbUserSession = ((C23110AxH) this.A01).A00;
                if (fbUserSession != null) {
                    return new C27356CtK(fbUserSession, (Context) this.A00);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A01;
                C51q c51q = msgrQuicksnapComposerFragment.A08;
                if (c51q != null) {
                    c51q.AHf(new M0k(this.A00, msgrQuicksnapComposerFragment, 1), MsgrQuicksnapComposerFragment.A0Q);
                }
                return C0Es.A00;
            case 8:
                ReactionsContextMenuPresenter reactionsContextMenuPresenter = (ReactionsContextMenuPresenter) this.A01;
                C205909pl c205909pl = reactionsContextMenuPresenter.A06;
                MenuDialogItem menuDialogItem = (MenuDialogItem) this.A00;
                C24750yX.A0F(menuDialogItem);
                Object obj = reactionsContextMenuPresenter.A04.A02;
                AC9 ac9 = c205909pl.A00.A09;
                if (ac9 != null) {
                    ac9.CEl(menuDialogItem, obj);
                }
                return C0Es.A00;
            case 11:
                C9KP c9kp = (C9KP) this.A01;
                if (C18N.A1X(AbstractC165617oR.A0Q(c9kp.A02.A01), 72341426951887759L)) {
                    ((C189208vl) C272118f.A01(69570)).A01(c9kp.A00, c9kp.A01.A02.A02, EnumC51004OiO.A0J, (VideoPlayerParams) this.A00, C88d.A0F, EnumC189278vs.A0n, false);
                }
                return AbstractC165627oS.A0S(24);
            case 12:
                AbstractC272018e.A05(147974);
                return new C92P(((C189978xB) this.A01).A00, (Context) this.A00);
            case 13:
                Context context = (Context) this.A00;
                C273318u.A05(context, 164107);
                return new C190388xs((FbUserSession) this.A01, context);
            case 14:
                return Integer.valueOf(C41601rw.A02.A03(((C479229a) this.A00).A06.A0C, EnumC41571rt.A2S));
            case 15:
                AbstractC272018e.A05(69358);
                C25242Bsv c25242Bsv = (C25242Bsv) this.A01;
                return GFW.A00((Context) this.A00, AbstractC165607oQ.A0C(c25242Bsv.A02), C8J1.A01(c25242Bsv));
            case 16:
                JY9 jy9 = (JY9) this.A01;
                if (jy9 != null) {
                    jy9.A05.A01();
                }
                ((C2JG) this.A00).A05(new C22819AsD(jy9, 10));
                return C0Es.A00;
            case 17:
                C03R c03r = (C03R) this.A01;
                return new C2JO(new C90W(16, this.A00, c03r != null ? c03r.second : null));
            case 18:
                AbstractC272018e.A05(69357);
                View view = (View) this.A01;
                return C27711D0w.A00((Context) this.A00, AbstractC175878It.A01(view, "HaloSettingsView"), C8J1.A01(view));
            case 19:
                String strA01 = AbstractC65092x8.A01((Context) this.A00, ((C22572Anr) this.A01).A07);
                C24750yX.A0C(strA01);
                return strA01;
            case 20:
                AbstractC272018e.A05(69351);
                return new C9AI(((C30465EOp) this.A01).A01, (Context) this.A00);
            case 21:
                C8BY c8byA0v = AbstractC165627oS.A0v(((C209079wl) this.A01).A00);
                String str2 = ((CallParticipant) this.A00).userId;
                C24750yX.A0B(str2);
                c8byA0v.A0l(str2);
                return C0Es.A00;
            case 22:
                C2JG c2jg = (C2JG) this.A00;
                C8r3 c8r3 = (C8r3) c2jg.A00();
                C1075453g c1075453g = (C1075453g) this.A01;
                AbstractC42311tU.A00();
                c8r3.A0Z((InterfaceC21975AdY) c1075453g.A00);
                return new C2JO(new EGH(c2jg, 47));
            case 23:
                if (((C22820AsE) this.A01).A03) {
                    z = AbstractC165627oS.A1Y((C2JG) this.A00) ? false : true;
                }
                return Boolean.valueOf(z);
            case 24:
                String str3 = ((C22820AsE) this.A01).A02;
                C479229a c479229a = (C479229a) this.A00;
                return new AnonymousClass984(AbstractC480329m.A00(c479229a), AbstractC175878It.A00(AbstractC480329m.A00(c479229a), "ScreenSharingDrawerPluginView"), str3);
            case 25:
                AbstractC272018e.A05(147960);
                return new C197299Rc(AbstractC175878It.A01((View) this.A01, "HaloDrawerPagerView"), (Context) this.A00);
            case 26:
                C193629Bu c193629Bu = (C193629Bu) this.A01;
                C208889wJ c208889wJ = c193629Bu.A05;
                if (c208889wJ != null) {
                    C8G2.A02(c208889wJ.A01);
                }
                if (((C9I5) this.A00).A03) {
                    C193629Bu.A07(c193629Bu);
                } else {
                    C193629Bu.A08(c193629Bu, false);
                }
                return C0Es.A00;
            case 29:
                AbstractC272018e.A05(164151);
                ExpressionList expressionList = (ExpressionList) this.A01;
                float f = RecyclerView.A1F;
                return new C176208Kl(expressionList.A04, (Context) this.A00);
            case 30:
                AbstractC272018e.A05(164153);
                return new C8Km(AbstractC165607oQ.A0C(((ExpressionListHeader) this.A01).A07), (Context) this.A00);
            case 31:
                C176158Ke c176158Ke = ((C9NF) this.A01).A00;
                Integer numA00 = ((AbstractC200809ft) this.A00).A00();
                C24750yX.A0G(numA00, 0);
                C78343kV.A03.A05("EffectBarPresenter", AbstractC10760Rg.A0Z("onButtonClicked: ", AbstractC203059k8.A00(numA00)), new Object[0]);
                Vibrator vibrator = c176158Ke.A00;
                if (vibrator == null) {
                    str = "vibrator";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC185038n3.A00(vibrator, -1, 10L);
                AbstractC165627oS.A0d(c176158Ke.A08).BpI();
                if (numA00 != C0RG.A0C || !C176158Ke.A00(c176158Ke).A0E()) {
                    String strA012 = C176158Ke.A01(numA00);
                    C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(c176158Ke.A0K);
                    if (!C191188zH.A04(c191188zH)) {
                        AbstractC165637oT.A0n().A04(c191188zH.A01, "effects_entry_point_tap", strA012);
                    }
                }
                int iIntValue = numA00.intValue();
                if (iIntValue == 0) {
                    InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(((C199389bP) C273418w.A0D(c176158Ke.A0E)).A00);
                    if (interfaceC22260AigA00 != null) {
                        interfaceC22260AigA00.Ci4();
                    }
                    c8jbA0h = AbstractC165627oS.A0h(c176158Ke.A0G);
                    c8jc = C8JC.A06;
                } else {
                    if (iIntValue != 3) {
                        if (iIntValue == 1) {
                            InterfaceC22260Aig interfaceC22260AigA002 = C8QT.A00(((C199389bP) C273418w.A0D(c176158Ke.A0E)).A00);
                            if (interfaceC22260AigA002 != null) {
                                interfaceC22260AigA002.Ci5();
                            }
                            AbstractC165627oS.A0h(c176158Ke.A0G).A0H();
                        } else if (iIntValue != 2) {
                            if (iIntValue != 4) {
                                throw C18N.A16();
                            }
                            EffectItem effectItem = C176158Ke.A00(c176158Ke).A05;
                            String str4 = effectItem != null ? ((BaseItem) effectItem).A09 : null;
                            C0M4 c0m4 = c176158Ke.A0F.A00;
                            EffectItem effectItem2 = ((C175608Hp) c0m4.get()).A01;
                            if (C24750yX.areEqual(str4, effectItem2 != null ? ((BaseItem) effectItem2).A09 : null)) {
                                c92q = C92Q.A04;
                                effectItemA01 = c92q.A01();
                                ((C8HY) C273418w.A0D(c176158Ke.A0C)).A01(c176158Ke.A04, new A26(C186998qy.A00(effectItemA01)));
                            } else {
                                effectItemA01 = ((C175608Hp) c0m4.get()).A01;
                                ((C8HY) C273418w.A0D(c176158Ke.A0C)).A01(c176158Ke.A04, new A26(C186998qy.A00(effectItemA01)));
                            }
                        } else if (C176158Ke.A00(c176158Ke).A0E()) {
                            c92q = C92Q.A05;
                            effectItemA01 = c92q.A01();
                            ((C8HY) C273418w.A0D(c176158Ke.A0C)).A01(c176158Ke.A04, new A26(C186998qy.A00(effectItemA01)));
                        } else {
                            effectItemA01 = (EffectItem) AbstractC12100Xa.A0V(C176158Ke.A00(c176158Ke).A07(C8I3.TOUCH_UP));
                            ((C8HY) C273418w.A0D(c176158Ke.A0C)).A01(c176158Ke.A04, new A26(C186998qy.A00(effectItemA01)));
                        }
                        return C0Es.A00;
                    }
                    InterfaceC22260Aig interfaceC22260AigA003 = C8QT.A00(((C199389bP) C273418w.A0D(c176158Ke.A0E)).A00);
                    if (interfaceC22260AigA003 != null) {
                        interfaceC22260AigA003.Ci4();
                    }
                    c8jbA0h = AbstractC165627oS.A0h(c176158Ke.A0G);
                    c8jc = C8JC.A05;
                }
                c8jbA0h.A0I(c8jc);
                return C0Es.A00;
            case 32:
                C197389Rl c197389Rl = (C197389Rl) this.A00;
                handlerA0I = AbstractC93754aD.A0I(c197389Rl.A0V);
                as8 = new AS7((C207909tq) this.A01, c197389Rl);
                handlerA0I.post(as8);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C197389Rl c197389Rl2 = (C197389Rl) this.A00;
                handlerA0I = AbstractC93754aD.A0I(c197389Rl2.A0V);
                as8 = new AS8((C207909tq) this.A01, c197389Rl2);
                handlerA0I.post(as8);
                return C0Es.A00;
            case 34:
                AbstractC272018e.A05(147921);
                return new C38818IaX(AbstractC175878It.A01((View) this.A01, C18M.A00(790)), (Context) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC272018e.A05(69355);
                View view2 = (View) this.A01;
                return C209999yu.A00((Context) this.A00, AbstractC175878It.A01(view2, "GradientCallBackgroundViewV2"), C8J1.A01(view2));
            case 36:
                int iBJu = ((C4Lg) this.A00).BJu();
                C197609Tn c197609Tn = (C197609Tn) this.A01;
                ((View) c197609Tn.A09.getValue()).setBackground(AbstractC165637oT.A0D(c197609Tn, new int[]{iBJu, iBJu}));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((LiveData) this.A00).removeObserver((Observer) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0X0 c0x0BH4 = ((C8GB) this.A01).A01.BH4();
                C24750yX.A0C(c0x0BH4);
                Fragment fragment = (Fragment) this.A00;
                C0A7 c0a7 = new C0A7(c0x0BH4);
                c0a7.A0L(fragment);
                c0a7.A09();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((Function0) this.A01).invoke();
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                List list = ((AbstractC191338zW) this.A01).A02;
                function0 = (Function0) this.A00;
                if (list.remove(function0)) {
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ViewerContext viewerContext = (ViewerContext) this.A00;
                NetworkSession networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
                if (networkSessionA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                TurnAllocationProxy turnAllocationProxyCreate = TurnAllocationMsysProxy.CProxy.create(networkSessionA01, new RedactedString(viewerContext.mAuthToken));
                C24750yX.A0C(turnAllocationProxyCreate);
                return turnAllocationProxyCreate;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((C177218Ro) C273418w.A0D(((OrcaRsysSdk) this.A01).A08)).A02();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C8SH c8sh = ((OrcaRsysSdk) this.A01).A0C;
                if (c8sh != null) {
                    c8sh.A00((C90h) this.A00);
                }
                return C0Es.A00;
            case 44:
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A01;
                C8SH c8sh2 = orcaRsysSdk.A0C;
                if (c8sh2 != null) {
                    c8sh2.A01(((InterfaceC186928qq) this.A00).Awk());
                }
                orcaRsysSdk.A0M.remove(((InterfaceC186928qq) this.A00).Awk());
                return C0Es.A00;
            case 45:
                C25234Bsl c25234Bsl = (C25234Bsl) this.A01;
                C29T c29t = C25234Bsl.A06;
                String str5 = c25234Bsl.A02.A09;
                if (str5 != null) {
                    C2H4 c2h4 = (C2H4) this.A00;
                    A1L a1l = A1L.A00;
                    FbUserSession fbUserSession2 = c25234Bsl.A00;
                    Context contextA00 = C41681s6.A00(c2h4.A00);
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str5);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    a1l.A00(contextA00, uriA04, fbUserSession2, null, null);
                }
                return C0Es.A00;
            case 46:
                LithoView lithoView = (LithoView) this.A00;
                C24750yX.A0G(lithoView, 0);
                lithoView.A11(null);
                return C0Es.A00;
            case 49:
                C78 c78 = (C78) this.A01;
                InterfaceC875145m interfaceC875145m = c78.A03;
                if (interfaceC875145m.Baj()) {
                    interfaceC875145m.Coh(AbstractC22351AkC.A00(407));
                }
                ((A28) C273418w.A0D(c78.A06)).A02((FbUserSession) this.A00, AbstractC93734aB.A0B(c78.A00));
                return C0Es.A00;
        }
    }
}
