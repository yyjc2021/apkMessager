package p000X;

import android.content.Context;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import kotlin.jvm.functions.Function1;

/* renamed from: X.MhU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47399MhU {
    public static final M7U A00(Context context, MZJ mzj, Function1 function1, Function1 function12, Function1 function13) {
        C24750yX.A0G(context, 0);
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        C46905MVr c46905MVr = mzj.A01;
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        return new M7U(context, BlueFBPayGatingProvider.A00(context), mzj, n0oA0A, ncuA0D, c46905MVr, function1, function13, function12);
    }
}
