package p000X;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.QQi */
/* loaded from: classes10.dex */
public final class C53593QQi {
    public int A00;
    public Bundle A01;
    public C52875Puv A02;

    public static final boolean A00(Bundle bundle, Bundle bundle2) {
        if (bundle != bundle2) {
            if (bundle.size() == bundle2.size()) {
                Iterator itA0z = AnonymousClass001.A0z(bundle);
                while (itA0z.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0z);
                    Object obj = bundle.get(strA0h);
                    Object obj2 = bundle2.get(strA0h);
                    if (obj != obj2 && !C24750yX.areEqual(obj, obj2)) {
                        if (obj != null && obj2 != null) {
                            if (!(((obj instanceof Bundle) && (obj2 instanceof Bundle)) ? A00((Bundle) obj, (Bundle) obj2) : ((obj instanceof Object[]) && (obj2 instanceof Object[])) ? C10M.A0M((Object[]) obj, (Object[]) obj2) : ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : ((obj instanceof short[]) && (obj2 instanceof short[])) ? Arrays.equals((short[]) obj, (short[]) obj2) : ((obj instanceof int[]) && (obj2 instanceof int[])) ? Arrays.equals((int[]) obj, (int[]) obj2) : ((obj instanceof long[]) && (obj2 instanceof long[])) ? Arrays.equals((long[]) obj, (long[]) obj2) : ((obj instanceof float[]) && (obj2 instanceof float[])) ? Arrays.equals((float[]) obj, (float[]) obj2) : ((obj instanceof double[]) && (obj2 instanceof double[])) ? Arrays.equals((double[]) obj, (double[]) obj2) : ((obj instanceof char[]) && (obj2 instanceof char[])) ? Arrays.equals((char[]) obj, (char[]) obj2) : ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) ? Arrays.equals((boolean[]) obj, (boolean[]) obj2) : obj.equals(obj2))) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53593QQi) {
                C53593QQi c53593QQi = (C53593QQi) obj;
                if (this.A00 == c53593QQi.A00 && C24750yX.areEqual(this.A02, c53593QQi.A02)) {
                    Bundle bundle = this.A01;
                    Bundle bundle2 = c53593QQi.A01;
                    if (C24750yX.areEqual(bundle, bundle2) || (bundle != null && bundle2 != null && A00(bundle, bundle2))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (this.A00 * 31) + AnonymousClass001.A03(this.A02);
        Bundle bundle = this.A01;
        return bundle != null ? (iA03 * 31) + AbstractC155947Tg.A00(bundle) : iA03;
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("(0x");
        C18N.A1Q(sbA0p, this.A00);
        sbA0p.append(")");
        C52875Puv c52875Puv = this.A02;
        if (c52875Puv != null) {
            sbA0p.append(" navOptions=");
            sbA0p.append(c52875Puv);
        }
        return C24750yX.A03(sbA0p);
    }
}
