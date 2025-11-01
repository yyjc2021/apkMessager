package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.OsX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51401OsX extends C4Ev {
    public static final Rect A01 = new Rect(0, 0, 1, 1);
    public AbstractC51389OsH A00;

    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        AbstractC53782Qb4 abstractC53782Qb4;
        List list = this.A00.A0T.A0V;
        int iA05 = AnonymousClass001.A05(list);
        AbstractC53782Qb4 abstractC53782Qb42 = null;
        int i = 0;
        while (true) {
            if (iA05 < 0) {
                abstractC53782Qb4 = abstractC53782Qb42;
                break;
            }
            abstractC53782Qb4 = (AbstractC53782Qb4) list.get(iA05);
            if (abstractC53782Qb4.A04) {
                int iA02 = abstractC53782Qb4.A02(f, f2);
                if (iA02 == 2) {
                    break;
                }
                if (iA02 > i) {
                    abstractC53782Qb42 = abstractC53782Qb4;
                    i = 1;
                }
            }
            iA05--;
        }
        if (abstractC53782Qb4 instanceof InterfaceC55785RpZ) {
            return abstractC53782Qb4.A06;
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.Qb4] */
    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        ?? r1;
        Rect rectAgF;
        Iterator it = this.A00.A0T.A0V.iterator();
        while (true) {
            if (!it.hasNext()) {
                r1 = 0;
                break;
            } else {
                r1 = (AbstractC53782Qb4) it.next();
                if (r1.A06 == i) {
                    break;
                }
            }
        }
        if (r1 instanceof InterfaceC55785RpZ) {
            InterfaceC55785RpZ interfaceC55785RpZ = (InterfaceC55785RpZ) r1;
            accessibilityNodeInfoCompat.A0E(interfaceC55785RpZ.AgH());
            rectAgF = interfaceC55785RpZ.AgF();
        } else {
            accessibilityNodeInfoCompat.A0E("");
            rectAgF = A01;
        }
        accessibilityNodeInfoCompat.A02.setBoundsInParent(rectAgF);
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        for (AbstractC53782Qb4 abstractC53782Qb4 : this.A00.A0T.A0V) {
            if (abstractC53782Qb4.A04 && (abstractC53782Qb4 instanceof InterfaceC55785RpZ)) {
                C18N.A1S(list, abstractC53782Qb4.A06);
            }
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) throws Resources.NotFoundException {
        if (i2 != 16) {
            return false;
        }
        for (AbstractC53782Qb4 abstractC53782Qb4 : this.A00.A0T.A0V) {
            if (abstractC53782Qb4.A06 == i) {
                abstractC53782Qb4.A06();
                return true;
            }
        }
        return false;
    }
}
