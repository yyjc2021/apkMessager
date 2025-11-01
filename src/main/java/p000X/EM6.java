package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.itemslogging.ChannelListItemsLoggingImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.itemslogger.SpamFolderItemsLoggerImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EM6 {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public ChannelListItemsLoggingImplementation A03;
    public SpamFolderItemsLoggerImplementation A04;
    public C1YE A05;
    public ParcelableSecondaryData A06;
    public Object A07;
    public Object A08;

    public static ChannelListItemsLoggingImplementation A00(Context context, FbUserSession fbUserSession, ParcelableSecondaryData parcelableSecondaryData) {
        C18P.A1J(context, fbUserSession);
        ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = new ChannelListItemsLoggingImplementation();
        channelListItemsLoggingImplementation.A00 = context;
        channelListItemsLoggingImplementation.A03 = parcelableSecondaryData;
        channelListItemsLoggingImplementation.A01 = fbUserSession;
        channelListItemsLoggingImplementation.A02 = C273518x.A00(99993);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return channelListItemsLoggingImplementation;
    }

    public static boolean A01(EM6 em6) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (em6.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = em6.A05;
            c1ye.A02(C18M.A00(1586));
            try {
                try {
                    C4H2 c4h2 = em6.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2ZO.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        em6.A03 = A00(em6.A00, em6.A01, em6.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    em6.A07 = obj;
                } catch (Exception e) {
                    em6.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return em6.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005b A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:44:0x001a, B:46:0x001e, B:48:0x0024, B:56:0x003e, B:58:0x004c, B:60:0x0056, B:62:0x005d, B:61:0x005b, B:49:0x0029, B:51:0x002f, B:53:0x0033, B:54:0x0038), top: B:74:0x001a, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(EM6 em6) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (em6.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = em6.A05;
            String strA00 = AbstractC93724aA.A00(72);
            c1ye.A02(C18M.A00(1594));
            try {
                try {
                    C4H2 c4h2 = em6.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140116h4.A00 != i || (bool = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = em6.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        if (C1CL.A02(fbUserSession).mIsPageContext) {
                            SpamFolderItemsLoggerImplementation spamFolderItemsLoggerImplementation = new SpamFolderItemsLoggerImplementation();
                            spamFolderItemsLoggerImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            em6.A04 = spamFolderItemsLoggerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        em6.A08 = obj;
                    }
                } catch (Exception e) {
                    em6.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return em6.A08 != C1Y5.A03;
    }
}
