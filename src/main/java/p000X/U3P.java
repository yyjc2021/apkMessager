package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.p002ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.runtime.MutableState;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.common.dextricks.Constants;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U3P extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3470$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3P(Object obj, int i) {
        super(1);
        this.f3470$t = i;
        this.A00 = obj;
    }

    public static U3P A00(Object obj, int i) {
        return new U3P(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0005  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0646 A[PHI: r10
      0x0646: PHI (r10v5 android.view.View) = (r10v4 android.view.View), (r10v4 android.view.View), (r10v6 android.view.View) binds: [B:699:0x0616, B:711:0x063a, B:713:0x0644] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:715:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x078e A[PHI: r7
      0x078e: PHI (r7v1 float) = (r7v0 float), (r7v2 float) binds: [B:783:0x0773, B:785:0x0778] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0790 A[PHI: r3
      0x0790: PHI (r3v1 float) = (r3v0 float), (r3v2 float) binds: [B:779:0x0768, B:781:0x076d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        float f;
        float f2;
        boolean zRequestFocusFromTouch;
        Object obj2;
        int i;
        TGF tgf;
        int i2;
        Integer numValueOf;
        Boolean boolAVA;
        Boolean boolAVA2;
        InterfaceC102574qc interfaceC102574qc;
        C58771TcP c58771TcP;
        double dA00;
        long jA07;
        int iA01;
        int iA0Z;
        switch (this.f3470$t) {
            case 0:
            case 1:
            case 2:
                return obj == this.A00 ? "(this)" : String.valueOf(obj);
            case 3:
                C56380S3z c56380S3z = (C56380S3z) obj;
                float f3 = c56380S3z.A01;
                float f4 = 0.0f;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                if (f3 > 1.0f) {
                    f3 = 1.0f;
                }
                float f5 = c56380S3z.A02;
                float f6 = -0.5f;
                if (f5 < -0.5f) {
                    f5 = -0.5f;
                }
                if (f5 > 0.5f) {
                    f5 = 0.5f;
                }
                float f7 = c56380S3z.A03;
                if (f7 >= -0.5f) {
                    f6 = f7;
                    f = f7 <= 0.5f ? f6 : 0.5f;
                }
                float f8 = c56380S3z.A00;
                if (f8 >= 0.0f) {
                    f4 = f8;
                    f2 = f8 <= 1.0f ? f4 : 1.0f;
                }
                return new TVs(TVs.A05((TH7) this.A00, TSS.A03(TUP.A00, f3, f5, f, f2)));
            case 4:
                throw AnonymousClass001.A0R("setName");
            case 5:
                throw AnonymousClass001.A0R("setName");
            case 6:
                S6M s6m = (S6M) obj;
                if (!s6m.A03.A09) {
                    return SUC.A04;
                }
                s6m.A01 = null;
                return SUC.A03;
            case 7:
                AbstractC58758TcA.A01((AbstractC58758TcA) obj, (TUX) this.A00, 0, 0);
                return C0Es.A00;
            case 8:
                InterfaceC60175UCf interfaceC60175UCf = (InterfaceC60175UCf) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.A00;
                float fDFA = interfaceC60175UCf.DFA(shadowGraphicsLayerElement.A00);
                C58654TaR c58654TaR = (C58654TaR) interfaceC60175UCf;
                if (c58654TaR.A04 != fDFA) {
                    c58654TaR.A06 |= 32;
                    c58654TaR.A04 = fDFA;
                }
                interfaceC60175UCf.D4Z(shadowGraphicsLayerElement.A03);
                interfaceC60175UCf.CxM(false);
                interfaceC60175UCf.CwA(shadowGraphicsLayerElement.A01);
                interfaceC60175UCf.D4r(shadowGraphicsLayerElement.A02);
                return C0Es.A00;
            case 9:
                InterfaceC60175UCf interfaceC60175UCf2 = (InterfaceC60175UCf) obj;
                S64 s64 = (S64) this.A00;
                interfaceC60175UCf2.D4H(s64.A02);
                interfaceC60175UCf2.D4I(s64.A03);
                interfaceC60175UCf2.Cw7(s64.A00);
                C58654TaR c58654TaR2 = (C58654TaR) interfaceC60175UCf2;
                if (c58654TaR2.A04 != 0.0f) {
                    c58654TaR2.A06 |= 32;
                    c58654TaR2.A04 = 0.0f;
                }
                float f9 = s64.A01;
                if (c58654TaR2.A01 != f9) {
                    c58654TaR2.A06 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    c58654TaR2.A01 = f9;
                }
                interfaceC60175UCf2.D5m(s64.A07);
                interfaceC60175UCf2.D4Z(s64.A08);
                interfaceC60175UCf2.CxM(s64.A0A);
                interfaceC60175UCf2.CwA(s64.A05);
                interfaceC60175UCf2.D4r(s64.A06);
                int i3 = s64.A04;
                if (c58654TaR2.A05 != i3) {
                    c58654TaR2.A06 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                    c58654TaR2.A05 = i3;
                }
                return C0Es.A00;
            case 10:
                double dA01 = AbstractC50863Ofy.A01(obj);
                return Double.valueOf(((S6Z) this.A00).A03.BUb(AbstractC066207a.A00(dA01, r1.A01, r1.A00)));
            case 11:
                return Double.valueOf(AbstractC066207a.A00(((S6Z) this.A00).A05.BUb(AbstractC50863Ofy.A01(obj)), r1.A01, r1.A00));
            case 12:
                InterfaceC60177UCh interfaceC60177UCh = (InterfaceC60177UCh) obj;
                GraphicsLayer graphicsLayer = (GraphicsLayer) this.A00;
                UBQ ubq = graphicsLayer.A0A;
                if (graphicsLayer.A0M && graphicsLayer.A0J && ubq != null) {
                    C58666Tad c58666Tad = (C58666Tad) interfaceC60177UCh.AkY();
                    C58667Tae c58667Tae = c58666Tad.A02;
                    C58450TGl c58450TGl = c58667Tae.A02;
                    long j = c58450TGl.A00;
                    c58450TGl.A01.CtZ();
                    try {
                        ((C58666Tad) ((C58669Tag) c58666Tad.A01).A00).A02.A02.A01.AG9(ubq);
                        GraphicsLayer.A00(interfaceC60177UCh, graphicsLayer);
                    } finally {
                        c58450TGl.A01.CsS();
                        c58667Tae.A02.A00 = j;
                    }
                } else {
                    GraphicsLayer.A00(interfaceC60177UCh, graphicsLayer);
                }
                return C0Es.A00;
            case 13:
                ((THC) this.A00).A02((InterfaceC60177UCh) obj);
                return C0Es.A00;
            case 14:
                U6A u6a = (InterfaceC60171UCb) obj;
                if (((AbstractC58722TbZ) u6a).A03.A09) {
                    ((C03G) this.A00).element = u6a;
                    zRequestFocusFromTouch = false;
                    return Boolean.valueOf(zRequestFocusFromTouch);
                }
                zRequestFocusFromTouch = true;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 15:
                S6C s6c = (S6C) obj;
                C03G c03g = (C03G) this.A00;
                if (c03g.element == null && s6c.A01) {
                    c03g.element = s6c;
                }
                zRequestFocusFromTouch = true;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 16:
                if (!((S6C) obj).A01) {
                    return SUC.A03;
                }
                ((C0BN) this.A00).element = false;
                return SUC.A02;
            case 17:
                S6C s6c2 = (S6C) obj;
                obj2 = SUC.A03;
                if (s6c2.A01) {
                    ((C03G) this.A00).element = s6c2;
                    return obj2;
                }
                return obj2;
            case 18:
                zRequestFocusFromTouch = true;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 19:
                Throwable th = (Throwable) obj;
                C0002x1c3886a3 c0002x1c3886a3 = (C0002x1c3886a3) this.A00;
                InterfaceC89104Dm interfaceC89104Dm = c0002x1c3886a3.A01;
                if (interfaceC89104Dm != null) {
                    interfaceC89104Dm.ADx(th);
                }
                c0002x1c3886a3.A01 = null;
                return C0Es.A00;
            case 20:
                AbstractC58758TcA.A02((AbstractC58758TcA) obj, (TUX) this.A00, T8W.A01, 0, 0);
                return C0Es.A00;
            case 21:
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                List list = (List) this.A00;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    AbstractC58758TcA.A02(abstractC58758TcA, (TUX) list.get(i4), T8W.A01, 0, 0);
                }
                return C0Es.A00;
            case 22:
                ((AbstractC58758TcA) obj).A06((TUX) this.A00, 0.0f, 0, 0);
                return C0Es.A00;
            case 23:
                UCH uch = (UCH) obj;
                if (uch.BZx()) {
                    TH1 th1AYX = uch.AYX();
                    if (th1AYX.A03) {
                        uch.Bdc();
                    }
                    Map map = th1AYX.A02;
                    TH1 th1 = (TH1) this.A00;
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        TH1.A00((AbstractC57098Sdp) entryA13.getKey(), th1, uch.AtB(), AnonymousClass001.A01(entryA13.getValue()));
                    }
                    S7C s7cAtB = uch.AtB();
                    while (true) {
                        s7cAtB = s7cAtB.A08;
                        C24750yX.A0F(s7cAtB);
                        if (!C24750yX.areEqual(s7cAtB, th1.A00.AtB())) {
                            Iterator itA0v = C18O.A0v(th1.A01(s7cAtB));
                            while (itA0v.hasNext()) {
                                AbstractC57098Sdp abstractC57098Sdp = (AbstractC57098Sdp) itA0v.next();
                                if (th1 instanceof S70) {
                                    S7F s7fA0j = s7cAtB.A0j();
                                    C24750yX.A0F(s7fA0j);
                                    iA0Z = s7fA0j.A0Z(abstractC57098Sdp);
                                } else {
                                    iA0Z = s7cAtB.A0Z(abstractC57098Sdp);
                                }
                                TH1.A00(abstractC57098Sdp, th1, s7cAtB, iA0Z);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 24:
                ((C59779TxW) this.A00).A0E(obj);
                zRequestFocusFromTouch = true;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 25:
                int i5 = ((C57298Skl) obj).A00;
                if (i5 == 1) {
                    zRequestFocusFromTouch = ((View) this.A00).isInTouchMode();
                } else if (i5 == 2) {
                    View view = (View) this.A00;
                    if (view.isInTouchMode()) {
                        zRequestFocusFromTouch = view.requestFocusFromTouch();
                    }
                } else {
                    zRequestFocusFromTouch = false;
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 26:
                ((C03G) this.A00).element = obj;
                zRequestFocusFromTouch = true;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 27:
            case 28:
                zRequestFocusFromTouch = ((C56410S5e) obj).CrJ(((TGF) this.A00).A00);
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 29:
                KeyEvent keyEvent = ((C57299Skm) obj).A00;
                long jA0I = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
                if (jA0I == AbstractC58314T9b.A09) {
                    i = 2;
                    tgf = new TGF();
                    tgf.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj2 = false;
                    if (tgf != null) {
                        int action = keyEvent.getAction();
                        char c = 2;
                        if (action != 0) {
                            c = 1;
                            if (action != 1) {
                                c = 0;
                            }
                        }
                        if (c == 2) {
                            int i6 = tgf.A00;
                            if (i6 == 5) {
                                i2 = 33;
                            } else if (i6 == 6) {
                                i2 = 130;
                            } else if (i6 == 3) {
                                i2 = 17;
                            } else if (i6 == 4) {
                                i2 = 66;
                            } else {
                                i2 = 1;
                                if (i6 != 1) {
                                    if (i6 != 2) {
                                        numValueOf = null;
                                    }
                                    boolean zBooleanValue = true;
                                    AndroidComposeView androidComposeView = (AndroidComposeView) this.A00;
                                    TNO tnoA0K = androidComposeView.A0K();
                                    UAS uas = androidComposeView.A0a;
                                    boolAVA = uas.AVA(tnoA0K, A00(tgf, 28), i6);
                                    if (boolAVA != null && !boolAVA.booleanValue()) {
                                        if (i6 != 1 || i6 == 2) {
                                            if (numValueOf == null) {
                                                int iIntValue = numValueOf.intValue();
                                                View viewA00 = androidComposeView;
                                                Object obj3 = TMG.A05.get();
                                                C24750yX.A0F(obj3);
                                                TMG tmg = (TMG) obj3;
                                                while (true) {
                                                    View rootView = androidComposeView.getRootView();
                                                    C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                                    viewA00 = tmg.A00((ViewGroup) rootView, viewA00, iIntValue);
                                                    if (viewA00 == null) {
                                                        viewA00 = null;
                                                    } else if (!viewA00.equals(androidComposeView)) {
                                                        for (ViewParent parent = viewA00.getParent(); parent != null; parent = parent.getParent()) {
                                                            if (parent != androidComposeView) {
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!C24750yX.areEqual(viewA00, androidComposeView) && viewA00 != null) {
                                                    if (tnoA0K == null) {
                                                        throw AnonymousClass001.A0P("Invalid rect");
                                                    }
                                                    Rect rectA0U = AbstractC56225RyY.A0U(tnoA0K);
                                                    View rootView2 = androidComposeView.getRootView();
                                                    C24750yX.A0K(rootView2, "null cannot be cast to non-null type android.view.ViewGroup");
                                                    ViewGroup viewGroup = (ViewGroup) rootView2;
                                                    viewGroup.offsetDescendantRectToMyCoords(androidComposeView, rectA0U);
                                                    viewGroup.offsetRectIntoDescendantCoords(viewA00, rectA0U);
                                                    if (viewA00 instanceof ViewGroup) {
                                                        ViewGroup viewGroup2 = (ViewGroup) viewA00;
                                                        if (!viewGroup2.isFocused()) {
                                                            boolean zRequestFocus = ((!viewGroup2.isFocusable() || viewGroup2.hasFocus()) && ((viewA00 instanceof AndroidComposeView) || (viewA00 = FocusFinder.getInstance().findNextFocusFromRect(viewGroup2, rectA0U, iIntValue)) != null)) ? viewA00.requestFocus(iIntValue, rectA0U) : viewGroup2.requestFocus(iIntValue, rectA0U);
                                                            if (!zRequestFocus) {
                                                            }
                                                        }
                                                    }
                                                } else if (uas.AFW(i6, false, false) && (boolAVA2 = uas.AVA(null, A00(tgf, 27), i6)) != null) {
                                                    zBooleanValue = boolAVA2.booleanValue();
                                                }
                                            }
                                        }
                                    }
                                    return Boolean.valueOf(zBooleanValue);
                                }
                                i2 = 2;
                            }
                            numValueOf = Integer.valueOf(i2);
                            boolean zBooleanValue2 = true;
                            AndroidComposeView androidComposeView2 = (AndroidComposeView) this.A00;
                            TNO tnoA0K2 = androidComposeView2.A0K();
                            UAS uas2 = androidComposeView2.A0a;
                            boolAVA = uas2.AVA(tnoA0K2, A00(tgf, 28), i6);
                            if (boolAVA != null) {
                                if (i6 != 1) {
                                }
                                if (numValueOf == null) {
                                }
                            }
                            return Boolean.valueOf(zBooleanValue2);
                        }
                    }
                } else if (jA0I == AbstractC58314T9b.A08) {
                    i = 1;
                    tgf = new TGF();
                    tgf.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj2 = false;
                    if (tgf != null) {
                    }
                } else if (jA0I == AbstractC58314T9b.A0E) {
                    if (keyEvent.isShiftPressed()) {
                    }
                    tgf = new TGF();
                    tgf.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj2 = false;
                    if (tgf != null) {
                    }
                } else {
                    if (jA0I == AbstractC58314T9b.A04) {
                        i = 4;
                    } else if (jA0I == AbstractC58314T9b.A03) {
                        i = 3;
                    } else if (jA0I == AbstractC58314T9b.A05 || jA0I == AbstractC58314T9b.A0C) {
                        i = 5;
                    } else if (jA0I == AbstractC58314T9b.A02 || jA0I == AbstractC58314T9b.A0B) {
                        i = 6;
                    } else if (jA0I == AbstractC58314T9b.A01 || jA0I == AbstractC58314T9b.A06 || jA0I == AbstractC58314T9b.A0A) {
                        i = 7;
                    } else if (jA0I == AbstractC58314T9b.A00 || jA0I == AbstractC58314T9b.A07) {
                        i = 8;
                    } else {
                        tgf = null;
                        obj2 = false;
                        if (tgf != null) {
                        }
                    }
                    tgf = new TGF();
                    tgf.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj2 = false;
                    if (tgf != null) {
                    }
                }
                return obj2;
            case 30:
                final Function0 function0 = (Function0) obj;
                View view2 = (View) this.A00;
                Handler handler = view2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = view2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new Runnable() { // from class: X.Tsy
                            public static final String __redex_internal_original_name = "AndroidComposeView$snapshotObserver$1$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                function0.invoke();
                            }
                        });
                    }
                }
                return C0Es.A00;
            case 31:
                View view3 = ((AndroidComposeViewAccessibilityDelegateCompat) this.A00).A0J;
                zRequestFocusFromTouch = view3.getParent().requestSendAccessibilityEvent(view3, (AccessibilityEvent) obj);
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 32:
                AndroidComposeViewAccessibilityDelegateCompat.A0G((AndroidComposeViewAccessibilityDelegateCompat) this.A00, (C58727Tbe) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                zRequestFocusFromTouch = ((THB) this.A00).A03(((C58572TUr) obj).A02);
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 34:
                zRequestFocusFromTouch = TSW.A01((Resources) this.A00, (C58572TUr) obj);
                return Boolean.valueOf(zRequestFocusFromTouch);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((MutableState) this.A00).D60(new Configuration((Configuration) obj));
                return C0Es.A00;
            case 36:
                return new C58606TZe(this.A00, 3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (T8X.A00.compareAndSet(false, true)) {
                    ((InterfaceC89424Fb) this.A00).DGA(C0Es.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C58725Tbc c58725Tbc = (C58725Tbc) this.A00;
                C58666Tad c58666Tad2 = (C58666Tad) ((InterfaceC60177UCh) obj).AkY();
                UB7 ub7 = c58666Tad2.A02.A02.A01;
                Function2 function2 = c58725Tbc.A06;
                if (function2 != null) {
                    function2.invoke(ub7, c58666Tad2.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (obj != null) {
                    ((CancellationSignal) this.A00).cancel();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                THm.A00((InterfaceC60094U7o) obj, ((TGG) this.A00).A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                List list2 = (List) obj;
                Object objInvoke = ((Function0) this.A00).invoke();
                if (objInvoke != null) {
                    list2.add(objInvoke);
                    zRequestFocusFromTouch = true;
                    return Boolean.valueOf(zRequestFocusFromTouch);
                }
                zRequestFocusFromTouch = false;
                return Boolean.valueOf(zRequestFocusFromTouch);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((Future) this.A00).cancel(false);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                WorkDatabase workDatabase = (WorkDatabase) obj;
                C24750yX.A0G(workDatabase, 0);
                C0L8 c0l8 = C101824pG.A0O;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) workDatabase;
                if (workDatabase_Impl.A02 != null) {
                    interfaceC102574qc = workDatabase_Impl.A02;
                } else {
                    synchronized (workDatabase_Impl) {
                        if (workDatabase_Impl.A02 == null) {
                            C48924NdQ c48924NdQ = new C48924NdQ();
                            c48924NdQ.A00 = workDatabase_Impl;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            workDatabase_Impl.A02 = c48924NdQ;
                        }
                        interfaceC102574qc = workDatabase_Impl.A02;
                    }
                }
                C48079MtG c48079MtG = (C48079MtG) this.A00;
                C24750yX.A0G(c48079MtG, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
                List list3 = c48079MtG.A01;
                String str = " AND";
                String str2 = " WHERE";
                if (!list3.isEmpty()) {
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list3);
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        AnonymousClass001.A1J(arrayListA1S, AbstractC103324sN.A00((EnumC101844pI) it.next()));
                    }
                    AbstractC93764aE.A17(" WHERE", " state IN (", sb);
                    AbstractC57439SnJ.A00(sb, arrayListA1S.size());
                    sb.append(")");
                    arrayListA0t.addAll(arrayListA1S);
                    str2 = " AND";
                }
                List list4 = c48079MtG.A00;
                if (!list4.isEmpty()) {
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(list4);
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayListA1S2.add(it2.next().toString());
                    }
                    AbstractC93764aE.A17(str2, " id IN (", sb);
                    AbstractC57439SnJ.A00(sb, list4.size());
                    sb.append(")");
                    arrayListA0t.addAll(arrayListA1S2);
                    str2 = " AND";
                }
                List list5 = c48079MtG.A02;
                if (list5.isEmpty()) {
                    str = str2;
                } else {
                    AbstractC93764aE.A17(str2, " id IN (SELECT work_spec_id FROM worktag WHERE tag IN (", sb);
                    AbstractC57439SnJ.A00(sb, list5.size());
                    sb.append("))");
                    arrayListA0t.addAll(list5);
                }
                List list6 = c48079MtG.A03;
                if (!list6.isEmpty()) {
                    AbstractC93764aE.A17(str, " id IN (SELECT work_spec_id FROM workname WHERE name IN (", sb);
                    AbstractC57439SnJ.A00(sb, list6.size());
                    sb.append("))");
                    arrayListA0t.addAll(list6);
                }
                String strA0e = AnonymousClass001.A0e(";", sb);
                C24750yX.A0C(strA0e);
                Object[] array = arrayListA0t.toArray(new Object[0]);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48924NdQ c48924NdQ2 = (C48924NdQ) interfaceC102574qc;
                int length = array != null ? array.length : 0;
                TreeMap treeMap = C58771TcP.A07;
                synchronized (treeMap) {
                    Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(length));
                    if (entryCeilingEntry != null) {
                        treeMap.remove(entryCeilingEntry.getKey());
                        c58771TcP = (C58771TcP) entryCeilingEntry.getValue();
                        c58771TcP.A06 = strA0e;
                        c58771TcP.A00 = length;
                    } else {
                        c58771TcP = new C58771TcP();
                        int i7 = length + 1;
                        c58771TcP.A02 = new int[i7];
                        c58771TcP.A03 = new long[i7];
                        c58771TcP.A01 = new double[i7];
                        c58771TcP.A04 = new String[i7];
                        c58771TcP.A05 = new byte[i7][];
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58771TcP.A06 = strA0e;
                        c58771TcP.A00 = length;
                    }
                }
                if (array != null) {
                    int length2 = array.length;
                    int i8 = 0;
                    while (i8 < length2) {
                        Object obj4 = array[i8];
                        i8++;
                        if (obj4 == null) {
                            c58771TcP.ABs(i8);
                        } else if (obj4 instanceof byte[]) {
                            byte[] bArr = (byte[]) obj4;
                            C24750yX.A0G(bArr, 1);
                            c58771TcP.ABk(i8, bArr);
                        } else {
                            if (obj4 instanceof Float) {
                                dA00 = C18N.A00(obj4);
                            } else if (obj4 instanceof Double) {
                                dA00 = AbstractC50863Ofy.A01(obj4);
                            } else {
                                if (obj4 instanceof Long) {
                                    jA07 = AnonymousClass001.A07(obj4);
                                } else {
                                    if (obj4 instanceof Integer) {
                                        iA01 = AnonymousClass001.A01(obj4);
                                    } else if (obj4 instanceof Short) {
                                        iA01 = ((Number) obj4).shortValue();
                                    } else if (obj4 instanceof Byte) {
                                        iA01 = ((Number) obj4).byteValue();
                                    } else if (obj4 instanceof String) {
                                        String str3 = (String) obj4;
                                        C24750yX.A0G(str3, 1);
                                        c58771TcP.ABw(i8, str3);
                                    } else {
                                        if (!(obj4 instanceof Boolean)) {
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append(AbstractC93724aA.A00(612));
                                            sbA0k.append(obj4);
                                            sbA0k.append(AbstractC50862Ofx.A00(50));
                                            sbA0k.append(i8);
                                            throw AnonymousClass001.A0M(AbstractC93724aA.A00(506), sbA0k);
                                        }
                                        jA07 = AnonymousClass001.A1U(obj4) ? 1L : 0L;
                                    }
                                    jA07 = iA01;
                                }
                                c58771TcP.ABr(i8, jA07);
                            }
                            c58771TcP.ABm(i8, dA00);
                        }
                    }
                }
                String strBF5 = c58771TcP.BF5();
                C59831TyN c59831TyNA00 = C59831TyN.A00(c58771TcP, 43);
                Sf1 sf1 = new Sf1();
                sf1.A00 = strBF5;
                sf1.A01 = new C50238OHy(c59831TyNA00, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objApply = c0l8.apply(DBUtil__DBUtil_androidKt.A02(c48924NdQ2.A00, new C59825TyH(sf1, c48924NdQ2, strBF5, 0), true, false));
                C24750yX.A0C(objApply);
                return objApply;
            case 49:
                List list7 = (List) obj;
                C24750yX.A0G(list7, 0);
                Object obj5 = ((RecyclerView) this.A00).A0H;
                C24750yX.A0K(obj5, AbstractC36434HSp.A00(365));
                ((InterfaceC44596KzG) obj5).AEa(list7);
                return C0Es.A00;
        }
    }
}
