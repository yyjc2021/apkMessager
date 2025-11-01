package p000X;

import android.graphics.Color;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.91U, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C91U {
    public static final C0K4 A00 = AnonymousClass016.A01(C36553HYg.A00);

    @NeverInline
    public static final int[] A00() {
        return new int[]{-12369090, -8355712};
    }

    public static final int[] A01(HZS hzs) {
        int[] iArr = {-12369090, -8355712};
        for (Function2 function2 : (List) A00.getValue()) {
            if (iArr[0] != -12369090) {
                if (iArr[1] != -8355712) {
                    break;
                }
                iArr[1] = ((Number) function2.invoke(hzs, -8355712)).intValue();
            } else {
                iArr[0] = ((Number) function2.invoke(hzs, -12369090)).intValue();
            }
        }
        int i = iArr[0];
        iArr[0] = Color.rgb(Color.red(i), Color.green(i), Color.blue(i));
        int i2 = iArr[1];
        iArr[1] = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        return iArr;
    }
}
