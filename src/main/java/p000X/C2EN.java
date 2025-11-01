package p000X;

import com.facebook.common.dextricks.Constants;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2EN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EN implements InterfaceC90384Js {
    public static final long A00 = TimeUnit.MINUTES.toMillis(5);

    @Override // p000X.InterfaceC90384Js
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C2DR get() {
        int i;
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            i = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
        } else {
            i = 4194304;
            if (iMin < 33554432) {
                i = 2097152;
            }
        }
        return new C2DR(A00, i, Integer.MAX_VALUE, i, Integer.MAX_VALUE, i / 8);
    }
}
