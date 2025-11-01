package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D4X {
    public C36667HbG A00;
    public C36667HbG A01;
    public final CX8 A02;
    public final C26098CRr A03;
    public final C118825ig A04;

    public D4X(CX8 cx8, C118825ig c118825ig) {
        C24750yX.A0G(c118825ig, 1);
        this.A04 = c118825ig;
        this.A02 = cx8;
        C26098CRr c26098CRr = new C26098CRr();
        c26098CRr.A00 = c118825ig;
        c26098CRr.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c26098CRr;
    }

    public static Float A00(Context context, int i) {
        return Float.valueOf(AbstractC41124JcZ.A01(context, i));
    }

    public final C2IB A01(View view, HTZ htz) {
        int i;
        int i2;
        C36667HbG c36667HbGA03;
        HTZ htzB0l = htz.B0l(43);
        if (htzB0l == null) {
            throw AnonymousClass001.A0L("Server should have ensured that the Tooltip Container always has a Tooltip.");
        }
        float fA00 = AbstractC36540HXt.A00(htzB0l, 0.0f, 49);
        float fA002 = AbstractC36540HXt.A00(htzB0l, 0.0f, 43);
        Resources resources = view.getResources();
        C118825ig c118825ig = this.A04;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        float fMin = Math.min(resources.getDisplayMetrics().widthPixels * 0.8f, AbstractC41124JcZ.A00(context, 300.0f));
        if (fA00 == 0.0f) {
            i = (int) fMin;
            int i3 = AbstractC44311x6.A00;
            i2 = Integer.MIN_VALUE;
        } else {
            i = (int) fA00;
            int i4 = AbstractC44311x6.A00;
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, i2);
        int iA00 = fA002 == 0.0f ? AbstractC44311x6.A00 : AbstractC22355AkG.A00((int) fA002);
        CX8 cx8 = this.A02;
        cx8.A01 = null;
        C36653Hb2 c36653Hb2 = C36667HbG.A04;
        C49632Go c49632GoA01 = c36653Hb2.A01(context, this.A01, c118825ig, AbstractC36654Hb3.A00(c118825ig), -1);
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        C36667HbG c36667HbGA032 = c36653Hb2.A03(c49632GoA01, htzB0l, null, AbstractC49552Gg.A00(iMakeMeasureSpec, iA00));
        this.A01 = c36667HbGA032;
        C2IB c2ib = c36667HbGA032.A01;
        int iA01 = c2ib.A01();
        int iA002 = c2ib.A00();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        view.getRootView().getWindowVisibleDisplayFrame(rect);
        int i5 = displayMetrics.widthPixels;
        int i6 = rect.bottom;
        int i7 = displayMetrics.heightPixels;
        if (i6 > i7) {
            i6 = i7;
        }
        int i8 = iArr[0];
        int i9 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        boolean zA00 = AbstractC36983HgX.A00(AbstractC93734aB.A0B(view));
        CZJ czj = new CZJ();
        czj.A05 = i5;
        czj.A04 = i6;
        czj.A02 = i8;
        czj.A03 = i9;
        czj.A01 = width;
        czj.A00 = height;
        czj.A07 = iA01;
        czj.A06 = iA002;
        czj.A08 = zA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26098CRr c26098CRr = this.A03;
        HashMap map = c26098CRr.A01;
        CZA cza = (CZA) map.get(czj);
        if (cza == null) {
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(40);
            if (interfaceC44543KyPAnO == null) {
                throw AnonymousClass001.A0L("Server should have ensured that the Tooltip Container always has on-compute-position.");
            }
            C118825ig c118825ig2 = c26098CRr.A00;
            Context context2 = c118825ig2.A00;
            C24750yX.A0C(context2);
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(A00(context2, czj.A05), 0);
            c36443HSz.A04(A00(context2, czj.A04), 1);
            c36443HSz.A04(A00(context2, czj.A02), 2);
            c36443HSz.A04(A00(context2, czj.A03), 3);
            c36443HSz.A04(A00(context2, czj.A01), 4);
            c36443HSz.A04(A00(context2, czj.A00), 5);
            c36443HSz.A04(A00(context2, czj.A07), 6);
            c36443HSz.A04(A00(context2, czj.A06), 7);
            c36443HSz.A04(Boolean.valueOf(czj.A08), 8);
            Object objA01 = AbstractC36766Hcw.A01(htz, c118825ig2, c36443HSz.A01(), interfaceC44543KyPAnO);
            C24750yX.A0C(objA01);
            HTZ htz2 = (HTZ) objA01;
            C24750yX.A0G(htz2, 0);
            float fAp7 = htz2.Ap7(43, 0.0f);
            float fAp72 = htz2.Ap7(44, 0.0f);
            float fAp73 = htz2.Ap7(42, 0.0f);
            float fAp74 = htz2.Ap7(41, 0.0f);
            float fAp75 = htz2.Ap7(38, 0.0f);
            float fAp76 = htz2.Ap7(40, 0.0f);
            float fAp77 = htz2.Ap7(48, 0.0f);
            float fAp78 = htz2.Ap7(46, 0.0f);
            float fAp79 = htz2.Ap7(55, 0.0f);
            float fAp710 = htz2.Ap7(56, 0.0f);
            float fAp711 = htz2.Ap7(54, 0.0f);
            float fAp712 = htz2.Ap7(53, 0.0f);
            String string = htz2.getString(45);
            for (EnumC39880IwP enumC39880IwP : EnumC39880IwP.values()) {
                if (C24750yX.areEqual(enumC39880IwP.value, string)) {
                    String strA0G = htz2.A0G();
                    for (EnumC39895Iwe enumC39895Iwe : EnumC39895Iwe.values()) {
                        if (C24750yX.areEqual(enumC39895Iwe.value, strA0G)) {
                            RectF rectF = new RectF(AbstractC41124JcZ.A00(context2, fAp7), AbstractC41124JcZ.A00(context2, fAp72), AbstractC41124JcZ.A00(context2, fAp7 + fAp73), AbstractC41124JcZ.A00(context2, fAp72 + fAp74));
                            RectF rectF2 = new RectF(AbstractC41124JcZ.A00(context2, fAp79), AbstractC41124JcZ.A00(context2, fAp710), AbstractC41124JcZ.A00(context2, fAp79 + fAp711), AbstractC41124JcZ.A00(context2, fAp710 + fAp712));
                            RectF rectF3 = new RectF(AbstractC41124JcZ.A00(context2, fAp75), AbstractC41124JcZ.A00(context2, fAp76), AbstractC41124JcZ.A00(context2, fAp75 + fAp77), AbstractC41124JcZ.A00(context2, fAp76 + fAp78));
                            cza = new CZA();
                            cza.A02 = rectF;
                            cza.A01 = rectF2;
                            cza.A00 = rectF3;
                            cza.A04 = enumC39880IwP;
                            cza.A03 = enumC39895Iwe;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            map.put(czj, cza);
                        }
                    }
                    throw C18N.A0j();
                }
            }
            throw C18N.A0j();
        }
        if (C24750yX.areEqual(cx8.A01, cza)) {
            c36667HbGA03 = this.A00;
            if (c36667HbGA03 == null) {
                return null;
            }
        } else {
            cx8.A01 = cza;
            C49632Go c49632GoA012 = c36653Hb2.A01(context, this.A00, c118825ig, AbstractC36654Hb3.A00(c118825ig), -1);
            RectF rectF4 = cza.A02;
            int iWidth = (int) rectF4.width();
            int iHeight = (int) rectF4.height();
            c36667HbGA03 = c36653Hb2.A03(c49632GoA012, htzB0l, null, AbstractC49512Gc.A04(iWidth, iWidth, iHeight, iHeight));
            this.A00 = c36667HbGA03;
        }
        return c36667HbGA03.A01;
    }
}
