package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.work.impl.WorkDatabase;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class L73 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2629$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L73(int i, Object obj, Object obj2) {
        super(0);
        this.f2629$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static Object A00(L73 l73) {
        C56444S6t c56444S6t = (C56444S6t) l73.A01;
        C58452TGr c58452TGr = c56444S6t.A06;
        c58452TGr.A02 = 0;
        C59779TxW c59779TxWA0E = c58452TGr.A04.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C56444S6t c56444S6t2 = ((C58734Tbl) objArr[i2]).A0Y.A05;
            C24750yX.A0F(c56444S6t2);
            c56444S6t2.A01 = c56444S6t2.A00;
            c56444S6t2.A00 = Integer.MAX_VALUE;
            if (c56444S6t2.A09 == C0RG.A01) {
                c56444S6t2.A09 = C0RG.A0C;
            }
        }
        c56444S6t.AVF(OPK.A00);
        S80 s80AtB = c56444S6t.AtB();
        S7F s7fA0j = s80AtB.A0j();
        if (s7fA0j != null) {
            boolean z = ((AbstractC56446S6v) s7fA0j).A04;
            List listA07 = c56444S6t.A06.A04.A0E().A07();
            int size = listA07.size();
            for (int i3 = 0; i3 < size; i3++) {
                S7F s7fA0j2 = ((C58734Tbl) listA07.get(i3)).A0a.A09.A0j();
                if (s7fA0j2 != null) {
                    ((AbstractC56446S6v) s7fA0j2).A04 = z;
                }
            }
        }
        ((AbstractC56446S6v) l73.A00).A0b().ChG();
        if (s80AtB.A0j() != null) {
            List listA072 = c56444S6t.A06.A04.A0E().A07();
            int size2 = listA072.size();
            for (int i4 = 0; i4 < size2; i4++) {
                S7F s7fA0j3 = ((C58734Tbl) listA072.get(i4)).A0a.A09.A0j();
                if (s7fA0j3 != null) {
                    ((AbstractC56446S6v) s7fA0j3).A04 = false;
                }
            }
        }
        C59779TxW c59779TxWA0E2 = c56444S6t.A06.A04.A0E();
        Object[] objArr2 = c59779TxWA0E2.A01;
        int i5 = c59779TxWA0E2.A00;
        for (int i6 = 0; i6 < i5; i6++) {
            C56444S6t c56444S6t3 = ((C58734Tbl) objArr2[i6]).A0Y.A05;
            C24750yX.A0F(c56444S6t3);
            int i7 = c56444S6t3.A01;
            int i8 = c56444S6t3.A00;
            if (i7 != i8 && i8 == Integer.MAX_VALUE) {
                c56444S6t3.A0a(true);
            }
        }
        c56444S6t.AVF(OPL.A00);
        return C0Es.A00;
    }

    public static Object A01(L73 l73) {
        C58572TUr c58572TUr;
        C58734Tbl c58734Tbl;
        C58727Tbe c58727Tbe = (C58727Tbe) l73.A00;
        C57251Sjg c57251Sjg = c58727Tbe.A01;
        C57251Sjg c57251Sjg2 = c58727Tbe.A02;
        Float f = c58727Tbe.A03;
        Float f2 = c58727Tbe.A04;
        float fA00 = (c57251Sjg == null || f == null) ? 0.0f : C18N.A00(c57251Sjg.A01.invoke()) - f.floatValue();
        float fA002 = (c57251Sjg2 == null || f2 == null) ? 0.0f : C18N.A00(c57251Sjg2.A01.invoke()) - f2.floatValue();
        if (fA00 != 0.0f || fA002 != 0.0f) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) l73.A01;
            int iA00 = AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat, c58727Tbe.A00);
            C57129Sey c57129Sey = (C57129Sey) AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat).A02(androidComposeViewAccessibilityDelegateCompat.A01);
            if (c57129Sey != null) {
                try {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = androidComposeViewAccessibilityDelegateCompat.A0O;
                    if (accessibilityNodeInfoCompat != null) {
                        accessibilityNodeInfoCompat.A02.setBoundsInScreen(AndroidComposeViewAccessibilityDelegateCompat.A03(androidComposeViewAccessibilityDelegateCompat, c57129Sey));
                    }
                } catch (IllegalStateException unused) {
                }
            }
            C57129Sey c57129Sey2 = (C57129Sey) AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat).A02(androidComposeViewAccessibilityDelegateCompat.A02);
            if (c57129Sey2 != null) {
                try {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = androidComposeViewAccessibilityDelegateCompat.A0P;
                    if (accessibilityNodeInfoCompat2 != null) {
                        accessibilityNodeInfoCompat2.A02.setBoundsInScreen(AndroidComposeViewAccessibilityDelegateCompat.A03(androidComposeViewAccessibilityDelegateCompat, c57129Sey2));
                    }
                } catch (IllegalStateException unused2) {
                }
            }
            androidComposeViewAccessibilityDelegateCompat.A0J.invalidate();
            C57129Sey c57129Sey3 = (C57129Sey) AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat).A02(iA00);
            if (c57129Sey3 != null && (c58572TUr = c57129Sey3.A00) != null && (c58734Tbl = c58572TUr.A04) != null) {
                if (c57251Sjg != null) {
                    androidComposeViewAccessibilityDelegateCompat.A0D.A06(iA00, c57251Sjg);
                }
                if (c57251Sjg2 != null) {
                    androidComposeViewAccessibilityDelegateCompat.A0E.A06(iA00, c57251Sjg2);
                }
                AndroidComposeViewAccessibilityDelegateCompat.A0E(c58734Tbl, androidComposeViewAccessibilityDelegateCompat);
            }
        }
        if (c57251Sjg != null) {
            c58727Tbe.A03 = (Float) c57251Sjg.A01.invoke();
        }
        if (c57251Sjg2 != null) {
            c58727Tbe.A04 = (Float) c57251Sjg2.A01.invoke();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static Object A02(L73 l73) {
        TV7 tv7 = ((C58734Tbl) l73.A01).A0a;
        C03G c03g = (C03G) l73.A00;
        if ((tv7.A03.A00 & 8) != 0) {
            for (AbstractC58722TbZ abstractC58722TbZ = tv7.A04; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A04) {
                if ((abstractC58722TbZ.A01 & 8) != 0) {
                    AbstractC56408S5c abstractC56408S5cA00 = abstractC58722TbZ;
                    ?? c59779TxW = 0;
                    do {
                        if (abstractC56408S5cA00 instanceof InterfaceC50573Oao) {
                            InterfaceC50573Oao interfaceC50573Oao = (InterfaceC50573Oao) abstractC56408S5cA00;
                            if (interfaceC50573Oao.BDp()) {
                                C59567Tsa c59567Tsa = new C59567Tsa();
                                c03g.element = c59567Tsa;
                                c59567Tsa.A00 = true;
                            }
                            if (interfaceC50573Oao.BDv()) {
                                ((C59567Tsa) c03g.element).A01 = true;
                            }
                            interfaceC50573Oao.A9D((InterfaceC60094U7o) c03g.element);
                        } else if ((abstractC56408S5cA00.A01 & 8) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                            AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA00.A00;
                            int i = 0;
                            abstractC56408S5cA00 = abstractC56408S5cA00;
                            c59779TxW = c59779TxW;
                            while (abstractC58722TbZ2 != null) {
                                if ((abstractC58722TbZ2.A01 & 8) != 0) {
                                    i++;
                                    c59779TxW = c59779TxW;
                                    if (i == 1) {
                                        abstractC56408S5cA00 = abstractC58722TbZ2;
                                    } else {
                                        if (c59779TxW == 0) {
                                            c59779TxW = new C59779TxW(new AbstractC58722TbZ[16]);
                                        }
                                        if (abstractC56408S5cA00 != 0) {
                                            c59779TxW.A0E(abstractC56408S5cA00);
                                            abstractC56408S5cA00 = 0;
                                        }
                                        c59779TxW.A0E(abstractC58722TbZ2);
                                    }
                                }
                                abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                abstractC56408S5cA00 = abstractC56408S5cA00;
                                c59779TxW = c59779TxW;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC56408S5cA00 = TVU.A00(c59779TxW);
                    } while (abstractC56408S5cA00 != 0);
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A03(L73 l73, int i) {
        Handler handlerA09;
        Runnable oat;
        NG9 ng9;
        Integer num;
        EnumC99524kr enumC99524kr;
        switch (i) {
            case 36:
                NG9 ng92 = (NG9) l73.A00;
                N4X.A01(EnumC99524kr.A06, (MH5) l73.A01, ng92, C0RG.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                NG9 ng93 = (NG9) l73.A00;
                Intent intentA03 = AbstractC76803hP.A03();
                Context context = ng93.A00;
                intentA03.setClassName(context, ECE.A00(144));
                intentA03.addFlags(268435456);
                intentA03.putExtra(ECE.A00(134), "browser_settings");
                AbstractC22359AkK.A16(context, intentA03);
                Mb9.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, N4V.A01(ng93.A07), false), ng93, "CLICK_BROWSER_SETTING_FROM_TOAST", MHW.A03.value);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
                NG9 ng94 = (NG9) l73.A00;
                BTP btp = (BTP) l73.A01;
                C24750yX.A0I(ng94, btp);
                Integer num2 = C0RG.A1O;
                Integer num3 = C0RG.A03;
                Integer num4 = C0RG.A00;
                C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng94, num2, num3, num4, num4);
                AbstractC47037MbH.A00(ng94, c99544ktA00, btp);
                AbstractC47036MbG.A00(ng94, c99544ktA00, btp, null);
                AbstractC47038MbI.A00(c99544ktA00, btp);
                NG9.A01(ng94, c99544ktA00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ng9 = (NG9) l73.A00;
                num = C0RG.A01;
                enumC99524kr = EnumC99524kr.A03;
                Integer num5 = C0RG.A00;
                BTK btk = new BTK(enumC99524kr, num, num5);
                BTP btp2 = (BTP) l73.A01;
                C24750yX.A0H(ng9, 0, btp2);
                C99544kt c99544ktA002 = AbstractC47035MbF.A00(ng9, C0RG.A1O, C0RG.A03, num5, num);
                AbstractC47037MbH.A00(ng9, c99544ktA002, btp2);
                AbstractC47039MbJ.A00(c99544ktA002, btk, false, null);
                AbstractC47036MbG.A00(ng9, c99544ktA002, btp2, null);
                AbstractC47038MbI.A00(c99544ktA002, btp2);
                NG9.A01(ng9, c99544ktA002);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ng9 = (NG9) l73.A00;
                num = C0RG.A01;
                enumC99524kr = EnumC99524kr.A04;
                Integer num52 = C0RG.A00;
                BTK btk2 = new BTK(enumC99524kr, num, num52);
                BTP btp22 = (BTP) l73.A01;
                C24750yX.A0H(ng9, 0, btp22);
                C99544kt c99544ktA0022 = AbstractC47035MbF.A00(ng9, C0RG.A1O, C0RG.A03, num52, num);
                AbstractC47037MbH.A00(ng9, c99544ktA0022, btp22);
                AbstractC47039MbJ.A00(c99544ktA0022, btk2, false, null);
                AbstractC47036MbG.A00(ng9, c99544ktA0022, btp22, null);
                AbstractC47038MbI.A00(c99544ktA0022, btp22);
                NG9.A01(ng9, c99544ktA0022);
                return C0Es.A00;
            case 45:
                ng9 = (NG9) l73.A00;
                num = C0RG.A01;
                enumC99524kr = EnumC99524kr.A06;
                Integer num522 = C0RG.A00;
                BTK btk22 = new BTK(enumC99524kr, num, num522);
                BTP btp222 = (BTP) l73.A01;
                C24750yX.A0H(ng9, 0, btp222);
                C99544kt c99544ktA00222 = AbstractC47035MbF.A00(ng9, C0RG.A1O, C0RG.A03, num522, num);
                AbstractC47037MbH.A00(ng9, c99544ktA00222, btp222);
                AbstractC47039MbJ.A00(c99544ktA00222, btk22, false, null);
                AbstractC47036MbG.A00(ng9, c99544ktA00222, btp222, null);
                AbstractC47038MbI.A00(c99544ktA00222, btp222);
                NG9.A01(ng9, c99544ktA00222);
                return C0Es.A00;
            case 46:
                C479229a c479229a = (C479229a) l73.A01;
                C41681s6 c41681s6 = c479229a.A06;
                C57162hE c57162hE = (C57162hE) l73.A00;
                C169037vG.A0D(c41681s6, c57162hE, "");
                handlerA09 = AnonymousClass001.A09();
                oat = new OAO(c479229a, c57162hE);
                handlerA09.post(oat);
                return C0Es.A00;
            case 47:
                AbstractC480029j.A08((C2H4) l73.A00, R.string._name_removed__res_0x7f1400f7);
                throw AnonymousClass001.A0R("stylePack");
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C479229a c479229a2 = (C479229a) l73.A01;
                C41681s6 c41681s62 = c479229a2.A06;
                C57162hE c57162hE2 = (C57162hE) l73.A00;
                C169037vG.A0D(c41681s62, c57162hE2, "");
                handlerA09 = AnonymousClass001.A09();
                oat = new OAS(c479229a2, c57162hE2);
                handlerA09.post(oat);
                return C0Es.A00;
            case 49:
                C479229a c479229a3 = (C479229a) l73.A01;
                C41681s6 c41681s63 = c479229a3.A06;
                C57162hE c57162hE3 = (C57162hE) l73.A00;
                C169037vG.A0D(c41681s63, c57162hE3, "");
                handlerA09 = AnonymousClass001.A09();
                oat = new OAT(c479229a3, c57162hE3);
                handlerA09.post(oat);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01d8  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        HTZ htz;
        C118825ig c118825ig;
        C44871L9k c44871L9kA01;
        int i;
        HTZ htz2;
        int i2;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        boolean z;
        Object objInvoke;
        int i3 = this.f2629$t;
        switch (i3) {
            case 0:
                ((C03G) this.A00).element = ((C56410S5e) this.A01).A0F();
                return C0Es.A00;
            case 1:
                TFG.A00((AbstractC58722TbZ) this.A00, (TFG) this.A01);
                return C0Es.A00;
            case 2:
                return A02(this);
            case 3:
                return A00(this);
            case 4:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.A00));
            case 5:
                return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent((MotionEvent) this.A00));
            case 6:
                return A01(this);
            case 7:
                ((View) this.A01).removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC36671HbK) this.A00);
                return C0Es.A00;
            case 8:
                ((Lifecycle) this.A00).removeObserver((LifecycleObserver) this.A01);
                return C0Es.A00;
            case 9:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null && (objInvoke = function0.invoke()) != null) {
                    return objInvoke;
                }
                InterfaceC60153UAx interfaceC60153UAx = (InterfaceC60153UAx) this.A01;
                if (interfaceC60153UAx.BVT()) {
                    return AbstractC57389SmT.A00(0L, AbstractC57430Sn9.A00(interfaceC60153UAx.BEH()));
                }
                return null;
            case 10:
                ((C175788Ij) this.A01).A00.DGw((C0U1) this.A00);
                return C0Es.A00;
            case 11:
                AbstractC44830L7m abstractC44830L7m = ((L7n) this.A01).A00;
                Object obj = this.A00;
                C24750yX.A0G(obj, 0);
                synchronized (abstractC44830L7m.A02) {
                    LinkedHashSet linkedHashSet = abstractC44830L7m.A03;
                    if (linkedHashSet.remove(obj) && linkedHashSet.isEmpty()) {
                        abstractC44830L7m.A02();
                    }
                }
                return C0Es.A00;
            case 12:
                final C101914pP c101914pP = (C101914pP) this.A01;
                WorkDatabase workDatabase = c101914pP.A04;
                C24750yX.A0C(workDatabase);
                final UUID uuid = (UUID) this.A00;
                workDatabase.A0D(new Runnable() { // from class: X.O9u
                    public static final String __redex_internal_original_name = "CancelWorkRunnable$forId$1$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC118475hm.A01(c101914pP, C24750yX.A03(uuid));
                    }
                });
                AbstractC103644sy.A00(workDatabase, c101914pP.A07);
                return C0Es.A00;
            case 13:
                return ((Function1) this.A00).invoke(this.A01);
            case 14:
                htz2 = (HTZ) this.A01;
                C24750yX.A0G(htz2, 0);
                i2 = 41;
                interfaceC44543KyPAnO = htz2.AnO(i2);
                if (interfaceC44543KyPAnO != null) {
                    AbstractC36766Hcw.A01(htz2, (C118825ig) this.A00, C44871L9k.A01, interfaceC44543KyPAnO);
                }
                return C0Es.A00;
            case 15:
                htz2 = (HTZ) this.A01;
                C24750yX.A0G(htz2, 0);
                i2 = 40;
                interfaceC44543KyPAnO = htz2.AnO(i2);
                if (interfaceC44543KyPAnO != null) {
                }
                return C0Es.A00;
            case 16:
                C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                htz = (HTZ) this.A01;
                c36443HSzA0Y.A04(htz, 0);
                c118825ig = (C118825ig) this.A00;
                c36443HSzA0Y.A03(c118825ig);
                c44871L9kA01 = c36443HSzA0Y.A01();
                C24750yX.A0G(htz, 0);
                i = 42;
                AbstractC36766Hcw.A01(htz, c118825ig, c44871L9kA01, htz.AnO(i));
                return C0Es.A00;
            case 17:
                C36443HSz c36443HSzA0Y2 = AbstractC44810L6p.A0Y();
                htz = (HTZ) this.A01;
                c36443HSzA0Y2.A04(htz, 0);
                c118825ig = (C118825ig) this.A00;
                c36443HSzA0Y2.A03(c118825ig);
                c44871L9kA01 = c36443HSzA0Y2.A01();
                C24750yX.A0G(htz, 0);
                i = 45;
                AbstractC36766Hcw.A01(htz, c118825ig, c44871L9kA01, htz.AnO(i));
                return C0Es.A00;
            case 18:
                C36443HSz c36443HSzA0Y3 = AbstractC44810L6p.A0Y();
                htz = (HTZ) this.A01;
                c36443HSzA0Y3.A04(htz, 0);
                c118825ig = (C118825ig) this.A00;
                c36443HSzA0Y3.A03(c118825ig);
                c44871L9kA01 = c36443HSzA0Y3.A01();
                C24750yX.A0G(htz, 0);
                i = 48;
                AbstractC36766Hcw.A01(htz, c118825ig, c44871L9kA01, htz.AnO(i));
                return C0Es.A00;
            case 19:
                C27298CsD c27298CsD = (C27298CsD) this.A01;
                HTZ htz3 = (HTZ) this.A00;
                if (c27298CsD.A02.getValue() != null) {
                    AbstractC36766Hcw.A01(htz3, c27298CsD.A01, AbstractC44812L6r.A0x(htz3), (InterfaceC44543KyP) c27298CsD.A02.getValue());
                }
                return C0Es.A00;
            case 20:
                C27298CsD.A00((C27298CsD) this.A01, (HTZ) this.A00, false, true);
                return C0Es.A00;
            case 21:
                C27298CsD.A00((C27298CsD) this.A01, (HTZ) this.A00, false, false);
                return C0Es.A00;
            case 22:
                C118825ig c118825ig2 = ((C27298CsD) this.A01).A01;
                HTZ htzB0l = ((HTZ) this.A00).B0l(43);
                if (htzB0l != null) {
                    return AbstractC22353AkE.A0s(htzB0l, c118825ig2);
                }
                throw C18N.A0j();
            case 23:
                ((C22B) this.A01).A05(null, false).A04(new C27991DHn(this.A00, 0));
                return C0Es.A00;
            case 24:
                AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) this.A01;
                if (accountSwitchPerfLogger.A02 != null && accountSwitchPerfLogger.A06()) {
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A00;
                    quickPerformanceLogger.markerAnnotate(2293791, "slow_auth_operation", accountSwitchPerfLogger.A02);
                    quickPerformanceLogger.markerAnnotate(2293791, "slow_auth_operation_duration", C273418w.A01(accountSwitchPerfLogger.A07) - accountSwitchPerfLogger.A00);
                }
                return C0Es.A00;
            case 25:
                ((C273418w) this.A00).A00.get();
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06((InterfaceC90234Iy) ((C273418w) this.A01).A00.get());
                return new C1OR(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153573271798219L));
            case 26:
                if (!((Boolean) ((C0K4) this.A01).getValue()).booleanValue()) {
                    z = ((Boolean) ((C0K4) this.A00).getValue()).booleanValue();
                }
                return Boolean.valueOf(z);
            case 27:
                AnonymousClass194 anonymousClass194 = (AnonymousClass194) this.A01;
                return C3D9.A00((ViewerContext) this.A00, !C24750yX.areEqual(anonymousClass194.A0H.A02, ViewerContext.A01) ? anonymousClass194.A0H.A02 : (ViewerContext) this.A00);
            case 28:
                N21 n21A01 = ((AbstractC36523HXa) this.A00).A01();
                InterfaceC44079Kqk interfaceC44079Kqk = ((HXW) this.A01).A00;
                synchronized (n21A01.A00) {
                    n21A01.A01.remove(interfaceC44079Kqk);
                }
                return C0Es.A00;
            case 29:
                HXW hxw = (HXW) this.A01;
                InterfaceC44079Kqk interfaceC44079Kqk2 = hxw.A00;
                if (interfaceC44079Kqk2 == null) {
                    return null;
                }
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A00;
                abstractC36523HXa.A01().A00(interfaceC44079Kqk2);
                return new C2JO(new L73(28, hxw, abstractC36523HXa));
            case 30:
                return AbstractC44889LAi.A00(AbstractC480329m.A00((C479229a) this.A01), (FbUserSession) this.A00);
            case 31:
                AbstractC44810L6p.A1H(AbstractC44812L6r.A0v(), (InterfaceC44543KyP) this.A01, this.A00);
                return C0Es.A00;
            case 32:
                C49119Ngq c49119Ngq = (C49119Ngq) this.A01;
                C49119Ngq.A01(c49119Ngq, false);
                ((View) this.A00).bringToFront();
                List list = c49119Ngq.A0A;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC44810L6p.A0g(it).run();
                }
                list.clear();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                NG9 ng9 = (NG9) this.A00;
                C24750yX.A0G(ng9, 0);
                Mb9.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, N4V.A01(ng9.A07), false), ng9, "AUTOMATIC_CONTACT_UPDATE_TOAST_DISMISS_BY_BOTTOMSHEET", MHW.A03.value);
                ((C41875Jqv) this.A01).A01 = null;
                return C0Es.A00;
            case 34:
            default:
                return A03(this, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                N4X.A00(EnumC99524kr.A06, (MH5) this.A01, (NG9) this.A00, C0RG.A01);
                return C0Es.A00;
        }
    }
}
