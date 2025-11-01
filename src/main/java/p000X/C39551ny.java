package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxEventsConfigProviderImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ny */
/* loaded from: classes2.dex */
public final class C39551ny {
    public final AnonymousClass480 A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C39551ny(final Context context, final FbUserSession fbUserSession, final AbstractC90674Kz abstractC90674Kz, final ThreadKey threadKey, final InterfaceC875945w interfaceC875945w, String str) {
        AnonymousClass480 di1;
        switch (str.hashCode()) {
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    di1 = new DI2(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC875945w);
                    break;
                }
                throw C18P.A0h(str);
            case -1284039920:
                if (str.equals("ArchivedFolder")) {
                    di1 = new DI0(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC875945w);
                    break;
                }
                throw C18P.A0h(str);
            case -572235157:
                if (str.equals("InteropFolder")) {
                    di1 = new AnonymousClass480(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC875945w) { // from class: X.3P1
                        public final Context A00;
                        public final FbUserSession A01;
                        public final AbstractC90674Kz A03;
                        public final ThreadKey A04;
                        public final InterfaceC875945w A06;
                        public final C4H2 A02 = C1Y9.A02;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A00 = context;
                            this.A06 = interfaceC875945w;
                            this.A03 = abstractC90674Kz;
                            this.A01 = fbUserSession;
                            this.A04 = threadKey;
                        }

                        @Override // p000X.AnonymousClass480
                        public C4F9 Age() {
                            C18N.A19();
                            C1YE c1ye = this.A05;
                            c1ye.A05("messaging.threadlist.eventsconfig.ThreadListEventsConfigProviderInterfaceSpec", "getControllerConfigProvider");
                            c1ye.A00();
                            return null;
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 70791782:
                if (str.equals("Inbox")) {
                    di1 = new AnonymousClass480(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC875945w) { // from class: X.1nz
                        public InboxEventsConfigProviderImpl A00;
                        public Object A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final AbstractC90674Kz A05;
                        public final InterfaceC875945w A07;
                        public final ThreadKey A08;
                        public final C4H2 A04 = C1Y9.A02;
                        public final C1YE A06 = C1YE.A01;

                        public C39561nz(final Context context2, final FbUserSession fbUserSession2, final AbstractC90674Kz abstractC90674Kz2, final ThreadKey threadKey2, final InterfaceC875945w interfaceC875945w2) {
                            this.A02 = context2;
                            this.A07 = interfaceC875945w2;
                            this.A05 = abstractC90674Kz2;
                            this.A03 = fbUserSession2;
                            this.A08 = threadKey2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:107:0x00b1 A[DONT_GENERATE] */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x007e A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #2 {all -> 0x00b5, blocks: (B:63:0x000f, B:65:0x0013, B:87:0x006a, B:89:0x0072, B:84:0x005e, B:105:0x00ad, B:106:0x00b0, B:90:0x0078, B:92:0x007e, B:94:0x008d, B:96:0x0095, B:102:0x00a2, B:93:0x0086, B:100:0x00a0, B:66:0x001d, B:68:0x0025, B:78:0x0043, B:79:0x0054, B:77:0x0040, B:69:0x002a, B:71:0x0030, B:73:0x0034, B:74:0x0039, B:81:0x0058, B:82:0x005c), top: B:114:0x000f, inners: #0, #4 }] */
                        @Override // p000X.AnonymousClass480
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C4F9 Age() {
                            long j;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A06;
                            c1ye.A05("messaging.threadlist.eventsconfig.ThreadListEventsConfigProviderInterfaceSpec", "getControllerConfigProvider");
                            try {
                                if (this.A01 == null) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("messaging.inbox.fragment.core.eventsconfig.InboxEventsConfigProviderImpl");
                                    try {
                                        try {
                                            Boolean boolBZU = this.A04.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                                            if (boolBZU != null) {
                                                zA00 = boolBZU.booleanValue();
                                            } else {
                                                int i2 = C1Y5.A00;
                                                zA00 = (AbstractC39571o0.A00 != i2 || (bool = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                                            }
                                            if (zA00) {
                                                this.A00 = new InboxEventsConfigProviderImpl(this.A02, this.A03, this.A05, this.A07);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A01 = obj;
                                            long j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, -1763805368);
                                            }
                                            if (this.A01 != C1Y5.A03) {
                                                return null;
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.fragment.core.eventsconfig.InboxEventsConfigProviderImpl", "getControllerConfigProvider");
                                            try {
                                                try {
                                                    C39581o2 c39581o2 = new C39581o2(this.A00);
                                                    long j3 = c1ye.A00;
                                                    if (Systrace.A0F(j3)) {
                                                        C0CT.A00(j3, 820237276);
                                                    }
                                                    return c39581o2;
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
                                        } catch (Exception e2) {
                                            this.A01 = C1Y5.A03;
                                            throw e2;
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
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1487485112:
                if (str.equals("CommunityChannelList")) {
                    di1 = new DI1(context2, fbUserSession2, abstractC90674Kz2, threadKey2, interfaceC875945w2);
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = di1;
    }
}
