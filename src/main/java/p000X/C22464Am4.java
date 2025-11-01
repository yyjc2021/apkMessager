package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.privacy.consent.bloks.messenger.MsgConsentFlowDialogFragment;
import com.facebook.push.fcm.FcmRegistrarFbJobIntentService;
import com.facebook.quickpromotion.p100ui.QpInterstitialChainActivity;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Am4 */
/* loaded from: classes6.dex */
public final class C22464Am4 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f935$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22464Am4(Object obj, int i) {
        super(0);
        this.f935$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer numValueOf;
        Function1 function1;
        EBA eba;
        C81443qI c81443qI;
        C2KO c2ko;
        BSc bSc;
        EnumC131656Hr enumC131656Hr;
        EnumC81693qi enumC81693qi;
        D3R d3r;
        String str;
        Object obj;
        switch (this.f935$t) {
            case 0:
            case 1:
                eba = ((C25228Bsf) this.A00).A0F;
                eba.CU7();
                return C0Es.A00;
            case 2:
                obj = ((C25228Bsf) this.A00).A0G;
                return obj == null ? "" : obj;
            case 3:
                C25228Bsf c25228Bsf = (C25228Bsf) this.A00;
                if (!c25228Bsf.A0J) {
                    c25228Bsf.A0F.CT4();
                }
                return C0Es.A00;
            case 4:
            case 16:
            default:
                return Integer.valueOf(AbstractC26561Cfk.A00(AbstractC22356AkH.A0x(this.A00)));
            case 5:
                C25002Bot c25002Bot = (C25002Bot) this.A00;
                c25002Bot.A04.C7E();
                c81443qI = c25002Bot.A02;
                c2ko = C2KO.A0k;
                bSc = c25002Bot.A03;
                enumC131656Hr = bSc.A01;
                enumC81693qi = EnumC81693qi.A06;
                C81443qI.A04(enumC81693qi, bSc.A00, enumC131656Hr, c2ko, c81443qI, null, null, null, null);
                return C0Es.A00;
            case 6:
            case 7:
                ((C25002Bot) this.A00).A04.CFs();
                return C0Es.A00;
            case 8:
                C25002Bot c25002Bot2 = (C25002Bot) this.A00;
                c25002Bot2.A04.CGR();
                c81443qI = c25002Bot2.A02;
                c2ko = C2KO.A0k;
                bSc = c25002Bot2.A03;
                enumC131656Hr = bSc.A01;
                enumC81693qi = EnumC81693qi.A09;
                C81443qI.A04(enumC81693qi, bSc.A00, enumC131656Hr, c2ko, c81443qI, null, null, null, null);
                return C0Es.A00;
            case 9:
                ((C25002Bot) this.A00).A04.CN4();
                return C0Es.A00;
            case 10:
                eba = ((C24747Bkm) this.A00).A02;
                eba.CU7();
                return C0Es.A00;
            case 11:
                DEc dEc = (DEc) this.A00;
                return new C27541Cwy((Handler) C273418w.A0D(dEc.A0B), C22663ApP.A01(dEc, 45), 100L);
            case 12:
                AbstractC22357AkI.A1V((InterfaceC880948m) AbstractC22354AkF.A0w(this.A00));
                return C0Es.A00;
            case 13:
                C27368CtZ.A00(null, (C27368CtZ) this.A00);
                return C0Es.A00;
            case 14:
                FbUserSession fbUserSession = ((C23345B4q) this.A00).A00;
                if (fbUserSession != null) {
                    return AbstractC29061Hl.A02(fbUserSession, 83211);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                C23345B4q c23345B4q = (C23345B4q) this.A00;
                LithoView lithoView = c23345B4q.A01;
                if (lithoView != null) {
                    return new DEU(AbstractC22352AkD.A0O(lithoView), c23345B4q.A0C);
                }
                throw AnonymousClass001.A0O();
            case 17:
                ((C2JG) this.A00).A03(AbstractC93734aB.A10());
                return C0Es.A00;
            case 18:
                TextView textView = (TextView) this.A00;
                textView.setTextColor(textView.getTextColors());
                return C0Es.A00;
            case 19:
                C39194Iih c39194Iih = (C39194Iih) this.A00;
                c39194Iih.A04 = false;
                c39194Iih.A0U();
                return C0Es.A00;
            case 20:
                C39194Iih c39194Iih2 = (C39194Iih) this.A00;
                c39194Iih2.A00 = 0;
                C39194Iih.A00(c39194Iih2, 0);
                return C0Es.A00;
            case 21:
                ((C39194Iih) this.A00).A0A.setOnClickListener(null);
                return C0Es.A00;
            case 22:
                ((View) this.A00).setContentDescription(null);
                return C0Es.A00;
            case 23:
                return C18N.A0t(((DX5) this.A00).A00, 2132033527);
            case 24:
                C23045Avy c23045Avy = (C23045Avy) this.A00;
                if (!C24750yX.areEqual(c23045Avy.A00, null)) {
                    c23045Avy.A00 = null;
                    c23045Avy.invalidate();
                }
                return C0Es.A00;
            case 25:
                ((C36894Hf4) this.A00).A01.A00 = null;
                return C0Es.A00;
            case 26:
                return C0Es.A00;
            case 27:
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) this.A00;
                R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
                if (r97 != null && (numValueOf = Integer.valueOf(r97.A02.Ahp())) != null && (function1 = viewOnAttachStateChangeListenerC54165QxU.A06) != null) {
                    function1.invoke(numValueOf);
                }
                return C0Es.A00;
            case 28:
                ((ViewOnAttachStateChangeListenerC54165QxU) this.A00).A00 = null;
                return C0Es.A00;
            case 29:
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU2 = (ViewOnAttachStateChangeListenerC54165QxU) this.A00;
                viewOnAttachStateChangeListenerC54165QxU2.A06 = null;
                viewOnAttachStateChangeListenerC54165QxU2.A0L.A00();
                return C0Es.A00;
            case 30:
                ((ViewOnAttachStateChangeListenerC54165QxU) this.A00).A05 = null;
                return C0Es.A00;
            case 31:
                obj = ((MsgConsentFlowDialogFragment) this.A00).A01;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
            case 32:
                C37771HxB c37771HxB = (C37771HxB) this.A00;
                String str2 = C37771HxB.__redex_internal_original_name;
                C40186J4a c40186J4a = c37771HxB.A02;
                if (c40186J4a == null) {
                    str = "promptDisplayParameter";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                obj = c40186J4a.A00;
                if (obj == null && (obj = c37771HxB.A03) == null) {
                    throw AnonymousClass001.A0O();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return C273418w.A0D((C273418w) this.A00);
            case 34:
                return C273418w.A0D((C273418w) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0NH c0nhA0O = C18P.A0O();
                C072009u c072009u = C072009u.A00;
                Context context = FbInjector.A02;
                if (context != null) {
                    return new C072109v(context, c0nhA0O, c072009u, null);
                }
                C11M.A01(context);
                throw C0RU.createAndThrow();
            case 36:
                C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
                FbInjector.A02.getApplicationContext();
                C07870Cq c07870CqA02 = c07890Cs.A02();
                C24750yX.A0C(c07870CqA02);
                return c07870CqA02.A00(AbstractC22353AkE.A08(FbInjector.A02), AbstractC10760Rg.A0Z("rti.mqtt.", AbstractC07930Cw.A01(C0RG.A04)));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((C32141Yf) C273418w.A0D(((FcmRegistrarFbJobIntentService) this.A00).A03)).A01(EnumC32161Yh.FCM);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C50722Lj c50722Lj = (C50722Lj) C272118f.A01(67578);
                FbUserSession fbUserSession2 = ((C26125CSw) this.A00).A00;
                C24750yX.A0G(fbUserSession2, 1);
                return c50722Lj.A0D(fbUserSession2, null, 415481558);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                NM5.A02((NM5) this.A00, null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((NM5) this.A00).A06(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(131684);
                QpInterstitialChainActivity qpInterstitialChainActivity = (QpInterstitialChainActivity) this.A00;
                FbUserSession fbUserSession3 = qpInterstitialChainActivity.A00;
                if (fbUserSession3 != null) {
                    CVZ cvz = new CVZ();
                    cvz.A01 = fbUserSession3;
                    cvz.A00 = qpInterstitialChainActivity;
                    cvz.A06 = qpInterstitialChainActivity;
                    cvz.A02 = C273518x.A00(131685);
                    cvz.A04 = C273318u.A00(66216);
                    cvz.A05 = C273318u.A00(448);
                    cvz.A03 = C273518x.A00(131703);
                    d3r = cvz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return d3r;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                NLf.A00((NLf) this.A00).A04();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((FbFragmentActivity) this.A00).getIntent().getParcelableExtra("qp_trigger");
            case 44:
                return AbstractC165617oR.A0l((Fragment) this.A00, 99380);
            case 45:
                C38512IOf c38512IOf = (C38512IOf) this.A00;
                InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
                c38512IOf.A00.removeCallbacksAndMessages(null);
                return C0Es.A00;
            case 46:
                EB9 eb9 = (EB9) this.A00;
                if (eb9 != null) {
                    eb9.CV7();
                }
                return C0Es.A00;
            case 47:
                D3R d3r2 = (D3R) this.A00;
                InterfaceC880948m interfaceC880948m = d3r2.A04;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                D3R.A01(d3r2, true);
                List list = d3r2.A03;
                if (list != null) {
                    Object objA0T = AbstractC12100Xa.A0T(list, AbstractC08010Dg.A00);
                    C27188CqJ c27188CqJ = d3r2.A01;
                    if (c27188CqJ != null) {
                        c27188CqJ.A00.A03(objA0T);
                    }
                    if (objA0T != null) {
                        D3R.A00(d3r2);
                    } else {
                        D3R.A01(d3r2, false);
                    }
                } else {
                    C26567Cfq c26567Cfq = d3r2.A02;
                    FbUserSession fbUserSession4 = d3r2.A00;
                    C27471Cvf c27471Cvf = new C27471Cvf(d3r2);
                    C24750yX.A0G(fbUserSession4, 0);
                    C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23796BMb.class, null, "FBInstantGamesHorizonAvatarExpressionQuery", null, "fbandroid", null, 950851203, 0, 1642657112L, 1642657112L, false, true));
                    Executor executorA10 = AbstractC22358AkJ.A10();
                    FbInjector.A00();
                    C1E6.A0E(new C28533DcN(c27471Cvf, c26567Cfq, 30), AbstractC93744aC.A0T(fbUserSession4, c84793wtA0F), executorA10);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                FbUserSession fbUserSession5 = ((C195399Jm) this.A00).A00;
                C24750yX.A0G(fbUserSession5, 1);
                D3R d3r3 = new D3R();
                d3r3.A00 = fbUserSession5;
                d3r3.A02 = new C26567Cfq();
                d3r = d3r3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d3r;
            case 49:
                return C18N.A1X(((C27190CqL) this.A00).A01, 72343166414038664L) ? EnumC25926CJy.A03 : EnumC25926CJy.A04;
        }
    }
}
