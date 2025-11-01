package p000X;

import android.content.Context;
import android.view.View;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Hbo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36701Hbo implements InterfaceC50489OVb {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public View A0B;
    public ViewTreeObserverOnPreDrawListenerC36678HbR A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(HTZ htz) {
        boolean z;
        this.A00 = htz.Ap7(141, 1.0f);
        try {
            String string = htz.getString(38);
            this.A09 = AbstractC36540HXt.A00(htz, 0.0f, 38);
            if (string != null) {
                boolean z2 = string.endsWith("%");
                this.A0H = z2;
                String string2 = htz.getString(40);
                this.A0A = AbstractC36540HXt.A00(htz, 0.0f, 40);
                if (string2 != null) {
                    boolean z3 = string2.endsWith("%");
                    this.A0I = z3;
                }
            }
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(null, "ViewTransformsExtensionBinderUtils", "Could not parse translation value.", e);
        }
        this.A07 = htz.Ap7(35, 1.0f);
        this.A08 = htz.Ap7(36, 1.0f);
        this.A04 = htz.Ap7(138, 0.0f);
        this.A05 = htz.Ap7(44, 0.0f);
        this.A06 = htz.Ap7(45, 0.0f);
        this.A01 = htz.Ap7(43, 1280.0f);
        try {
            String string3 = htz.getString(41);
            String string4 = htz.getString(42);
            if (string3 == null && string4 == null) {
                return;
            }
            this.A0E = true;
            this.A02 = AbstractC36540HXt.A00(htz, 50.0f, 41);
            this.A03 = AbstractC36540HXt.A00(htz, 50.0f, 42);
            if (string3 != null) {
                z = string3.endsWith("%");
            }
            this.A0F = z;
            this.A0G = string4 == null || string4.endsWith("%");
        } catch (C39712Ith e2) {
            AbstractC36971HgL.A00(null, "ViewTransformsExtensionBinderUtils", "Could not parse pivot value.", e2);
        }
    }

    @Override // p000X.InterfaceC50489OVb
    public boolean CwK(C118825ig c118825ig, Object obj, int i) {
        C24750yX.A0G(obj, 2);
        if (i == 35) {
            float fFloatValue = ((Number) obj).floatValue();
            this.A07 = fFloatValue;
            View view = this.A0B;
            if (view == null) {
                return true;
            }
            view.setScaleX(fFloatValue);
            return true;
        }
        if (i == 36) {
            float fFloatValue2 = ((Number) obj).floatValue();
            this.A08 = fFloatValue2;
            View view2 = this.A0B;
            if (view2 == null) {
                return true;
            }
            view2.setScaleY(fFloatValue2);
            return true;
        }
        if (i == 38) {
            try {
                String str = (String) obj;
                this.A09 = str != null ? AbstractC22737Aql.A02(str) : 0.0f;
                C24750yX.A0G(str, 0);
                this.A0H = str.endsWith("%");
            } catch (C39712Ith e) {
                AbstractC36971HgL.A00(c118825ig, "ViewTransformsExtensionBinderUtils", "Could not parse translation_x value. ", e);
            }
            View view3 = this.A0B;
            if (view3 == null) {
                return true;
            }
            float fA04 = AbstractC36435HSq.A04(view3);
            float f = this.A09;
            view3.setTranslationX(AbstractC36438HSt.A02(f, fA04, f, this.A0H ? 1 : 0));
            return true;
        }
        if (i == 138) {
            float fFloatValue3 = ((Number) obj).floatValue();
            this.A04 = fFloatValue3;
            View view4 = this.A0B;
            if (view4 == null) {
                return true;
            }
            view4.setRotation(fFloatValue3);
            return true;
        }
        if (i == 141) {
            float fFloatValue4 = ((Number) obj).floatValue();
            this.A00 = fFloatValue4;
            View view5 = this.A0B;
            if (view5 == null) {
                return true;
            }
            view5.setAlpha(fFloatValue4);
            return true;
        }
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                try {
                    String str2 = (String) obj;
                    this.A0A = str2 != null ? AbstractC22737Aql.A02(str2) : 0.0f;
                    C24750yX.A0G(str2, 0);
                    this.A0I = str2.endsWith("%");
                } catch (C39712Ith e2) {
                    AbstractC36971HgL.A00(c118825ig, "ViewTransformsExtensionBinderUtils", "Could not parse translation_y value. ", e2);
                }
                View view6 = this.A0B;
                if (view6 != null) {
                    float fA05 = AbstractC36435HSq.A05(view6);
                    float f2 = this.A0A;
                    view6.setTranslationY(AbstractC36438HSt.A02(f2, fA05, f2, this.A0I ? 1 : 0));
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                try {
                    String str3 = (String) obj;
                    this.A02 = AbstractC22737Aql.A02(str3);
                    C24750yX.A0G(str3, 0);
                    this.A0F = str3.endsWith("%");
                    this.A0E = true;
                } catch (C39712Ith e3) {
                    AbstractC36971HgL.A00(c118825ig, "ViewTransformsExtensionBinderUtils", "Could not parse pivot_x value. ", e3);
                }
                View view7 = this.A0B;
                if (view7 != null) {
                    float fA042 = AbstractC36435HSq.A04(view7);
                    float f3 = this.A02;
                    view7.setPivotX(AbstractC36438HSt.A02(f3, fA042, f3, this.A0F ? 1 : 0));
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                try {
                    String str4 = (String) obj;
                    this.A03 = AbstractC22737Aql.A02(str4);
                    C24750yX.A0G(str4, 0);
                    this.A0G = str4.endsWith("%");
                    this.A0E = true;
                } catch (C39712Ith e4) {
                    AbstractC36971HgL.A00(c118825ig, "ViewTransformsExtensionBinderUtils", "Could not parse pivot_y value. ", e4);
                }
                View view8 = this.A0B;
                if (view8 != null) {
                    float fA052 = AbstractC36435HSq.A05(view8);
                    float f4 = this.A03;
                    view8.setPivotY(AbstractC36438HSt.A02(f4, fA052, f4, this.A0G ? 1 : 0));
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                this.A01 = C18N.A00(obj);
                View view9 = this.A0B;
                if (view9 != null) {
                    Context contextA0B = AbstractC93734aB.A0B(view9);
                    float f5 = this.A01;
                    if (f5 == 0.0f) {
                        f5 = 2.1474836E9f;
                    }
                    float fA053 = AbstractC36438HSt.A05(contextA0B);
                    view9.setCameraDistance(fA053 * fA053 * (-f5) * AbstractC36741HcT.A00);
                    break;
                }
                break;
            case 44:
                float fA00 = C18N.A00(obj);
                this.A05 = fA00;
                View view10 = this.A0B;
                if (view10 != null) {
                    view10.setRotationX(fA00);
                    break;
                }
                break;
            case 45:
                float fA002 = C18N.A00(obj);
                this.A06 = fA002;
                View view11 = this.A0B;
                if (view11 != null) {
                    view11.setRotationY(fA002);
                    break;
                }
                break;
        }
        return true;
    }
}
