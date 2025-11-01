package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.banner.datafetch.quickpromotion.datasource.GraphQLThreadViewQPDataSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model.ThreadViewSourceMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.7yX */
/* loaded from: classes5.dex */
public final class C170967yX {
    public final C273418w A00 = C273518x.A00(68201);

    /* JADX WARN: Removed duplicated region for block: B:110:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0449 A[Catch: all -> 0x044d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:135:0x030d, B:154:0x0449), top: B:168:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04cf  */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.89W] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A00(Context context, FbUserSession fbUserSession, HeterogeneousMap heterogeneousMap, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(fbUserSession, 2);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        C09H c09h = new C09H(10);
        AnonymousClass289 anonymousClass289 = AnonymousClass623.A06;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322942149217832L)) {
            AnonymousClass623 anonymousClass623 = new AnonymousClass623();
            anonymousClass623.A00 = C273318u.A01(context, 131308);
            anonymousClass623.A04 = new Object();
            anonymousClass623.A01 = new AO2(anonymousClass623);
            anonymousClass623.A02 = new C146376sT(context);
            anonymousClass623.A03 = AnonymousClass623.A06;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(anonymousClass623);
        }
        AnonymousClass289 anonymousClass2892 = C1281961x.A08;
        C24750yX.A0G(threadKey, 1);
        boolean zA17 = threadKey.A17();
        if (!zA17) {
            C271918d c271918d = new C271918d(68109);
            if (AbstractC31971Xk.A00(context)) {
                c271918d.get();
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378184912907345826L)) {
                    if (threadKey.A1R()) {
                        c271918d.get();
                        c4a5A03 = C1CO.A03();
                        j = 72341903693127580L;
                    } else if (threadKey.A15()) {
                        c271918d.get();
                        c4a5A03 = C1CO.A03();
                        j = 72341903693258654L;
                    }
                    if (((MobileConfigUnsafeContext) c4a5A03).Ac4(j)) {
                        C1281961x c1281961x = new C1281961x();
                        c1281961x.A02 = threadKey;
                        c1281961x.A00 = fbUserSession;
                        c1281961x.A06 = new AtomicBoolean(false);
                        c1281961x.A05 = new AtomicBoolean(false);
                        c1281961x.A07 = AnonymousClass016.A00(C0RG.A01, new C22445All(c1281961x, 48));
                        c1281961x.A03 = (C123075qq) C272118f.A01(68528);
                        c1281961x.A04 = C1281961x.A08;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c09h.add(c1281961x);
                    }
                }
            }
        }
        AnonymousClass289 anonymousClass2893 = AnonymousClass622.A07;
        if (threadKey.A13()) {
            AnonymousClass622 anonymousClass622 = new AnonymousClass622();
            anonymousClass622.A01 = threadKey;
            anonymousClass622.A00 = fbUserSession;
            anonymousClass622.A03 = heterogeneousMap;
            anonymousClass622.A04 = AnonymousClass016.A00(C0RG.A01, new C22445All(anonymousClass622, 36));
            anonymousClass622.A05 = new C22557Anc(anonymousClass622, 30);
            anonymousClass622.A02 = AnonymousClass622.A07;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(anonymousClass622);
        }
        AnonymousClass289 anonymousClass2894 = C171157yr.A0B;
        C271918d c271918d2 = new C271918d(68355);
        C2M9 c2m9 = threadKey.A06;
        if (C5OR.A06(ThreadKey.A00(c2m9))) {
            c271918d2.get();
            if (C149516xq.A00(fbUserSession)) {
                C171157yr c171157yr = new C171157yr();
                c171157yr.A00 = context;
                c171157yr.A04 = threadKey;
                c171157yr.A01 = fbUserSession;
                c171157yr.A02 = AbstractC29061Hl.A02(fbUserSession, 67021);
                c171157yr.A03 = C273318u.A01(context, 66203);
                c171157yr.A06 = new AIK(c171157yr, 2);
                c171157yr.A07 = new AIK(c171157yr, 3);
                c171157yr.A05 = new AIH(c171157yr, 2);
                c171157yr.A08 = C171157yr.A0B;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c09h.add(c171157yr);
            }
        }
        if (ThreadKey.A0r(threadKey)) {
            c09h.add(new C5OE(context, threadKey));
            C5OC c5oc = new C5OC();
            c5oc.A05 = threadKey;
            c5oc.A00 = fbUserSession;
            c5oc.A04 = C273318u.A01(context, 67958);
            c5oc.A03 = C273518x.A00(65574);
            c5oc.A02 = C273318u.A01(context, 66203);
            c5oc.A01 = C273518x.A00(68559);
            c5oc.A06 = new C1920593i(c5oc, 3);
            c5oc.A07 = new InterfaceC22035AeX() { // from class: X.89i
                @Override // p000X.InterfaceC22035AeX
                public final void Br7(long j2) {
                }
            };
            c5oc.A08 = new AIK(c5oc, 0);
            c5oc.A09 = C5OC.A0B;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(c5oc);
            AnonymousClass289 anonymousClass2895 = C5OD.A0I;
            AbstractC272018e.A07(context, 67134);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315060884350372L)) {
                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36315060884678055L)) {
                    C5OD c5od = new C5OD();
                    c5od.A0A = threadKey;
                    c5od.A00 = fbUserSession;
                    c5od.A02 = C273318u.A01(context, 66203);
                    c5od.A08 = C273318u.A01(context, 131615);
                    c5od.A04 = AbstractC29061Hl.A00(context, fbUserSession, 83185);
                    c5od.A06 = C273318u.A01(context, 99300);
                    c5od.A01 = C273318u.A01(context, 83191);
                    c5od.A09 = C273518x.A00(68374);
                    c5od.A05 = C273518x.A00(67545);
                    c5od.A07 = C273318u.A01(context, 83187);
                    c5od.A03 = C273318u.A01(context, 83186);
                    c5od.A0D = new C1920593i(c5od, 2);
                    c5od.A0E = C5OD.A0I;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c09h.add(c5od);
                }
                if (threadKey.A1F()) {
                    C9WR c9wr = new C9WR();
                    c9wr.A05 = threadKey;
                    c9wr.A00 = context;
                    c9wr.A01 = fbUserSession;
                    c9wr.A04 = C273518x.A00(16421);
                    c9wr.A02 = C273318u.A01(context, 49455);
                    c9wr.A03 = C273318u.A01(context, 66826);
                    c9wr.A06 = new AtomicBoolean(false);
                    c9wr.A07 = new AtomicReference();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c09h.add(c9wr);
                }
            }
        }
        if (threadKey.A19()) {
            this.A00.A00.get();
            if (C31351Sk.A04(fbUserSession)) {
                c09h.add(new C5OE(context, threadKey));
            }
        }
        boolean zA1L = threadKey.A1L();
        if (zA1L || c2m9 == C2M9.A09) {
            C5OG c5og = new C5OG();
            c5og.A02 = fbUserSession;
            c5og.A01 = context;
            c5og.A08 = mailboxThreadSourceKey;
            c5og.A06 = threadKey;
            c5og.A04 = C273518x.A00(16421);
            c5og.A03 = C273318u.A00(66870);
            c5og.A0A = AnonymousClass016.A00(C0RG.A0C, new C22445All(c5og, 43));
            c5og.A05 = new HOW(fbUserSession, c5og) { // from class: X.89W
                public final FbUserSession A00;
                public final /* synthetic */ C5OG A01;

                {
                    this.A01 = c5og;
                    this.A00 = fbUserSession;
                }

                @Override // p000X.HOW
                public /* bridge */ /* synthetic */ void CHP(Object obj) throws Resources.NotFoundException {
                    Object obj2;
                    C112265Nr c112265Nr;
                    C112255Nq c112255Nq = (C112255Nq) obj;
                    C5OG c5og2 = this.A01;
                    C5O7 c5o7 = (c112255Nq == null || (c112265Nr = c112255Nq.A00) == null) ? null : (C5O7) c112265Nr.A04;
                    c5og2.A09 = c5o7;
                    if (c5o7 != null && (obj2 = c5o7.A04) != null) {
                        ECS ecs = (ECS) obj2;
                        if (C18N.A04(ecs) > 0) {
                            if (!c5og2.A06.A17()) {
                                ((C140206hE) C273418w.A0D(c5og2.A03)).A00(null, AbstractC165607oQ.A12(c5og2.A06)).addResultCallback(C273418w.A0E(c5og2.A04), new C187358rd(c5og2, 3));
                                return;
                            }
                            Long nullableLong = ecs.mResultSet.getNullableLong(0, 60);
                            if (nullableLong != null) {
                                long jLongValue = nullableLong.longValue();
                                if (jLongValue > 0 && C5OG.A01(c5og2)) {
                                    c5og2.A00 = (int) jLongValue;
                                    C5OG.A00(c5og2);
                                    return;
                                }
                            }
                        }
                    }
                    c5og2.A09(null);
                }
            };
            c5og.A07 = AbstractC173968Ah.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(c5og);
        }
        if (!zA17) {
            AnonymousClass289 anonymousClass2896 = C5O6.A09;
            if (threadKey.A1P()) {
                C5O6 c5o6 = new C5O6();
                c5o6.A03 = threadKey;
                c5o6.A00 = fbUserSession;
                c5o6.A05 = new AtomicBoolean(false);
                c5o6.A02 = C273318u.A00(69317);
                c5o6.A06 = AnonymousClass016.A00(C0RG.A01, new C22445All(c5o6, 47));
                c5o6.A07 = new C29971E3m(2, context, c5o6);
                c5o6.A01 = AbstractC29061Hl.A02(fbUserSession, 69307);
                c5o6.A04 = C5O6.A09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c09h.add(c5o6);
            }
            AnonymousClass289 anonymousClass2897 = C5OH.A0A;
            if (zA1L) {
            }
            AnonymousClass289 anonymousClass2898 = C140376hY.A0C;
            if (zA1L) {
            }
            AnonymousClass289 anonymousClass2899 = C171167ys.A0G;
            if (AbstractC171177yt.A00(threadKey)) {
            }
            AnonymousClass289 anonymousClass28910 = GraphQLThreadViewQPDataSource.A0E;
            C272118f.A01(68136);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343930917759243L)) {
            }
            return AbstractC16950jO.A1P(c09h);
        }
        AnonymousClass289 anonymousClass28911 = C9WU.A0H;
        if (((MobileConfigUnsafeContext) C22937Au9.A01((C22937Au9) C272118f.A01(82551))).Ac4(36314786019287880L)) {
            C9WU c9wu = new C9WU();
            c9wu.A00 = context;
            c9wu.A0D = mailboxThreadSourceKey;
            c9wu.A01 = fbUserSession;
            c9wu.A0C = heterogeneousMap;
            c9wu.A08 = threadKey;
            c9wu.A03 = C273518x.A00(82551);
            c9wu.A05 = C273518x.A00(69486);
            c9wu.A04 = AbstractC29061Hl.A00(context, fbUserSession, 69484);
            c9wu.A02 = C273318u.A01(context, 66203);
            c9wu.A0G = AnonymousClass016.A00(C0RG.A0C, new C22445All(c9wu, 37));
            c9wu.A06 = new AK4(c9wu);
            ThreadViewSourceMetadata threadViewSourceMetadata = (ThreadViewSourceMetadata) heterogeneousMap.A00(ThreadViewSourceMetadata.A01);
            c9wu.A09 = threadViewSourceMetadata != null ? threadViewSourceMetadata.A00 : null;
            c9wu.A0A = new AIH(c9wu, 0);
            c9wu.A07 = new C26766CjD(c9wu);
            c9wu.A0B = C9WU.A0H;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(c9wu);
        }
        AnonymousClass289 anonymousClass28962 = C5O6.A09;
        if (threadKey.A1P() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319897018973980L)) {
            C5O6 c5o62 = new C5O6();
            c5o62.A03 = threadKey;
            c5o62.A00 = fbUserSession;
            c5o62.A05 = new AtomicBoolean(false);
            c5o62.A02 = C273318u.A00(69317);
            c5o62.A06 = AnonymousClass016.A00(C0RG.A01, new C22445All(c5o62, 47));
            c5o62.A07 = new C29971E3m(2, context, c5o62);
            c5o62.A01 = AbstractC29061Hl.A02(fbUserSession, 69307);
            c5o62.A04 = C5O6.A09;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(c5o62);
        }
        AnonymousClass289 anonymousClass28972 = C5OH.A0A;
        if (zA1L) {
            C5OH c5oh = new C5OH();
            c5oh.A03 = threadKey;
            c5oh.A01 = fbUserSession;
            c5oh.A07 = AnonymousClass016.A00(C0RG.A01, new C22445All(c5oh, 39));
            c5oh.A08 = new C22557Anc(c5oh, 31);
            c5oh.A06 = (Executor) C272118f.A01(16398);
            E9N e9n = (E9N) C272118f.A01(65894);
            c5oh.A02 = e9n;
            c5oh.A00 = e9n.AU7(threadKey);
            c5oh.A04 = new C188438uU(c5oh, 0);
            c5oh.A05 = C5OH.A0A;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(c5oh);
        }
        AnonymousClass289 anonymousClass28982 = C140376hY.A0C;
        if (zA1L) {
            C272118f.A01(68117);
            if (((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72344008227039525L)) {
                C140376hY c140376hY = new C140376hY();
                c140376hY.A04 = threadKey;
                c140376hY.A00 = fbUserSession;
                c140376hY.A07 = AnonymousClass016.A00(C0RG.A01, new C22445All(c140376hY, 40));
                c140376hY.A02 = AbstractC29061Hl.A02(fbUserSession, 69307);
                c140376hY.A08 = new C22557Anc(c140376hY, 32);
                c140376hY.A01 = AbstractC29061Hl.A02(fbUserSession, 69493);
                c140376hY.A03 = new C26767CjE(c140376hY);
                c140376hY.A06 = C140376hY.A0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c09h.add(c140376hY);
            }
        }
        AnonymousClass289 anonymousClass28992 = C171167ys.A0G;
        if (AbstractC171177yt.A00(threadKey)) {
            c09h.add(new C171167ys(context, fbUserSession, threadKey));
        }
        AnonymousClass289 anonymousClass289102 = GraphQLThreadViewQPDataSource.A0E;
        C272118f.A01(68136);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343930917759243L)) {
            GraphQLThreadViewQPDataSource graphQLThreadViewQPDataSource = new GraphQLThreadViewQPDataSource();
            graphQLThreadViewQPDataSource.A00 = context;
            graphQLThreadViewQPDataSource.A01 = fbUserSession;
            graphQLThreadViewQPDataSource.A08 = threadKey;
            graphQLThreadViewQPDataSource.A0A = new AtomicBoolean(false);
            graphQLThreadViewQPDataSource.A0B = new AtomicReference(null);
            graphQLThreadViewQPDataSource.A0C = new AtomicReference(null);
            graphQLThreadViewQPDataSource.A07 = C273318u.A00(68141);
            graphQLThreadViewQPDataSource.A04 = C273318u.A00(68140);
            graphQLThreadViewQPDataSource.A05 = C273318u.A00(448);
            graphQLThreadViewQPDataSource.A06 = AbstractC29061Hl.A02(fbUserSession, 69129);
            graphQLThreadViewQPDataSource.A03 = C273318u.A01(context, 99300);
            graphQLThreadViewQPDataSource.A02 = C273318u.A01(context, 66203);
            graphQLThreadViewQPDataSource.A09 = GraphQLThreadViewQPDataSource.A0E;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09h.add(graphQLThreadViewQPDataSource);
        }
        return AbstractC16950jO.A1P(c09h);
    }
}
