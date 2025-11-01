package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* renamed from: X.4BT, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4BT {
    public abstract C4KO A00();

    public final List A01(CallerContext callerContext, String str) {
        C24750yX.A0G(callerContext, 1);
        return A00().A0H(callerContext, str);
    }

    public final boolean A02(CallerContext callerContext, String str) {
        C24750yX.A0G(str, 0);
        return A00().A0V(callerContext, str);
    }
}
