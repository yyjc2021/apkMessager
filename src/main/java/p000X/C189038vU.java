package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189038vU extends C0RQ implements Function2 {
    public static final C189038vU A00 = new C189038vU();

    public C189038vU() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        long[] jArr = (long[]) obj;
        long[] jArr2 = (long[]) obj2;
        boolean zA0U = C24750yX.A0U(jArr, jArr2);
        int length = jArr.length;
        if (length == 0) {
            return jArr2;
        }
        int length2 = jArr2.length;
        if (length2 == 0) {
            return jArr;
        }
        long[] jArr3 = new long[length + length2];
        System.arraycopy(jArr, zA0U ? 1 : 0, jArr3, zA0U ? 1 : 0, length);
        System.arraycopy(jArr2, zA0U ? 1 : 0, jArr3, length, length2);
        Arrays.sort(jArr3);
        return jArr3;
    }
}
