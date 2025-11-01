package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GPt */
/* loaded from: classes7.dex */
public final class C34404GPt {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public CommunityBlockThreadMemberGraphQLDataSource A03;
    public CommunityGroupMemberDataProviderImplementation A04;
    public ThreadKey A05;
    public C1YE A06;
    public FNA A07;
    public C34138G8p A08;
    public C34149G9k A09;
    public ThreadSummaryGroupMemberDataProviderImplementation A0A;
    public EnumC0183xc6a3c454 A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;

    /* JADX WARN: Removed duplicated region for block: B:58:0x0037 A[Catch: Exception -> 0x00b6, all -> 0x00bc, TryCatch #0 {Exception -> 0x00b6, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:59:0x003a, B:61:0x0047, B:63:0x0056, B:64:0x00b3, B:58:0x0037, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C34404GPt c34404GPt) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34404GPt.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34404GPt.A06;
            c1ye.A02("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource");
            try {
                try {
                    C4H2 c4h2 = c34404GPt.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.block.plugins.core.CommunitymessagingBlockCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33569Frn.A00 != i || (bool = AbstractC33569Frn.A01) == null) ? AbstractC33569Frn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c34404GPt.A05;
                        FbUserSession fbUserSession = c34404GPt.A01;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        if (ThreadKey.A0a(threadKey) && C18N.A1X(C1CO.A08(), 36321975781575134L)) {
                            Context context = c34404GPt.A00;
                            FNA fna = c34404GPt.A07;
                            C34138G8p c34138G8p = c34404GPt.A08;
                            C34149G9k c34149G9k = c34404GPt.A09;
                            AbstractC22363AkO.A0u(1, context, fna, c34138G8p, c34149G9k);
                            CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource = new CommunityBlockThreadMemberGraphQLDataSource();
                            communityBlockThreadMemberGraphQLDataSource.A00 = context;
                            communityBlockThreadMemberGraphQLDataSource.A09 = threadKey;
                            communityBlockThreadMemberGraphQLDataSource.A01 = fbUserSession;
                            communityBlockThreadMemberGraphQLDataSource.A0B = fna;
                            communityBlockThreadMemberGraphQLDataSource.A0C = c34138G8p;
                            communityBlockThreadMemberGraphQLDataSource.A0D = c34149G9k;
                            communityBlockThreadMemberGraphQLDataSource.A06 = C273518x.A00(147716);
                            communityBlockThreadMemberGraphQLDataSource.A04 = C27791Ba.A00(context, 82559);
                            communityBlockThreadMemberGraphQLDataSource.A05 = C273318u.A00(66265);
                            communityBlockThreadMemberGraphQLDataSource.A03 = C273518x.A00(82557);
                            communityBlockThreadMemberGraphQLDataSource.A08 = C273518x.A00(65894);
                            communityBlockThreadMemberGraphQLDataSource.A07 = ECF.A0X();
                            communityBlockThreadMemberGraphQLDataSource.A0E = new GvN(communityBlockThreadMemberGraphQLDataSource);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34404GPt.A03 = communityBlockThreadMemberGraphQLDataSource;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c34404GPt.A0C = obj;
                    }
                } catch (Exception e) {
                    c34404GPt.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34404GPt.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0037 A[Catch: Exception -> 0x00ae, all -> 0x00b4, TryCatch #0 {Exception -> 0x00ae, blocks: (B:49:0x0012, B:51:0x0016, B:53:0x001c, B:63:0x003a, B:65:0x0047, B:67:0x004d, B:69:0x0053, B:71:0x0057, B:72:0x00ab, B:62:0x0037, B:54:0x0021, B:56:0x0027, B:58:0x002b, B:59:0x0030), top: B:84:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C34404GPt c34404GPt) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34404GPt.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34404GPt.A06;
            c1ye.A02("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c34404GPt.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.block.plugins.core.CommunitymessagingBlockCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33569Frn.A00 != i || (bool = AbstractC33569Frn.A01) == null) ? AbstractC33569Frn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c34404GPt.A05;
                        EnumC0183xc6a3c454 enumC0183xc6a3c454 = c34404GPt.A0B;
                        AbstractC93754aD.A1N(threadKey, enumC0183xc6a3c454, 1);
                        if (ThreadKey.A0a(threadKey) || ((threadKey.A1L() || threadKey.A06 == C2M9.A0S) && enumC0183xc6a3c454 == EnumC0183xc6a3c454.A02)) {
                            Context context = c34404GPt.A00;
                            C34138G8p c34138G8p = c34404GPt.A08;
                            C34149G9k c34149G9k = c34404GPt.A09;
                            FNA fna = c34404GPt.A07;
                            FbUserSession fbUserSession = c34404GPt.A01;
                            C24750yX.A0G(context, 1);
                            AbstractC22363AkO.A0u(3, c34138G8p, c34149G9k, fna, fbUserSession);
                            CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation = new CommunityGroupMemberDataProviderImplementation();
                            communityGroupMemberDataProviderImplementation.A00 = context;
                            communityGroupMemberDataProviderImplementation.A06 = threadKey;
                            communityGroupMemberDataProviderImplementation.A08 = c34138G8p;
                            communityGroupMemberDataProviderImplementation.A09 = c34149G9k;
                            communityGroupMemberDataProviderImplementation.A07 = fna;
                            communityGroupMemberDataProviderImplementation.A01 = fbUserSession;
                            communityGroupMemberDataProviderImplementation.A02 = C273318u.A01(context, 82558);
                            communityGroupMemberDataProviderImplementation.A05 = C273518x.A00(82556);
                            communityGroupMemberDataProviderImplementation.A04 = C27791Ba.A00(context, 82559);
                            communityGroupMemberDataProviderImplementation.A03 = C273518x.A00(82557);
                            communityGroupMemberDataProviderImplementation.A0A = new GvO(communityGroupMemberDataProviderImplementation);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34404GPt.A04 = communityGroupMemberDataProviderImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c34404GPt.A0D = obj;
                    }
                } catch (Exception e) {
                    c34404GPt.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34404GPt.A0D != C1Y5.A03;
    }

    public static boolean A02(C34404GPt c34404GPt) {
        Object obj;
        Boolean boolBZU;
        if (c34404GPt.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34404GPt.A06;
            String strA00 = C18M.A00(3);
            c1ye.A02("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c34404GPt.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1V(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = c34404GPt.A00;
                        ThreadKey threadKey = c34404GPt.A05;
                        C34138G8p c34138G8p = c34404GPt.A08;
                        C34149G9k c34149G9k = c34404GPt.A09;
                        FNA fna = c34404GPt.A07;
                        FbUserSession fbUserSession = c34404GPt.A01;
                        C24750yX.A0G(context, 1);
                        AbstractC22363AkO.A1V(threadKey, c34138G8p, c34149G9k, fna, fbUserSession);
                        ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation = new ThreadSummaryGroupMemberDataProviderImplementation();
                        threadSummaryGroupMemberDataProviderImplementation.A00 = context;
                        threadSummaryGroupMemberDataProviderImplementation.A07 = threadKey;
                        threadSummaryGroupMemberDataProviderImplementation.A0A = c34138G8p;
                        threadSummaryGroupMemberDataProviderImplementation.A0B = c34149G9k;
                        threadSummaryGroupMemberDataProviderImplementation.A09 = fna;
                        threadSummaryGroupMemberDataProviderImplementation.A01 = fbUserSession;
                        threadSummaryGroupMemberDataProviderImplementation.A05 = C27791Ba.A00(context, 65619);
                        threadSummaryGroupMemberDataProviderImplementation.A06 = C273518x.A00(65894);
                        threadSummaryGroupMemberDataProviderImplementation.A04 = C27791Ba.A00(context, 82559);
                        threadSummaryGroupMemberDataProviderImplementation.A03 = C273518x.A00(82557);
                        threadSummaryGroupMemberDataProviderImplementation.A0C = new GvP(threadSummaryGroupMemberDataProviderImplementation);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34404GPt.A0A = threadSummaryGroupMemberDataProviderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34404GPt.A0E = obj;
                } catch (Exception e) {
                    c34404GPt.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34404GPt.A0E != C1Y5.A03;
    }
}
