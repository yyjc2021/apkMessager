package p000X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.NeD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48966NeD implements InterfaceC44628Kzm {

    /* renamed from: $t */
    public final int f2869$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C48966NeD(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2869$t = i;
        this.A01 = obj;
        this.A03 = obj3;
        this.A00 = obj4;
        this.A02 = obj2;
    }

    public static PathInterpolator A00(HTZ htz) {
        return htz == null ? new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f) : new PathInterpolator(htz.Ap7(35, 0.0f), htz.Ap7(38, 0.0f), htz.Ap7(36, 1.0f), htz.Ap7(40, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        int i;
        Activity activityA00;
        Window window;
        View viewFindViewById;
        int iHashCode;
        AbstractC36523HXa abstractC36523HXa;
        C118825ig c118825ig2 = c118825ig;
        if (this.f2869$t != 0) {
            if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig2.A02) == null) {
                abstractC36523HXa = (AbstractC36523HXa) this.A01;
            }
            C41648Jl5 c41648Jl5 = C41648Jl5.A00;
            HYD hyd = (HYD) this.A03;
            C24750yX.A0F(hyd);
            c41648Jl5.A00(abstractC36523HXa, hyd, null, new L8D(4, this.A00, this.A02, abstractC36523HXa));
            abstractC36523HXa.A01().A01(AbstractC56223RyW.A00(31));
            return;
        }
        C24750yX.A0G(context, 0);
        HYD hyd2 = (HYD) this.A03;
        HTZ htz = (HTZ) this.A02;
        if (c118825ig == null) {
            c118825ig2 = (C118825ig) this.A00;
        }
        InterfaceC44480KxM interfaceC44480KxM = c118825ig2.A02;
        final C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
        int i2 = htz.getInt(35, 5000);
        int i3 = htz.getInt(42, 100);
        int i4 = htz.getInt(36, 100);
        PathInterpolator pathInterpolatorA00 = A00(htz.B0l(43));
        PathInterpolator pathInterpolatorA002 = A00(htz.B0l(38));
        final InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(41);
        InterfaceC50442OSv interfaceC50442OSv = new InterfaceC50442OSv() { // from class: X.Ndz
            @Override // p000X.InterfaceC50442OSv
            public final void CUL() {
                InterfaceC44543KyP interfaceC44543KyP = interfaceC44543KyPAnO;
                C36624HaZ c36624HaZ2 = c36624HaZ;
                if (interfaceC44543KyP != null) {
                    AbstractC44810L6p.A1G(c36624HaZ2, interfaceC44543KyP);
                }
            }
        };
        final InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(40);
        InterfaceC50441OSu interfaceC50441OSu = new InterfaceC50441OSu() { // from class: X.Ndx
            @Override // p000X.InterfaceC50441OSu
            public final void C18() {
                InterfaceC44543KyP interfaceC44543KyP = interfaceC44543KyPAnO2;
                C36624HaZ c36624HaZ2 = c36624HaZ;
                if (interfaceC44543KyP != null) {
                    AbstractC44810L6p.A1G(c36624HaZ2, interfaceC44543KyP);
                }
            }
        };
        boolean z = htz.getBoolean(54, false);
        String id = hyd2.A02.getId();
        boolean zEquals = "mini".equals(htz.getString(44));
        String string = htz.getString(48);
        Integer num2 = (string == null || (iHashCode = string.hashCode()) == -1383228885 || iHashCode != 115029 || !string.equals("top")) ? C0RG.A01 : C0RG.A00;
        if (i2 == -1) {
            throw AnonymousClass001.A0L("Auto-dismiss duration must be >= 0ms");
        }
        MW5 mw5 = new MW5();
        mw5.A03 = context;
        mw5.A09 = interfaceC44480KxM;
        mw5.A08 = hyd2;
        mw5.A00 = i2;
        mw5.A02 = i3;
        mw5.A01 = i4;
        mw5.A05 = pathInterpolatorA00;
        mw5.A04 = pathInterpolatorA002;
        mw5.A07 = interfaceC50442OSv;
        mw5.A06 = interfaceC50441OSu;
        mw5.A0D = z;
        mw5.A0B = id;
        mw5.A0C = zEquals;
        mw5.A0A = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LJS ljs = new LJS(context, null);
        ljs.A04 = new LE6(ljs, 1);
        ljs.A03 = new LE6(ljs, 2);
        ljs.A0F = new O70(ljs);
        DEd dEd = new DEd(ljs, 0);
        ljs.A05 = dEd;
        ljs.A0H = zEquals;
        ljs.A0E = num2;
        DEd dEd2 = dEd;
        if (!zEquals) {
            C45001LIx c45001LIx = new C45001LIx();
            c45001LIx.A00 = ljs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            dEd2 = c45001LIx;
        }
        ljs.A06 = new GestureDetector(context, dEd2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44480KxM interfaceC44480KxM2 = mw5.A09;
        HYD hyd3 = mw5.A08;
        C36768Hcy c36768Hcy = ljs.A0D;
        if (c36768Hcy != null) {
            c36768Hcy.A03();
            ljs.A0D = null;
        }
        AbstractC36771Hd1 abstractC36771Hd1 = ljs.A0C;
        if (abstractC36771Hd1 != null) {
            ljs.removeView(abstractC36771Hd1);
        }
        Context context2 = ljs.getContext();
        if (!context.equals(context2)) {
            AbstractC36971HgL.A02("bk.action.toast.ShowToastV2", "Different Android context for BloksHostingComponent and FoABloksPopoverView");
        }
        ljs.A0C = new C36783HdD(context);
        Map mapEmptyMap = Collections.emptyMap();
        Map mapEmptyMap2 = Collections.emptyMap();
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        LBR.A00(hyd3);
        LBR.A00(interfaceC44480KxM2);
        C36768Hcy c36768Hcy2 = new C36768Hcy(context, sparseArrayA0f, hyd3, interfaceC44480KxM2, mapEmptyMap, mapEmptyMap2);
        ljs.A0D = c36768Hcy2;
        c36768Hcy2.A04(ljs.A0C);
        AbstractC36771Hd1 abstractC36771Hd12 = ljs.A0D.A00;
        if (abstractC36771Hd12 == null) {
            AbstractC36971HgL.A02("bk.action.toast.ShowToastV2", "Cannot add null Bloks content view to PopoverView container.");
        } else {
            ljs.addView(abstractC36771Hd12);
        }
        ljs.A00 = mw5.A00;
        ljs.A02 = mw5.A02;
        ljs.A01 = mw5.A01;
        ljs.A08 = mw5.A05;
        ljs.A07 = mw5.A04;
        ljs.A0A = new C48954Ndy(mw5);
        ljs.A09 = new C48952Ndw(ljs, mw5);
        ljs.A0I = mw5.A0D;
        ljs.setTag(R.id._name_removed__res_0x7f0b08c3, mw5.A0B);
        boolean z2 = mw5.A0C;
        Integer num3 = mw5.A0A;
        LJS ljs2 = (LJS) AbstractC48478N6v.A00.get();
        if (ljs2 != null) {
            ljs2.A02(ljs2.A01);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(z2 ? -2 : -1, -2, 99, 8, -3);
        if (z2) {
            i = 17;
        } else {
            i = 80;
            if (num3.equals(C0RG.A00)) {
                i = 48;
            }
        }
        layoutParams.gravity = i;
        try {
            ViewManager viewManager = (ViewManager) context.getSystemService("window");
            if (viewManager == null) {
                throw AnonymousClass001.A0P("Window manager required but not found.");
            }
            viewManager.addView(ljs, layoutParams);
            AbstractC48478N6v.A00 = AbstractC93734aB.A1C(ljs);
            ljs.setAlpha(0.0f);
            if (ljs.A0I && ljs.A0E.equals(C0RG.A01) && (activityA00 = LBN.A00(context2)) != null && (window = activityA00.getWindow()) != null && (viewFindViewById = window.getDecorView().findViewById(android.R.id.content)) != null) {
                ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 viewTreeObserverOnGlobalLayoutListenerC36897Hf7 = new ViewTreeObserverOnGlobalLayoutListenerC36897Hf7(viewFindViewById, false);
                ljs.A0B = viewTreeObserverOnGlobalLayoutListenerC36897Hf7;
                viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A03.add(new C48968NeF(viewFindViewById, ljs));
                ljs.A0B.onGlobalLayout();
            }
            ljs.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(ljs, 0));
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
