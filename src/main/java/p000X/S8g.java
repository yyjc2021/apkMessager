package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;

/* loaded from: classes11.dex */
public final class S8g extends C44C {
    public ColorStateList A00;
    public Drawable A01;
    public SparseArray A02;
    public boolean A03;
    public boolean A04;

    public View A0A(int i) {
        SparseArray sparseArray = this.A02;
        View viewFindViewById = (View) sparseArray.get(i);
        if (viewFindViewById == null && (viewFindViewById = this.A0I.findViewById(i)) != null) {
            sparseArray.put(i, viewFindViewById);
        }
        return viewFindViewById;
    }
}
