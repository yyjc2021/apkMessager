package p000X;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Choreographer;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ListPopupWindow;
import androidx.compose.p002ui.layout.WindowInsetsRulers;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.quickpromotion.chatentity.plugins.logging.chatentitythreadinlinevideoplayerlogging.ChatEntityThreadInlineVideoPlayerLoggingImplementation;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kku */
/* loaded from: classes8.dex */
public final class C43772Kku extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2585$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43772Kku(int i, Object obj, Object obj2) {
        super(1);
        this.f2585$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:584:0x02a7, code lost:
    
        if (r7 != (-1)) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x077e, code lost:
    
        throw p000X.AnonymousClass001.A0P("No matching autofill data found");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:621:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x04e6  */
    /* JADX WARN: Type inference failed for: r10v25, types: [X.Kzx] */
    /* JADX WARN: Type inference failed for: r10v27, types: [X.MPf] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context;
        ComponentCallbacks componentCallbacks;
        int i;
        View viewA01;
        boolean zA1W;
        AbstractC58758TcA abstractC58758TcA;
        TUX tux;
        Function1 function1;
        boolean z;
        C2JG c2jg;
        Object objA0g;
        C7c1 c6ju;
        C6IC c6icA07;
        String str;
        Function1 function12;
        boolean z2;
        Function1 function13;
        Object obj2;
        Object obj3;
        List listUnmodifiableList;
        switch (this.f2585$t) {
            case 0:
                throw AnonymousClass001.A0R("setName");
            case 1:
                ((AbstractC58758TcA) obj).A06((TUX) this.A00, ((C56423S5v) this.A01).A00, 0, 0);
                return C0Es.A00;
            case 2:
                abstractC58758TcA = (AbstractC58758TcA) obj;
                tux = (TUX) this.A00;
                function1 = ((S63) this.A01).A00;
                AbstractC58758TcA.A00(abstractC58758TcA, tux);
                tux.A0X(function1, 0.0f, C58542TMw.A00(0 << 32, tux.A02));
                return C0Es.A00;
            case 3:
                abstractC58758TcA = (AbstractC58758TcA) obj;
                tux = (TUX) this.A00;
                function1 = ((S64) this.A01).A09;
                AbstractC58758TcA.A00(abstractC58758TcA, tux);
                tux.A0X(function1, 0.0f, C58542TMw.A00(0 << 32, tux.A02));
                return C0Es.A00;
            case 4:
                L0F l0f = (L0F) obj;
                S67 s67 = (S67) this.A01;
                if (s67.A00.A02.Atu() > 0) {
                    C58715TbS c58715TbS = (C58715TbS) l0f;
                    c58715TbS.A02 = true;
                    AbstractC56446S6v abstractC56446S6v = c58715TbS.A03;
                    InterfaceC60153UAx interfaceC60153UAxA0a = abstractC56446S6v.A0a();
                    if (c58715TbS.A00 == 9223372034707292159L) {
                        c58715TbS.A00 = AbstractC57428Sn7.A00(interfaceC60153UAxA0a.Beg(0L));
                        c58715TbS.A01 = interfaceC60153UAxA0a.BEH();
                    }
                    abstractC56446S6v.A0c().A0Y.A01();
                    long jBEH = interfaceC60153UAxA0a.BEH();
                    AbstractC56237Ryl abstractC56237Ryl = ((RunnableC37414Hq7) this.A00).A01;
                    int i2 = (int) (jBEH >> 32);
                    int iA07 = AbstractC36437HSs.A07(jBEH);
                    WindowInsetsRulers[] windowInsetsRulersArr = AbstractC41557JjZ.A02;
                    for (int i3 = 0; i3 < 9; i3++) {
                        WindowInsetsRulers windowInsetsRulers = windowInsetsRulersArr[i3];
                        Object objA04 = abstractC56237Ryl.A04(windowInsetsRulers);
                        C24750yX.A0F(objA04);
                        JUV juv = (JUV) objA04;
                        AbstractC41557JjZ.A00(windowInsetsRulers.AhV(), l0f, i2, iA07, juv.A00);
                        if (AnonymousClass001.A1U(juv.A07.getValue())) {
                            AbstractC41557JjZ.A00(juv.A09, l0f, i2, iA07, juv.A02);
                            AbstractC41557JjZ.A00(juv.A0A, l0f, i2, iA07, juv.A03);
                        }
                        AbstractC41557JjZ.A00(windowInsetsRulers.AyA(), l0f, i2, iA07, juv.A01);
                    }
                    C56376S3v c56376S3v = s67.A00.A00;
                    int i4 = c56376S3v.A00;
                    if (i4 != 0) {
                        Object[] objArr = c56376S3v.A01;
                        for (int i5 = 0; i5 < i4; i5++) {
                            MutableState mutableState = (MutableState) objArr[i5];
                            InterfaceC44635Kzu interfaceC44635Kzu = (InterfaceC44635Kzu) s67.A00.A03.get(i5);
                            Rect rect = (Rect) mutableState.getValue();
                            l0f.Cjj(interfaceC44635Kzu.Avv(), rect.left);
                            l0f.Cjj(interfaceC44635Kzu.BKH(), rect.top);
                            l0f.Cjj(interfaceC44635Kzu.BB5(), rect.right);
                            l0f.Cjj(interfaceC44635Kzu.AcI(), rect.bottom);
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                context = (Context) this.A01;
                Context applicationContext = context.getApplicationContext();
                componentCallbacks = (TWR) this.A00;
                applicationContext.registerComponentCallbacks(componentCallbacks);
                i = 1;
                return new K2H(context, componentCallbacks, i);
            case 6:
                context = (Context) this.A01;
                Context applicationContext2 = context.getApplicationContext();
                componentCallbacks = (TWQ) this.A00;
                applicationContext2.registerComponentCallbacks(componentCallbacks);
                i = 2;
                return new K2H(context, componentCallbacks, i);
            case 7:
                C44063Kq2 c44063Kq2 = (C44063Kq2) this.A01;
                Object obj4 = this.A00;
                synchronized (c44063Kq2.A08) {
                    c44063Kq2.A01.remove(obj4);
                }
                return C0Es.A00;
            case 8:
                ((K2I) this.A01).A00.removeFrameCallback((Choreographer.FrameCallback) this.A00);
                return C0Es.A00;
            case 9:
                View view = (View) obj;
                Object obj5 = this.A00;
                C22397Akx c22397Akx = new C22397Akx(view.getNextFocusForwardId(), 1);
                View view2 = view;
                View view3 = null;
                while (true) {
                    viewA01 = AbstractC41001JaY.A01(view, view3, c22397Akx);
                    if (viewA01 == null && view != obj5) {
                        Object parent = view.getParent();
                        if (parent != null && (parent instanceof View)) {
                            view = (View) parent;
                            view3 = view2;
                            view2 = view;
                        }
                    }
                }
                viewA01 = null;
                zA1W = C18O.A1W(viewA01, this.A01);
                return Boolean.valueOf(zA1W);
            case 10:
                C57127Sew c57127Sew = (C57127Sew) obj;
                C58603TZb c58603TZb = (C58603TZb) this.A01;
                if (!c58603TZb.A04) {
                    Lifecycle lifecycle = c57127Sew.A00.getLifecycle();
                    Function2 function2 = (Function2) this.A00;
                    c58603TZb.A03 = function2;
                    if (c58603TZb.A02 == null) {
                        c58603TZb.A02 = lifecycle;
                        lifecycle.addObserver(c58603TZb);
                    } else if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                        c58603TZb.A00.Cxg(AbstractC58461THe.A01(new C22476AmG(4, c58603TZb, function2), 1330788943, true));
                    }
                }
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                ((InterfaceC880948m) this.A01).ADv(null);
                ((InterfaceC89424Fb) this.A00).DGA(obj);
                return C0Es.A00;
            case 12:
                List listA0x = AbstractC22355AkG.A0x(obj);
                Object obj6 = ((RecyclerView) this.A00).A0H;
                C24750yX.A0K(obj6, "null cannot be cast to non-null type com.bloks.components.bkcomponentsavatareditorautogenmediagallery.PhotoViewHolder.Listener");
                ((InterfaceC44596KzG) obj6).AEb(listA0x);
                return C0Es.A00;
            case 13:
                List listA0x2 = AbstractC22355AkG.A0x(obj);
                Object obj7 = ((RecyclerView) this.A00).A0H;
                C24750yX.A0K(obj7, "null cannot be cast to non-null type com.bloks.components.bkcomponentsavatareditorautogenmediagallery.PhotoViewHolder.Listener");
                ((InterfaceC44596KzG) obj7).Cp1(listA0x2);
                ((C39354Inb) this.A01).Cp1(listA0x2);
                return C0Es.A00;
            case 14:
                List list = (List) obj;
                C37526HsL c37526HsL = (C37526HsL) this.A00;
                int i6 = JK1.A01;
                C24750yX.A0F(list);
                C24750yX.A0G(list, 1);
                if (!list.isEmpty()) {
                    List list2 = c37526HsL.A02;
                    int size = list2.size();
                    if (!(AbstractC12100Xa.A0W(list) instanceof C37636HuB) || list.size() != 1) {
                        if (AbstractC12100Xa.A0W(list2) instanceof C37636HuB) {
                            AbstractC11850Vz.A04(list2);
                        }
                        list2.addAll(list);
                        ((C4K7) c37526HsL).A01.A02(size, list.size());
                        if (list2.size() >= i6) {
                            z = true;
                        }
                        JK1.A04 = z;
                    }
                    JK1.A00((Context) this.A01);
                    z = false;
                    JK1.A04 = z;
                }
                return C0Es.A00;
            case 15:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, new C29039Dm1(this.A00, this.A01, null, 0, zA1U), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
                return C0Es.A00;
            case 16:
                c2jg = (C2JG) this.A01;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    JU7 ju7 = ((C58347TAy) this.A00).A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = ju7.A03;
                    c1ye.A05(AbstractC22351AkC.A00(166), "logInlineVideoImpression");
                    try {
                        if (JU7.A00(ju7)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC22351AkC.A00(69), "logInlineVideoImpression");
                            try {
                                try {
                                    ChatEntityThreadInlineVideoPlayerLoggingImplementation chatEntityThreadInlineVideoPlayerLoggingImplementation = ju7.A04;
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(343));
                                    if (c62112rgA0A.isSampled()) {
                                        String str2 = chatEntityThreadInlineVideoPlayerLoggingImplementation.A02;
                                        if (str2 == null) {
                                            str2 = "-1";
                                        }
                                        c62112rgA0A.A7f("entity_id", str2);
                                        c62112rgA0A.A6X(C18M.A00(44), Long.valueOf(MKB.SINGLETON_QUICK_PROMOTION.mValue));
                                        c62112rgA0A.A6Z("extra", C18O.A0x(TraceFieldType.VideoId, chatEntityThreadInlineVideoPlayerLoggingImplementation.A03));
                                        AbstractC165637oT.A19(c62112rgA0A, chatEntityThreadInlineVideoPlayerLoggingImplementation.A01);
                                        c62112rgA0A.Beo();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        }
                        c1ye.A00();
                        objA0g = C18N.A0g();
                        c2jg.A03(objA0g);
                    } catch (Throwable th) {
                        c1ye.A00();
                        throw th;
                    }
                }
                return C0Es.A00;
            case 17:
                C2KK c2kk = (C2KK) obj;
                C24750yX.A0G(c2kk, 0);
                IO2 io2 = (IO2) this.A01;
                float f = c2kk.A00;
                float f2 = c2kk.A01;
                C167227rv c167227rvA07 = AbstractC165627oS.A0z().A07(C7Zh.A00(io2.A09, io2.A0A), io2.A0B);
                C6IX c6ixA06 = c167227rvA07.A06();
                if (c6ixA06 != null) {
                    boolean z3 = c6ixA06.A00();
                    if (((int) ((f * f2) / 100.0f)) < 50) {
                        if (z3) {
                            c6ju = new C6IF(EnumC105054wK.A09);
                            c6icA07 = c167227rvA07.A07();
                            if (c6icA07 != null) {
                                c6icA07.A0A(c6ju);
                            }
                        }
                    } else if (!z3) {
                        c6ju = new C6JU(EnumC105054wK.A09, -1);
                        c6icA07 = c167227rvA07.A07();
                        if (c6icA07 != null) {
                        }
                    }
                }
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj, 0);
                InterfaceC44333Kut interfaceC44333Kut = ((C36626Hab) this.A01).A00;
                int i7 = ((HTZ) this.A00).A04;
                C48866NcN c48866NcN = new C48866NcN(obj, 0);
                C42647KFq c42647KFq = new C42647KFq();
                c42647KFq.A00 = i7;
                c42647KFq.A01 = c48866NcN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44333Kut.ARg(c42647KFq);
                return C0Es.A00;
            case 19:
                C23059AwH c23059AwH = (C23059AwH) obj;
                C24750yX.A0G(c23059AwH, 0);
                HTZ htz = (HTZ) this.A00;
                Object obj8 = this.A01;
                c23059AwH.A05 = new L73(19, obj8, htz);
                c23059AwH.A03 = new L73(20, obj8, htz);
                c23059AwH.A04 = new L73(21, obj8, htz);
                c23059AwH.setFocusable(htz.getBoolean(46, true));
                return C0Es.A00;
            case 20:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                View.OnClickListener onClickListener = ((C25039BpU) this.A01).A01;
                View viewA00 = c4b5A0F.A00();
                if (onClickListener != null) {
                    onClickListener.onClick(viewA00);
                }
                return C0Es.A00;
            case 21:
                C123565ri c123565ri = (C123565ri) obj;
                C24750yX.A0G(c123565ri, 0);
                View.OnFocusChangeListener onFocusChangeListener = ((C25039BpU) this.A01).A02;
                View view4 = c123565ri.A00;
                if (view4 == null) {
                    str = "view";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                boolean z4 = c123565ri.A01;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(view4, z4);
                }
                return C0Es.A00;
            case 22:
                C1087959a c1087959a = ((C36978HgS) this.A01).A00;
                HTZ htz2 = c1087959a.A01;
                C118825ig c118825ig = c1087959a.A00;
                InterfaceC44543KyP interfaceC44543KyP = c1087959a.A02;
                if (interfaceC44543KyP != null) {
                    C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz2);
                    c36443HSzA0k.A03(c118825ig);
                    AbstractC36766Hcw.A03(htz2, c118825ig, c36443HSzA0k, interfaceC44543KyP);
                }
                return C0Es.A00;
            case 23:
                JRR jrr = (JRR) obj;
                C24750yX.A0G(jrr, 0);
                C0U5 c0u5 = jrr.A02;
                if (c0u5 != null) {
                    View view5 = jrr.A00;
                    if (view5 != null) {
                        AccessibilityEvent accessibilityEvent = jrr.A01;
                        if (accessibilityEvent != null) {
                            c0u5.A0U(view5, accessibilityEvent);
                            AccessibilityEvent accessibilityEvent2 = jrr.A01;
                            if (accessibilityEvent2 != null) {
                                if (accessibilityEvent2.getEventType() == 1) {
                                    IOQ.A05((IOQ) this.A01);
                                }
                                return C0Es.A00;
                            }
                        }
                        str = "event";
                    } else {
                        str = ConstantsKt.DEVICE_ID_HOST;
                    }
                } else {
                    str = "superDelegate";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 24:
                C44871L9k c44871L9k = (C44871L9k) obj;
                if (c44871L9k != null) {
                    Object obj9 = c44871L9k.A00.get(0);
                    C24750yX.A0K(obj9, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    List list3 = (List) this.A00;
                    String strA0s = AbstractC93754aD.A0s(((Map) obj9).get("ent_id"));
                    int i8 = 0;
                    if (strA0s != null && strA0s.length() != 0) {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else {
                                String str3 = ((ContactEntryModel) it.next()).A04;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                if (str3.equals(strA0s)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    C46979MYz c46979MYz = (C46979MYz) this.A01;
                    NG9 ng9 = c46979MYz.A02;
                    EnumC99524kr enumC99524krA00 = NPe.A00(ng9);
                    c46979MYz.A00();
                    AbstractC48722NNi.A03((ContactEntryModel) list3.get(i8), ng9, new BTK(enumC99524krA00, C0RG.A00, C0RG.A01), i8, false);
                }
                return C0Es.A00;
            case 25:
                if (!AnonymousClass001.A1U(obj)) {
                    return null;
                }
                ((Handler) this.A01).post(new RunnableC42901KQf((Function0) this.A00));
                return null;
            case 26:
                NPO npo = (NPO) obj;
                if (NPO.A07(npo) && AbstractC22359AkK.A1Y(npo.A01)) {
                    NG9 ng92 = (NG9) this.A00;
                    C41875Jqv c41875Jqv = ng92.A0H;
                    Context context2 = ng92.A00;
                    C41875Jqv.A01(ng92, c41875Jqv, C18N.A0t(context2, R.string._name_removed__res_0x7f1401d6), C18N.A17(context2.getString(R.string._name_removed__res_0x7f1401e0), new L73(37, c41875Jqv, ng92)), null, null, null);
                } else if (NPO.A05(npo) || C18O.A1Y(npo.A01, false)) {
                    Object obj10 = this.A01;
                    if (obj10 == MH5.A03 || obj10 == MH5.A02) {
                        NG9 ng93 = (NG9) this.A00;
                        C41875Jqv c41875Jqv2 = ng93.A0H;
                        Context context3 = ng93.A00;
                        C41875Jqv.A01(ng93, c41875Jqv2, C18N.A0t(context3, R.string._name_removed__res_0x7f1401d5), C18N.A17(context3.getString(R.string._name_removed__res_0x7f1401e0), new L73(34, c41875Jqv2, ng93)), new L73(35, obj10, ng93), new L73(36, obj10, ng93), null);
                    } else {
                        NG9 ng94 = (NG9) this.A00;
                        C41875Jqv.A01(ng94, ng94.A0H, C18N.A0t(ng94.A00, R.string._name_removed__res_0x7f1401da), null, null, null, null);
                    }
                }
                return C0Es.A00;
            case 27:
                NPO npo2 = (NPO) obj;
                if (NPO.A07(npo2) && AbstractC22359AkK.A1Y(npo2.A01)) {
                    throw AnonymousClass001.A0R("toastLauncher");
                }
                return C0Es.A00;
            case 28:
                C24750yX.A0F(obj);
                throw AnonymousClass001.A0R("getValue");
            case 29:
                throw AnonymousClass001.A0R("getValue");
            case 30:
                JLE jle = (JLE) obj;
                C24750yX.A0G(jle, 0);
                if (!jle.A00) {
                    C2JG c2jg2 = (C2JG) this.A00;
                    if (!AbstractC18130li.A0Q((CharSequence) c2jg2.A00()) && AbstractC100254m8.A05((String) c2jg2.A00()) == null) {
                        function12 = (Function1) this.A01;
                        z2 = true;
                        AbstractC165617oR.A1Z(function12, z2);
                    }
                }
                return C0Es.A00;
            case 31:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                AbstractC165617oR.A1Z((Function1) this.A01, false);
                c2jg = (C2JG) this.A00;
                objA0g = c27484Cvt.A00();
                c2jg.A03(objA0g);
                return C0Es.A00;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C27484Cvt c27484Cvt2 = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt2, 0);
                if (c27484Cvt2.A00().length() > 0) {
                    AbstractC165617oR.A1Z((Function1) this.A01, false);
                }
                ((C2JG) this.A00).A03(c27484Cvt2.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                zA1W = false;
                C24750yX.A0G(c112665Pu, 0);
                c112665Pu.A01().setBackground(IPN.A05((IPN) this.A01, (C479229a) this.A00, Integer.valueOf(c112665Pu.A00().getAction())));
                return Boolean.valueOf(zA1W);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                ListPopupWindow listPopupWindow = new ListPopupWindow(((C2H4) this.A00).A00.A0C);
                listPopupWindow.setAnchorView(c4b5.A00());
                z2 = true;
                listPopupWindow.setModal(true);
                listPopupWindow.setPromptPosition(0);
                listPopupWindow.setInputMethodMode(2);
                C38495INo c38495INo = (C38495INo) this.A01;
                NG9 ng95 = c38495INo.A00;
                List list4 = c38495INo.A05;
                Integer num = c38495INo.A02;
                Function1 function14 = c38495INo.A07;
                String str4 = c38495INo.A03;
                Map map = c38495INo.A06;
                C24750yX.A0G(ng95, 1);
                C18O.A1M(list4, 2, function14);
                C24750yX.A0G(map, 6);
                C23051Aw6 c23051Aw6 = new C23051Aw6(ng95.A00, 0, AbstractC12100Xa.A0e(AbstractC12100Xa.A0m(map.keySet()), AbstractC12100Xa.A0e(list4, C24750yX.A07(str4))));
                c23051Aw6.A01 = ng95;
                c23051Aw6.A04 = list4;
                c23051Aw6.A02 = num;
                c23051Aw6.A06 = function14;
                c23051Aw6.A03 = str4;
                c23051Aw6.A05 = map;
                c23051Aw6.A00 = str4 != null ? 1 : 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                listPopupWindow.setAdapter(c23051Aw6);
                listPopupWindow.setBackgroundDrawable(AbstractC22352AkD.A06(JV7.A00(ng95.A0G, EnumC41571rt.A0I)));
                listPopupWindow.setOnItemClickListener(new K1J(listPopupWindow, c38495INo, 2));
                listPopupWindow.setOnDismissListener(new C34527Gaz(c38495INo, 2));
                listPopupWindow.show();
                function12 = c38495INo.A08;
                AbstractC165617oR.A1Z(function12, z2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C169037vG.A0A(((C2H4) this.A00).A00, ((C38560IQb) this.A01).A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function13 = (Function1) this.A00;
                obj2 = ((ILK) this.A01).A02;
                function13.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function13 = (Function1) this.A00;
                obj2 = ((ILL) this.A01).A02;
                function13.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function13 = (Function1) this.A00;
                obj2 = ((ILM) this.A01).A02;
                function13.invoke(obj2);
                return C0Es.A00;
            case 44:
                obj3 = ((C38530IOx) this.A01).A02;
                if (obj3.isEnabled()) {
                    AbstractC22352AkD.A1V(this.A00, obj3);
                }
                return C0Es.A00;
            case 45:
                function13 = (Function1) this.A00;
                obj2 = ((C38530IOx) this.A01).A02;
                function13.invoke(obj2);
                return C0Es.A00;
            case 46:
                function13 = ((ILP) this.A01).A01;
                obj2 = this.A00;
                function13.invoke(obj2);
                return C0Es.A00;
            case 47:
                ((C2JG) this.A00).A05(new C43769Kkr(this.A01, 16));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj3 = (C46773MPf) obj;
                if (obj3 != 0 && (listUnmodifiableList = Collections.unmodifiableList(obj3.A00)) != null) {
                    C57207Sip c57207Sip = (C57207Sip) this.A01;
                    Iterator it2 = listUnmodifiableList.iterator();
                    while (it2.hasNext()) {
                        Rect rect2 = ((AbstractC48119Mu4) it2.next()).A00;
                        List list5 = c57207Sip.A08;
                        C40148J2m c40148J2m = new C40148J2m();
                        c40148J2m.A00 = rect2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        list5.add(c40148J2m);
                    }
                }
                AbstractC22352AkD.A1V(this.A00, obj3);
                return C0Es.A00;
            case 49:
                ((INI) this.A01).A00.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
        }
    }
}
