package p000X;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.fig.mediagrid.FigMediaGrid;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.HqI */
/* loaded from: classes8.dex */
public final class C37417HqI extends C4Ev {
    public Rect A00;
    public FigMediaGrid A01;

    @Override // p000X.C4Ev
    public int A0b(float f, float f2) {
        FigMediaGrid figMediaGrid;
        ImmutableList immutableList;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A0k(arrayListA0t);
        int size = arrayListA0t.size();
        for (int i = 0; i < size; i++) {
            int iA01 = AnonymousClass001.A01(arrayListA0t.get(i));
            if (iA01 >= 0 && (immutableList = (figMediaGrid = this.A01).A08) != null && iA01 < immutableList.size() && AbstractC36436HSr.A0J(figMediaGrid.A01(iA01)).contains((int) f, (int) f2)) {
                return iA01;
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000X.C4Ev
    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setContentDescription(this.A01.A02(i));
    }

    @Override // p000X.C4Ev
    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        ImmutableList immutableList;
        C24750yX.A0G(accessibilityNodeInfoCompat, 1);
        if (i < 0 || (immutableList = this.A01.A08) == null || i >= immutableList.size()) {
            return;
        }
        String strA02 = this.A01.A02(i);
        Rect rect = this.A00;
        Rect rectA0J = AbstractC36436HSr.A0J(this.A01.A01(i));
        if (rect != null) {
            rect.set(rectA0J);
        }
        if (rect.isEmpty()) {
            rect = new Rect(0, 0, 1, 1);
        }
        accessibilityNodeInfoCompat.A02.setBoundsInParent(rect);
        if (strA02 == null) {
            strA02 = "";
        }
        accessibilityNodeInfoCompat.A0E(strA02);
        accessibilityNodeInfoCompat.A08(16);
    }

    @Override // p000X.C4Ev
    public void A0k(List list) {
        C24750yX.A0G(list, 0);
        FigMediaGrid figMediaGrid = this.A01;
        ImmutableList immutableList = figMediaGrid.A08;
        if (immutableList != null) {
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                if (figMediaGrid.A02(i) != null) {
                    C18N.A1S(list, i);
                }
            }
        }
    }

    @Override // p000X.C4Ev
    public boolean A0m(int i, int i2) {
        return false;
    }
}
