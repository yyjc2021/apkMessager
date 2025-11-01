package p000X;

import android.R;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6Pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133596Pk extends StateListDrawable {
    public final List A00 = new ArrayList();
    public final List A01 = new ArrayList();

    public static C133596Pk A00(Drawable drawable, float f, int i) {
        int i2 = 0;
        int[][] iArr = {new int[]{R.attr.state_enabled}, new int[]{-16842910}};
        int[] iArr2 = {i, AbstractC43351vP.A06(i, Math.round(Color.alpha(i) * f))};
        C133596Pk c133596Pk = new C133596Pk();
        drawable.mutate();
        do {
            c133596Pk.A01(drawable, Integer.valueOf(iArr2[i2]), iArr[i2]);
            i2++;
        } while (i2 < 2);
        return c133596Pk;
    }

    public void A01(Drawable drawable, Integer num, int[] iArr) {
        this.A01.add(iArr);
        this.A00.add(num);
        super.addState(iArr, drawable);
    }

    @Override // android.graphics.drawable.StateListDrawable
    public void addState(int[] iArr, Drawable drawable) {
        A01(drawable, null, iArr);
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        List list = this.A01;
        if (list != null) {
            clearColorFilter();
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                if (StateSet.stateSetMatches((int[]) list.get(i), iArr)) {
                    List list2 = this.A00;
                    if (list2.get(i) != null) {
                        setColorFilter(((Number) list2.get(i)).intValue(), PorterDuff.Mode.SRC_IN);
                    }
                } else {
                    i++;
                }
            }
        }
        return zOnStateChange;
    }
}
