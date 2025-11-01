package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HXu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36541HXu extends AbstractC36658Hb7 {
    public static final C36541HXu A00 = new C36541HXu();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Drawable A00(C118825ig c118825ig, HTZ htz) {
        String strA11 = AbstractC22357AkI.A11(htz, "primary", 38);
        if ("circular".equals(strA11)) {
            Context context = c118825ig.A00;
            C37079HiC c37079HiC = new C37079HiC();
            Paint paintA0U = AbstractC36435HSq.A0U();
            c37079HiC.A04 = paintA0U;
            paintA0U.setAntiAlias(false);
            paintA0U.setDither(true);
            AbstractC36435HSq.A1R(paintA0U);
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            c37079HiC.A03 = AbstractC36836He5.A00(context, 12.0f);
            c37079HiC.A05 = AbstractC36435HSq.A0a();
            c37079HiC.A06 = c118825ig.A05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37079HiC;
        }
        Integer num = "elevated".equals(strA11) ? C0RG.A0C : C18M.A00(529).equals(strA11) ? C0RG.A0N : C0RG.A00;
        HTZ htzB0l = htz.B0l(36);
        int iA00 = htzB0l != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l, 0) : 0;
        List listAwH = htz.AwH(35);
        C24750yX.A0C(listAwH);
        Iterator it = listAwH.iterator();
        int i = 0;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h != null) {
                switch (strA0h.hashCode()) {
                    case -1383228885:
                        if (!strA0h.equals("bottom")) {
                            break;
                        } else {
                            i |= 8;
                            break;
                        }
                    case 96673:
                        if (!strA0h.equals("all")) {
                            break;
                        } else {
                            i = 15;
                            break;
                        }
                    case 115029:
                        if (!strA0h.equals("top")) {
                            break;
                        } else {
                            i |= 1;
                            break;
                        }
                    case 3317767:
                        if (!strA0h.equals("left")) {
                            break;
                        } else {
                            i |= 2;
                            break;
                        }
                    case 108511772:
                        if (!strA0h.equals("right")) {
                            break;
                        } else {
                            i |= 4;
                            break;
                        }
                }
            }
        }
        return new C37101HiY(c118825ig.A00, c118825ig, num, iA00, i);
    }

    @Override // p000X.AbstractC36658Hb7
    public Drawable A01(C118825ig c118825ig, HTZ htz, HTZ htz2) {
        Integer num;
        int i = htz.A05;
        if (i == 15775) {
            return A00(c118825ig, htz);
        }
        if (i != 16526) {
            return super.A01(c118825ig, htz, htz2);
        }
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        String strA11 = AbstractC22357AkI.A11(htz, "rectangle", 43);
        Integer[] numArr = JIF.A00;
        int length = numArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                AbstractC36971HgL.A02("CDSShadowDrawableV2Utils", AbstractC10760Rg.A0Z("Error finding Shape enum value for: ", strA11));
                num = C0RG.A00;
                break;
            }
            num = numArr[i2];
            if ((1 - num.intValue() != 0 ? "rectangle" : "circle").equals(strA11)) {
                break;
            }
            i2++;
        }
        float fMax = Math.max(0.0f, AbstractC36540HXt.A00(htz, AbstractC36836He5.A00(context, 16.0f), 42));
        HTZ htzB0l = htz.B0l(36);
        int iA00 = htzB0l != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l, 0) : 0;
        HTZ htzB0l2 = htz.B0l(41);
        int iA002 = htzB0l2 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0) : -13350828;
        return C0RG.A01 == num ? new C37081HiE(iA002, iA00, fMax) : new C37088HiL(Math.max(0.0f, AbstractC36540HXt.A00(htz, AbstractC36836He5.A00(context, 4.0f), 35)), fMax, Math.max(0.0f, AbstractC36540HXt.A00(htz, AbstractC36836He5.A00(context, 16.0f), 38)), Math.max(0.0f, AbstractC36540HXt.A00(htz, AbstractC36836He5.A00(context, 16.0f), 40)), iA002, iA00, true, true);
    }
}
