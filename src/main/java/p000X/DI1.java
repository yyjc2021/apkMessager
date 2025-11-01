package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsConfigProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DI1 implements AnonymousClass480 {
    public CommunityChannelListEventsConfigProviderImplementation A00;
    public Object A01;
    public final Context A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A05;
    public final ThreadKey A06;
    public final InterfaceC875945w A08;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A07 = C1YE.A01;

    @NeverInline
    public DI1(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC875945w interfaceC875945w) {
        this.A02 = context;
        this.A08 = interfaceC875945w;
        this.A05 = abstractC90674Kz;
        this.A03 = fbUserSession;
        this.A06 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #3 {all -> 0x0098, blocks: (B:3:0x0012, B:5:0x0017, B:18:0x0063, B:15:0x0057, B:32:0x0090, B:33:0x0093, B:19:0x0066, B:21:0x006c, B:23:0x007b, B:29:0x0085, B:22:0x0074, B:27:0x0083, B:6:0x001f, B:8:0x0027, B:9:0x004a, B:10:0x004d, B:12:0x0051, B:13:0x0055), top: B:43:0x0012, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[DONT_GENERATE] */
    @Override // p000X.AnonymousClass480
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4F9 Age() {
        long j;
        int i;
        Object obj;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05(C18M.A00(211), "getControllerConfigProvider");
        try {
            if (this.A01 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.communitymessaging.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsConfigProviderImplementation");
                try {
                    try {
                        if (C18Q.A0e(this.A04, c1ye, atomicIntegerA15)) {
                            Context context = this.A02;
                            FbUserSession fbUserSession = this.A03;
                            InterfaceC875945w interfaceC875945w = this.A08;
                            AbstractC90674Kz abstractC90674Kz = this.A05;
                            ThreadKey threadKey = this.A06;
                            C18Q.A0J(1, context, fbUserSession, interfaceC875945w, abstractC90674Kz);
                            CommunityChannelListEventsConfigProviderImplementation communityChannelListEventsConfigProviderImplementation = new CommunityChannelListEventsConfigProviderImplementation();
                            communityChannelListEventsConfigProviderImplementation.A00 = context;
                            communityChannelListEventsConfigProviderImplementation.A01 = fbUserSession;
                            communityChannelListEventsConfigProviderImplementation.A04 = interfaceC875945w;
                            communityChannelListEventsConfigProviderImplementation.A02 = abstractC90674Kz;
                            communityChannelListEventsConfigProviderImplementation.A03 = threadKey;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A00 = communityChannelListEventsConfigProviderImplementation;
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
                        c1ye.A04("messaging.communitymessaging.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsConfigProviderImplementation", "getControllerConfigProvider");
                        try {
                            try {
                                C22763ArE c22763ArE = new C22763ArE(this.A00);
                                C18P.A18(c1ye);
                                return c22763ArE;
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                } catch (Exception e2) {
                    this.A01 = C1Y5.A03;
                    throw e2;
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
