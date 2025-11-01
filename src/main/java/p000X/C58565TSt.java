package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.TSt */
/* loaded from: classes11.dex */
public final class C58565TSt {
    public long A00;
    public Context A01;
    public Handler A02;
    public C0NH A03;
    public C1CI A04;
    public InterfaceC17960lN A05;
    public C58891TeW A06;
    public TsH A07;
    public C58829TdN A08;
    public TsG A09;
    public C95214d3 A0A;
    public C58361TBn A0B;
    public QuickPerformanceLogger A0C;
    public String A0D;
    public String A0E;
    public Queue A0F;
    public ExecutorService A0G;
    public AtomicInteger A0H;
    public ReentrantLock A0I;
    public boolean A0J;
    public volatile SAj A0K;
    public volatile boolean A0L;
    public volatile boolean A0M;
    public volatile boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:100:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SAj A00(C58565TSt c58565TSt, InterfaceC60210UDp interfaceC60210UDp) throws ClassNotFoundException {
        ImmutableList immutableListM410of;
        Class<?> cls;
        Object obj;
        ArrayList<TDh> arrayList;
        C0NH c0nh = c58565TSt.A03;
        SAj sAj = c58565TSt.A0K;
        QuickPerformanceLogger quickPerformanceLogger = c58565TSt.A0C;
        SAj sAj2 = new SAj();
        sAj2.A03 = c0nh;
        if (!interfaceC60210UDp.moveToFirst() || (arrayList = interfaceC60210UDp.Asw().A02) == null || arrayList.isEmpty()) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            for (TDh tDh : arrayList) {
                String str = tDh.A05;
                SAk sAk = new SAk(tDh.A04, 1, tDh.A07);
                sAk.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str2 = tDh.A03;
                SAk sAk2 = new SAk(tDh.A02, 2, tDh.A06);
                sAk2.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                long j = tDh.A01;
                SgC sgC = new SgC();
                sgC.A01 = sAk;
                sgC.A02 = sAk2;
                sgC.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) sgC);
            }
            immutableListM410of = builder.build();
        }
        sAj2.A04 = immutableListM410of;
        sAj2.A01 = immutableListM410of.isEmpty() ? 0L : ((SgC) C18N.A0p(immutableListM410of)).A00;
        sAj2.A00 = interfaceC60210UDp.Asw().A00;
        int count = interfaceC60210UDp.getCount();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AnonymousClass033 anonymousClass033 = new AnonymousClass033(count);
        if (interfaceC60210UDp.moveToFirst()) {
            int i = 0;
            do {
                if (sAj != null) {
                    C56346S2b c56346S2b = (C56346S2b) interfaceC60210UDp;
                    Cursor cursor = c56346S2b.A0A;
                    SgD sgD = (SgD) sAj.A02.A06(cursor.getLong(c56346S2b.A08));
                    if (sgD == null || sgD.A01 != cursor.getLong(c56346S2b.A09) || (obj = sgD.A02) == null) {
                        quickPerformanceLogger.markerStart(8716327);
                        quickPerformanceLogger.markerTag(8716327, interfaceC60210UDp.Asw().A01);
                        c56346S2b = (C56346S2b) interfaceC60210UDp;
                        cursor = c56346S2b.A0A;
                        int i2 = cursor.getInt(c56346S2b.A05);
                        if (i2 != 1) {
                            throw C18O.A0V("Unknown model file type: ", i2);
                        }
                        C57158ShC c57158ShC = c56346S2b.A0B;
                        String string = cursor.getString(c56346S2b.A04);
                        String string2 = cursor.getString(c56346S2b.A06);
                        if (string2.equals(c56346S2b.A02)) {
                            cls = c56346S2b.A01;
                        } else {
                            try {
                                cls = Class.forName(string2);
                                c56346S2b.A01 = cls;
                                c56346S2b.A02 = string2;
                            } catch (ClassNotFoundException e) {
                                throw new IllegalStateException("Can't resolve Model class name", e);
                            }
                        }
                        try {
                            obj = (InterfaceC39441nf) c57158ShC.A01.deserializeTree(new File(c57158ShC.A02, string).getCanonicalPath(), cls.asSubclass(TreeJNI.class), cursor.getInt(c56346S2b.A07));
                        } catch (ClassCastException e2) {
                            throw new RuntimeException(AbstractC10760Rg.A0Z("ClassCastException in deserializing fragment model using ", cls.getSimpleName()), e2);
                        } catch (Exception e3) {
                            AbstractC19000nL.A04("ModelFileUtil", "Failed to deserialize tree from file", e3);
                            obj = null;
                        }
                        quickPerformanceLogger.markerTag(8716327, ((obj instanceof Tree) && ((Tree) obj).isValidGraphServicesJNIModelWithLogging()) ? "TREE_MODEL" : "FLATBUFFER_MODEL");
                        quickPerformanceLogger.markerEnd(8716327, (short) 2);
                    }
                    if (obj instanceof Tree) {
                        ((Tree) obj).isValidGraphServicesJNIModelWithLogging();
                    }
                    if (obj == null) {
                        sAj2.A03.DBI("MemoryConnectionDataSnapshot", StringFormatUtil.formatStrLocaleSafe("getModel returned null for cacheScope: %s, rowId: %d", interfaceC60210UDp.Asw().A01, Long.valueOf(cursor.getLong(c56346S2b.A08))));
                    } else {
                        arrayListA0t.add(obj);
                        long j2 = cursor.getLong(c56346S2b.A08);
                        long j3 = cursor.getLong(c56346S2b.A09);
                        SgD sgD2 = new SgD();
                        sgD2.A02 = obj;
                        sgD2.A00 = i;
                        sgD2.A01 = j3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass033.A0D(j2, sgD2);
                        i++;
                    }
                    if (!interfaceC60210UDp.moveToNext()) {
                        break;
                    }
                }
            } while (i < count);
        }
        sAj2.A05 = ImmutableList.copyOf((Collection) arrayListA0t);
        sAj2.A02 = anonymousClass033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC60210UDp.close();
        return sAj2;
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException
        */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0258: MOVE (r0 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:229:0x024d */
    public static void A01(com.facebook.auth.usersession.FbUserSession r20, p000X.TN2 r21, p000X.C58565TSt r22, p000X.InterfaceC60210UDp r23, java.lang.Integer r24, java.lang.Integer r25, int r26) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C58565TSt.A01(com.facebook.auth.usersession.FbUserSession, X.TN2, X.TSt, X.UDp, java.lang.Integer, java.lang.Integer, int):void");
    }

    public static void A02(FbUserSession fbUserSession, C58565TSt c58565TSt, SAj sAj) throws CloneNotSupportedException {
        if (sAj != null) {
            AnonymousClass033 anonymousClass033Clone = sAj.A02.clone();
            for (int i = 0; i < anonymousClass033Clone.A01(); i++) {
                Object objA05 = anonymousClass033Clone.A05(i);
                Preconditions.checkNotNull(objA05);
                Object obj = ((SgD) objA05).A02;
                if ((obj instanceof Tree) && ((Tree) obj).isValidGraphServicesJNIModelWithLogging()) {
                    long jA03 = anonymousClass033Clone.A03(i);
                    c58565TSt.A0A.A0D(fbUserSession, new C59392TnZ(c58565TSt, jA03), obj, String.valueOf(jA03), c58565TSt.A0G, false);
                }
            }
        }
    }

    public static void A03(C58565TSt c58565TSt, SAj sAj) {
        ReentrantLock reentrantLock = c58565TSt.A0I;
        reentrantLock.lock();
        try {
            c58565TSt.A0K = sAj;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0542 A[Catch: all -> 0x057e, TRY_ENTER, TryCatch #17 {all -> 0x057e, blocks: (B:305:0x00fe, B:307:0x0102, B:309:0x0106, B:312:0x0111, B:313:0x0116, B:467:0x0574, B:468:0x0579, B:449:0x0542, B:451:0x0546, B:452:0x054a, B:454:0x054e, B:455:0x055c), top: B:500:0x00fe }] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.TDh, android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(FbUserSession fbUserSession, TN2 tn2, TLC tlc, Integer num, int i, long j, boolean z) {
        boolean z2;
        Object objValueOf;
        int iValueOf;
        String str;
        boolean z3;
        boolean z4;
        ?? tDh;
        TDh tDh2;
        short s;
        String strA01;
        C56346S2b c56346S2bA03;
        this.A04.A00();
        this.A0H.getAndIncrement();
        if (!z) {
            z2 = this.A0N;
        }
        int i2 = tn2.A00;
        if (i2 != 0) {
            String str2 = ((SAk) tn2).A00;
            Preconditions.checkState(C18O.A1U(str2.length(), 24));
            objValueOf = str2.substring(0, 16);
            String strSubstring = str2.substring(16, 24);
            iValueOf = Integer.valueOf(i2 != 1 ? Integer.parseInt(strSubstring, 16) - 1 : Integer.parseInt(strSubstring, 16) + 1);
            str = "%s%08x";
        } else {
            synchronized (C58495TJo.class) {
                long j2 = C58495TJo.A00;
                if (j <= j2) {
                    j = j2 + 1;
                }
                C58495TJo.A00 = j;
            }
            objValueOf = Long.valueOf(j);
            iValueOf = 1073741823;
            str = "%016x%08x";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, objValueOf, iValueOf);
        C24750yX.A0C(strLocaleSafe);
        C24750yX.A0G(num, 1);
        ImmutableList immutableList = tlc.A00;
        if (immutableList.isEmpty() && TextUtils.isEmpty(tlc.A02) && TextUtils.isEmpty(tlc.A01)) {
            tDh2 = null;
        } else {
            if (i2 == 0) {
                z4 = tlc.A03;
                z3 = true;
            } else if (C0RG.A00 == num) {
                z4 = tlc.A03;
                z3 = false;
            } else {
                if (C0RG.A01 != num) {
                    throw AbstractC10760Rg.A04("Unsupported Order:", 1 - num.intValue() != 0 ? "FIRST" : "LAST");
                }
                z3 = tlc.A04;
                z4 = false;
            }
            tDh = new TDh(strLocaleSafe, strLocaleSafe, tlc.A02, tlc.A01, immutableList.size(), 0L, z3, z4);
            tDh2 = tDh;
        }
        if (!immutableList.isEmpty()) {
            E e = immutableList.get(0);
            if (!(e instanceof Tree) || !((Tree) e).isValidGraphServicesJNIModelWithLogging()) {
                throw AnonymousClass001.A0P("Must use GraphServices query with ConnectionController");
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ReentrantLock reentrantLock = this.A0I;
        reentrantLock.lock();
        try {
            TsG tsG = this.A09;
            if (tsG != null && tsG.A02 != null) {
                long j3 = this.A00;
                if (j3 < 0) {
                    j3 = 432000;
                }
                long j4 = j3 * 1000;
                C58829TdN c58829TdN = this.A08;
                synchronized (c58829TdN) {
                    try {
                        if (this.A09 == null) {
                            this.A03.DBT("ConnectionController", AnonymousClass001.A0P("storePage called on closed session"));
                        } else {
                            while (true) {
                                Queue queue = this.A0F;
                                if (queue.isEmpty()) {
                                    break;
                                }
                                Object objRemove = queue.remove();
                                Preconditions.checkNotNull(objRemove);
                                ((Runnable) objRemove).run();
                            }
                            TsG tsG2 = this.A09;
                            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
                            C58829TdN.A0D(fbUserSessionA08, c58829TdN);
                            Preconditions.checkNotNull(tsG2);
                            String str3 = tsG2.A02;
                            Preconditions.checkState(!TextUtils.isEmpty(str3));
                            long[] jArr = null;
                            c58829TdN.A03.incrementAndGet();
                            C0M4 c0m4 = c58829TdN.A02;
                            C18N.A0V(c0m4).markerStart(8716297);
                            C18N.A0V(c0m4).markerTag(8716297, "GraphCursorDatabase");
                            C18N.A0V(c0m4).markerTag(8716297, str3);
                            SQLiteDatabase sQLiteDatabaseA0Q = AbstractC56224RyX.A0Q(fbUserSessionA08);
                            AbstractC058503g.A01(sQLiteDatabaseA0Q, -1188931140);
                            try {
                                try {
                                    try {
                                        try {
                                            if (z2) {
                                                TET tet = new TET();
                                                Cursor cursorA02 = C58829TdN.A02(sQLiteDatabaseA0Q, "SELECT _id FROM edges WHERE session_id = ?", new String[]{String.valueOf(str3)});
                                                if (cursorA02 != null) {
                                                    if (cursorA02.moveToFirst()) {
                                                        int columnIndexOrThrow = cursorA02.getColumnIndexOrThrow("_id");
                                                        do {
                                                            tet.A00.A0D(cursorA02.getLong(columnIndexOrThrow), tet);
                                                        } while (cursorA02.moveToNext());
                                                    }
                                                    try {
                                                        cursorA02.close();
                                                    } catch (Exception unused) {
                                                    }
                                                }
                                                C58829TdN.A08(sQLiteDatabaseA0Q, fbUserSessionA08, c58829TdN, str3);
                                                jArrA00 = tet.A00.A01() != 0 ? tet.A00() : null;
                                                C58829TdN.A0B(sQLiteDatabaseA0Q, "DELETE FROM chunks WHERE session_id NOT IN (SELECT DISTINCT session_id FROM edges)");
                                                C58829TdN.A04(sQLiteDatabaseA0Q);
                                            } else {
                                                immutableList.isEmpty();
                                                RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                                                if (!regularImmutableSet.isEmpty()) {
                                                    TET tet2 = new TET();
                                                    if (!regularImmutableSet.isEmpty()) {
                                                        C6GI c6gi = new C6GI(FalcoACSProvider.TAG, regularImmutableSet);
                                                        ArrayList arrayListA0u = AnonymousClass001.A0u(regularImmutableSet.size() + 1);
                                                        arrayListA0u.add(str3);
                                                        Collections.addAll(arrayListA0u, c6gi.A02());
                                                        Cursor cursorA022 = C58829TdN.A02(sQLiteDatabaseA0Q, AbstractC10760Rg.A0k("SELECT _id FROM edges WHERE session_id = ? AND _id IN (SELECT node_id FROM tags WHERE ", c6gi.A01(), ")"), (String[]) arrayListA0u.toArray(new String[arrayListA0u.size()]));
                                                        if (cursorA022 != null) {
                                                            if (cursorA022.moveToFirst()) {
                                                                int columnIndexOrThrow2 = cursorA022.getColumnIndexOrThrow("_id");
                                                                do {
                                                                    long j5 = cursorA022.getLong(columnIndexOrThrow2);
                                                                    tet2.A00.A0D(j5, tet2);
                                                                    C58829TdN.A07(sQLiteDatabaseA0Q, j5);
                                                                } while (cursorA022.moveToNext());
                                                            }
                                                            try {
                                                                cursorA022.close();
                                                            } catch (Exception unused2) {
                                                            }
                                                        }
                                                    }
                                                    if (tet2.A00.A01() != 0) {
                                                        jArrA00 = tet2.A00();
                                                    }
                                                }
                                            }
                                            C57158ShC c57158ShC = ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A00;
                                            C0M4 c0m42 = c58829TdN.A01;
                                            InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) c0m42.get();
                                            if (!immutableList.isEmpty()) {
                                                int size = immutableList.size();
                                                long[] jArr2 = new long[size];
                                                long jNow = interfaceC17960lN.now();
                                                immutableList.isEmpty();
                                                ViewerContext viewerContextA02 = C1CL.A02(fbUserSessionA08);
                                                if (viewerContextA02 == ViewerContext.A01) {
                                                    throw new C56855SYx();
                                                }
                                                int i3 = 0;
                                                while (i3 < immutableList.size()) {
                                                    E e2 = immutableList.get(i3);
                                                    if (!(e2 instanceof TreeJNI)) {
                                                        throw C18O.A0W("Received non-tree edge in tree delegate: ", AnonymousClass001.A0X(e2));
                                                    }
                                                    TreeJNI treeJNI = (TreeJNI) e2;
                                                    Preconditions.checkNotNull(treeJNI);
                                                    File file = c57158ShC.A02;
                                                    C24750yX.A0G(file, 0);
                                                    if (!file.exists() && !file.mkdirs()) {
                                                        throw AnonymousClass001.A0P("Check failed.");
                                                    }
                                                    File file2 = new File(file, C18P.A0i());
                                                    try {
                                                        if (!file2.createNewFile()) {
                                                            throw AnonymousClass001.A0P("Check failed.");
                                                        }
                                                        c57158ShC.A01.serializeTree(treeJNI, file2.getCanonicalPath());
                                                        String name = file2.getName();
                                                        String strA0Y = AnonymousClass001.A0Y(e2);
                                                        int typeTag = treeJNI.getTypeTag();
                                                        Preconditions.checkState(C18O.A1U(strLocaleSafe.length(), 24));
                                                        Preconditions.checkArgument(i3 >= 0);
                                                        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%s%08x", strLocaleSafe.substring(0, 24), Integer.valueOf(Integer.MAX_VALUE - i3));
                                                        boolean z5 = false;
                                                        ContentValues contentValues = new ContentValues();
                                                        contentValues.put("file", name);
                                                        C18N.A1B(contentValues, "file_type", 1);
                                                        contentValues.put("offset", (Integer) 0);
                                                        Preconditions.checkArgument(AnonymousClass001.A1S(strA0Y));
                                                        contentValues.put("model_class_name", strA0Y);
                                                        C18N.A1B(contentValues, "model_type_tag", typeTag);
                                                        long jA01 = C58829TdN.A01(contentValues, sQLiteDatabaseA0Q, "models");
                                                        ContentValues contentValues2 = new ContentValues();
                                                        Preconditions.checkNotNull(str3);
                                                        contentValues2.put("session_id", str3);
                                                        contentValues2.put("user_id", viewerContextA02.mUserId);
                                                        Long lValueOf = Long.valueOf(jA01);
                                                        contentValues2.put("confirmed_model", lValueOf);
                                                        contentValues2.put("optimistic_model", lValueOf);
                                                        contentValues2.put("model_type", new byte[0]);
                                                        contentValues2.put("flags", (Integer) 0);
                                                        AbstractC93744aC.A15(contentValues2, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, jNow);
                                                        if (strLocaleSafe2.length() == 32) {
                                                            z5 = true;
                                                        }
                                                        Preconditions.checkArgument(z5);
                                                        contentValues2.put("sort_key", strLocaleSafe2);
                                                        jArr2[i3] = C58829TdN.A01(contentValues2, sQLiteDatabaseA0Q, "edges");
                                                        i3++;
                                                    } catch (IOException e3) {
                                                        Throwables.propagate(e3);
                                                        throw C0RU.createAndThrow();
                                                    }
                                                }
                                                if (size > 0) {
                                                    jArr = jArr2;
                                                }
                                            }
                                            s = 3;
                                            if (tDh2 != null) {
                                                try {
                                                    String str4 = tDh2.A05;
                                                    Preconditions.checkState(Objects.equal(str4, tDh2.A03));
                                                    String str5 = tDh2.A04;
                                                    String str6 = tDh2.A02;
                                                    boolean z6 = tDh2.A07;
                                                    boolean z7 = tDh2.A06;
                                                    int i4 = tDh2.A00;
                                                    long jNow2 = ((InterfaceC17960lN) c0m42.get()).now();
                                                    ContentValues contentValues3 = new ContentValues();
                                                    Preconditions.checkNotNull(str3);
                                                    contentValues3.put("session_id", str3);
                                                    Preconditions.checkArgument(AnonymousClass001.A1P(str4.length(), 24));
                                                    contentValues3.put("sort_key", str4);
                                                    contentValues3.put("start_cursor", str5);
                                                    contentValues3.put("end_cursor", str6);
                                                    contentValues3.put("has_previous_page", Boolean.valueOf(z6));
                                                    contentValues3.put("has_next_page", Boolean.valueOf(z7));
                                                    Preconditions.checkArgument(C18O.A1S(i4));
                                                    C18N.A1B(contentValues3, "row_count", i4);
                                                    AbstractC93744aC.A15(contentValues3, "timestamp", jNow2);
                                                    Preconditions.checkArgument(j4 >= 0);
                                                    AbstractC93744aC.A15(contentValues3, "expiration_time", jNow2 + Math.min(j4, 432000000L));
                                                    C58829TdN.A01(contentValues3, sQLiteDatabaseA0Q, "chunks");
                                                } catch (C56855SYx e4) {
                                                    e = e4;
                                                    C18960nH.A0Q("GraphCursorDatabase", e, "Failure in CURSOR_DB_PUT_MULTI");
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, s);
                                                    AbstractC058503g.A03(sQLiteDatabaseA0Q, -1876742978);
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                                    c56346S2bA03 = null;
                                                    if (c56346S2bA03 != null) {
                                                    }
                                                    throw new STW();
                                                } catch (SQLException e5) {
                                                    e = e5;
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, s);
                                                    if (e instanceof SQLiteFullException) {
                                                        C18960nH.A0Q("GraphCursorDatabase", e, "Disk Full in CURSOR_DB_PUT_MULTI");
                                                        c58829TdN.trimToNothing();
                                                    } else {
                                                        C18960nH.A0S("GraphCursorDatabase", e, "SQL Failure in CURSOR_DB_PUT_MULTI");
                                                    }
                                                    AbstractC058503g.A03(sQLiteDatabaseA0Q, 1850858590);
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                                    c56346S2bA03 = null;
                                                    if (c56346S2bA03 != null) {
                                                    }
                                                    throw new STW();
                                                } catch (IOException e6) {
                                                    e = e6;
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, s);
                                                    int iA00 = AbstractC16920jL.A00(e);
                                                    if (iA00 == -1 || (strA01 = AbstractC16920jL.A01(iA00)) == null || !strA01.equals("ENOSPC")) {
                                                        C18960nH.A0S("GraphCursorDatabase", e, "IO Failure in CURSOR_DB_PUT_MULTI");
                                                    } else {
                                                        C18960nH.A0Q("GraphCursorDatabase", e, "Disk Full in CURSOR_DB_PUT_MULTI");
                                                        c58829TdN.trimToNothing();
                                                    }
                                                    AbstractC058503g.A03(sQLiteDatabaseA0Q, -1518208386);
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                                    c56346S2bA03 = null;
                                                    if (c56346S2bA03 != null) {
                                                    }
                                                    throw new STW();
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    C18960nH.A0S("GraphCursorDatabase", e, "Failure in CURSOR_DB_PUT_MULTI");
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, s);
                                                    AbstractC058503g.A03(sQLiteDatabaseA0Q, 1827526129);
                                                    AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                                    c56346S2bA03 = null;
                                                    if (c56346S2bA03 != null) {
                                                    }
                                                    throw new STW();
                                                }
                                            }
                                            ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A01(str3);
                                            sQLiteDatabaseA0Q.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabaseA0Q, 972925160);
                                            AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                            c56346S2bA03 = C58829TdN.A03(c58829TdN, tsG2);
                                            if (c56346S2bA03 != null) {
                                                c56346S2bA03.Asw().A04 = jArrA00;
                                                c56346S2bA03.Asw().A05 = jArr;
                                            }
                                        } catch (C56855SYx e8) {
                                            e = e8;
                                            s = 3;
                                        } catch (SQLException e9) {
                                            e = e9;
                                            s = 3;
                                        } catch (IOException e10) {
                                            e = e10;
                                            s = 3;
                                        } catch (Exception e11) {
                                            e = e11;
                                            s = 3;
                                        }
                                        if (c56346S2bA03 != null) {
                                            if (this.A0N) {
                                                this.A0N = false;
                                            }
                                            if (this.A0M) {
                                                A01(fbUserSession, tn2, this, c56346S2bA03, C0RG.A01, num, i);
                                            } else {
                                                c56346S2bA03.close();
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        tDh.close();
                                        throw th2;
                                    } catch (Exception unused3) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                AbstractC058503g.A03(sQLiteDatabaseA0Q, -1955786370);
                                AbstractC56224RyX.A0u(c0m4, 8716297, (short) 2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                throw new STW();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
