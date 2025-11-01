package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.NDq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48638NDq {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public AggregateMessageRequestJewelClientNotificationGenerator A03;
    public MentionJewelClientNotificationGenerator A04;
    public C1YE A05;
    public Object A06;
    public Object A07;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004c, B:21:0x005f, B:23:0x0066, B:22:0x0064, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C48638NDq c48638NDq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c48638NDq.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48638NDq.A05;
            String strA00 = ECE.A00(143);
            c1ye.A02("messaging.inbox.jewel.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator");
            try {
                try {
                    C4H2 c4h2 = c48638NDq.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33583Fs1.A00 != i || (bool = AbstractC33583Fs1.A01) == null) ? AbstractC33583Fs1.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c48638NDq.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(67974);
                        if (C34821em.A00()) {
                            AggregateMessageRequestJewelClientNotificationGenerator aggregateMessageRequestJewelClientNotificationGenerator = new AggregateMessageRequestJewelClientNotificationGenerator();
                            aggregateMessageRequestJewelClientNotificationGenerator.A00 = fbUserSession;
                            aggregateMessageRequestJewelClientNotificationGenerator.A01 = C273318u.A00(99898);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c48638NDq.A03 = aggregateMessageRequestJewelClientNotificationGenerator;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c48638NDq.A06 = obj;
                    }
                } catch (Exception e) {
                    c48638NDq.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48638NDq.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[Catch: Exception -> 0x006f, all -> 0x0075, TryCatch #0 {Exception -> 0x006f, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004c, B:21:0x0065, B:23:0x006c, B:22:0x006a, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C48638NDq c48638NDq) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c48638NDq.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48638NDq.A05;
            String strA00 = AbstractC93724aA.A00(316);
            c1ye.A02("messaging.inbox.jewel.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator");
            try {
                try {
                    C4H2 c4h2 = c48638NDq.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC118435hh.A00 != i || (bool = AbstractC118435hh.A01) == null) ? AbstractC118435hh.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c48638NDq.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(67974);
                        if (C34821em.A00()) {
                            Context context = c48638NDq.A00;
                            C24750yX.A0G(context, 1);
                            MentionJewelClientNotificationGenerator mentionJewelClientNotificationGenerator = new MentionJewelClientNotificationGenerator();
                            mentionJewelClientNotificationGenerator.A00 = context;
                            mentionJewelClientNotificationGenerator.A01 = fbUserSession;
                            mentionJewelClientNotificationGenerator.A02 = C21742AZd.A00(C0RG.A0C, mentionJewelClientNotificationGenerator, 1);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c48638NDq.A04 = mentionJewelClientNotificationGenerator;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c48638NDq.A07 = obj;
                    }
                } catch (Exception e) {
                    c48638NDq.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48638NDq.A07 != C1Y5.A03;
    }
}
