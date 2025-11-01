package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.JVu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40868JVu {
    public final /* synthetic */ C42035JuG A00;

    public C40868JVu(C42035JuG c42035JuG) {
        this.A00 = c42035JuG;
    }

    public View A00(ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return null;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
    }
}
