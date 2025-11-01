package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.plugins.mention.resultstransformer.MentionJewelResultsTransformer;
import com.facebook.messaging.inbox.jewel.plugins.privacycheckup.resultstransformer.PrivacyCheckupJewelResultsTransformer;
import com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5r2 */
/* loaded from: classes4.dex */
public final class C123195r2 {
    public MentionJewelResultsTransformer A01;
    public PrivacyCheckupJewelResultsTransformer A02;
    public ReplyReminderJewelResultsTransformer A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final FbUserSession A08;
    public final C81123pj A0A;
    public final C4H2 A09 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A07 = C1YE.A01;

    public C123195r2(FbUserSession fbUserSession, C81123pj c81123pj) {
        this.A08 = fbUserSession;
        this.A0A = c81123pj;
    }

    public static boolean A00(C123195r2 c123195r2) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c123195r2.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c123195r2.A07;
            c1ye.A02("messaging.inbox.jewel.mention.resultstransformer.MentionJewelResultsTransformer");
            try {
                try {
                    Boolean boolBZU = c123195r2.A09.BZU("com.facebook.messaging.inbox.jewel.plugins.mention.InboxJewelMentionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC118435hh.A00 != i || (bool = AbstractC118435hh.A01) == null) ? AbstractC118435hh.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c123195r2.A01 = new MentionJewelResultsTransformer(c123195r2.A08, c123195r2.A0A);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c123195r2.A04 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c123195r2.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c123195r2.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0060 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:41:0x0015, B:43:0x001d, B:51:0x0037, B:53:0x0056, B:55:0x0062, B:54:0x0060, B:44:0x0022, B:46:0x0028, B:48:0x002c, B:49:0x0031), top: B:69:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C123195r2 c123195r2) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c123195r2.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c123195r2.A07;
            c1ye.A02("messaging.inbox.jewel.privacycheckup.resultstransformer.PrivacyCheckupJewelResultsTransformer");
            try {
                try {
                    Boolean boolBZU = c123195r2.A09.BZU("com.facebook.messaging.inbox.jewel.plugins.privacycheckup.InboxJewelPrivacycheckupKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC123225r7.A00 != i || (bool = AbstractC123225r7.A01) == null) ? AbstractC123225r7.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c123195r2.A08;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68005);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36324428208625205L)) {
                            c123195r2.A02 = new PrivacyCheckupJewelResultsTransformer(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c123195r2.A05 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c123195r2.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c123195r2.A05 != C1Y5.A03;
    }

    public static boolean A02(C123195r2 c123195r2) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c123195r2.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c123195r2.A07;
            c1ye.A02("messaging.inbox.jewel.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer");
            try {
                try {
                    Boolean boolBZU = c123195r2.A09.BZU("com.facebook.messaging.inbox.jewel.plugins.replyreminder.InboxJewelReplyreminderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC123215r4.A00;
                        if (i2 != i || (bool = AbstractC123215r4.A01) == null) {
                            if (AbstractC123215r4.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.inbox.jewel.replyreminder.InboxJewelReplyreminderKillSwitch");
                                try {
                                    try {
                                        AbstractC123215r4.A01 = true;
                                        AbstractC123215r4.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC123215r4.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c123195r2.A03 = new ReplyReminderJewelResultsTransformer(c123195r2.A08, c123195r2.A0A);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c123195r2.A06 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c123195r2.A06 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c123195r2.A06 != C1Y5.A03;
    }
}
