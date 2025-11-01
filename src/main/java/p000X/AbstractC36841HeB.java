package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HeB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36841HeB {
    @NeverInline
    public static Number A00(double d) {
        int i = (int) d;
        return ((double) i) == d ? Integer.valueOf(i) : Double.valueOf(d);
    }

    public static boolean A01(Object obj) {
        if (obj instanceof Number) {
            return AnonymousClass001.A01(obj) != 0;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw AbstractC10760Rg.A04("Expected Number or Boolean: ", obj == null ? StrictModeDI.empty : obj.toString());
    }
}
