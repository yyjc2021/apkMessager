package p000X;

import android.animation.Animator;
import android.animation.TimeAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlV */
/* loaded from: classes6.dex */
public final class C22431AlV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f905$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22431AlV(int i, Object obj, Object obj2, boolean z) {
        super(0);
        this.f905$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A00() {
        C8UX c8ux;
        boolean z = this.A02;
        Function1 function1 = ((C80113nm) this.A01).A00;
        String str = ((CallParticipant) this.A00).userId;
        if (z) {
            C24750yX.A0B(str);
            C8UY c8uy = new C8UY();
            c8uy.A00 = str;
            c8ux = c8uy;
        } else {
            C24750yX.A0B(str);
            C8UX c8ux2 = new C8UX();
            c8ux2.A00 = str;
            c8ux = c8ux2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c8ux);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:289:0x028d A[PHI: r0
      0x028d: PHI (r0v75 kotlin.jvm.functions.Function0) = (r0v50 kotlin.jvm.functions.Function0), (r0v77 kotlin.jvm.functions.Function0) binds: [B:288:0x0278, B:282:0x026a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException {
        AbstractC37452Hqt abstractC37452Hqt;
        InterfaceC44176KsK interfaceC44176KsK;
        List list;
        Function0 function0;
        Integer num;
        C73 c73;
        boolean zA1X;
        Context context;
        Integer num2;
        int i;
        C23361B5h c23361B5h;
        Function0 c55321RfK;
        int i2;
        switch (this.f905$t) {
            case 0:
                View view = (View) this.A00;
                if (view != null) {
                    view.setElevation(0.0f);
                    boolean z = this.A02;
                    view.setTranslationZ(z ? 1.0f : 0.0f);
                    if (z) {
                        view.setBackground(null);
                    }
                }
                Animator animator = (Animator) this.A01;
                ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
                if (listeners != null) {
                    Iterator it = AbstractC12100Xa.A0m(listeners).iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationStart(animator);
                    }
                }
                return C0Es.A00;
            case 1:
                if (this.A02) {
                    IPP ipp = (IPP) this.A01;
                    TimeAnimator timeAnimator = ipp.A00;
                    timeAnimator.setTimeListener(new C42050Jub(ipp, (C45441zC) this.A00));
                    C0ID.A00(timeAnimator);
                }
                c55321RfK = new C55321RfK(this.A01, 38);
                return AbstractC22352AkD.A0K(c55321RfK);
            case 2:
                C2JG c2jg = (C2JG) this.A00;
                if (false == AbstractC165627oS.A1Y(c2jg) || !this.A02) {
                    return null;
                }
                c2jg.A02();
                return null;
            case 3:
                C137236bs c137236bs = (C137236bs) this.A00;
                String string = ((C146356sR) this.A01).getText().toString();
                AbstractC167517se.A02(c137236bs, new WriteWithAiEntryPointEvent(C70z.A02, string, string, 0, string.length(), true));
                if (this.A02) {
                    AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                    AbstractC167517se.A02(c137236bs, TextFieldExpandEvent.A00);
                }
                return C0Es.A00;
            case 4:
                if (this.A02) {
                    return C9OS.A05((C479229a) this.A00, (C9OS) this.A01);
                }
                return null;
            case 5:
                C25197Bs2 c25197Bs2 = (C25197Bs2) this.A01;
                c25197Bs2.A05.A0I(null, c25197Bs2.A04, this.A02, true, c25197Bs2.A0A);
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 6:
                DWX dwx = (DWX) this.A01;
                AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(dwx.A08), "nux_denied", 283784433);
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(dwx.A08);
                C74E c74e = (C74E) this.A00;
                C24750yX.A0G(c74e, 0);
                int iOrdinal = c74e.ordinal();
                if (iOrdinal == 1 || iOrdinal == 3) {
                    num = C0RG.A01;
                } else if (iOrdinal == 2) {
                    num = C0RG.A0C;
                } else {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    num = C0RG.A00;
                }
                c81093pfA0O.A0B(num, C0RG.A0C);
                dwx.A0J = false;
                if (this.A02) {
                    function0 = dwx.A0H;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return C0Es.A00;
            case 7:
                boolean z2 = !this.A02;
                c73 = (C73) this.A01;
                C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(c73.A05);
                AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A0Q), C45401z8.A05(c45401z8A0Q), "meta_default_voice_first_disabled_v2", z2);
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(c73.A04);
                C24750yX.A0G(c73.A08.getValue(), 0);
                C2J8.A08(C2ON.A0k, EnumC77263iL.A01, c2j8A0d, null, z2 ? "default_on_toggle_off" : "default_on_toggle_on", 37);
                C73.A01((LithoView) this.A00, c73);
                return C0Es.A00;
            case 8:
                c73 = (C73) this.A01;
                boolean z3 = !this.A02;
                C45401z8 c45401z8A0Q2 = AbstractC22357AkI.A0Q(c73.A05);
                c73.A08.getValue();
                AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A0Q2), C45401z8.A05(c45401z8A0Q2), "meta_ai_background_voice_enabled", z3);
                C73.A01((LithoView) this.A00, c73);
                return C0Es.A00;
            case 9:
                if (this.A02) {
                    C27859DAp c27859DAp = (C27859DAp) this.A01;
                    C27859DAp.A05(c27859DAp, (Function1) this.A00, c27859DAp.A0G.A01);
                } else {
                    AbstractC165617oR.A1Z((Function1) this.A00, false);
                }
                return C0Es.A00;
            case 10:
                C2JG c2jg2 = (C2JG) this.A00;
                C196369Nf c196369Nf = (C196369Nf) this.A01;
                DUE due = new DUE(c2jg2, c196369Nf, this.A02);
                c196369Nf.A02.CmX(due, C1DM.A5n);
                c55321RfK = new C29678DwX(34, c196369Nf, due);
                return AbstractC22352AkD.A0K(c55321RfK);
            case 11:
                C23361B5h c23361B5h2 = (C23361B5h) this.A01;
                if (C23361B5h.A05((Bundle) this.A00, c23361B5h2) && !this.A02) {
                    if (c23361B5h2.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    zA1X = C18N.A1X(C1CO.A08(), 36313544765807937L);
                    context = c23361B5h2.getContext();
                    num2 = C0RG.A00;
                    i = 1;
                    c23361B5h = c23361B5h2;
                    Me3.A00(context, new CED(i, c23361B5h, zA1X), num2);
                }
                return C0Es.A00;
            case 12:
                C24787BlQ c24787BlQ = (C24787BlQ) this.A01;
                if (c24787BlQ.A06 && !this.A02) {
                    context = AbstractC165617oR.A09(this.A00);
                    zA1X = C18N.A1X(C1CO.A08(), 36313544765807937L);
                    num2 = C0RG.A00;
                    i = 2;
                    c23361B5h = c24787BlQ;
                    Me3.A00(context, new CED(i, c23361B5h, zA1X), num2);
                }
                return C0Es.A00;
            case 13:
                if (this.A02) {
                    AbstractC272018e.A05(68508);
                    FbUserSession fbUserSession = ((C9OX) this.A01).A00;
                    Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                    C24750yX.A0G(fbUserSession, 0);
                    C6XW.A00((C6XW) AbstractC272018e.A07(contextA0A, 132832)).A03(fbUserSession, C5U1.A00, true);
                }
                i2 = 20;
                c55321RfK = new C8sD(i2);
                return AbstractC22352AkD.A0K(c55321RfK);
            case 14:
                AbstractC272018e.A05(69002);
                C149256xQ c149256xQ = (C149256xQ) this.A01;
                Context contextAZ5 = c149256xQ.AZ5();
                FbUserSession fbUserSessionAo4 = c149256xQ.Ao4();
                C147086td c147086td = new C147086td(fbUserSessionAo4, contextAZ5);
                C34781ei c34781eiA0P = AbstractC22357AkI.A0P(c149256xQ.A00);
                ThreadKey threadKeyBIw = c149256xQ.BIw();
                c34781eiA0P.A1T(AbstractC93744aC.A0n(threadKeyBIw));
                AbstractC272018e.A05(68014);
                C4H5 c4h5Adn = c149256xQ.Adn();
                InterfaceC875945w interfaceC875945wAmx = c149256xQ.Amx();
                C7rK c7rK = new C7rK(c149256xQ.Azf());
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) ((InterfaceC164847mr) this.A00).AzV().getValue();
                C21403ALj c21403ALj = C21403ALj.A00;
                C7rP c7rP = (C7rP) AbstractC272018e.A05(68526);
                InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.Ar1();
                C62082rd c62082rdAo0 = c149256xQ.Ao0();
                boolean z4 = this.A02;
                C74W c74w = new C74W(new AK8());
                C148056vG c148056vG = C148056vG.A00;
                return new C7rY(contextAZ5, c62082rdAo0, fbUserSessionAo4, threadKeyBIw, c74w, new C7rV(C21708AXv.A00), null, new C7rW(threadKeyBIw), c7rP, c4h5Adn, c148056vG, c148056vG, c148056vG, AKA.A00, new C166977rT(), c148056vG, interfaceC875945wAmx, c147086td, c7rK, c21403ALj, anonymousClass713, interfaceC90084IgAr1, z4);
            case 15:
                if (!this.A02) {
                    ((C8MN) C273418w.A0D(((C209079wl) this.A01).A02)).A05(new SingletonImmutableSet(((CallParticipant) this.A00).userId), null);
                }
                return C0Es.A00;
            case 16:
                A00();
                return C0Es.A00;
            case 17:
                AbstractC165637oT.A0n().A03(((C191188zH) AbstractC165627oS.A0m(((C197329Rf) this.A01).A08)).A01, this.A02 ? "GROUP_QUICK_FOLLOW_UP_BOTTOM_SHEET_DISMISS" : "QUICK_FOLLOW_UP_BOTTOM_SHEET_DISMISS");
                C208889wJ c208889wJ = (C208889wJ) this.A00;
                if (c208889wJ != null) {
                    C8G2.A05(c208889wJ.A01, c208889wJ.A00);
                }
                return C0Es.A00;
            case 18:
                return new DQ8((C479229a) this.A00, (C25114Bqh) this.A01, this.A02);
            case 19:
                if (!this.A02) {
                    return C17700kr.A00;
                }
                ImmutableList immutableList = ((C7MC) this.A00).A00;
                C131006Ej c131006Ej = (C131006Ej) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) it2.next();
                    C24750yX.A0F(abstractC187088rA);
                    arrayListA1R.add(new C131016Ek(abstractC187088rA, c131006Ej));
                }
                return arrayListA1R;
            case 20:
                DJQ djq = new DJQ();
                Context contextA0A2 = AbstractC22353AkE.A0A(this.A00);
                boolean z5 = this.A02;
                int i3 = 2;
                if (AbstractC22358AkJ.A04(contextA0A2) == 2) {
                    i3 = 4;
                } else if (z5) {
                    i3 = 3;
                }
                djq.A01 = i3;
                return djq.ACS();
            case 21:
                return C186848qi.A01(EnumC149266xR.A0G, new C7sG(), new C22430AlU(21, this.A00, this.A02));
            case 22:
                C140626hx c140626hx = (C140626hx) this.A01;
                InterfaceC90084Ig interfaceC90084IgAr12 = c140626hx.Ar1();
                C0K4 c0k4AzG = c140626hx.AzG();
                return new JX1(c140626hx.BIw(), (InterfaceC44356KvJ) AbstractC165607oQ.A14(this.A00), c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, interfaceC90084IgAr12, this.A02, c140626hx.BDt());
            case 23:
                C195569Kd c195569Kd = (C195569Kd) this.A01;
                boolean z6 = this.A02;
                C6X7 c6x7 = (C6X7) C272118f.A01(65813);
                EnumC113145Sj enumC113145Sj = c195569Kd.A01;
                AbstractC57692StS abstractC57692StS = AbstractC57692StS.$redex_init_class;
                int iOrdinal2 = enumC113145Sj.ordinal();
                if (iOrdinal2 == 10) {
                    return z6 ? new CGB(c6x7, 0.0f) : new CG8(c6x7, 0.0f);
                }
                if (iOrdinal2 != 12) {
                    return null;
                }
                return new CG9(c6x7, 0.0f);
            case 24:
                if (((C38556IPx) this.A01).A06 && this.A02) {
                    ((C120855mo) this.A00).A01(0, 0);
                }
                i2 = 49;
                c55321RfK = new C8sD(i2);
                return AbstractC22352AkD.A0K(c55321RfK);
            case 25:
                C40977Ja7 c40977Ja7 = (C40977Ja7) this.A00;
                C38580IQw c38580IQw = (C38580IQw) this.A01;
                return new C38557IPy(c38580IQw.A00, c38580IQw.A01, c38580IQw.A02, c38580IQw.A03, c38580IQw.A04, c40977Ja7, this.A02);
            case 26:
                if (this.A02) {
                    JH3.A00((R7F) this.A00);
                    ((C2JG) this.A01).A02();
                }
                return C0Es.A00;
            case 27:
                c55321RfK = new C22431AlV(26, this.A00, this.A01, this.A02);
                return AbstractC22352AkD.A0K(c55321RfK);
            case 28:
                if (!this.A02 || !(this.A00 instanceof C42829KNa)) {
                    return null;
                }
                abstractC37452Hqt = ((IKH) this.A01).A00;
                interfaceC44176KsK = KNR.A00;
                abstractC37452Hqt.A08(new C39548Iqp(interfaceC44176KsK));
                return null;
            case 29:
                if (!this.A02 || (list = (List) this.A00) == null) {
                    return null;
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (!(it3.next() instanceof KNB)) {
                            return null;
                        }
                    }
                }
                abstractC37452Hqt = ((IKH) this.A01).A00;
                interfaceC44176KsK = KNP.A00;
                abstractC37452Hqt.A08(new C39548Iqp(interfaceC44176KsK));
                return null;
            case 30:
                if (this.A02) {
                    ((C2JG) this.A00).A05(new C43986Kod(this.A01, 4));
                }
                function0 = ((C38498INr) this.A01).A08;
                if (function0 != null) {
                }
                return C0Es.A00;
            default:
                boolean z7 = this.A02;
                Handler handler = (Handler) this.A00;
                if (z7) {
                    handler.postDelayed(new RunnableC28684Df7((C2JG) this.A01), 500L);
                } else {
                    handler.removeCallbacksAndMessages(null);
                }
                c55321RfK = new C43745KkT(handler, 31);
                return AbstractC22352AkD.A0K(c55321RfK);
        }
    }
}
