package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteReadOnlyDatabaseException;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.stash.core.Stash;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Throwables;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1F4 */
/* loaded from: classes2.dex */
public final class C1F4 {
    public int A00;
    public Function1 A04;
    public volatile boolean A0D;
    public volatile boolean A0E;
    public final C273418w A06 = C273318u.A00(16417);
    public final C273418w A09 = C273518x.A00(65670);
    public final C273418w A08 = C273518x.A00(66899);
    public final C273418w A07 = C273518x.A00(65668);
    public final C273418w A0B = C273318u.A00(66647);
    public final C273418w A05 = C273518x.A00(68421);
    public final C273418w A0A = C273318u.A00(66216);
    public final ReentrantLock A0C = new ReentrantLock();
    public Map A03 = new HashMap(16);
    public Map A02 = new HashMap(16);
    public Collection A01 = new C0SN(4);

    public final void A00(boolean z) {
        if ((z || !this.A0D) && this.A0E) {
            this.A0D = true;
            ((ScheduledExecutorService) this.A06.A00.get()).schedule(new Runnable() { // from class: X.5ap
                public static final String __redex_internal_original_name = "PreferenceStorageWriter$schedulePendingSyncWithStorage$1";

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int i2;
                    ReentrantLock reentrantLock;
                    C19W c19w;
                    Integer numValueOf;
                    String str;
                    int i3;
                    C30741Pk c30741Pk;
                    int i4;
                    int i5;
                    C1F4 c1f4 = this.A00;
                    if (c1f4.A0E) {
                        try {
                            C02M.A05("PreferenceStorageWriter.syncWithStorage", -1844307171);
                            try {
                                ReentrantLock reentrantLock2 = c1f4.A0C;
                                reentrantLock2.lock();
                                try {
                                    int i6 = c1f4.A00;
                                    c1f4.A00 = i6 + 1;
                                    Map map = c1f4.A03;
                                    Map map2 = c1f4.A02;
                                    Collection collection = c1f4.A01;
                                    c1f4.A03 = new HashMap(16);
                                    c1f4.A02 = new HashMap(16);
                                    c1f4.A01 = new C0SN(4);
                                    reentrantLock2.unlock();
                                    if (map.isEmpty() && collection.isEmpty()) {
                                        i5 = 514653760;
                                    } else {
                                        C0M4 c0m4 = c1f4.A07.A00;
                                        C30741Pk c30741Pk2 = (C30741Pk) c0m4.get();
                                        C24750yX.A0G(map2, 0);
                                        C02M.A05("PrefsExternalValueStorage.writeExternalValuesAndClearOptimistic", 356826454);
                                        try {
                                            if (c30741Pk2.A08) {
                                                Iterator itA12 = AnonymousClass001.A12(map2);
                                                while (itA12.hasNext()) {
                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                    C28051Cd c28051Cd = (C28051Cd) entryA13.getKey();
                                                    Object value = entryA13.getValue();
                                                    String strA01 = c28051Cd.A01();
                                                    C24750yX.A0C(strA01);
                                                    C24750yX.A0K(value, C18M.A00(5));
                                                    String str2 = (String) value;
                                                    String strA00 = C18M.A00(828);
                                                    try {
                                                        Stash stash = (Stash) c30741Pk2.A07.getValue();
                                                        Charset charset = StandardCharsets.UTF_8;
                                                        C24750yX.A0D(charset);
                                                        stash.write(strA01, AbstractC93744aC.A1Z(str2, charset));
                                                        reentrantLock = c30741Pk2.A05;
                                                        reentrantLock.lock();
                                                    } catch (IOException e) {
                                                        C18960nH.A0K(strA00, "Failed to write %s to stash!", e, strA01);
                                                        AbstractC93754aD.A1H((C0NX) C273418w.A0D(c30741Pk2.A03), "fail", e, 817897137);
                                                    }
                                                    try {
                                                        C30741Pk.A00(c30741Pk2).add(strA01);
                                                    } finally {
                                                        reentrantLock.unlock();
                                                    }
                                                }
                                                ReentrantLock reentrantLock3 = c30741Pk2.A06;
                                                reentrantLock3.lock();
                                                try {
                                                    Iterator itA122 = AnonymousClass001.A12(c30741Pk2.A04);
                                                    while (itA122.hasNext()) {
                                                        if (((C3HY) C18P.A0g(itA122)).A00 <= i6) {
                                                            itA122.remove();
                                                        }
                                                    }
                                                    reentrantLock3.unlock();
                                                    i2 = 763068702;
                                                } catch (Throwable th) {
                                                    reentrantLock3.unlock();
                                                    throw th;
                                                }
                                            } else {
                                                i2 = -467687040;
                                            }
                                            C02M.A00(i2);
                                            c19w = (C19W) ((InterfaceC89964Ho) c1f4.A09.A00.get());
                                            C24750yX.A0G(collection, 1);
                                            C02M.A05("FbSharedPreferencesDbStorage.writePrefChanges", 636486496);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i = -680093255;
                                            C02M.A00(i);
                                            throw th;
                                        }
                                        try {
                                            if (!map.isEmpty() || !collection.isEmpty()) {
                                                int i7 = 0;
                                                boolean z2 = ((Random) c19w.A03.A00.get()).nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) < 1;
                                                SQLiteDatabase sQLiteDatabase = ((C19X) c19w.A01.A00.get()).get();
                                                C24750yX.A0C(sQLiteDatabase);
                                                boolean z3 = false;
                                                do {
                                                    C02M.A05("FbSharedPreferencesDbStorage.writePrefChangesAttempt", 1603328196);
                                                    AbstractC058503g.A01(sQLiteDatabase, 838685636);
                                                    if (!z3) {
                                                        try {
                                                            try {
                                                                if (!map.isEmpty()) {
                                                                    try {
                                                                        ContentValues contentValues = new ContentValues();
                                                                        for (Map.Entry entry : map.entrySet()) {
                                                                            C28051Cd c28051Cd2 = (C28051Cd) entry.getKey();
                                                                            Object value2 = entry.getValue();
                                                                            boolean z4 = ((C02P) ((C19A) c19w.A00.A00.get()).A00.A00.get()).ordinal() == 1;
                                                                            C24750yX.A0G(c28051Cd2, 1);
                                                                            C24750yX.A0G(value2, 2);
                                                                            String strA012 = c28051Cd2.A01();
                                                                            C24750yX.A0C(strA012);
                                                                            contentValues.put("key", strA012);
                                                                            if (value2 instanceof String) {
                                                                                if (value2.equals("__x")) {
                                                                                    C18N.A1B(contentValues, "type", 8);
                                                                                    str = "";
                                                                                } else {
                                                                                    if (z4) {
                                                                                        String str3 = (String) value2;
                                                                                        if (str3.length() >= 100000) {
                                                                                            try {
                                                                                                C18960nH.A0O("FbSharedPreferencesContract", "Large string value for pref key %s, will zip", strA012);
                                                                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                                                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                                                                                Charset charsetForName = Charset.forName("UTF-8");
                                                                                                C24750yX.A0C(charsetForName);
                                                                                                gZIPOutputStream.write(AbstractC93744aC.A1Z(str3, charsetForName));
                                                                                                gZIPOutputStream.flush();
                                                                                                gZIPOutputStream.close();
                                                                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                                if (byteArray != null && byteArray.length > 100000000) {
                                                                                                    C18960nH.A0P("FbSharedPreferencesContract", "Preference value too large for key %s", strA012);
                                                                                                }
                                                                                                C18N.A1B(contentValues, "type", 7);
                                                                                                contentValues.put("value", byteArray);
                                                                                            } catch (IOException e2) {
                                                                                                C18960nH.A0P("FbSharedPreferencesContract", "Preference value too large for key %s", strA012, e2);
                                                                                                C18N.A1B(contentValues, "type", 1);
                                                                                                contentValues.put("value", str3);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    contentValues.put("type", (Integer) 1);
                                                                                    str = (String) value2;
                                                                                }
                                                                                contentValues.put("value", str);
                                                                            } else {
                                                                                if (value2 instanceof Boolean) {
                                                                                    contentValues.put("type", (Integer) 2);
                                                                                    numValueOf = Integer.valueOf(((Boolean) value2).booleanValue() ? 1 : 0);
                                                                                } else if (value2 instanceof Integer) {
                                                                                    contentValues.put("type", (Integer) 3);
                                                                                    numValueOf = (Integer) value2;
                                                                                } else if (value2 instanceof Long) {
                                                                                    contentValues.put("type", (Integer) 4);
                                                                                    contentValues.put("value", (Long) value2);
                                                                                } else if (value2 instanceof Float) {
                                                                                    C18N.A1B(contentValues, "type", 5);
                                                                                    contentValues.put("value", (Float) value2);
                                                                                } else if (value2 instanceof Double) {
                                                                                    C18N.A1B(contentValues, "type", 6);
                                                                                    contentValues.put("value", (Double) value2);
                                                                                }
                                                                                contentValues.put("value", numValueOf);
                                                                            }
                                                                            AbstractC058503g.A00(-964534598);
                                                                            sQLiteDatabase.replaceOrThrow("preferences", null, contentValues);
                                                                            AbstractC058503g.A00(770786209);
                                                                        }
                                                                    } catch (SQLiteReadOnlyDatabaseException e3) {
                                                                        C273418w.A06(c19w.A02).DBS("FbSharedPreferencesDbStorage", "Failed to write to preferences", e3);
                                                                    }
                                                                }
                                                                z3 = true;
                                                            } catch (Throwable th3) {
                                                                if (sQLiteDatabase.isOpen()) {
                                                                    AbstractC058503g.A03(sQLiteDatabase, -1320558035);
                                                                }
                                                                C02M.A00(1048381274);
                                                                throw th3;
                                                            }
                                                        } catch (SQLiteException e4) {
                                                            if (z2) {
                                                                C09E c09eA01 = C09D.A01("FbSharedPreferencesDbStorage_PROVIDER_SQLITE_EXCEPTION", StringFormatUtil.formatStrLocaleSafe("Attempt #%d. %s.", Integer.valueOf(i7), "Writing preferences failed."));
                                                                c09eA01.A00 = 1;
                                                                c09eA01.A04 = e4;
                                                                C273418w.A06(c19w.A02).DBH(new C09D(c09eA01));
                                                            }
                                                            try {
                                                                Thread.sleep(30L);
                                                            } catch (InterruptedException unused) {
                                                                AnonymousClass001.A16();
                                                            }
                                                            if (sQLiteDatabase.isOpen()) {
                                                                AbstractC058503g.A03(sQLiteDatabase, -1560061414);
                                                            }
                                                            C02M.A00(-2000268469);
                                                            i7++;
                                                        }
                                                    }
                                                    if (!collection.isEmpty()) {
                                                        try {
                                                            String[] strArr = new String[1];
                                                            Iterator it = collection.iterator();
                                                            while (it.hasNext()) {
                                                                strArr[0] = ((C4JC) it.next()).A01();
                                                                sQLiteDatabase.delete("preferences", "key = ?", strArr);
                                                            }
                                                        } catch (SQLiteReadOnlyDatabaseException e5) {
                                                            C273418w.A06(c19w.A02).DBS("FbSharedPreferencesDbStorage", "Failed to write to preferences", e5);
                                                        }
                                                    }
                                                    sQLiteDatabase.setTransactionSuccessful();
                                                    if (sQLiteDatabase.isOpen()) {
                                                        AbstractC058503g.A03(sQLiteDatabase, -1859336577);
                                                    }
                                                    C02M.A00(1232934408);
                                                    i3 = -727603808;
                                                } while (i7 < 10);
                                                Throwables.propagate(e4);
                                                throw C0RU.createAndThrow();
                                            }
                                            i3 = 1495795111;
                                            C02M.A00(i3);
                                            if (((C19A) c1f4.A05.A00.get()).A01()) {
                                                ((C3T2) C273418w.A0D(c1f4.A08)).A06(collection, map, true);
                                            }
                                            c30741Pk = (C30741Pk) c0m4.get();
                                            C02M.A05("PrefsExternalValueStorage.cleanUpIrrelevantExternalValues", -1532723731);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i = -1664567465;
                                            C02M.A00(i);
                                            throw th;
                                        }
                                        try {
                                            if (c30741Pk.A08) {
                                                ReentrantLock reentrantLock4 = c30741Pk.A05;
                                                reentrantLock4.lock();
                                                try {
                                                    if (C30741Pk.A00(c30741Pk).isEmpty()) {
                                                        reentrantLock4.unlock();
                                                        i4 = 1517239566;
                                                    } else {
                                                        reentrantLock4.unlock();
                                                        Iterator itA123 = AnonymousClass001.A12(map);
                                                        while (itA123.hasNext()) {
                                                            Map.Entry entryA132 = AnonymousClass001.A13(itA123);
                                                            if (!C24750yX.areEqual(entryA132.getValue(), "__x")) {
                                                                String strA013 = ((C28051Cd) entryA132.getKey()).A01();
                                                                C24750yX.A0C(strA013);
                                                                C30741Pk.A01(c30741Pk, strA013);
                                                            }
                                                        }
                                                        Iterator it2 = collection.iterator();
                                                        while (it2.hasNext()) {
                                                            String strA014 = ((C28051Cd) it2.next()).A01();
                                                            C24750yX.A0C(strA014);
                                                            C30741Pk.A01(c30741Pk, strA014);
                                                        }
                                                        i4 = 345142922;
                                                    }
                                                } catch (Throwable th5) {
                                                    reentrantLock4.unlock();
                                                    throw th5;
                                                }
                                            } else {
                                                i4 = -1509392117;
                                            }
                                            C02M.A00(i4);
                                            LinkedHashSet linkedHashSetA00 = AbstractC061104s.A00(collection, map.keySet());
                                            Function1 function1 = c1f4.A04;
                                            if (function1 != null) {
                                                function1.invoke(linkedHashSetA00);
                                            }
                                            i5 = 697696507;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i = 930218308;
                                            C02M.A00(i);
                                            throw th;
                                        }
                                    }
                                    C02M.A00(i5);
                                } catch (Throwable th7) {
                                    reentrantLock2.unlock();
                                    throw th7;
                                }
                            } catch (Throwable th8) {
                                C02M.A00(1250331827);
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            try {
                                C18960nH.A0Q("PreferenceStorageWriter", th9, "FbSharedPreferences storage sync failed!");
                                AbstractC93754aD.A1H((C0NX) C273418w.A0D(c1f4.A0A), "fail", th9, 817892289);
                                throw th9;
                            } finally {
                                c1f4.A0D = false;
                            }
                        }
                    }
                }
            }, z ? 0L : ((Number) this.A0B.A00.get()).intValue(), TimeUnit.MILLISECONDS);
        }
    }
}
