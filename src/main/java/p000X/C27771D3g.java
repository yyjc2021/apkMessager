package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.core.voterslistdataprovider.PollVotersListDataProviderImplementation;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.D3g */
/* loaded from: classes6.dex */
public final class C27771D3g {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CommunityMessagingVotersDataProviderImplementation A04;
    public EnumC28011By A05;
    public ThreadKey A06;
    public C1YE A07;
    public PollingPublishedOption A08;
    public PollVotersListDataProviderImplementation A09;
    public PollVotersListDataProviderInterfaceSpec$DataSourceOverride A0A;
    public C27463CvX A0B;
    public MigColorScheme A0C;
    public String A0D;
    public Object A0E;
    public Object A0F;

    /* JADX WARN: Removed duplicated region for block: B:60:0x0044 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #0 {Exception -> 0x0087, blocks: (B:45:0x0016, B:47:0x001a, B:49:0x0020, B:57:0x003a, B:61:0x0047, B:63:0x004b, B:64:0x0084, B:60:0x0044, B:50:0x0025, B:52:0x002b, B:54:0x002f, B:55:0x0034), top: B:76:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C27771D3g c27771D3g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c27771D3g.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27771D3g.A07;
            String strA00 = AbstractC165597oP.A00(165);
            c1ye.A02("messaging.communitymessaging.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27771D3g.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26685Cht.A00 != i || (bool = AbstractC26685Cht.A01) == null) ? AbstractC26685Cht.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        String str = c27771D3g.A0D;
                        PollVotersListDataProviderInterfaceSpec$DataSourceOverride pollVotersListDataProviderInterfaceSpec$DataSourceOverride = c27771D3g.A0A;
                        C24750yX.A0G(pollVotersListDataProviderInterfaceSpec$DataSourceOverride, 1);
                        if (str == null || pollVotersListDataProviderInterfaceSpec$DataSourceOverride != PollVotersListDataProviderInterfaceSpec$DataSourceOverride.A03) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = c27771D3g.A00;
                            FbUserSession fbUserSession = c27771D3g.A02;
                            MigColorScheme migColorScheme = c27771D3g.A0C;
                            PollingPublishedOption pollingPublishedOption = c27771D3g.A08;
                            C27463CvX c27463CvX = c27771D3g.A0B;
                            EnumC28011By enumC28011By = c27771D3g.A05;
                            ThreadKey threadKey = c27771D3g.A06;
                            C0X0 c0x0 = c27771D3g.A01;
                            C24750yX.A0H(context, 1, fbUserSession);
                            AbstractC93764aE.A14(migColorScheme, pollingPublishedOption, c27463CvX);
                            C24750yX.A0G(c0x0, 10);
                            CommunityMessagingVotersDataProviderImplementation communityMessagingVotersDataProviderImplementation = new CommunityMessagingVotersDataProviderImplementation();
                            communityMessagingVotersDataProviderImplementation.A00 = context;
                            communityMessagingVotersDataProviderImplementation.A02 = fbUserSession;
                            communityMessagingVotersDataProviderImplementation.A09 = str;
                            communityMessagingVotersDataProviderImplementation.A07 = migColorScheme;
                            communityMessagingVotersDataProviderImplementation.A05 = pollingPublishedOption;
                            communityMessagingVotersDataProviderImplementation.A06 = c27463CvX;
                            communityMessagingVotersDataProviderImplementation.A03 = enumC28011By;
                            communityMessagingVotersDataProviderImplementation.A04 = threadKey;
                            communityMessagingVotersDataProviderImplementation.A01 = c0x0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c27771D3g.A04 = communityMessagingVotersDataProviderImplementation;
                            obj = C1Y5.A02;
                        }
                        c27771D3g.A0E = obj;
                    }
                } catch (Exception e) {
                    c27771D3g.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27771D3g.A0E != C1Y5.A03;
    }

    public static boolean A01(C27771D3g c27771D3g) {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (c27771D3g.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27771D3g.A07;
            String strA00 = AbstractC93724aA.A00(33);
            c1ye.A02("messaging.polling.core.voterslistdataprovider.PollVotersListDataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27771D3g.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC136356aK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC136356aK.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c27771D3g.A00;
                        FbUserSession fbUserSession = c27771D3g.A02;
                        MigColorScheme migColorScheme = c27771D3g.A0C;
                        PollingPublishedOption pollingPublishedOption = c27771D3g.A08;
                        C27463CvX c27463CvX = c27771D3g.A0B;
                        C18Q.A0J(1, context, fbUserSession, migColorScheme, pollingPublishedOption);
                        C24750yX.A0G(c27463CvX, 5);
                        PollVotersListDataProviderImplementation pollVotersListDataProviderImplementation = new PollVotersListDataProviderImplementation();
                        pollVotersListDataProviderImplementation.A00 = context;
                        pollVotersListDataProviderImplementation.A01 = fbUserSession;
                        pollVotersListDataProviderImplementation.A05 = migColorScheme;
                        pollVotersListDataProviderImplementation.A03 = pollingPublishedOption;
                        pollVotersListDataProviderImplementation.A04 = c27463CvX;
                        pollVotersListDataProviderImplementation.A02 = C273318u.A01(context, 66827);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27771D3g.A09 = pollVotersListDataProviderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c27771D3g.A0F = obj;
                } catch (Exception e) {
                    c27771D3g.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27771D3g.A0F != C1Y5.A03;
    }
}
