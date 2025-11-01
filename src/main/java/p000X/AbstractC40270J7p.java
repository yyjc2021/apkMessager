package p000X;

import android.content.res.ColorStateList;
import java.util.ArrayList;

/* renamed from: X.J7p */
/* loaded from: classes8.dex */
public abstract class AbstractC40270J7p {
    public boolean A01() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (this instanceof C37615Hto) {
            C37615Hto c37615Hto = (C37615Hto) this;
            int i = 0;
            while (true) {
                ArrayList arrayList = c37615Hto.A0C;
                if (i >= arrayList.size()) {
                    return false;
                }
                if (((AbstractC40270J7p) arrayList.get(i)).A01()) {
                    break;
                }
                i++;
            }
        } else {
            if (!(this instanceof C37617Htq)) {
                return false;
            }
            C37617Htq c37617Htq = (C37617Htq) this;
            C40184J3y c40184J3y = c37617Htq.A09;
            if (c40184J3y.A02 != null || (colorStateList2 = c40184J3y.A01) == null || !colorStateList2.isStateful()) {
                C40184J3y c40184J3y2 = c37617Htq.A0A;
                if (c40184J3y2.A02 != null || (colorStateList = c40184J3y2.A01) == null || !colorStateList.isStateful()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean A02(int[] iArr) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        int iA0B;
        ColorStateList colorStateList2;
        int iA0B2;
        if (!(this instanceof C37615Hto)) {
            if (!(this instanceof C37617Htq)) {
                return false;
            }
            C37617Htq c37617Htq = (C37617Htq) this;
            C40184J3y c40184J3y = c37617Htq.A09;
            if (c40184J3y.A02 != null || (colorStateList2 = c40184J3y.A01) == null || !colorStateList2.isStateful() || (iA0B2 = AbstractC36437HSs.A0B(c40184J3y.A01, iArr)) == c40184J3y.A00) {
                z = false;
            } else {
                c40184J3y.A00 = iA0B2;
                z = true;
            }
            C40184J3y c40184J3y2 = c37617Htq.A0A;
            if (c40184J3y2.A02 != null || (colorStateList = c40184J3y2.A01) == null || !colorStateList.isStateful() || (iA0B = AbstractC36437HSs.A0B(c40184J3y2.A01, iArr)) == c40184J3y2.A00) {
                z2 = false;
            } else {
                c40184J3y2.A00 = iA0B;
                z2 = true;
            }
            return z2 | z;
        }
        C37615Hto c37615Hto = (C37615Hto) this;
        int i = 0;
        boolean zA02 = false;
        while (true) {
            ArrayList arrayList = c37615Hto.A0C;
            if (i >= arrayList.size()) {
                return zA02;
            }
            zA02 |= ((AbstractC40270J7p) arrayList.get(i)).A02(iArr);
            i++;
        }
    }
}
