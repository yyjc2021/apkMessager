package p000X;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class S8o extends AbstractC59561TsQ {
    public static final String[] A01 = {"android:visibility:visibility", "android:visibility:parent"};
    public int A00 = 3;

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0058, code lost:
    
        if (r5.A01 == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0063, code lost:
    
        if (r1 == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x006c, code lost:
    
        if (r5.A03 == null) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TDV A01(TN1 tn1, TN1 tn12) {
        TDV tdv = new TDV();
        tdv.A05 = false;
        tdv.A04 = false;
        ViewGroup viewGroup = null;
        if (tn1 != null) {
            Map map = tn1.A02;
            if (map.containsKey("android:visibility:visibility")) {
                tdv.A01 = AbstractC50866Og1.A0A("android:visibility:visibility", map);
                tdv.A03 = (ViewGroup) map.get("android:visibility:parent");
            } else {
                tdv.A01 = -1;
                tdv.A03 = null;
            }
        }
        if (tn12 != null) {
            Map map2 = tn12.A02;
            if (map2.containsKey("android:visibility:visibility")) {
                tdv.A00 = AbstractC50866Og1.A0A("android:visibility:visibility", map2);
                viewGroup = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                tdv.A00 = -1;
            }
        }
        tdv.A02 = viewGroup;
        if (tn1 == null) {
            if (tdv.A00 != 0) {
                if (tn12 == null) {
                }
                return tdv;
            }
            tdv.A04 = true;
        } else if (tn12 != null) {
            int i = tdv.A01;
            int i2 = tdv.A00;
            if (i != i2 || tdv.A03 != viewGroup) {
                if (i != i2) {
                    if (i != 0) {
                    }
                    tdv.A04 = false;
                } else {
                    if (viewGroup != null) {
                    }
                    tdv.A04 = false;
                }
            }
            return tdv;
        }
        tdv.A05 = true;
        return tdv;
    }

    public static void A02(TN1 tn1) {
        View view = tn1.A00;
        int visibility = view.getVisibility();
        Map map = tn1.A02;
        C18N.A1N("android:visibility:visibility", map, visibility);
        map.put("android:visibility:parent", view.getParent());
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getLocationOnScreen(iArrA1Z);
        map.put("android:visibility:screenLocation", iArrA1Z);
    }

    public ObjectAnimator A0m(View view, ViewGroup viewGroup, TN1 tn1, TN1 tn12) {
        Number numberA0m;
        S92 s92 = (S92) this;
        Property property = T9E.A00;
        float fFloatValue = 0.0f;
        if (tn1 != null && (numberA0m = C18N.A0m("android:fade:transitionAlpha", tn1.A02)) != null) {
            fFloatValue = numberA0m.floatValue();
        }
        return S92.A00(view, s92, fFloatValue, 1.0f);
    }

    public ObjectAnimator A0n(View view, ViewGroup viewGroup, TN1 tn1, TN1 tn12) {
        Number numberA0m;
        S92 s92 = (S92) this;
        Property property = T9E.A00;
        Number numberA0m2 = C18N.A0m("android:fade:transitionAlpha", tn1.A02);
        ObjectAnimator objectAnimatorA00 = S92.A00(view, s92, numberA0m2 != null ? numberA0m2.floatValue() : 1.0f, 0.0f);
        if (objectAnimatorA00 == null) {
            float fFloatValue = 1.0f;
            if (tn12 != null && (numberA0m = C18N.A0m("android:fade:transitionAlpha", tn12.A02)) != null) {
                fFloatValue = numberA0m.floatValue();
            }
            T9E.A02.A04(view, fFloatValue);
        }
        return objectAnimatorA00;
    }
}
