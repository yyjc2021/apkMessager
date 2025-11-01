package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.1iM */
/* loaded from: classes2.dex */
public final class C36781iM extends C48Q {
    public C122025oq A00;
    public C119635kV A01;
    public Context A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C36781iM(FbUserSession fbUserSession, Context context) {
        super((Executor) C272118f.A01(16440));
        this.A05 = new C271818c(16947);
        this.A04 = new C271918d(context, 67041);
        this.A02 = context;
        this.A03 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C36781iM c36781iM, C122025oq c122025oq) {
        FbUserSession fbUserSession = c36781iM.A03;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310731573429543L) && !c122025oq.A00().isEmpty() && AbstractC57752iI.A00(((InboxAdsItem) c122025oq.A00().get(0)).A00.A0E, ((C124675tw) C1C7.A04(fbUserSession, 49471)).Ail().get("latestInboxAdId"))) {
            C36971ig c36971ig = (C36971ig) c36781iM.A04.get();
            if (C273418w.A00(c36971ig.A00) - c122025oq.A00.A00 < C18N.A0B(C1CO.A08(), C18N.A1X(C1CO.A08(), 36310731573626153L) ? 36592206550270573L : 36592206550073964L) * 60000) {
            }
        } else {
            C36971ig c36971ig2 = (C36971ig) c36781iM.A04.get();
            long j = c122025oq.A00.A00;
            long jA00 = c36971ig2.A00();
            C0M4 c0m4 = c36971ig2.A00.A00;
            long jNow = ((InterfaceC17960lN) c0m4.get()).now() - j;
            ((InterfaceC17960lN) c0m4.get()).now();
            if (jNow <= jA00 * 60000) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        C122025oq c122025oq;
        C36801iO c36801iO;
        C119635kV c119635kV = (C119635kV) obj;
        synchronized (this) {
            if (c119635kV == null) {
                Preconditions.checkNotNull(c119635kV);
                throw C0RU.createAndThrow();
            }
            if (c119635kV.A00 == EnumC28211Dd.A02 || (c122025oq = this.A00) == null) {
                c36801iO = AbstractC100334mJ.A00();
            } else if (A00(this, c122025oq)) {
                C122025oq c122025oq2 = this.A00;
                EnumC94414bQ enumC94414bQ = EnumC94414bQ.A04;
                C122015op c122015op = c122025oq2.A00;
                C122015op c122015op2 = new C122015op(enumC94414bQ, c122015op.A02, c122015op.A03, c122015op.A00);
                C122025oq c122025oq3 = new C122025oq();
                c122025oq3.A00 = c122015op2;
                c36801iO = new C36801iO(C0RG.A01, c122025oq3);
            } else {
                C122025oq c122025oq4 = this.A00;
                EnumC94414bQ enumC94414bQ2 = EnumC94414bQ.A05;
                C122015op c122015op3 = c122025oq4.A00;
                C122015op c122015op4 = new C122015op(enumC94414bQ2, c122015op3.A02, c122015op3.A03, c122015op3.A00);
                C122025oq c122025oq5 = new C122025oq();
                c122025oq5.A00 = c122015op4;
                c36801iO = new C36801iO(C0RG.A0C, c122025oq5);
            }
        }
        return c36801iO;
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ C2AH A03(C36801iO c36801iO, Object obj) {
        C2AH c2ahA02;
        final C119635kV c119635kV = (C119635kV) obj;
        synchronized (this) {
            if (c36801iO.A00 == C0RG.A01) {
                c119635kV = new C119635kV(EnumC28211Dd.A02);
            }
            this.A01 = c119635kV;
            FbUserSession fbUserSession = this.A03;
            Integer num = C1C7.A00;
            final C29931Lm c29931Lm = new C29931Lm(fbUserSession, 49723);
            c2ahA02 = C2AA.A02(new Function() { // from class: X.5kk
                /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r3
                  0x001d: PHI (r3v2 X.5oq) = (r3v1 X.5oq), (r3v5 X.5oq) binds: [B:10:0x001b, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:6:0x000d A[PHI: r3
                  0x000d: PHI (r3v4 X.5oq) = (r3v1 X.5oq), (r3v5 X.5oq) binds: [B:10:0x001b, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.google.common.base.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object apply(Object obj2) {
                    Integer num2;
                    C122025oq c122025oq = (C122025oq) obj2;
                    if (c122025oq == null) {
                        c122025oq = null;
                        num2 = c119635kV.A00 == EnumC28211Dd.A02 ? C0RG.A0C : C0RG.A01;
                    } else if (C36781iM.A00(this.A00, c122025oq)) {
                    }
                    return new C36801iO(num2, c122025oq);
                }
            }, ((AnonymousClass469) this.A05.get()).submit(new Callable() { // from class: X.5kh
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    ImmutableList immutableListBuild;
                    C122015op c122015opA01;
                    int i;
                    C119795ko c119795ko = (C119795ko) c29931Lm.get();
                    EnumC28211Dd enumC28211Dd = c119635kV.A00;
                    C02M.A07("InboxAdsFetcherWithUnitStore.fetchInternal(%s)", enumC28211Dd, -1803247274);
                    try {
                        if (enumC28211Dd == EnumC28211Dd.A02) {
                            c122015opA01 = C119795ko.A02(c119795ko);
                            i = -799430324;
                        } else {
                            String strA09 = C119795ko.A00(c119795ko).A09((C120005lD) c119795ko.A06.get());
                            C0M4 c0m4 = c119795ko.A0A;
                            C41J c41j = (C41J) c0m4.get();
                            C119975lA c119975lA = c119795ko.A0B;
                            if (((!Objects.equal(strA09, c41j.A01(new C120155lU(C119975lA.A00(c119975lA, "last_successful_cache_key")))) || ((C41J) c0m4.get()).A00(new C120155lU(C119975lA.A00(c119975lA, "last_successful_fetch_ms")), 0L) == 0 || ((C41J) c0m4.get()).A05(new C120155lU(C119975lA.A00(c119975lA, "is_db_invalidated")))) ? C0RG.A00 : C0RG.A01) == C0RG.A00) {
                                c122015opA01 = C119795ko.A02(c119795ko);
                                i = 227034942;
                            } else {
                                C02M.A05("doDatabaseFetch", -1384730511);
                                try {
                                    C119815kr c119815kr = c119795ko.A0C;
                                    C273418w.A0C(c119815kr.A02).markerStart(5505220);
                                    C273418w.A0C(c119815kr.A02).markerTag(5505220, "all");
                                    SQLiteDatabase sQLiteDatabase = c119815kr.A03.get();
                                    C24750yX.A0C(sQLiteDatabase);
                                    C44n c44n = c119815kr.A00;
                                    Cursor cursorQuery = sQLiteDatabase.query("units", new String[]{"tree_blob"}, c44n.A01(), c44n.A02(), null, null, "pos");
                                    C24750yX.A0C(cursorQuery);
                                    try {
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        while (cursorQuery.moveToNext()) {
                                            byte[] blob = cursorQuery.getBlob(0);
                                            if (blob == null) {
                                                throw AnonymousClass001.A0T("Unable to load messenger inbox, no blob or tree_blob available.");
                                            }
                                            try {
                                                C58462jc c58462jc = (C58462jc) C58482jf.A04("fbandroid").deserializeTreeFromByteBuffer(ByteBuffer.wrap(blob), C58462jc.class, -1575321092);
                                                if (c58462jc != null) {
                                                    builder.add((Object) c58462jc);
                                                }
                                            } catch (IOException e) {
                                                C18960nH.A0H("InboxUnitStoreReaderWriter", "Unable to deserialize inbox unit into tree", e);
                                                throw AnonymousClass001.A0U(e);
                                            }
                                        }
                                        ImmutableList immutableListA01 = C1C4.A01(builder);
                                        cursorQuery.close();
                                        C273418w.A0C(c119815kr.A02).markerEnd(5505220, (short) 2);
                                        Object obj2 = HTY.A01;
                                        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("Query", C64Z.class, 1649765866);
                                        C64Z c64z2 = (C64Z) C58482jf.A00().newTreeBuilder("Viewer", C64Z.class, -2070691926);
                                        C64Z c64z3 = (C64Z) C58482jf.A00().newTreeBuilder("MessengerInboxUnitsConnection", C64Z.class, 932176944);
                                        if (immutableListA01.isEmpty()) {
                                            immutableListBuild = ImmutableList.m410of();
                                        } else {
                                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                            C4GG it = immutableListA01.iterator();
                                            while (it.hasNext()) {
                                                C58462jc c58462jcA03 = C58462jc.A03((C58462jc) it.next());
                                                if (c58462jcA03 != null) {
                                                    builderA0x.add((Object) c58462jcA03);
                                                }
                                            }
                                            immutableListBuild = builderA0x.build();
                                        }
                                        c64z3.setTreeList("nodes", (Iterable) immutableListBuild);
                                        c64z2.setTree("messenger_inbox_units", c64z3.getResult(C58462jc.class, 932176944));
                                        c64z.setTree("viewer", c64z2.getResult(C58462jc.class, -2070691926));
                                        C58462jc c58462jc2 = (C58462jc) c64z.getResult(C58462jc.class, 1649765866);
                                        C02M.A00(653897847);
                                        c122015opA01 = C119795ko.A01(EnumC94414bQ.A05, c58462jc2, c119795ko);
                                        i = 2036808248;
                                    } catch (Throwable th) {
                                        cursorQuery.close();
                                        C273418w.A0C(c119815kr.A02).markerEnd(5505220, (short) 2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    C02M.A00(326788264);
                                    throw th2;
                                }
                            }
                        }
                        C02M.A00(i);
                        C122025oq c122025oq = new C122025oq();
                        c122025oq.A00 = c122015opA01;
                        C36781iM c36781iM = this;
                        synchronized (c36781iM) {
                            c36781iM.A00 = c122025oq;
                        }
                        return c122025oq;
                    } catch (Throwable th3) {
                        C02M.A00(143718253);
                        throw th3;
                    }
                }
            }), C1E5.A01);
        }
        return c2ahA02;
    }

    @Override // p000X.C48Q
    public synchronized void A05() {
        this.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0034 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {, blocks: (B:28:0x0001, B:30:0x0012, B:32:0x0016, B:34:0x001a, B:36:0x0020, B:38:0x0024, B:41:0x0029, B:42:0x0033, B:43:0x0034), top: B:49:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A06(C119635kV c119635kV) {
        C119635kV c119635kV2;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310731558225174L)) {
            if (super.A00 == null || (c119635kV2 = this.A01) == null) {
                super.DCN(c119635kV);
            } else {
                EnumC28211Dd enumC28211Dd = c119635kV.A00;
                if (enumC28211Dd != EnumC28211Dd.A05) {
                    EnumC28211Dd enumC28211Dd2 = EnumC28211Dd.A02;
                    if (enumC28211Dd != enumC28211Dd2) {
                        throw C18P.A0d(enumC28211Dd, "invalid data freshness", AnonymousClass001.A0k());
                    }
                    if (c119635kV2.A00 == enumC28211Dd2) {
                    }
                }
            }
        }
    }

    @Override // p000X.C48Q, p000X.C4EX
    public synchronized void AEA() {
        if (this.A01 != null) {
            this.A01 = null;
        }
        super.AEA();
    }
}
