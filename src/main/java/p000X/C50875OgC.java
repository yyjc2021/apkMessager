package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OgC */
/* loaded from: classes10.dex */
public final class C50875OgC implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3060$t;

    public C50875OgC(int i) {
        this.f3060$t = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        switch (this.f3060$t) {
            case 0:
                return AnonymousClass001.A0K();
            case 1:
                C0K4 c0k4 = C103074rn.A02;
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 2:
                try {
                    Method method = (Method) C103074rn.A02.getValue();
                    if (method != null && (returnType = method.getReturnType()) != null) {
                        Class cls = Integer.TYPE;
                        return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                    }
                } catch (Throwable unused2) {
                }
                return null;
            default:
                return null;
        }
    }
}
