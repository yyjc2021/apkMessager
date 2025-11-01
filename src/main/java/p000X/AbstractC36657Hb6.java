package p000X;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import java.util.List;

/* renamed from: X.Hb6 */
/* loaded from: classes8.dex */
public abstract class AbstractC36657Hb6 {
    public static int A00(C118825ig c118825ig, HTZ htz) {
        HTZ htzB0l = htz.B0l(38);
        if (htzB0l != null) {
            return AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
        }
        try {
            return AbstractC22737Aql.A08(htz.A0G(), -16777216);
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(c118825ig, "ColorDrawableUtils", "Error parsing border color in BoxDecoration", e);
            return 0;
        }
    }

    public static C36580HZp A01(C118825ig c118825ig, HTZ htz, int i) throws C39712Ith {
        C36580HZp c36580HZp = new C36580HZp();
        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 46);
        int iA00 = AbstractC36583HZt.A00(htz.AwH(56), 0);
        int iA002 = A00(c118825ig, htz);
        float fA002 = AbstractC36540HXt.A00(htz, 0.0f, 40);
        float[] fArrA02 = A02(htz.AwH(62));
        float fA003 = AbstractC36540HXt.A00(htz, 0.0f, 63);
        c36580HZp.A05.setColor(i);
        Paint paint = c36580HZp.A04;
        paint.setColor(iA002);
        paint.setStrokeWidth(fA002);
        if (fA002 > 0.0f && fArrA02 != null) {
            paint.setPathEffect(new DashPathEffect(fArrA02, fA003));
        }
        c36580HZp.A02 = fA00;
        c36580HZp.A03 = iA00;
        float f = fA002 / 2.0f;
        c36580HZp.A00 = f;
        c36580HZp.A01 = fA00 - f;
        return c36580HZp;
    }

    public static float[] A02(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        float[] fArr = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String strA0w = C18N.A0w(list, i);
            float fA02 = 0.0f;
            if (strA0w != null) {
                fA02 = AbstractC22737Aql.A02(strA0w);
            }
            fArr[i] = fA02;
        }
        return fArr;
    }
}
