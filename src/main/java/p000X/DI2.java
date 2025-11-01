package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.plugins.core.eventsconfig.MarketplaceEventsConfigProviderImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DI2 implements AnonymousClass480 {
    public MarketplaceEventsConfigProviderImpl A00;
    public Object A01;
    public final Context A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A05;
    public final InterfaceC875945w A07;
    public final ThreadKey A08;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A06 = C1YE.A01;

    @NeverInline
    public DI2(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC875945w interfaceC875945w) {
        this.A02 = context;
        this.A07 = interfaceC875945w;
        this.A05 = abstractC90674Kz;
        this.A03 = fbUserSession;
        this.A08 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #2 {all -> 0x00d3, blocks: (B:3:0x0012, B:5:0x0017, B:23:0x0076, B:39:0x009e, B:36:0x0092, B:53:0x00cb, B:54:0x00ce, B:40:0x00a1, B:42:0x00a7, B:44:0x00b6, B:50:0x00c0, B:6:0x0021, B:8:0x0029, B:22:0x005e, B:25:0x007d, B:26:0x0081, B:24:0x007a, B:9:0x002e, B:11:0x0034, B:13:0x0038, B:14:0x003d, B:20:0x0056, B:17:0x0043, B:19:0x0053, B:30:0x0087, B:31:0x008a, B:33:0x008c, B:34:0x0090, B:43:0x00af, B:48:0x00be), top: B:63:0x0012, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf A[DONT_GENERATE] */
    @Override // p000X.AnonymousClass480
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4F9 Age() {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05(C18M.A00(211), "getControllerConfigProvider");
        try {
            if (this.A01 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.marketplace.core.eventsconfig.MarketplaceEventsConfigProviderImpl");
                try {
                    try {
                        Boolean boolBZU = this.A04.BZU("com.facebook.messaging.marketplace.plugins.core.MarketplaceCoreKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = CQR.A00;
                            if (i3 != i2 || (bool = CQR.A01) == null) {
                                if (CQR.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("messaging.marketplace.core.MarketplaceCoreKillSwitch");
                                    try {
                                        try {
                                            CQR.A01 = true;
                                            CQR.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = CQR.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue) {
                            Context context = this.A02;
                            FbUserSession fbUserSession = this.A03;
                            InterfaceC875945w interfaceC875945w = this.A07;
                            AbstractC90674Kz abstractC90674Kz = this.A05;
                            C18Q.A0J(1, context, fbUserSession, interfaceC875945w, abstractC90674Kz);
                            MarketplaceEventsConfigProviderImpl marketplaceEventsConfigProviderImpl = new MarketplaceEventsConfigProviderImpl();
                            marketplaceEventsConfigProviderImpl.A00 = context;
                            marketplaceEventsConfigProviderImpl.A01 = fbUserSession;
                            marketplaceEventsConfigProviderImpl.A03 = interfaceC875945w;
                            marketplaceEventsConfigProviderImpl.A02 = abstractC90674Kz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A00 = marketplaceEventsConfigProviderImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A01 = obj;
                        C18P.A17(c1ye);
                        if (this.A01 != C1Y5.A03) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.marketplace.core.eventsconfig.MarketplaceEventsConfigProviderImpl", "getControllerConfigProvider");
                        try {
                            try {
                                C28411DZw c28411DZw = new C28411DZw(this.A00);
                                C18P.A18(c1ye);
                                return c28411DZw;
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        this.A01 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (this.A01 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
