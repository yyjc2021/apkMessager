package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1P2 */
/* loaded from: classes2.dex */
public final class C1P2 {
    public final InterfaceC17960lN A00;
    public final BlueServiceOperationFactory A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final ExecutorService A06;
    public final C1P3 A07;
    public final AtomicBoolean A0A = new AtomicBoolean(false);
    public final Set A04 = C272118f.A02(75);
    public final Set A05 = AbstractC272018e.A0A(64);
    public final List A08 = new ArrayList();
    public final Set A09 = new HashSet();

    public C1P2() {
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        C1P3 c1p3 = (C1P3) C272118f.A01(16595);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C271818c c271818c = new C271818c(49617);
        C271818c c271818c2 = new C271818c(131290);
        this.A01 = blueServiceOperationFactory;
        this.A07 = c1p3;
        this.A06 = executorService;
        this.A00 = interfaceC17960lN;
        this.A03 = c271818c;
        this.A02 = c271818c2;
    }

    private synchronized void A00() {
        Iterator it = this.A08.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onRequestRemoval");
        }
    }

    private void A01(AbstractC1081355v abstractC1081355v, String str) {
        C1P3 c1p3 = this.A07;
        String str2 = abstractC1081355v.A05;
        C1P3.A02(c1p3, str2);
        this.A09.remove(str2);
        if (Platform.stringIsNullOrEmpty(str)) {
            return;
        }
        ((C1081555x) this.A03.get()).A01(abstractC1081355v, null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x016f A[Catch: Exception -> 0x037d, all -> 0x03a0, TRY_ENTER, TryCatch #1 {Exception -> 0x037d, blocks: (B:149:0x00fc, B:151:0x0102, B:153:0x012c, B:155:0x0134, B:158:0x0160, B:214:0x0367, B:210:0x035b, B:211:0x0360, B:164:0x016f, B:166:0x0175, B:169:0x0184, B:171:0x01a7, B:173:0x01cf, B:175:0x01d9, B:178:0x01e7, B:196:0x02da, B:198:0x02f6, B:202:0x032d, B:200:0x031c, B:208:0x034d, B:209:0x0357, B:179:0x01fe, B:180:0x0210, B:182:0x0228, B:183:0x022c, B:185:0x0240, B:189:0x026b, B:194:0x0299, B:195:0x02a3, B:204:0x0335, B:206:0x0341), top: B:256:0x00fc, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0184 A[Catch: Exception -> 0x037d, all -> 0x03a0, TRY_LEAVE, TryCatch #1 {Exception -> 0x037d, blocks: (B:149:0x00fc, B:151:0x0102, B:153:0x012c, B:155:0x0134, B:158:0x0160, B:214:0x0367, B:210:0x035b, B:211:0x0360, B:164:0x016f, B:166:0x0175, B:169:0x0184, B:171:0x01a7, B:173:0x01cf, B:175:0x01d9, B:178:0x01e7, B:196:0x02da, B:198:0x02f6, B:202:0x032d, B:200:0x031c, B:208:0x034d, B:209:0x0357, B:179:0x01fe, B:180:0x0210, B:182:0x0228, B:183:0x022c, B:185:0x0240, B:189:0x026b, B:194:0x0299, B:195:0x02a3, B:204:0x0335, B:206:0x0341), top: B:256:0x00fc, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v11, types: [X.2wv] */
    /* JADX WARN: Type inference failed for: r9v14, types: [X.2wv, X.34l] */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.2wv, X.55u] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A02() throws IllegalArgumentException {
        ImmutableList immutableListM410of;
        String str;
        C0NH c0nhA0I;
        String str2;
        String str3;
        InterfaceC39441nf interfaceC39441nf;
        InterfaceC39441nf interfaceC39441nf2;
        ?? c1081255u;
        AbstractC1081355v abstractC1081355v;
        long jNow = this.A00.now();
        C1P3 c1p3 = this.A07;
        C18O.A12(c1p3.A00);
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("pending_request");
        SQLiteDatabase sQLiteDatabaseA00 = C1P3.A00(C1BN.A08(AbstractC272018e.A05(65552)), c1p3);
        try {
            String[] strArr = C1081755z.A01;
            String strA00 = AbstractC93724aA.A00(36);
            Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabaseA00, strArr, null, null, null, null, strA00);
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(TraceFieldType.RequestID);
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("operation_type");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mutation_query_class");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("serialized_param_data");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("serialized_mutation_param");
            int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("serialized_optimistic_model");
            int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow("optimistic_tree_class");
            int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow("optimistic_type_tag");
            int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow("local_fields_tree_class");
            int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow("local_fields_type_tag");
            int columnIndexOrThrow11 = cursorQuery.getColumnIndexOrThrow("serialized_local_fields_model");
            int columnIndexOrThrow12 = cursorQuery.getColumnIndexOrThrow("response_tree_model_class");
            int columnIndexOrThrow13 = cursorQuery.getColumnIndexOrThrow("response_type_tag");
            int columnIndexOrThrow14 = cursorQuery.getColumnIndexOrThrow("response_tree_shape_hash");
            int columnIndexOrThrow15 = cursorQuery.getColumnIndexOrThrow("is_mapping_type");
            int columnIndexOrThrow16 = cursorQuery.getColumnIndexOrThrow("is_rooted_on_operation");
            int columnIndexOrThrow17 = cursorQuery.getColumnIndexOrThrow("capabilities");
            int columnIndexOrThrow18 = cursorQuery.getColumnIndexOrThrow("query_name");
            int columnIndexOrThrow19 = cursorQuery.getColumnIndexOrThrow("root_call_variable");
            int columnIndexOrThrow20 = cursorQuery.getColumnIndexOrThrow("call_name");
            int columnIndexOrThrow21 = cursorQuery.getColumnIndexOrThrow("query_name_hash");
            int columnIndexOrThrow22 = cursorQuery.getColumnIndexOrThrow("build_config_name");
            int columnIndexOrThrow23 = cursorQuery.getColumnIndexOrThrow(strA00);
            int columnIndexOrThrow24 = cursorQuery.getColumnIndexOrThrow("expire_duration_ms");
            int columnIndexOrThrow25 = cursorQuery.getColumnIndexOrThrow(AbstractC93724aA.A00(969));
            int columnIndexOrThrow26 = cursorQuery.getColumnIndexOrThrow("max_attempts");
            int columnIndexOrThrow27 = cursorQuery.getColumnIndexOrThrow("android_build_fingerprint");
            int columnIndexOrThrow28 = cursorQuery.getColumnIndexOrThrow(AbstractC93724aA.A00(958));
            int columnIndexOrThrow29 = cursorQuery.getColumnIndexOrThrow("conflict_key");
            int columnIndexOrThrow30 = cursorQuery.getColumnIndexOrThrow("attach_request");
            ImmutableList.Builder builder = ImmutableList.builder();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        String string = cursorQuery.getString(columnIndexOrThrow27);
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        String string3 = cursorQuery.getString(columnIndexOrThrow2);
                        String string4 = cursorQuery.getString(columnIndexOrThrow3);
                        String string5 = cursorQuery.getString(columnIndexOrThrow28);
                        String string6 = cursorQuery.getString(columnIndexOrThrow29);
                        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(string3);
                        if (!zStringIsNullOrEmpty) {
                            String str4 = Build.FINGERPRINT;
                            if (!str4.equals(string)) {
                                C2R7 c2r7 = new C2R7("offline_mode_operation_dropped_new_build_detected");
                                c2r7.A0E("pigeon_reserved_keyword_module", "offline");
                                c2r7.A0E(TraceFieldType.RequestID, string2);
                                c2r7.A0E("operation_type", string3);
                                c2r7.A0E("old_android_build_fingerprint", string);
                                c2r7.A0E("android_build_fingerprint", str4);
                                C35291fi c35291fi = (C35291fi) c1p3.A05.get();
                                if (C66262zG.A00 == null) {
                                    synchronized (C66262zG.class) {
                                        if (C66262zG.A00 == null) {
                                            C66262zG.A00 = new C66262zG(c35291fi);
                                        }
                                    }
                                }
                                C66262zG.A00.A03(c2r7);
                            } else if (!TextUtils.isEmpty(string4)) {
                                c1p3.A01.get();
                                if (BuildConfig.VERSION_NAME.equals(string5)) {
                                    long j = cursorQuery.getLong(columnIndexOrThrow24);
                                    long j2 = cursorQuery.getLong(columnIndexOrThrow23);
                                    int i = cursorQuery.getInt(columnIndexOrThrow25);
                                    int i2 = cursorQuery.getInt(columnIndexOrThrow26);
                                    boolean zA1P = AnonymousClass001.A1P(cursorQuery.getInt(columnIndexOrThrow30), 1);
                                    int i3 = cursorQuery.getInt(columnIndexOrThrow13);
                                    long j3 = cursorQuery.getLong(columnIndexOrThrow14);
                                    int i4 = cursorQuery.getInt(columnIndexOrThrow17);
                                    long j4 = cursorQuery.getLong(columnIndexOrThrow21);
                                    String string7 = cursorQuery.getString(columnIndexOrThrow22);
                                    boolean zA1P2 = AnonymousClass001.A1P(cursorQuery.getInt(columnIndexOrThrow15), 1);
                                    boolean zA1P3 = AnonymousClass001.A1P(cursorQuery.getInt(columnIndexOrThrow16), 1);
                                    FbUserSession fbUserSessionA01 = AbstractC35491g3.A01((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                    if (zStringIsNullOrEmpty || zA1P) {
                                        byte[] blob = cursorQuery.getBlob(columnIndexOrThrow5);
                                        byte[] blob2 = cursorQuery.getBlob(columnIndexOrThrow6);
                                        byte[] blob3 = cursorQuery.getBlob(columnIndexOrThrow11);
                                        try {
                                            GraphQlQueryParamSet graphQlQueryParamSet = (GraphQlQueryParamSet) ((C47P) c1p3.A04.get()).A0R(GraphQlQueryParamSet.class, blob);
                                            String string8 = cursorQuery.getString(columnIndexOrThrow12);
                                            Class<?> cls = string8 != null ? Class.forName(string8) : null;
                                            String string9 = cursorQuery.getString(columnIndexOrThrow18);
                                            String string10 = cursorQuery.getString(columnIndexOrThrow19);
                                            String string11 = cursorQuery.getString(columnIndexOrThrow20);
                                            if (blob2 != null) {
                                                String string12 = cursorQuery.getString(columnIndexOrThrow7);
                                                Preconditions.checkNotNull(string12);
                                                interfaceC39441nf = (InterfaceC39441nf) C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(blob2), Class.forName(string12), cursorQuery.getInt(columnIndexOrThrow8));
                                            } else {
                                                interfaceC39441nf = null;
                                            }
                                            if (blob3 != null) {
                                                String string13 = cursorQuery.getString(columnIndexOrThrow9);
                                                Preconditions.checkNotNull(string13);
                                                interfaceC39441nf2 = (InterfaceC39441nf) C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).deserializeTreeFromByteBuffer(ByteBuffer.wrap(blob3), Class.forName(string13), cursorQuery.getInt(columnIndexOrThrow10));
                                            } else {
                                                interfaceC39441nf2 = null;
                                            }
                                            Class clsAsSubclass = string4 != null ? Class.forName(string4).asSubclass(C84803wu.class) : null;
                                            c1081255u = new C1081255u();
                                            c1081255u.A08 = clsAsSubclass;
                                            c1081255u.A07 = graphQlQueryParamSet;
                                            c1081255u.A06 = interfaceC39441nf;
                                            c1081255u.A05 = interfaceC39441nf2;
                                            c1081255u.A09 = cls;
                                            c1081255u.A0F = zA1P2;
                                            c1081255u.A0G = zA1P3;
                                            c1081255u.A0C = string9;
                                            c1081255u.A0D = string10;
                                            c1081255u.A0B = string11;
                                            c1081255u.A01 = i3;
                                            c1081255u.A03 = j3;
                                            c1081255u.A00 = i4;
                                            c1081255u.A02 = j4;
                                            c1081255u.A0A = string7;
                                            c1081255u.A05 = string2;
                                            c1081255u.A04 = string6;
                                            c1081255u.A02 = j2;
                                            c1081255u.A03 = j;
                                            c1081255u.A00 = i;
                                            c1081255u.A01 = i2;
                                            AbstractC1081355v abstractC1081355vA00 = c1081255u.A00();
                                            if (zA1P) {
                                                abstractC1081355v = abstractC1081355vA00;
                                                builder.add((Object) abstractC1081355v);
                                            } else {
                                                try {
                                                    C675334m c675334m = new C675334m(C1P3.A01(cursorQuery.getBlob(columnIndexOrThrow4)), fbUserSessionA01, string2, string6, string3, i, i2, j, j2);
                                                    c675334m.A01 = (C1081455w) abstractC1081355vA00;
                                                    abstractC1081355v = c675334m;
                                                } catch (Exception e) {
                                                    C18N.A0I(c1p3.A03).softReport("OfflineModeDbHandler", "Error while trying to deserialize a PendingRequest", e);
                                                    arrayListA0t.add(string2);
                                                }
                                                builder.add((Object) abstractC1081355v);
                                            }
                                        } catch (AbstractC79203mA e2) {
                                            e = e2;
                                            c0nhA0I = C18N.A0I(c1p3.A03);
                                            str2 = "OfflineModeDbHandler";
                                            str3 = "Error while trying to deserialize a PendingRequest - invalid param json";
                                            c0nhA0I.softReport(str2, str3, e);
                                            arrayListA0t.add(string2);
                                        } catch (ClassNotFoundException e3) {
                                            e = e3;
                                            c0nhA0I = C18N.A0I(c1p3.A03);
                                            str2 = "OfflineModeDbHandler";
                                            str3 = "Error while trying to deserialize a PendingRequest - invalid query class name";
                                            c0nhA0I.softReport(str2, str3, e);
                                            arrayListA0t.add(string2);
                                        }
                                    } else {
                                        try {
                                            Bundle bundleA01 = C1P3.A01(cursorQuery.getBlob(columnIndexOrThrow4));
                                            c1081255u = new C675234l();
                                            c1081255u.A01 = fbUserSessionA01;
                                            c1081255u.A02 = string3;
                                            c1081255u.A00 = bundleA01;
                                            c1081255u.A05 = string2;
                                            c1081255u.A04 = string6;
                                            c1081255u.A02 = j2;
                                            c1081255u.A03 = j;
                                            c1081255u.A00 = i;
                                            c1081255u.A01 = i2;
                                            AbstractC1081355v abstractC1081355vA002 = c1081255u.A00();
                                            if (zA1P) {
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            c0nhA0I = C18N.A0I(c1p3.A03);
                                            str2 = "OfflineModeDbHandler";
                                            str3 = "Error while trying to deserialize a PendingRequest";
                                            c0nhA0I.softReport(str2, str3, e);
                                            arrayListA0t.add(string2);
                                        }
                                    }
                                }
                            }
                            arrayListA0t.add(string2);
                        }
                    } catch (Exception e5) {
                        C18N.A0I(c1p3.A03).softReport("OfflineModeDbHandler", "Could not construct pending request.", e5);
                        cursorQuery.close();
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            C1P3.A02(c1p3, AnonymousClass001.A0h(it));
                        }
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        C1P3.A02(c1p3, AnonymousClass001.A0h(it2));
                    }
                    throw th;
                }
            }
            cursorQuery.close();
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                C1P3.A02(c1p3, AnonymousClass001.A0h(it3));
            }
            immutableListM410of = builder.build();
        } catch (IllegalStateException e6) {
            if (sQLiteDatabaseA00.isOpen()) {
                throw e6;
            }
            immutableListM410of = ImmutableList.m410of();
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG it4 = immutableListM410of.iterator();
        int i5 = 0;
        while (it4.hasNext()) {
            AbstractC1081355v abstractC1081355v2 = (AbstractC1081355v) it4.next();
            long j5 = abstractC1081355v2.A03;
            if (j5 <= 0 || jNow < abstractC1081355v2.A02 + j5) {
                int i6 = abstractC1081355v2.A01;
                if (i6 <= 0 || abstractC1081355v2.A00 < i6) {
                    this.A09.add(abstractC1081355v2.A05);
                    builder2.add((Object) abstractC1081355v2);
                } else {
                    str = "offline_mode_operation_retry_limit_reached";
                }
            } else {
                str = "offline_mode_operation_expired";
            }
            A01(abstractC1081355v2, str);
            A00();
            i5++;
        }
        if (!immutableListM410of.isEmpty()) {
            ((C1081555x) this.A03.get()).A00 = i5;
        }
        return builder2.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.3ew] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.3ew] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.55x] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.common.util.concurrent.SettableFuture] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.55w] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.55v] */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.34m, X.55v] */
    public C2XC A03(FbUserSession fbUserSession, Integer num) {
        ?? r5;
        final ?? A01;
        AtomicBoolean atomicBoolean = this.A0A;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return null;
        }
        try {
            long jNow = this.A00.now();
            ImmutableList immutableListA02 = A02();
            ArrayList arrayListA0u = AnonymousClass001.A0u(immutableListA02.size());
            C4GG it = immutableListA02.iterator();
            while (it.hasNext()) {
                AbstractC1081355v abstractC1081355v = (AbstractC1081355v) it.next();
                A01(abstractC1081355v, null);
                if (abstractC1081355v instanceof C675334m) {
                    r5 = (C675334m) abstractC1081355v;
                    final C3Hj c3Hj = (C3Hj) this.A02.get();
                    final C1ER c1erA01 = C1EO.A01(r5.A02, r5.A00, null, this.A01, r5.A03, 0, 391747284);
                    final String str = r5.A05;
                    final long j = r5.A02;
                    final long j2 = r5.A03;
                    final int i = r5.A00;
                    final int i2 = r5.A01;
                    C1EZ c1ezA00 = C1ER.A00(c1erA01, true);
                    final boolean z = j <= 0;
                    A01 = C18N.A0f();
                    final FbUserSession fbUserSessionA01 = AbstractC35491g3.A01((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    C1E6.A0E(new C4LW() { // from class: X.3VM
                        @Override // p000X.C4LW
                        public void onFailure(Throwable th) {
                            C3Hj c3Hj2 = c3Hj;
                            if (!((C1081555x) c3Hj2.A00.get()).A02(th)) {
                                A01.setException(th);
                                return;
                            }
                            FbUserSession fbUserSession2 = fbUserSessionA01;
                            C1ER c1er = c1erA01;
                            String str2 = c1er.A0N;
                            Bundle bundle = new Bundle(c1er.A0D);
                            String str3 = str;
                            long j3 = j;
                            C675334m c675334m = new C675334m(bundle, fbUserSession2, str3, null, str2, i + 1, i2, j2, j3);
                            OfflineMutationsManager offlineMutationsManager = (OfflineMutationsManager) c3Hj2.A01.get();
                            C1P5 c1p5 = offlineMutationsManager.A02;
                            String str4 = c675334m.A05;
                            if (c1p5.contains(str4)) {
                                c1p5.remove(str4);
                            } else {
                                offlineMutationsManager.A06.A04(c675334m);
                                ((C1081555x) offlineMutationsManager.A08.get()).A00(c675334m);
                                OfflineMutationsManager.A01(offlineMutationsManager, true);
                            }
                            A01.setException(new C39Y(AbstractC10760Rg.A0k("An operation of type ", str2, " was attempted while offline"), th));
                        }

                        @Override // p000X.C4LW
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            if (!z) {
                                FbUserSession fbUserSession2 = fbUserSessionA01;
                                C1ER c1er = c1erA01;
                                String str2 = c1er.A0N;
                                Bundle bundle = new Bundle(c1er.A0D);
                                String str3 = str;
                                long j3 = j;
                                ((C1081555x) c3Hj.A00.get()).A01(new C675334m(bundle, fbUserSession2, str3, null, str2, i, i2, j2, j3), null, "offline_mode_operation_retry_succeeded");
                            }
                            A01.set(obj);
                        }
                    }, c1ezA00, c3Hj.A02);
                } else {
                    if (!(abstractC1081355v instanceof C1081455w)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(abstractC1081355v, "Don't know how to submit a PendingRequest of type", sbA0k);
                        throw C18O.A0R(sbA0k);
                    }
                    r5 = (C1081455w) abstractC1081355v;
                    A01 = C1OB.A01(C1O9.A02(fbUserSession), C1081055s.A02, r5);
                    for (?? r2 : this.A04) {
                        if (r2.Bl2(r5)) {
                            C1E6.A0E(r2.AJg(fbUserSession, r5), A01, r2.AnC());
                        }
                    }
                    for (?? r22 : this.A05) {
                        if (r22.Bl2(r5)) {
                            C1E6.A0E(r22.AJg(fbUserSession, r5), A01, r22.AnC());
                        }
                    }
                }
                ((C1081555x) this.A03.get()).A01(r5, num, "offline_mode_operation_retried");
                arrayListA0u.add(A01);
            }
            C2XC c2xcA01 = C1E6.A01(arrayListA0u);
            C1E6.A0E(new C3VF(0, jNow, immutableListA02, num, this), c2xcA01, this.A06);
            return c2xcA01;
        } finally {
            atomicBoolean.set(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00b5 A[Catch: all -> 0x033e, TryCatch #7 {, blocks: (B:106:0x0005, B:108:0x0014, B:109:0x001a, B:111:0x007c, B:113:0x00a8, B:114:0x00b1, B:116:0x00b5, B:117:0x00c2, B:119:0x00c6, B:120:0x00d3, B:124:0x0159, B:125:0x0170, B:127:0x0174, B:128:0x0195, B:131:0x01a9, B:130:0x01a3, B:184:0x033d, B:132:0x01bb, B:134:0x01bf, B:136:0x01c3, B:138:0x01cc, B:140:0x01ee, B:143:0x0202, B:183:0x0339, B:142:0x01fc, B:144:0x0214, B:165:0x02f5, B:169:0x0305, B:181:0x0334, B:121:0x0152, B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd, B:162:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fb), top: B:197:0x0005, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c6 A[Catch: all -> 0x033e, TryCatch #7 {, blocks: (B:106:0x0005, B:108:0x0014, B:109:0x001a, B:111:0x007c, B:113:0x00a8, B:114:0x00b1, B:116:0x00b5, B:117:0x00c2, B:119:0x00c6, B:120:0x00d3, B:124:0x0159, B:125:0x0170, B:127:0x0174, B:128:0x0195, B:131:0x01a9, B:130:0x01a3, B:184:0x033d, B:132:0x01bb, B:134:0x01bf, B:136:0x01c3, B:138:0x01cc, B:140:0x01ee, B:143:0x0202, B:183:0x0339, B:142:0x01fc, B:144:0x0214, B:165:0x02f5, B:169:0x0305, B:181:0x0334, B:121:0x0152, B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd, B:162:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fb), top: B:197:0x0005, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0174 A[Catch: all -> 0x033e, TRY_LEAVE, TryCatch #7 {, blocks: (B:106:0x0005, B:108:0x0014, B:109:0x001a, B:111:0x007c, B:113:0x00a8, B:114:0x00b1, B:116:0x00b5, B:117:0x00c2, B:119:0x00c6, B:120:0x00d3, B:124:0x0159, B:125:0x0170, B:127:0x0174, B:128:0x0195, B:131:0x01a9, B:130:0x01a3, B:184:0x033d, B:132:0x01bb, B:134:0x01bf, B:136:0x01c3, B:138:0x01cc, B:140:0x01ee, B:143:0x0202, B:183:0x0339, B:142:0x01fc, B:144:0x0214, B:165:0x02f5, B:169:0x0305, B:181:0x0334, B:121:0x0152, B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd, B:162:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fb), top: B:197:0x0005, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bb A[Catch: all -> 0x033e, TryCatch #7 {, blocks: (B:106:0x0005, B:108:0x0014, B:109:0x001a, B:111:0x007c, B:113:0x00a8, B:114:0x00b1, B:116:0x00b5, B:117:0x00c2, B:119:0x00c6, B:120:0x00d3, B:124:0x0159, B:125:0x0170, B:127:0x0174, B:128:0x0195, B:131:0x01a9, B:130:0x01a3, B:184:0x033d, B:132:0x01bb, B:134:0x01bf, B:136:0x01c3, B:138:0x01cc, B:140:0x01ee, B:143:0x0202, B:183:0x0339, B:142:0x01fc, B:144:0x0214, B:165:0x02f5, B:169:0x0305, B:181:0x0334, B:121:0x0152, B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd, B:162:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fb), top: B:197:0x0005, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01bf A[Catch: all -> 0x033e, TryCatch #7 {, blocks: (B:106:0x0005, B:108:0x0014, B:109:0x001a, B:111:0x007c, B:113:0x00a8, B:114:0x00b1, B:116:0x00b5, B:117:0x00c2, B:119:0x00c6, B:120:0x00d3, B:124:0x0159, B:125:0x0170, B:127:0x0174, B:128:0x0195, B:131:0x01a9, B:130:0x01a3, B:184:0x033d, B:132:0x01bb, B:134:0x01bf, B:136:0x01c3, B:138:0x01cc, B:140:0x01ee, B:143:0x0202, B:183:0x0339, B:142:0x01fc, B:144:0x0214, B:165:0x02f5, B:169:0x0305, B:181:0x0334, B:121:0x0152, B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd, B:162:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fb), top: B:197:0x0005, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x022a A[Catch: IllegalStateException -> 0x02e7, SQLException -> 0x02fa, all -> 0x0330, TryCatch #2 {SQLException -> 0x02fa, blocks: (B:145:0x0222, B:147:0x022a, B:149:0x024e, B:150:0x0257, B:154:0x0291, B:156:0x029e, B:158:0x02c9, B:159:0x02cc, B:160:0x02cd), top: B:188:0x0222, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(AbstractC1081355v abstractC1081355v) {
        String str;
        C1081455w c1081455w;
        SQLiteDatabase sQLiteDatabaseA00;
        ImmutableList immutableListM410of;
        int i;
        int i2;
        String str2;
        Class cls;
        Class cls2;
        InterfaceC39441nf interfaceC39441nf;
        InterfaceC39441nf interfaceC39441nf2;
        C1P3 c1p3 = this.A07;
        synchronized (c1p3) {
            C0M4 c0m4 = c1p3.A00;
            C18O.A12(c0m4);
            long jA0D = abstractC1081355v.A02;
            if (jA0D <= 0) {
                jA0D = C18P.A0D(c1p3.A02);
            }
            ContentValues contentValues = new ContentValues();
            String string = AnonymousClass560.A0L.toString();
            str = abstractC1081355v.A05;
            contentValues.put(string, str);
            contentValues.put(AnonymousClass560.A08.toString(), Long.valueOf(jA0D));
            contentValues.put(AnonymousClass560.A09.toString(), Long.valueOf(abstractC1081355v.A03));
            C18N.A1B(contentValues, AnonymousClass560.A03.toString(), abstractC1081355v.A00);
            C18N.A1B(contentValues, AnonymousClass560.A0E.toString(), abstractC1081355v.A01);
            contentValues.put(AnonymousClass560.A00.toString(), Build.FINGERPRINT);
            String string2 = AnonymousClass560.A01.toString();
            c1p3.A01.get();
            contentValues.put(string2, BuildConfig.VERSION_NAME);
            if (abstractC1081355v instanceof C675334m) {
                C675334m c675334m = (C675334m) abstractC1081355v;
                contentValues.put(AnonymousClass560.A0G.toString(), c675334m.A03);
                Bundle bundle = c675334m.A02;
                Parcel parcelObtain = Parcel.obtain();
                bundle.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                contentValues.put(AnonymousClass560.A0T.toString(), bArrMarshall);
                c1081455w = c675334m.A01;
                if (c1081455w != null) {
                    C18N.A1B(contentValues, AnonymousClass560.A02.toString(), 1);
                    cls = c1081455w.A07;
                    if (cls != null) {
                        contentValues.put(AnonymousClass560.A0F.toString(), cls.getName());
                    }
                    cls2 = c1081455w.A08;
                    if (cls2 != null) {
                        contentValues.put(AnonymousClass560.A0M.toString(), cls2.getName());
                    }
                    C18N.A1B(contentValues, AnonymousClass560.A0O.toString(), c1081455w.A01);
                    contentValues.put(AnonymousClass560.A0N.toString(), Long.valueOf(c1081455w.A03));
                    C18N.A1B(contentValues, AnonymousClass560.A06.toString(), c1081455w.A00);
                    contentValues.put(AnonymousClass560.A0J.toString(), c1081455w.A0B);
                    contentValues.put(AnonymousClass560.A0P.toString(), c1081455w.A0C);
                    contentValues.put(AnonymousClass560.A0K.toString(), Long.valueOf(c1081455w.A02));
                    contentValues.put(AnonymousClass560.A04.toString(), c1081455w.A09);
                    contentValues.put(AnonymousClass560.A0A.toString(), Boolean.valueOf(c1081455w.A0E));
                    contentValues.put(AnonymousClass560.A0B.toString(), Boolean.valueOf(c1081455w.A0F));
                    contentValues.put(AnonymousClass560.A05.toString(), c1081455w.A0A);
                    try {
                        contentValues.put(AnonymousClass560.A0R.toString(), ((C47P) c1p3.A04.get()).A0T(c1081455w.A06));
                        interfaceC39441nf = c1081455w.A05;
                        if (interfaceC39441nf == null) {
                            Preconditions.checkState(interfaceC39441nf instanceof Tree);
                            contentValues.put(AnonymousClass560.A0H.toString(), AnonymousClass001.A0Y(interfaceC39441nf));
                            Tree tree = (Tree) interfaceC39441nf;
                            C18N.A1B(contentValues, AnonymousClass560.A0I.toString(), tree.getTypeTag());
                            try {
                                ByteBuffer byteBufferSerializeTreeToByteBuffer = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer(tree);
                                byte[] bArr = new byte[byteBufferSerializeTreeToByteBuffer.limit()];
                                byteBufferSerializeTreeToByteBuffer.get(bArr);
                                contentValues.put(AnonymousClass560.A0S.toString(), bArr);
                                interfaceC39441nf2 = c1081455w.A04;
                                if (interfaceC39441nf2 != null) {
                                    Preconditions.checkState((interfaceC39441nf2 instanceof Tree) && ((Tree) interfaceC39441nf2).isValidGraphServicesJNIModelWithLogging());
                                    contentValues.put(AnonymousClass560.A0C.toString(), AnonymousClass001.A0Y(interfaceC39441nf2));
                                    Tree tree2 = (Tree) interfaceC39441nf2;
                                    C18N.A1B(contentValues, AnonymousClass560.A0D.toString(), tree2.getTypeTag());
                                    try {
                                        ByteBuffer byteBufferSerializeTreeToByteBuffer2 = C58482jf.A04(GraphServiceAsset.getDefaultConfigName()).serializeTreeToByteBuffer(tree2);
                                        byte[] bArr2 = new byte[byteBufferSerializeTreeToByteBuffer2.limit()];
                                        byteBufferSerializeTreeToByteBuffer2.get(bArr2);
                                        contentValues.put(AnonymousClass560.A0Q.toString(), bArr2);
                                    } catch (IOException e) {
                                        throw AnonymousClass001.A0U(e);
                                    }
                                }
                            } catch (IOException e2) {
                                throw AnonymousClass001.A0U(e2);
                            }
                        } else {
                            interfaceC39441nf2 = c1081455w.A04;
                            if (interfaceC39441nf2 != null) {
                            }
                        }
                    } catch (IOException e3) {
                        throw AnonymousClass001.A0U(e3);
                    }
                }
                FbUserSession fbUserSessionA01 = C1BN.A01();
                sQLiteDatabaseA00 = C1P3.A00(fbUserSessionA01, c1p3);
                AbstractC058503g.A01(sQLiteDatabaseA00, 2116994872);
                try {
                    try {
                        try {
                            str2 = abstractC1081355v.A04;
                        } catch (IllegalStateException e4) {
                            if (sQLiteDatabaseA00.isOpen()) {
                                throw e4;
                            }
                            immutableListM410of = ImmutableList.m410of();
                            i = -422630834;
                        }
                    } catch (SQLException e5) {
                        C18960nH.A0H("OfflineModeDbHandler", "Unable to update offline db", e5);
                        i2 = -1532235965;
                    }
                    if (!AbstractC29281Ij.A0A(str2)) {
                        contentValues.put(AnonymousClass560.A07.toString(), str2);
                        C38171l0 c38171l0 = new C38171l0(TraceFieldType.RequestID, str);
                        if (C1P3.A00(fbUserSessionA01, c1p3).update("pending_request", contentValues, c38171l0.A01(), c38171l0.A02()) != 0) {
                            immutableListM410of = ImmutableList.m410of();
                            i = 1442039109;
                        } else {
                            C18O.A12(c0m4);
                            C38171l0 c38171l02 = new C38171l0("conflict_key", str2);
                            Cursor cursorQuery = C1P3.A00(fbUserSessionA01, c1p3).query("pending_request", new String[]{TraceFieldType.RequestID}, c38171l02.A01(), c38171l02.A02(), null, null, null);
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(TraceFieldType.RequestID);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    builder.add((Object) cursorQuery.getString(columnIndexOrThrow));
                                } catch (Throwable th) {
                                    cursorQuery.close();
                                    throw th;
                                }
                            }
                            cursorQuery.close();
                            ImmutableList immutableListBuild = builder.build();
                            if (!immutableListBuild.isEmpty()) {
                                C18O.A12(c0m4);
                                C38171l0 c38171l03 = new C38171l0("conflict_key", str2);
                                C1P3.A00(fbUserSessionA01, c1p3).delete("pending_request", c38171l03.A01(), c38171l03.A02());
                                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                builder2.addAll(immutableListBuild);
                                builder2.add((Object) str);
                                immutableListM410of = builder2.build();
                                i = -1438533487;
                            }
                        }
                        AbstractC058503g.A03(sQLiteDatabaseA00, i);
                    }
                    AbstractC058503g.A00(1092694035);
                    sQLiteDatabaseA00.replaceOrThrow("pending_request", "", contentValues);
                    AbstractC058503g.A00(950207887);
                    sQLiteDatabaseA00.setTransactionSuccessful();
                    i2 = -1248083410;
                    AbstractC058503g.A03(sQLiteDatabaseA00, i2);
                    immutableListM410of = ImmutableList.m410of();
                } catch (Throwable th2) {
                    AbstractC058503g.A03(sQLiteDatabaseA00, -407578914);
                    throw th2;
                }
            } else {
                c1081455w = (C1081455w) abstractC1081355v;
                if (c1081455w != null) {
                    cls = c1081455w.A07;
                    if (cls != null) {
                    }
                    cls2 = c1081455w.A08;
                    if (cls2 != null) {
                    }
                    C18N.A1B(contentValues, AnonymousClass560.A0O.toString(), c1081455w.A01);
                    contentValues.put(AnonymousClass560.A0N.toString(), Long.valueOf(c1081455w.A03));
                    C18N.A1B(contentValues, AnonymousClass560.A06.toString(), c1081455w.A00);
                    contentValues.put(AnonymousClass560.A0J.toString(), c1081455w.A0B);
                    contentValues.put(AnonymousClass560.A0P.toString(), c1081455w.A0C);
                    contentValues.put(AnonymousClass560.A0K.toString(), Long.valueOf(c1081455w.A02));
                    contentValues.put(AnonymousClass560.A04.toString(), c1081455w.A09);
                    contentValues.put(AnonymousClass560.A0A.toString(), Boolean.valueOf(c1081455w.A0E));
                    contentValues.put(AnonymousClass560.A0B.toString(), Boolean.valueOf(c1081455w.A0F));
                    contentValues.put(AnonymousClass560.A05.toString(), c1081455w.A0A);
                    contentValues.put(AnonymousClass560.A0R.toString(), ((C47P) c1p3.A04.get()).A0T(c1081455w.A06));
                    interfaceC39441nf = c1081455w.A05;
                    if (interfaceC39441nf == null) {
                    }
                }
                FbUserSession fbUserSessionA012 = C1BN.A01();
                sQLiteDatabaseA00 = C1P3.A00(fbUserSessionA012, c1p3);
                AbstractC058503g.A01(sQLiteDatabaseA00, 2116994872);
                str2 = abstractC1081355v.A04;
                if (!AbstractC29281Ij.A0A(str2)) {
                }
                AbstractC058503g.A00(1092694035);
                sQLiteDatabaseA00.replaceOrThrow("pending_request", "", contentValues);
                AbstractC058503g.A00(950207887);
                sQLiteDatabaseA00.setTransactionSuccessful();
                i2 = -1248083410;
                AbstractC058503g.A03(sQLiteDatabaseA00, i2);
                immutableListM410of = ImmutableList.m410of();
            }
        }
        if (immutableListM410of.isEmpty()) {
            this.A09.add(str);
            return;
        }
        C4GG it = immutableListM410of.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            A00();
            this.A09.remove(next);
        }
    }
}
