package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.4nU */
/* loaded from: classes4.dex */
public final class C100914nU {
    public final FbUserSession A00;
    public final C0M4 A02;
    public final C100994nc A03;
    public final C100924nV A04 = (C100924nV) C272118f.A01(49390);
    public final C477028b A05 = (C477028b) C272118f.A01(68483);
    public final C186188pa A01 = (C186188pa) AbstractC272018e.A05(141);

    public C100914nU(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A02 = new C29931Lm(fbUserSession, 32933);
        this.A03 = (C100994nc) C1C7.A04(fbUserSession, 49392);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x005b A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:56:0x0008, B:58:0x000e, B:60:0x0024, B:61:0x002a, B:63:0x002e, B:65:0x0038, B:67:0x0051, B:80:0x00d8, B:90:0x0106, B:86:0x00f7, B:68:0x005b, B:69:0x005e, B:71:0x0068, B:73:0x0081, B:75:0x00c3, B:89:0x0103, B:76:0x00ca, B:87:0x00fb, B:77:0x00cc, B:79:0x00d2, B:74:0x008d, B:84:0x00f2), top: B:100:0x0008, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #3 {all -> 0x0107, blocks: (B:56:0x0008, B:58:0x000e, B:60:0x0024, B:61:0x002a, B:63:0x002e, B:65:0x0038, B:67:0x0051, B:80:0x00d8, B:90:0x0106, B:86:0x00f7, B:68:0x005b, B:69:0x005e, B:71:0x0068, B:73:0x0081, B:75:0x00c3, B:89:0x0103, B:76:0x00ca, B:87:0x00fb, B:77:0x00cc, B:79:0x00d2, B:74:0x008d, B:84:0x00f2), top: B:100:0x0008, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A00(C100914nU c100914nU, EnumC28011By enumC28011By, int i) {
        InterfaceC36432HSm interfaceC36432HSmA03;
        C02M.A05("DbFetchThreadsHandler.doThreadListQuery", -796211915);
        try {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (enumC28011By == null) {
                throw AnonymousClass001.A0L("Either FolderName or parentThreadKey has to be set");
            }
            C100924nV c100924nV = c100914nU.A04;
            FbUserSession fbUserSession = c100914nU.A00;
            C101154nt c101154nt = new C101154nt();
            AbstractC93744aC.A1C(c101154nt, "folder", enumC28011By.dbName);
            String strA0h = i > 0 ? AbstractC10760Rg.A0h("timestamp_in_folder_ms DESC", " LIMIT ", i) : "timestamp_in_folder_ms DESC";
            if (enumC28011By != EnumC28011By.A0Q) {
                SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
                if (sQLiteDatabaseA06.isOpen()) {
                    Cursor cursorA05 = ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA06, c101154nt.A01(), strA0h, C100924nV.A05, c101154nt.A02());
                    interfaceC36432HSmA03 = cursorA05 != null ? c100924nV.A02.A03(cursorA05, fbUserSession, "timestamp_in_folder_ms") : InterfaceC36432HSm.A00;
                }
            } else {
                SQLiteDatabase sQLiteDatabaseA062 = AbstractC93764aE.A06(fbUserSession);
                if (sQLiteDatabaseA062.isOpen()) {
                    Cursor cursorA052 = ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA062, c101154nt.A01(), strA0h, C100924nV.A06, c101154nt.A02());
                    if (cursorA052 != null) {
                        C186188pa c186188pa = c100924nV.A01;
                        Context contextA00 = FbInjector.A00();
                        AbstractC272018e.A0F(c186188pa);
                        try {
                            C100964nZ c100964nZ = new C100964nZ();
                            c100964nZ.A00 = contextA00;
                            HTL htl = (HTL) AbstractC272018e.A05(412);
                            HTL htl2 = (HTL) AbstractC272018e.A05(415);
                            HTL htl3 = (HTL) AbstractC272018e.A05(413);
                            c100964nZ.A01 = cursorA052;
                            c100964nZ.A02 = htl.A0P(cursorA052, fbUserSession, "timestamp_in_folder_ms");
                            c100964nZ.A04 = htl2.A0S(cursorA052, fbUserSession);
                            c100964nZ.A03 = htl3.A0Q(cursorA052, fbUserSession, "thread_key");
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            interfaceC36432HSmA03 = c100964nZ;
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    } else {
                        interfaceC36432HSmA03 = InterfaceC36432HSm.A00;
                    }
                }
            }
            while (true) {
                try {
                    ThreadSummary threadSummaryBlU = interfaceC36432HSmA03.BlU();
                    if (threadSummaryBlU == null) {
                        interfaceC36432HSmA03.close();
                        c100914nU.A02(linkedHashMapA10);
                        ImmutableList immutableListA02 = C1C4.A02(ImmutableList.builder(), linkedHashMapA10.values());
                        C02M.A00(-9542680);
                        return immutableListA02;
                    }
                    linkedHashMapA10.put(threadSummaryBlU.A0i, threadSummaryBlU);
                } catch (Throwable th2) {
                    try {
                        interfaceC36432HSmA03.close();
                        throw th2;
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th4) {
            C02M.A00(1135034126);
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0043 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #1 {all -> 0x0067, blocks: (B:33:0x0008, B:35:0x0023, B:37:0x003c, B:42:0x004f, B:49:0x0066, B:48:0x0063, B:38:0x0043, B:46:0x005e, B:39:0x0045, B:41:0x004b), top: B:55:0x0008, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A01(Set set) {
        InterfaceC36432HSm interfaceC36432HSmA02;
        C02M.A05("DbFetchThreadsHandler.doCustomThreadSetQuery", -798718906);
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            C100924nV c100924nV = this.A04;
            FbUserSession fbUserSession = this.A00;
            C6GI c6gi = new C6GI("thread_key", set);
            SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
            if (sQLiteDatabaseA06.isOpen()) {
                Cursor cursorA05 = ((C7E4) C1C7.A04(fbUserSession, 115501)).A05(sQLiteDatabaseA06, c6gi.A01(), null, AC7.A05, c6gi.A02());
                interfaceC36432HSmA02 = cursorA05 != null ? c100924nV.A00.A02(cursorA05, fbUserSession, null) : InterfaceC36432HSm.A00;
            }
            while (true) {
                try {
                    ThreadSummary threadSummaryBlU = interfaceC36432HSmA02.BlU();
                    if (threadSummaryBlU == null) {
                        interfaceC36432HSmA02.close();
                        ImmutableList immutableListBuild = builder.build();
                        C02M.A00(-966184901);
                        return immutableListBuild;
                    }
                    builder.add((Object) threadSummaryBlU);
                } finally {
                }
            }
        } catch (Throwable th) {
            C02M.A00(-349334561);
            throw th;
        }
    }

    public void A02(LinkedHashMap linkedHashMap) {
        ThreadSummary threadSummary;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0SN c0sn = new C0SN(0);
        Iterator itA11 = AnonymousClass001.A11(linkedHashMap);
        while (itA11.hasNext()) {
            c0sn.add(Long.valueOf(((ThreadSummary) itA11.next()).A0N));
        }
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A02);
        C6GI c6gi = new C6GI("thread_key", linkedHashMap.keySet());
        C2A9 c2a9 = C2A9.A0A;
        String string = Integer.toString(c2a9.dbKeyValue);
        C2A9 c2a92 = C2A9.A0M;
        C101154nt c101154ntA00 = AbstractC105354x7.A00(c6gi, new C6GI(TraceFieldType.MsgType, ImmutableSet.A03(string, Integer.toString(c2a92.dbKeyValue))), AbstractC105354x7.A01(new C7E5("timestamp_ms", Long.toString(jCurrentTimeMillis - 86400000), ">"), new C6GI("timestamp_ms", c0sn)));
        Cursor cursorQuery = sQLiteDatabaseA0F.query(true, "messages", new String[]{"thread_key", "timestamp_ms", TraceFieldType.MsgType}, c101154ntA00.A01(), c101154ntA00.A02(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                ThreadKey threadKeyA0Q = ThreadKey.A0Q(cursorQuery.getString(0), true);
                ThreadSummary threadSummary2 = (ThreadSummary) linkedHashMap.get(threadKeyA0Q);
                C06D.A02(threadSummary2);
                String string2 = cursorQuery.getString(2);
                C06D.A02(string2);
                C2A9 c2a9A00 = C2A9.A00(Integer.parseInt(string2));
                long j = cursorQuery.getLong(1);
                if (c2a9A00 == c2a9) {
                    C2MQ c2mq = new C2MQ(threadSummary2);
                    c2mq.A2B = true;
                    c2mq.A2A = AnonymousClass001.A1O((j > threadSummary2.A0N ? 1 : (j == threadSummary2.A0N ? 0 : -1)));
                    threadSummary = new ThreadSummary(c2mq);
                } else if (c2a9A00 == c2a92) {
                    C2MQ c2mq2 = new C2MQ(threadSummary2);
                    c2mq2.A2G = true;
                    threadSummary = new ThreadSummary(c2mq2);
                }
                linkedHashMap.put(threadKeyA0Q, threadSummary);
            } finally {
                cursorQuery.close();
            }
        }
    }

    public boolean A03(String str) {
        C02M.A05("DbFetchThreadsHandler.containsFirstThreadSentinalForVirtualFolder", -1537266685);
        try {
            C38171l0 c38171l0 = new C38171l0("thread_key", str);
            Cursor cursorQuery = AbstractC93754aD.A0F(this.A02).query("virtual_folders", new String[]{"thread_key"}, c38171l0.A01(), c38171l0.A02(), null, null, null);
            try {
                boolean zMoveToNext = cursorQuery.moveToNext();
                C02M.A00(-1530521697);
                return zMoveToNext;
            } finally {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            C02M.A00(-193563035);
            throw th;
        }
    }
}
