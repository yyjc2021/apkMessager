package p000X;

import android.content.Context;
import android.util.TypedValue;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;

/* renamed from: X.1dK */
/* loaded from: classes2.dex */
public final class C34081dK {
    public static final C34081dK A00 = new C34081dK();

    public static final int A00(int i) {
        Context applicationContext = C18P.A0H().getApplicationContext();
        C24750yX.A0C(applicationContext);
        TypedValue typedValue = new TypedValue();
        applicationContext.getTheme().resolveAttribute(i, typedValue, true);
        if (typedValue.type == 5) {
            int dimension = (int) typedValue.getDimension(C18O.A08(applicationContext));
            if (Integer.valueOf(dimension) != null) {
                return dimension;
            }
        }
        return 0;
    }

    public final boolean A01() {
        Context applicationContext = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext();
        C24750yX.A0C(applicationContext);
        TypedValue typedValue = new TypedValue();
        applicationContext.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040e07, typedValue, true);
        return typedValue.type == 18 && typedValue.data != 0;
    }
}
