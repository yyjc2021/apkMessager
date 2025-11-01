package p000X;

import android.graphics.Path;
import android.graphics.RectF;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6iH */
/* loaded from: classes4.dex */
public final class C140786iH {
    public final Map A00 = new LinkedHashMap();
    public final Map A01 = new LinkedHashMap();

    @NeverInline
    public C140786iH() {
    }

    private final C7TA A00(String str) {
        Map map = this.A00;
        Object obj = map.get(str);
        Object obj2 = obj;
        if (obj == null) {
            C7TA c7ta = new C7TA();
            c7ta.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TC7 tc7 = (TC7) this.A01.remove(str);
            if (tc7 != null) {
                c7ta.A00(tc7);
            }
            map.put(str, c7ta);
            obj2 = c7ta;
        }
        return (C7TA) obj2;
    }

    public final void A01(C56359S3c c56359S3c, String str) {
        C7TA c7taA00 = A00(str);
        c7taA00.A03 = AbstractC93734aB.A1C(c56359S3c);
        String strA0Z = AbstractC10760Rg.A0Z(c7taA00.A02, "back");
        if (!C24750yX.areEqual(c56359S3c.A05, strA0Z)) {
            C24750yX.A0G(strA0Z, 0);
            c56359S3c.A05 = strA0Z;
            c56359S3c.A06.clear();
            c56359S3c.A01.removeCallbacksAndMessages(null);
            c56359S3c.invalidate();
            Path path = new Path();
            path.moveTo(-13.0f, 15.0f);
            path.lineTo(5.0f, -18.0f);
            c56359S3c.A05(path, 0.5f, 5.0f, 51, 500L, false);
            Path path2 = new Path();
            path2.moveTo(-6.0f, -3.0f);
            path2.lineTo(6.0f, -15.0f);
            c56359S3c.A05(path2, 0.5f, -5.0f, 53, 650L, false);
        }
        TC7 tc7 = c7taA00.A00;
        if (tc7 != null) {
            c56359S3c.A06(tc7);
            c7taA00.A00 = null;
        }
    }

    public final void A02(C56359S3c c56359S3c, String str) {
        C7TA c7taA00 = A00(str);
        c7taA00.A04 = AbstractC93734aB.A1C(c56359S3c);
        String strA0Z = AbstractC10760Rg.A0Z(c7taA00.A02, "front");
        if (!C24750yX.areEqual(c56359S3c.A05, strA0Z)) {
            C24750yX.A0G(strA0Z, 0);
            c56359S3c.A05 = strA0Z;
            c56359S3c.A06.clear();
            c56359S3c.A01.removeCallbacksAndMessages(null);
            c56359S3c.invalidate();
            Path path = new Path();
            path.moveTo(-11.0f, 19.0f);
            path.quadTo(-5.0f, 13.0f, 12.0f, 7.0f);
            c56359S3c.A05(path, 0.67f, 15.0f, 85, 0L, true);
            Path path2 = new Path();
            path2.moveTo(22.0f, 12.0f);
            path2.quadTo(-8.0f, 12.0f, -8.0f, 12.0f);
            c56359S3c.A05(path2, 0.5f, -15.0f, 83, 200L, true);
            Path path3 = new Path();
            path3.moveTo(45.0f, 20.0f);
            path3.lineTo(15.0f, 20.0f);
            path3.arcTo(new RectF(-15.0f, -40.0f, 45.0f, 20.0f), 90.0f, 90.0f);
            c56359S3c.A05(path3, 1.0f, -15.0f, 51, 425L, true);
            Path path4 = new Path();
            path4.lineTo(-10.0f, -21.0f);
            c56359S3c.A05(path4, 0.33f, -15.0f, 53, 575L, true);
        }
        TC7 tc7 = c7taA00.A01;
        if (tc7 != null) {
            c56359S3c.A06(tc7);
            c7taA00.A01 = null;
        }
    }

    public final void A03(C56359S3c c56359S3c, String str) {
        Map map = this.A00;
        C7TA c7ta = (C7TA) map.get(str);
        if (c7ta != null) {
            WeakReference weakReference = c7ta.A03;
            if (weakReference != null) {
                if (weakReference.get() != c56359S3c) {
                    return;
                } else {
                    c7ta.A03 = null;
                }
            }
            if (c7ta.A04 == null) {
                map.remove(str);
            }
        }
    }

    public final void A04(C56359S3c c56359S3c, String str) {
        Map map = this.A00;
        C7TA c7ta = (C7TA) map.get(str);
        if (c7ta != null) {
            WeakReference weakReference = c7ta.A04;
            if (weakReference != null && weakReference.get() == c56359S3c) {
                c7ta.A04 = null;
                weakReference = null;
            }
            if (c7ta.A03 == null && weakReference == null) {
                map.remove(str);
            }
        }
    }
}
