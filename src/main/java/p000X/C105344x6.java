package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: X.4x6 */
/* loaded from: classes4.dex */
public final class C105344x6 {
    public final C273418w A00 = C273518x.A00(68749);

    /* JADX WARN: Code restructure failed: missing block: B:127:0x016d, code lost:
    
        r8.add(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A00(C44n c44n, C105344x6 c105344x6) {
        String strA0m;
        ImmutableList immutableList = C105374x9.A00;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C275219w) it.next()).A00);
        }
        SQLiteDatabase sQLiteDatabase = ((C62982t8) c105344x6.A00.A00.get()).get();
        C24750yX.A0C(sQLiteDatabase);
        Cursor cursorQuery = sQLiteDatabase.query("mutation_engine_queue", (String[]) arrayList.toArray(new String[0]), c44n.A01(), c44n.A02(), null, null, null);
        C24750yX.A0C(cursorQuery);
        ArrayList arrayList2 = new ArrayList();
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    String strA0m2 = AbstractC93744aC.A0m(cursorQuery, TraceFieldType.RequestID);
                    if (strA0m2 != null && (strA0m = AbstractC93744aC.A0m(cursorQuery, "status")) != null) {
                        for (EnumC105334x5 enumC105334x5 : EnumC105334x5.values()) {
                            if (C24750yX.areEqual(enumC105334x5.value, strA0m)) {
                                String strA0m3 = AbstractC93744aC.A0m(cursorQuery, "queue_name");
                                if (strA0m3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                for (EnumC105264ww enumC105264ww : EnumC105264ww.values()) {
                                    if (C24750yX.areEqual(enumC105264ww.value, strA0m3)) {
                                        String strA0m4 = AbstractC93744aC.A0m(cursorQuery, "data");
                                        if (strA0m4 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("created_at"));
                                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("updated_at"));
                                        Long lValueOf = cursorQuery.isNull(cursorQuery.getColumnIndexOrThrow("ttl")) ? null : Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("ttl")));
                                        int i = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(TraceFieldType.RetryCount));
                                        C5I5 c5i5 = C5I4.A03;
                                        C23500vC c23500vCA02 = AbstractC23840wB.A02(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)), AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)));
                                        C5I8 c5i8 = C5I7.A00;
                                        C47R c47rA02 = AbstractC53813Qbn.A02(c23500vCA02, c5i8);
                                        C24750yX.A0K(c47rA02, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                                        String strA0m5 = AbstractC93744aC.A0m(cursorQuery, "logging_data");
                                        if (strA0m5 == null) {
                                            strA0m5 = "";
                                        }
                                        Map map = (Map) c5i5.A00(strA0m5, c47rA02);
                                        C47R c47rA022 = AbstractC53813Qbn.A02(AbstractC23840wB.A01(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class))), c5i8);
                                        C24750yX.A0K(c47rA022, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                                        String strA0m6 = AbstractC93744aC.A0m(cursorQuery, "steps_completed");
                                        Iterable iterable = (Iterable) c5i5.A00(strA0m6 != null ? strA0m6 : "", c47rA022);
                                        ArrayList arrayListA1S = AnonymousClass177.A1S(iterable);
                                        Iterator it2 = iterable.iterator();
                                        while (it2.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(it2);
                                            C24750yX.A0G(strA0h, 0);
                                            EnumC25944CKq[] enumC25944CKqArrValues = EnumC25944CKq.values();
                                            int length = enumC25944CKqArrValues.length;
                                            for (int i2 = 0; i2 < length; i2++) {
                                                EnumC25944CKq enumC25944CKq = enumC25944CKqArrValues[i2];
                                                if (C24750yX.areEqual(enumC25944CKq.value, strA0h)) {
                                                    break;
                                                }
                                            }
                                            throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                                        }
                                        arrayList2.add(new C1519078v(enumC105264ww, enumC105334x5, lValueOf, strA0m2, strA0m4, arrayListA1S, map, i, j, j2));
                                    }
                                }
                                throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                            }
                        }
                        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                } catch (Exception e) {
                    C18960nH.A0H("MutationEngineQueueTable", "Error reading from db", e);
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return AbstractC12100Xa.A0m(arrayList2);
    }
}
