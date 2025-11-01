package p000X;

import android.os.Parcelable;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarFragment;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.renderer.audio.voicetranscription.VoiceTranscriptionLearnMoreFragment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8rD */
/* loaded from: classes5.dex */
public final class C187118rD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f471$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187118rD(Object obj, int i) {
        super(1);
        this.f471$t = i;
        this.A00 = obj;
    }

    public static C187118rD A00(Object obj, int i) {
        return new C187118rD(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C112665Pu c112665Pu;
        GestureDetector gestureDetector;
        boolean zOnTouchEvent;
        Function2 function2;
        Photo photo;
        ViewGroup viewGroup;
        Function0 function0;
        C49412Fr c49412Fr;
        Object[] objArr;
        int i;
        float f;
        Object objValueOf;
        InterfaceC22072Af8 interfaceC22072Af8;
        InterfaceC164647mX interfaceC164647mX;
        boolean z;
        Set setKeySet;
        int i2;
        Function2 function22;
        View viewA00;
        C08Q c08q;
        C2JG c2jg;
        Boolean boolValueOf;
        boolean z2;
        C196659Ok c196659Ok;
        switch (this.f471$t) {
            case 0:
            case 47:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 1:
                A2C a2c = (A2C) this.A00;
                a2c.A0U = true;
                a2c.A0N = AbstractC12100Xa.A0g(a2c.A0K);
                LithoView lithoView = a2c.A04;
                if (lithoView != null) {
                    A2C.A00(lithoView, a2c, "", false);
                }
                LithoView lithoView2 = a2c.A05;
                if (lithoView2 != null) {
                    lithoView2.setVisibility(0);
                }
                a2c.A0V = false;
                a2c.A0W = false;
                a2c.A07.Bg7("reaction_tray_overreact", "enter_customize_reaction", null, null, null);
                if (!a2c.A0S && (viewGroup = a2c.A01) != null) {
                    viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(a2c.A02);
                    a2c.A0S = true;
                }
                return C0Es.A00;
            case 2:
                A2C a2c2 = (A2C) this.A00;
                ArrayList arrayListA0g = AbstractC12100Xa.A0g(a2c2.A0H.AjH());
                if (a2c2.A0U) {
                    a2c2.A0N = arrayListA0g;
                } else {
                    a2c2.A0K = arrayListA0g;
                }
                a2c2.A0V = true;
                A2C.A01(a2c2);
                return C0Es.A00;
            case 3:
                A2C a2c3 = (A2C) this.A00;
                if (a2c3.A0U) {
                    a2c3.A0K = AbstractC12100Xa.A0g(a2c3.A0N);
                    a2c3.A0Y = true;
                }
                boolean z3 = a2c3.A0V;
                boolean z4 = !C24750yX.areEqual(a2c3.A0K, a2c3.A0M);
                boolean z5 = a2c3.A0W;
                InterfaceC22284Aj4 interfaceC22284Aj4 = a2c3.A07;
                interfaceC22284Aj4.Bg7(AbstractC22351AkC.A00(673), "exit_customize_reaction", null, null, interfaceC22284Aj4.AVW(z3, z4, z5));
                List list = a2c3.A0L;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a2c3.A0C.A00(a2c3.A03, (Emoji) it.next());
                    }
                    list.clear();
                }
                C206589qy c206589qy = a2c3.A0B;
                if (c206589qy != null) {
                    c206589qy.A00.A1S();
                }
                return C0Es.A00;
            case 4:
                ((C94K) this.A00).A06.size();
                return C0Es.A00;
            case 5:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                ImmutableList immutableList = ((C196499Ns) this.A00).A02.A01;
                C24750yX.A0C(immutableList);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    String str = ((MessageReactionCount) it2.next()).A02;
                    if (!list2.contains(str) && str != null) {
                        arrayListA0t.add(str);
                    }
                }
                return AbstractC12100Xa.A0e(arrayListA0t, list2);
            case 6:
                C196419Nk c196419Nk = (C196419Nk) this.A00;
                c196419Nk.A03.CO5(c196419Nk.A07, c196419Nk.A06, (int) c196419Nk.A00);
                return C0Es.A00;
            case 7:
            case 8:
            case 9:
            default:
                ((C45441zC) this.A00).A00(Float.valueOf(C18N.A00(obj)));
                return C0Es.A00;
            case 10:
                function0 = ((ReactionsBarFragment) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 11:
                C10610Qo c10610Qo = (C10610Qo) obj;
                C24750yX.A0G(c10610Qo, 0);
                return new C1932099p(null, null, C54212bL.A00(C18N.A0w(c10610Qo.A01(), 1)), true, false);
            case 12:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C196659Ok c196659Ok2 = (C196659Ok) this.A00;
                objArr = new Object[]{c196659Ok2.A00};
                i = 47;
                c196659Ok = c196659Ok2;
                c49412Fr.A02(new C22461Am1(c196659Ok, i), objArr);
                return C0Es.A00;
            case 13:
                C0X0 c0x0BjJ = ((C196519Nu) this.A00).A07.BjJ();
                if (c0x0BjJ != null) {
                    new VoiceTranscriptionLearnMoreFragment().A0x(c0x0BjJ, "VoiceTranscriptionLearnMoreFragment");
                }
                return C0Es.A00;
            case 14:
                ((C09Z) this.A00).A0z();
                return C0Es.A00;
            case 15:
                String str2 = (String) obj;
                C8t8 c8t8 = (C8t8) this.A00;
                C4H5 c4h5 = c8t8.A01;
                if (c4h5 != null && c8t8.A03) {
                    AbstractC169187vW.A01(c4h5, str2, "audio", null, false);
                }
                return C0Es.A00;
            case 16:
                double dDoubleValue = ((Number) obj).doubleValue();
                C8tG c8tG = (C8tG) this.A00;
                C28051Cd c28051Cd = C8tG.A0X;
                InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
                if (interfaceC21908AcS != null) {
                    if (dDoubleValue == 0.0d) {
                        f = 100.0f;
                    } else if (dDoubleValue == 100.0d) {
                        f = 0.0f;
                    } else {
                        f = ((float) dDoubleValue) % 100.0f;
                        if (f > 0.0f && f < 100.0f) {
                            objValueOf = Float.valueOf(AbstractC187088rA.A02(interfaceC21908AcS) * (1.0f - (f / 100.0f)));
                        }
                        C8tG.A04(c8tG, f, AnonymousClass001.A07(objValueOf));
                        C8tG.A03(c8tG, f);
                    }
                    objValueOf = Long.valueOf(AbstractC187088rA.A02(interfaceC21908AcS));
                    C8tG.A04(c8tG, f, AnonymousClass001.A07(objValueOf));
                    C8tG.A03(c8tG, f);
                }
                return C0Es.A00;
            case 17:
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A00;
                Capabilities capabilities = Capabilities.A02;
                C6ER c6er = C6ER.A05;
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                return AbstractC165637oT.A0q(capabilities, c6er, abstractC187088rA);
            case 18:
                function0 = ((C195609Kh) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 19:
                C188528ud c188528ud = (C188528ud) this.A00;
                c188528ud.A01.CFA(c188528ud.A04);
                return C0Es.A00;
            case 20:
                C9MK c9mk = (C9MK) this.A00;
                C166937rL c166937rL = c9mk.A04;
                if (c166937rL != null) {
                    c166937rL.A00(c9mk.A05);
                }
                interfaceC22072Af8 = c9mk.A06;
                if (interfaceC22072Af8 != null) {
                    interfaceC164647mX = ((C131016Ek) c9mk.A05).A00;
                    z = c9mk.A07;
                    interfaceC22072Af8.BuD(new BTN(interfaceC164647mX, !z));
                }
                return C0Es.A00;
            case 21:
                C9MO c9mo = (C9MO) this.A00;
                if (!c9mo.A08) {
                    interfaceC22072Af8 = c9mo.A06;
                    interfaceC164647mX = ((C131016Ek) c9mo.A05).A00;
                    z = c9mo.A07;
                    interfaceC22072Af8.BuD(new BTN(interfaceC164647mX, !z));
                }
                return C0Es.A00;
            case 22:
                C207209sT c207209sT = ((C9M4) this.A00).A05;
                if (c207209sT != null && !c207209sT.A00) {
                    C9sP c9sP = c207209sT.A01.A00;
                    long jGenerateNewFlowId = AbstractC93744aC.A0O(c9sP.A01).generateNewFlowId(231347996);
                    Long lValueOf = Long.valueOf(jGenerateNewFlowId);
                    c9sP.A00 = lValueOf;
                    if (lValueOf != null) {
                        AbstractC93744aC.A0O(c9sP.A01).flowStartIfNotOngoing(jGenerateNewFlowId, new UserFlowConfig("THREAD_BIG_CARD", false));
                    }
                    Long l = c9sP.A00;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        C0M4 c0m4 = c9sP.A01.A00;
                        ((UserFlowLogger) c0m4.get()).flowMarkPoint(jLongValue, "THREAD_BIG_CARD_IMPRESSION");
                        ((UserFlowLogger) c0m4.get()).flowEndSuccess(jLongValue);
                        c9sP.A00 = null;
                    }
                    c207209sT.A00 = true;
                }
                return C0Es.A00;
            case 23:
            case 24:
                C9OL.A05((C9OL) this.A00);
                return C0Es.A00;
            case 25:
            case 26:
                C170877yM c170877yM = (C170877yM) obj;
                C24750yX.A0G(c170877yM, 0);
                ((C196329Nb) this.A00).A03.ARf(c170877yM.A01());
                return C0Es.A00;
            case 27:
                C201579hQ c201579hQ = ((C196329Nb) this.A00).A04.A06;
                if (c201579hQ != null) {
                    function0 = c201579hQ.A03;
                    function0.invoke();
                }
                return C0Es.A00;
            case 28:
                c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                gestureDetector = (GestureDetector) this.A00;
                zOnTouchEvent = gestureDetector.onTouchEvent(c112665Pu.A00());
                return Boolean.valueOf(zOnTouchEvent);
            case 29:
                C190398xt c190398xt = (C190398xt) this.A00;
                Map map = c190398xt.A08;
                if (map != null && (setKeySet = map.keySet()) != null) {
                    Iterator it3 = setKeySet.iterator();
                    while (it3.hasNext()) {
                        long jA07 = AnonymousClass001.A07(it3.next());
                        InterfaceC22180Ah9 interfaceC22180Ah9 = c190398xt.A02;
                        if (interfaceC22180Ah9 != null) {
                            interfaceC22180Ah9.BjZ(jA07);
                        }
                    }
                }
                return C0Es.A00;
            case 30:
                C4b5 c4b5 = (C4b5) obj;
                i2 = 0;
                C24750yX.A0G(c4b5, 0);
                function22 = ((C190398xt) this.A00).A0B;
                if (function22 != null) {
                    viewA00 = c4b5.A00();
                    function22.invoke(viewA00, Integer.valueOf(i2));
                }
                return C0Es.A00;
            case 31:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C189418w7 c189418w7 = (C189418w7) this.A00;
                function22 = c189418w7.A0I;
                if (function22 != null) {
                    viewA00 = c4b5A0F.A00();
                    i2 = c189418w7.A00;
                    function22.invoke(viewA00, Integer.valueOf(i2));
                }
                return C0Es.A00;
            case 32:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(new C52122Sr(C18N.A1Z(), 1), "updateState:PhotoMessageComponent.onTapToRetry");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                C196579Oa c196579Oa = (C196579Oa) this.A00;
                c196579Oa.A00.A00 = c112665Pu.A01();
                gestureDetector = c196579Oa;
                zOnTouchEvent = gestureDetector.onTouchEvent(c112665Pu.A00());
                return Boolean.valueOf(zOnTouchEvent);
            case 34:
                C1728385h c1728385h = (C1728385h) this.A00;
                String str3 = c1728385h.A0O;
                if (str3 != null && str3.length() != 0 && (c08q = c1728385h.A0T) != null) {
                    c08q.invoke(str3, c1728385h.A0P, AnonymousClass001.A0K(), null);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                String str4 = ((C1728385h) this.A00).A0O;
                if (str4 != null && str4.length() != 0) {
                    AnonymousClass861.A00(str4, "Overlay_Image_Invisible");
                }
                return C0Es.A00;
            case 36:
                c2jg = (C2JG) this.A00;
                boolValueOf = null;
                c2jg.A03(boolValueOf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 45:
                c2jg = (C2JG) this.A00;
                z2 = false;
                boolValueOf = Boolean.valueOf(z2);
                c2jg.A03(boolValueOf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C1728385h c1728385h2 = (C1728385h) this.A00;
                if (c1728385h2.A0E.A0K) {
                    AbstractC204039mO.A00("VitoPhotoMessageComponent", AnonymousClass001.A1S(c1728385h2.A0L));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(obj, 0);
                C1728385h c1728385h3 = (C1728385h) this.A00;
                function2 = c1728385h3.A0S;
                zOnTouchEvent = false;
                if (function2 != null) {
                    photo = c1728385h3.A0E;
                    zOnTouchEvent = AbstractC165627oS.A1V(AnonymousClass001.A1U(function2.invoke(photo, obj)) ? 1 : 0);
                }
                return Boolean.valueOf(zOnTouchEvent);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 44:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c2jg = (C2JG) this.A00;
                z2 = true;
                boolValueOf = Boolean.valueOf(z2);
                c2jg.A03(boolValueOf);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function0 = ((C195959Lq) this.A00).A03;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(obj, 0);
                C195959Lq c195959Lq = (C195959Lq) this.A00;
                function2 = c195959Lq.A04;
                zOnTouchEvent = false;
                if (function2 != null) {
                    photo = c195959Lq.A01;
                    zOnTouchEvent = AbstractC165627oS.A1V(AnonymousClass001.A1U(function2.invoke(photo, obj)) ? 1 : 0);
                }
                return Boolean.valueOf(zOnTouchEvent);
            case 46:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                BtT btT = (BtT) this.A00;
                objArr = new Object[]{btT.A04, btT.A05, btT.A03};
                i = 49;
                c196659Ok = btT;
                c49412Fr.A02(new C22461Am1(c196659Ok, i), objArr);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C9NK) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 49:
                ((C200749fl) this.A00).A07.invoke();
                return C0Es.A00;
        }
    }
}
