package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quickpromotion.chatentity.plugins.logging.chatentitythreadinlinevideoplayerlogging.ChatEntityThreadInlineVideoPlayerLoggingImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JU7 {
    public FbUserSession A00;
    public C4H2 A01;
    public ThreadKey A02;
    public C1YE A03;
    public ChatEntityThreadInlineVideoPlayerLoggingImplementation A04;
    public String A05;
    public String A06;
    public Object A07;

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a A[Catch: Exception -> 0x0096, all -> 0x009c, TryCatch #2 {Exception -> 0x0096, blocks: (B:5:0x0017, B:7:0x001b, B:9:0x0021, B:23:0x0056, B:25:0x006c, B:27:0x0085, B:29:0x008c, B:28:0x008a, B:10:0x0026, B:12:0x002c, B:14:0x0030, B:15:0x0035, B:21:0x004e, B:18:0x003b, B:20:0x004b, B:33:0x0092, B:34:0x0095), top: B:48:0x0017, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(JU7 ju7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (ju7.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = ju7.A03;
            c1ye.A02(AbstractC22351AkC.A00(69));
            try {
                try {
                    C4H2 c4h2 = ju7.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.quickpromotion.chatentity.plugins.logging.QuickpromotionChatentityLoggingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = J1Y.A00;
                        if (i2 != i || (bool = J1Y.A01) == null) {
                            if (J1Y.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.quickpromotion.chatentity.logging.QuickpromotionChatentityLoggingKillSwitch");
                                try {
                                    try {
                                        J1Y.A01 = true;
                                        J1Y.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = J1Y.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = ju7.A02;
                        C24750yX.A0G(threadKey, 0);
                        C272118f.A01(68133);
                        if (C51682Qq.A01(C18O.A0g(threadKey))) {
                            FbUserSession fbUserSession = ju7.A00;
                            String str = ju7.A06;
                            String str2 = ju7.A05;
                            C18O.A1L(fbUserSession, 1, str);
                            ChatEntityThreadInlineVideoPlayerLoggingImplementation chatEntityThreadInlineVideoPlayerLoggingImplementation = new ChatEntityThreadInlineVideoPlayerLoggingImplementation();
                            chatEntityThreadInlineVideoPlayerLoggingImplementation.A00 = fbUserSession;
                            chatEntityThreadInlineVideoPlayerLoggingImplementation.A01 = threadKey;
                            chatEntityThreadInlineVideoPlayerLoggingImplementation.A03 = str;
                            chatEntityThreadInlineVideoPlayerLoggingImplementation.A02 = str2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ju7.A04 = chatEntityThreadInlineVideoPlayerLoggingImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        ju7.A07 = obj;
                    }
                } catch (Exception e2) {
                    ju7.A07 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return ju7.A07 != C1Y5.A03;
    }
}
