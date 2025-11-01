package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewManager;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import dalvik.annotation.optimization.NeverInline;
import java.text.BreakIterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AnX */
/* loaded from: classes6.dex */
public final class C22552AnX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f963$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22552AnX(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(0);
        this.f963$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A05 = obj4;
        this.A00 = obj5;
        this.A01 = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws PendingIntent.CanceledException {
        String str;
        Activity activity;
        Window window;
        Window window2;
        Window window3;
        C143036mS c143036mS;
        Context context;
        C0X0 c0x0;
        Function0 function0;
        Function0 c22392Aks;
        ThreadKey threadKey;
        C2ON c2on;
        Executor executorA0E;
        Runnable runnableC28858Dhv;
        C2JG c2jg;
        int i;
        long jA08;
        int[] iArr;
        LithoScrollView lithoScrollView;
        Animator animator;
        switch (this.f963$t) {
            case 0:
                Context context2 = (Context) this.A00;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) this.A02;
                C24750yX.A0G(anonymousClass473, 0);
                AbstractC42014Jtp.A01(context2, (LifecycleOwner) this.A03, (InterfaceC44163Ks7) this.A04, anonymousClass473, imagineEditCanvasParams, new KO1(anonymousClass473), (KON) this.A05, C43886Kmw.A00);
                return C0Es.A00;
            case 1:
                c143036mS = (C143036mS) AbstractC165617oR.A0o(this.A00);
                context = (Context) this.A02;
                c0x0 = (C0X0) this.A03;
                function0 = (Function0) this.A04;
                c22392Aks = new C22392Aks(this.A01, 5);
                threadKey = (ThreadKey) this.A05;
                c2on = C2ON.A0Q;
                c143036mS.A0M(context, c0x0, c2on, threadKey, function0, c22392Aks);
                return C0Es.A00;
            case 2:
                C479229a c479229a = (C479229a) this.A04;
                Context contextA00 = AbstractC480329m.A00(c479229a);
                C25169Bra c25169Bra = (C25169Bra) this.A05;
                int[] iArr2 = C25169Bra.A06;
                return new C27336Csu(contextA00, (C27768D3d) this.A02, new C22445All(this.A00, 3), C22408Al8.A08(this.A03, c25169Bra, 15), new C22732Aqe(4, c479229a, c25169Bra, this.A01), AbstractC165637oT.A05(c479229a, c25169Bra.A02.A06));
            case 3:
                C25185Brq c25185Brq = (C25185Brq) this.A05;
                ThreadCustomization threadCustomization = c25185Brq.A04;
                boolean zA1Z = (threadCustomization == null || (str = threadCustomization.A01) == null) ? false : AbstractC22353AkE.A1Z(str);
                C2JG c2jg2 = (C2JG) this.A02;
                AbstractC22355AkG.A1P(c2jg2, zA1Z);
                C2JG c2jg3 = (C2JG) this.A01;
                C113975Wi c113975Wi = (C113975Wi) this.A00;
                AbstractC22355AkG.A1P(c2jg3, C25185Brq.A06(c113975Wi, c25185Brq));
                AbstractC22355AkG.A1P((C2JG) this.A03, !c25185Brq.A01.isSet());
                ((C2JG) this.A04).A05(new C22732Aqe(39, c2jg2, c25185Brq, c113975Wi));
                return null;
            case 4:
                D9D d9d = (D9D) this.A04;
                ((Executor) d9d.A0A.getValue()).execute(new RunnableC28812DhB((MemoryViewModel) this.A02, (C27337Csw) this.A05, d9d));
                executorA0E = (Executor) d9d.A0B.getValue();
                runnableC28858Dhv = new RunnableC28858Dhv((Context) this.A01, d9d, (MigColorScheme) this.A00, (C93834aM) this.A03);
                executorA0E.execute(runnableC28858Dhv);
                return C0Es.A00;
            case 5:
                C26938Cm1 c26938Cm1 = (C26938Cm1) this.A04;
                C30311EHq c30311EHq = (C30311EHq) this.A05;
                FbUserSession fbUserSession = c30311EHq.A04;
                ((C34351GJl) C273418w.A0D(c26938Cm1.A00)).A01(EnumC81693qi.A1Y, C2KN.A05, C2KO.A05, C2KS.A06, new MessengerStoryViewerLoggerData(c30311EHq.A01, (Long) this.A03, Long.valueOf(((MontageCard) this.A02).A03), null, AbstractC93754aD.A0A((Number) this.A01), false));
                Context context3 = (Context) this.A00;
                C24750yX.A0F(context3);
                C5QQ c5qq = (C5QQ) AbstractC29061Hl.A04(context3, fbUserSession, 49653);
                executorA0E = C273418w.A0E(c30311EHq.A07);
                runnableC28858Dhv = new HCU(c30311EHq, c5qq);
                executorA0E.execute(runnableC28858Dhv);
                return C0Es.A00;
            case 6:
                C26938Cm1 c26938Cm12 = (C26938Cm1) this.A04;
                C30311EHq c30311EHq2 = (C30311EHq) this.A05;
                long jA0A = AbstractC93754aD.A0A((Number) this.A01);
                EnumC143056mU enumC143056mU = c30311EHq2.A01;
                Long l = (Long) this.A03;
                MontageCard montageCard = (MontageCard) this.A02;
                ((C34351GJl) C273418w.A0D(c26938Cm12.A00)).A01(EnumC81693qi.A0O, C2KN.A05, C2KO.A05, C2KS.A06, new MessengerStoryViewerLoggerData(enumC143056mU, l, Long.valueOf(montageCard.A03), null, jA0A, false));
                String str2 = montageCard.A0K;
                if (str2 == null) {
                    C18960nH.A0E("MontageViewerUploadStatusController", "offlineCardId is null");
                    return C0Es.A00;
                }
                executorA0E = C273418w.A0E(c30311EHq2.A07);
                runnableC28858Dhv = new RunnableC36086HEc((Context) this.A00, montageCard, c30311EHq2, str2);
                executorA0E.execute(runnableC28858Dhv);
                return C0Es.A00;
            case 7:
                C27179CqA c27179CqA = (C27179CqA) this.A00;
                C1073352k c1073352k = c27179CqA.A01;
                PendingIntent pendingIntent = c27179CqA.A00;
                if (pendingIntent != null) {
                    try {
                        pendingIntent.send();
                    } catch (PendingIntent.CanceledException e) {
                        c1073352k.A0g.Bet("notif_processing", AbstractC10760Rg.A1C("[In-app] Failed to launch thread view from notification -- encountered PendingIntent.CanceledException, ", e));
                    }
                }
                C27355CtJ c27355CtJ = (C27355CtJ) this.A05;
                try {
                    ((ViewManager) this.A04).removeView((View) this.A02);
                } catch (IllegalArgumentException e2) {
                    C18960nH.A0H("InAppNotificationController", "[In-app] encountered exception when trying to remove notification view from WindowManager.", e2);
                }
                c27355CtJ.A00 = null;
                c27355CtJ.A01 = null;
                ((C111525Ku) C273418w.A0D(c27355CtJ.A07)).A02(EnumC111545Kw.NOTIF_CLICKED, (FbUserSession) this.A01, (MessagingNotification) this.A03, true);
                return C0Es.A00;
            case 8:
                InterfaceC30122E9i interfaceC30122E9i = (InterfaceC30122E9i) this.A04;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.CcV(false);
                    interfaceC30122E9i.C7A(C1CQ.CAN_REQUEST);
                }
                D9W.A01((FbUserSession) this.A03, C1CQ.CAN_REQUEST, (User) this.A05);
                E81 e81 = (E81) this.A00;
                if (e81 != null) {
                    e81.BoH(true);
                }
                InterfaceC30148EAi interfaceC30148EAi = (InterfaceC30148EAi) this.A02;
                if (interfaceC30148EAi != null) {
                    interfaceC30148EAi.BtB();
                }
                return C0Es.A00;
            case 9:
                InterfaceC30122E9i interfaceC30122E9i2 = (InterfaceC30122E9i) this.A04;
                if (interfaceC30122E9i2 != null) {
                    interfaceC30122E9i2.CcV(false);
                }
                InterfaceC30148EAi interfaceC30148EAi2 = (InterfaceC30148EAi) this.A02;
                if (interfaceC30148EAi2 != null) {
                    interfaceC30148EAi2.C77();
                }
                if (interfaceC30122E9i2 != null) {
                    interfaceC30122E9i2.C7A(C1CQ.OUTGOING_REQUEST);
                }
                D9W.A01((FbUserSession) this.A03, C1CQ.OUTGOING_REQUEST, (User) this.A05);
                E81 e812 = (E81) this.A00;
                if (e812 != null) {
                    e812.BoH(true);
                }
                return C0Es.A00;
            case 10:
                AnonymousClass625.A05((Handler) this.A04, (C1075453g) this.A03, (C1075453g) this.A01, (C1075453g) this.A00, (C1075453g) this.A02);
                return C0Es.A00;
            case 11:
                Context context4 = ((C479229a) this.A03).A06.A0C;
                View decorView = null;
                if (context4 instanceof Activity) {
                    activity = (Activity) context4;
                    if (activity != null && (window3 = activity.getWindow()) != null) {
                        decorView = window3.getDecorView();
                    }
                } else {
                    activity = null;
                }
                if (((C25228Bsf) this.A05).A0C.A08) {
                    if (activity != null && (window2 = activity.getWindow()) != null) {
                        window2.setSoftInputMode(48);
                    }
                    if (decorView != null) {
                        C03G c03g = (C03G) this.A01;
                        C0B9.A00(decorView, new K2T(this.A02, this.A04, 0));
                        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) c03g.element;
                        if (onGlobalLayoutListener != null) {
                            decorView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                } else {
                    if (decorView != null) {
                        AbstractC22352AkD.A1V(this.A00, decorView);
                    }
                    if (activity != null && (window = activity.getWindow()) != null) {
                        window.setSoftInputMode(16);
                    }
                }
                return AbstractC22352AkD.A0K(C29679DwY.A00(decorView, this.A00, 47));
            case 12:
                AnonymousClass463 anonymousClass463 = (AnonymousClass463) this.A05;
                AbstractC62992t9 abstractC62992t9A02 = AnonymousClass463.A02((Context) this.A01, (FbUserSession) this.A02, anonymousClass463, (RtcCallStartParams) this.A03);
                C273418w.A0J(anonymousClass463.A0K, new C90X(this.A00, this.A04, 12), abstractC62992t9A02);
                return abstractC62992t9A02;
            case 13:
                c143036mS = (C143036mS) this.A03;
                C137236bs c137236bs = (C137236bs) this.A00;
                context = c137236bs.A00;
                c0x0 = (C0X0) this.A02;
                function0 = (Function0) this.A04;
                c22392Aks = C29675DwU.A00(c137236bs, 18);
                threadKey = (ThreadKey) this.A05;
                c2on = (C2ON) this.A01;
                c143036mS.A0M(context, c0x0, c2on, threadKey, function0, c22392Aks);
                return C0Es.A00;
            case 14:
                C140626hx c140626hx = (C140626hx) this.A05;
                return new C188048ta((MigColorScheme) this.A00, (InterfaceC22133AgJ) this.A02, c140626hx.Amx(), (C2YN) this.A03, c140626hx.AqS(), ((InterfaceC22349AkA) c140626hx.A07).Af7(), (AbstractC187958sr) this.A04, (InterfaceC22078AfE) AbstractC22353AkE.A0t(this.A01));
            case 15:
                C9OK c9ok = (C9OK) this.A05;
                RunnableC28782Dgh runnableC28782Dgh = c9ok.A06 ? null : new RunnableC28782Dgh((C2JG) this.A01, c9ok);
                C1075453g c1075453g = (C1075453g) this.A00;
                c1075453g.A01(runnableC28782Dgh);
                C1075453g c1075453g2 = (C1075453g) this.A02;
                c1075453g2.A01(new RunnableC28893DiU((C2JG) this.A03, (C2JG) this.A04, (C2JG) this.A01, c9ok, runnableC28782Dgh));
                return AbstractC22352AkD.A0K(new C187348rc(30, c1075453g2, c1075453g, c9ok));
            case 16:
                return C38575IQr.A05((C45441zC) this.A00, (C45441zC) this.A02, (C45441zC) this.A03, (C45441zC) this.A04, C0RG.A00, (List) this.A01);
            case 17:
                return C38575IQr.A05((C45441zC) this.A00, (C45441zC) this.A02, (C45441zC) this.A03, (C45441zC) this.A04, C0RG.A01, (List) this.A01);
            case 18:
                Object obj = this.A05;
                Object obj2 = this.A00;
                Object obj3 = this.A02;
                Object obj4 = this.A03;
                Object obj5 = this.A04;
                Object obj6 = this.A01;
                return new JR3(new C22552AnX(16, obj3, obj4, obj5, obj, obj2, obj6), new C22552AnX(17, obj3, obj4, obj5, obj, obj2, obj6));
            case 19:
                Object obj7 = this.A03;
                Object obj8 = this.A02;
                HUP hup = new HUP(29, obj8, obj7);
                C41681s6 c41681s6 = ((C479229a) this.A04).A06;
                Object objA0M = c41681s6.A0M(C40301J8w.class);
                if (objA0M == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40301J8w c40301J8w = (C40301J8w) objA0M;
                Object objA0M2 = c41681s6.A0M(KKJ.class);
                if (objA0M2 != null) {
                    return new C41968Jsf((C41870Jqq) this.A01, c40301J8w, new C43748KkW(obj7, 13), new C43748KkW(hup, 14), new C22428AlS(37, objA0M2, this.A00, hup, obj8));
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 20:
                C41870Jqq c41870Jqq = (C41870Jqq) this.A02;
                c41870Jqq.A02("login_home_page_shown", "", C05A.A0E());
                String strA00 = AbstractC36434HSp.A00(228);
                AbstractC41130Jcf.A01(strA00);
                ((IMJ) this.A05).A01.run();
                C41968Jsf c41968Jsf = (C41968Jsf) this.A00;
                Context context5 = (Context) this.A01;
                C24750yX.A0G(context5, 0);
                AnonymousClass001.A09().post(new RunnableC43035KVj(context5, c41968Jsf));
                C479229a c479229a2 = (C479229a) this.A04;
                Object obj9 = this.A03;
                AbstractC41130Jcf.A00(c479229a2, c41870Jqq, c41968Jsf, strA00, new C43748KkW(obj9, 15), new C43748KkW(obj9, 16));
                return C0Es.A00;
            case 21:
                C2H4 c2h4 = (C2H4) this.A02;
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
                Integer num2 = C0RG.A01;
                C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
                IQR iqr = (IQR) this.A05;
                C2JG c2jg4 = (C2JG) this.A01;
                C479229a c479229a3 = (C479229a) this.A03;
                Object obj10 = this.A04;
                Object obj11 = this.A00;
                C41681s6 c41681s62 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                C39457IpL c39457IpL = iqr.A04;
                String str3 = c39457IpL.A07;
                c2h4A0V.A00(new C38593IRk(AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), C0RG.A0C, E3E.A00), new C41769JnE(str3, str3, c39457IpL.A0A, null, AbstractC165627oS.A1Y(c2jg4), false, false, true), C29629Dvk.A00, new C43751KkZ(9, obj11, obj10), C29630Dvl.A00, C29631Dvm.A00, E3W.A00));
                return AbstractC165617oR.A0J(AbstractC41946JsF.A01(iqr.A01, c479229a3, c39457IpL, iqr.A08), c41681s62, c2h4A0V, c29xA00);
            case 22:
                C29Y c29y2 = C29X.A02;
                C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 0.0f, 1);
                Integer num3 = C0RG.A0C;
                C29X c29xA002 = C61672qw.A00(c29xA0S, num3, 0.0f, 1);
                C28u c28u = C28u.CENTER;
                Integer num4 = C0RG.A00;
                C29X c29xA0a = AbstractC22362AkN.A0a(AbstractC22362AkN.A0g(C61692qy.A01(c29xA002, num4, c28u, 1), C0RG.A0N, true), AbstractC165607oQ.A0s(num3, 0, AbstractC22358AkJ.A07()), num4, 0);
                C479229a c479229a4 = (C479229a) this.A04;
                C2JG c2jg5 = (C2JG) this.A02;
                C45441zC c45441zC = (C45441zC) this.A03;
                C2JG c2jg6 = (C2JG) this.A00;
                C45441zC c45441zC2 = (C45441zC) this.A01;
                C41681s6 c41681s63 = c479229a4.A06;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                c2h4A0V2.A00(IOU.A05(c45441zC, c2h4A0V2, AbstractC22352AkD.A0q(c2jg5)));
                c2h4A0V2.A00(IOU.A05(c45441zC2, c2h4A0V2, AbstractC22352AkD.A0q(c2jg6)));
                return C2H5.A07(c41681s63, c2h4A0V2, c29xA0a);
            case 23:
                Object obj12 = this.A00;
                InterfaceC44183KsR interfaceC44183KsR = (InterfaceC44183KsR) this.A01;
                Function1 function1 = (Function1) this.A05;
                Function1 function12 = (Function1) this.A04;
                Function0 function02 = (Function0) this.A03;
                Function0 function03 = (Function0) this.A02;
                C18Q.A0J(0, obj12, function1, function12, function02);
                C24750yX.A0G(function03, 5);
                C39646Isa c39646Isa = new C39646Isa();
                AbstractC22362AkN.A19(c39646Isa, "fragment_props", obj12);
                c39646Isa.A05 = function1;
                c39646Isa.A04 = function12;
                c39646Isa.A02 = function03;
                c39646Isa.A03 = function02;
                c39646Isa.A01 = interfaceC44183KsR;
                AbstractC41947JsH.A00 = c39646Isa;
                return c39646Isa;
            default:
                C1075453g c1075453g3 = (C1075453g) this.A00;
                AbstractC22361AkM.A1K(c1075453g3);
                C2JG c2jg7 = (C2JG) this.A02;
                String strA0q = AbstractC22352AkD.A0q(c2jg7);
                C25183Bro c25183Bro = (C25183Bro) this.A05;
                String str4 = c25183Bro.A05;
                c2jg7.A03(str4);
                if (!AbstractC18140lj.A0d(str4, strA0q, false) || strA0q.length() == 0) {
                    JLH jlh = c25183Bro.A04;
                    if (jlh != null && (lithoScrollView = jlh.A00) != null) {
                        lithoScrollView.A0N(33);
                    }
                    c2jg = (C2JG) this.A01;
                    c2jg.A03(0);
                    AbstractC22352AkD.A1U(this.A03, 0);
                    AbstractC22352AkD.A1U(this.A04, 0);
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str4);
                    int i2 = 0;
                    while (characterInstance.next() != -1) {
                        i2++;
                    }
                    i = i2 + 5;
                    jA08 = c25183Bro.A01 * i;
                    iArr = new int[]{0, 0};
                } else {
                    BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                    characterInstance2.setText(str4);
                    int i3 = 0;
                    while (characterInstance2.next() != -1) {
                        i3++;
                    }
                    i = i3 + 5;
                    BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
                    characterInstance3.setText(strA0q);
                    int i4 = 0;
                    while (characterInstance3.next() != -1) {
                        i4++;
                    }
                    c2jg = (C2JG) this.A01;
                    if (AbstractC165627oS.A08(c2jg) > i4) {
                        Integer numValueOf = Integer.valueOf(i4);
                        c2jg.A03(numValueOf);
                        AbstractC22352AkD.A1U(this.A03, numValueOf);
                    }
                    int iMin = Math.min(AbstractC165627oS.A08(c2jg), i4);
                    jA08 = c25183Bro.A01 * (i - AbstractC165627oS.A08(c2jg));
                    iArr = new int[]{iMin, 0};
                }
                iArr[1] = i;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                valueAnimatorOfInt.setDuration(jA08);
                C22808As2.A01(valueAnimatorOfInt, c2jg, 24);
                valueAnimatorOfInt.addListener(new C23006AvK(c25183Bro, 4));
                c1075453g3.A01(valueAnimatorOfInt);
                if (c25183Bro.A07 && (animator = (Animator) AbstractC22352AkD.A0m(c1075453g3)) != null) {
                    C0ID.A00(animator);
                }
                return AbstractC22352AkD.A0K(new HZH(c1075453g3, 13));
        }
    }
}
