package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JBh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40364JBh {
    @NeverInline
    public static final HYA A00(Context context, InterfaceC875145m interfaceC875145m, boolean z) {
        C24750yX.A0G(context, 0);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(R.id._name_removed__res_0x7f0b0233, context);
        sparseArray.put(R.id._name_removed__res_0x7f0b0255, interfaceC875145m);
        sparseArray.put(R.id._name_removed__res_0x7f0b0256, Boolean.valueOf(z));
        return new HYA(sparseArray);
    }
}
