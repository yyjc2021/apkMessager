package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.messages.plugins.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener;
import com.facebook.messaging.search.messages.plugins.threadviewopener.defaults.impl.DefaultThreadViewOpener;
import com.facebook.messaging.search.messages.plugins.threadviewopener.openmsys.inchatsearch.OpenInChatSearchThreadViewOpener;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJK {
    public Context A00;
    public FbUserSession A01;
    public C62082rd A02;
    public C4H2 A03;
    public ThreadKey A04;
    public C1YE A05;
    public InChatSearchThreadViewOpener A06;
    public DefaultThreadViewOpener A07;
    public OpenInChatSearchThreadViewOpener A08;
    public ImmutableList A09;
    public Long A0A;
    public Long A0B;
    public Object A0C;
    public String A0D;
    public String A0E;
    public Object A0F;
    public Object A0G;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: Exception -> 0x0094, all -> 0x009a, TryCatch #2 {Exception -> 0x0094, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:25:0x0055, B:27:0x0061, B:28:0x008a, B:24:0x0052, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:32:0x0090, B:33:0x0093), top: B:47:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(GJK gjk) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gjk.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gjk.A05;
            c1ye.A02("messaging.search.messages.threadviewopener.advancedcrypto.inchatsearch.InChatSearchThreadViewOpener");
            try {
                try {
                    C4H2 c4h2 = gjk.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.search.messages.plugins.threadviewopener.advancedcrypto.SearchMessagesThreadviewopenerAdvancedcryptoKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32623FRv.A00;
                        if (i2 != i || (bool = AbstractC32623FRv.A01) == null) {
                            if (AbstractC32623FRv.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.search.messages.threadviewopener.advancedcrypto.SearchMessagesThreadviewopenerAdvancedcryptoKillSwitch");
                                try {
                                    try {
                                        AbstractC32623FRv.A01 = true;
                                        AbstractC32623FRv.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32623FRv.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = gjk.A04;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A15()) {
                            Context context = gjk.A00;
                            String str = gjk.A0D;
                            ImmutableList immutableList = gjk.A09;
                            Long l = gjk.A0B;
                            FbUserSession fbUserSession = gjk.A01;
                            AbstractC93764aE.A0k(1, context, str, immutableList);
                            C24750yX.A0G(fbUserSession, 6);
                            InChatSearchThreadViewOpener inChatSearchThreadViewOpener = new InChatSearchThreadViewOpener();
                            inChatSearchThreadViewOpener.A00 = context;
                            inChatSearchThreadViewOpener.A02 = threadKey;
                            inChatSearchThreadViewOpener.A05 = str;
                            inChatSearchThreadViewOpener.A03 = immutableList;
                            inChatSearchThreadViewOpener.A04 = l;
                            inChatSearchThreadViewOpener.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gjk.A06 = inChatSearchThreadViewOpener;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        gjk.A0F = obj;
                    }
                } catch (Exception e2) {
                    gjk.A0F = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gjk.A0F != C1Y5.A03;
    }

    public static boolean A01(GJK gjk) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gjk.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gjk.A05;
            c1ye.A02("messaging.search.messages.threadviewopener.openmsys.inchatsearch.OpenInChatSearchThreadViewOpener");
            try {
                try {
                    C4H2 c4h2 = gjk.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.search.messages.plugins.threadviewopener.openmsys.SearchMessagesThreadviewopenerOpenmsysKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32625FRx.A00;
                        if (i2 != i || (bool = AbstractC32625FRx.A01) == null) {
                            if (AbstractC32625FRx.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.search.messages.threadviewopener.openmsys.SearchMessagesThreadviewopenerOpenmsysKillSwitch");
                                try {
                                    try {
                                        AbstractC32625FRx.A01 = true;
                                        AbstractC32625FRx.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32625FRx.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = gjk.A01;
                        Context context = gjk.A00;
                        ThreadKey threadKey = gjk.A04;
                        AbstractC93754aD.A1K(fbUserSession, threadKey);
                        if (!threadKey.A16()) {
                            if (threadKey.A1S()) {
                                try {
                                    if (!((C41201r9) C272118f.A01(100097)).A07(threadKey)) {
                                        C272118f.A01(66086);
                                        if (C18N.A1X(C1CO.A03(), 72342685377438747L)) {
                                        }
                                        gjk.A0G = obj;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            obj = C1Y5.A03;
                            gjk.A0G = obj;
                        }
                        String str = gjk.A0D;
                        ImmutableList immutableList = gjk.A09;
                        Long l = gjk.A0A;
                        AbstractC93764aE.A0k(1, context, str, immutableList);
                        OpenInChatSearchThreadViewOpener openInChatSearchThreadViewOpener = new OpenInChatSearchThreadViewOpener();
                        openInChatSearchThreadViewOpener.A00 = context;
                        openInChatSearchThreadViewOpener.A03 = threadKey;
                        openInChatSearchThreadViewOpener.A06 = str;
                        openInChatSearchThreadViewOpener.A04 = immutableList;
                        openInChatSearchThreadViewOpener.A01 = fbUserSession;
                        openInChatSearchThreadViewOpener.A05 = l;
                        openInChatSearchThreadViewOpener.A02 = AbstractC22354AkF.A0G();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gjk.A08 = openInChatSearchThreadViewOpener;
                        obj = C1Y5.A02;
                        gjk.A0G = obj;
                    } else {
                        obj = C1Y5.A03;
                        gjk.A0G = obj;
                    }
                } catch (Exception e2) {
                    gjk.A0G = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gjk.A0G != C1Y5.A03;
    }
}
