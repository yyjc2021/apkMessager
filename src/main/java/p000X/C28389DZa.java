package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.TimeUnit;

/* renamed from: X.DZa */
/* loaded from: classes6.dex */
public final class C28389DZa implements InterfaceC22132AgI {
    @Override // p000X.InterfaceC22132AgI
    public void A5Q(C58472je c58472je) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36593714067605236L);
        c58472je.A0A("cache_directive", mobileConfigUnsafeContext.BGD(36875189044380149L));
        c58472je.A09(AbstractC36434HSp.A00(101), Integer.valueOf(iAxI));
    }

    @Override // p000X.InterfaceC22132AgI
    public C84793wt AdA(C84783ws c84783ws) {
        long seconds = TimeUnit.HOURS.toSeconds(C18N.A0B(C1CO.A08(), 36593714067474162L));
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A0C(seconds);
        c84793wtA00.A0B(seconds);
        return c84793wtA00;
    }
}
