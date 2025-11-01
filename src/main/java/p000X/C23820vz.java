package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.0vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23820vz extends AbstractCallableC23810vy {
    public volatile ReqContext A00;

    public C23820vz(String str, Callable callable, int i) {
        super.A00 = callable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ReqContext reqContextA04 = C03H.A04(str, i);
        reqContextA04.close();
        this.A00 = reqContextA04;
    }
}
