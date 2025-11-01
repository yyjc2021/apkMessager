package p000X;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.7Tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC155947Tg {
    public static final int A00(Bundle bundle) {
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        int iA00 = 1;
        while (itA0z.hasNext()) {
            Object obj = bundle.get(AnonymousClass001.A0h(itA0z));
            iA00 = (iA00 * 31) + (obj instanceof Bundle ? A00((Bundle) obj) : obj instanceof Object[] ? Arrays.deepHashCode((Object[]) obj) : obj instanceof byte[] ? Arrays.hashCode((byte[]) obj) : obj instanceof short[] ? Arrays.hashCode((short[]) obj) : obj instanceof int[] ? Arrays.hashCode((int[]) obj) : obj instanceof long[] ? Arrays.hashCode((long[]) obj) : obj instanceof float[] ? Arrays.hashCode((float[]) obj) : obj instanceof double[] ? Arrays.hashCode((double[]) obj) : obj instanceof char[] ? Arrays.hashCode((char[]) obj) : obj instanceof boolean[] ? Arrays.hashCode((boolean[]) obj) : AnonymousClass001.A03(obj));
        }
        return iA00;
    }
}
