package p000X;

import android.util.SparseBooleanArray;
import com.facebook.payments.model.FormFieldProperty;

/* loaded from: classes9.dex */
public final class N1X {
    public final SparseBooleanArray A00 = new SparseBooleanArray();

    public void A00(FormFieldProperty formFieldProperty, String str, int i) {
        this.A00.put(i, formFieldProperty == FormFieldProperty.REQUIRED ? AbstractC44810L6p.A1U(str) : true);
    }

    public boolean A01() {
        int i = 0;
        while (true) {
            SparseBooleanArray sparseBooleanArray = this.A00;
            if (i >= sparseBooleanArray.size()) {
                return true;
            }
            if (!sparseBooleanArray.valueAt(i)) {
                return false;
            }
            i++;
        }
    }
}
