package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.ELr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30407ELr {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public LithoView A03;
    public CommunityMessagingFolderSubheaderImplementation A04;
    public C33780Fvb A05;
    public ThreadKey A06;
    public C1YE A07;
    public EnumC35341fo A08;
    public Long A09;
    public Object A0A;

    public static CommunityMessagingFolderSubheaderImplementation A00(FbUserSession fbUserSession, LithoView lithoView, C33780Fvb c33780Fvb, ThreadKey threadKey, Long l) {
        C18P.A1I(c33780Fvb, fbUserSession);
        C24750yX.A0G(lithoView, 3);
        CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = new CommunityMessagingFolderSubheaderImplementation();
        communityMessagingFolderSubheaderImplementation.A06 = c33780Fvb;
        communityMessagingFolderSubheaderImplementation.A01 = fbUserSession;
        communityMessagingFolderSubheaderImplementation.A05 = lithoView;
        communityMessagingFolderSubheaderImplementation.A0B = l;
        communityMessagingFolderSubheaderImplementation.A07 = threadKey;
        communityMessagingFolderSubheaderImplementation.A0E = new AtomicLong();
        communityMessagingFolderSubheaderImplementation.A0D = new AtomicLong();
        communityMessagingFolderSubheaderImplementation.A0C = new AtomicBoolean();
        communityMessagingFolderSubheaderImplementation.A04 = C273518x.A00(16445);
        communityMessagingFolderSubheaderImplementation.A02 = C273518x.A00(99147);
        communityMessagingFolderSubheaderImplementation.A03 = C18N.A0L();
        C28051Cd c28051Cd = C1DM.A0r;
        long jA0w = threadKey.A0w();
        if (Long.valueOf(jA0w) == null) {
            throw AnonymousClass001.A0O();
        }
        communityMessagingFolderSubheaderImplementation.A09 = C18O.A0K(c28051Cd, String.valueOf(jA0w));
        communityMessagingFolderSubheaderImplementation.A00 = new ELS(communityMessagingFolderSubheaderImplementation, 3);
        communityMessagingFolderSubheaderImplementation.A08 = new F7Z(communityMessagingFolderSubheaderImplementation);
        communityMessagingFolderSubheaderImplementation.A0A = new C35695Gyt(communityMessagingFolderSubheaderImplementation, 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return communityMessagingFolderSubheaderImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:15:0x0034, B:17:0x003e, B:19:0x0044, B:21:0x0048, B:23:0x005b, B:22:0x0059, B:10:0x0021, B:12:0x0029, B:13:0x002e), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C30407ELr c30407ELr) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (c30407ELr.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c30407ELr.A07;
            c1ye.A02("messaging.communitymessaging.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation");
            try {
                try {
                    C4H2 c4h2 = c30407ELr.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2ZO.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        EnumC35341fo enumC35341fo = c30407ELr.A08;
                        ThreadKey threadKey = c30407ELr.A06;
                        C24750yX.A0G(enumC35341fo, 0);
                        if (threadKey == null || AbstractC165617oR.A0j(threadKey) == null || enumC35341fo != EnumC35341fo.A06) {
                            obj = C1Y5.A03;
                        } else {
                            c30407ELr.A04 = A00(c30407ELr.A01, c30407ELr.A03, c30407ELr.A05, threadKey, c30407ELr.A09);
                            obj = C1Y5.A02;
                        }
                        c30407ELr.A0A = obj;
                    }
                } catch (Exception e) {
                    c30407ELr.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c30407ELr.A0A != C1Y5.A03;
    }
}
