package p000X;

import com.meta.common.monad.railway.Result;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jte */
/* loaded from: classes8.dex */
public abstract class AbstractC42006Jte {
    @NeverInline
    public static Result A00(Integer num, String str, int i) {
        return A01(new BT8(num, str, i));
    }

    public static final Result A01(Object obj) {
        Result result = new Result();
        result.A01 = false;
        result.A00 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return result;
    }

    @NeverInline
    public static final Result A02(Object obj) {
        Result result = new Result();
        result.A01 = true;
        result.A00 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return result;
    }

    public static void A03(Integer num, String str, Function1 function1, int i) {
        function1.invoke(A01(new BT8(num, str, i)));
    }

    public static void A04(Function1 function1, Object obj) {
        function1.invoke(A02(obj));
    }

    public static void A05(Function1 function1, Object obj) {
        function1.invoke(A01(obj));
    }
}
